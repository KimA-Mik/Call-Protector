package ru.kima.callprotector.feature.calls.ui.numbersedit.components

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.arkivanov.decompose.value.update
import com.arkivanov.essenty.instancekeeper.InstanceKeeper
import com.arkivanov.essenty.instancekeeper.getOrCreate
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import kotlinx.serialization.builtins.serializer
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import ru.kima.callprotector.data.local.datasource.LocalDataSource
import ru.kima.callprotector.data.model.PhoneNumber
import ru.kima.callprotector.feature.calls.ui.numbersedit.components.NumbersListComponent.Model
import ru.kima.callprotector.feature.calls.util.validatePhoneNumber
import ru.kima.callprotector.util.SimpleComponentScope
import kotlin.coroutines.CoroutineContext

internal class NumbersSubscription(
    mainContext: CoroutineContext,
    private val localDataSource: LocalDataSource,
) : InstanceKeeper.Instance {
    private val scope = CoroutineScope(mainContext + SupervisorJob())
    private val _numbers = MutableValue(Numbers())
    val numbers: Value<Numbers> = _numbers

    fun start() {
        scope.launch {
            localDataSource.allNumbers().collect { numbers ->
                _numbers.value = Numbers(numbers)
            }
        }
    }

    override fun onDestroy() {
        scope.cancel()
    }

    data class Numbers(val numbers: List<PhoneNumber> = emptyList())
}

class DefaultNumbersListComponent(
    componentContext: ComponentContext,
    mainContext: CoroutineContext
) : NumbersListComponent,
    ComponentContext by componentContext,
    KoinComponent {
    private val localDataSource: LocalDataSource by inject()
    private val componentScope = instanceKeeper.getOrCreate { SimpleComponentScope(mainContext) }
    private val subscription = instanceKeeper.getOrCreate {
        NumbersSubscription(mainContext, localDataSource).apply {
            start()
        }
    }
    private val inputField =
        MutableValue(stateKeeper.consume(INPUT_FIELD_KEY, String.serializer()) ?: "")
    private val inputError = MutableValue(false)

    override val model = MutableValue(Model.default())

    init {
        subscription.numbers.subscribe { updateModel() }
        inputField.subscribe { updateModel() }
        inputError.subscribe { updateModel() }

        stateKeeper.register(INPUT_FIELD_KEY, strategy = String.serializer()) { inputField.value }
    }

    private fun updateModel() {
        model.value = Model(
            numbers = subscription.numbers.value.numbers,
            inputField = inputField.value,
            inputError = inputError.value
        )
    }

    override fun updateNumber(number: String) {
        inputField.update { number }
        inputError.update { false }
    }

    override fun deleteNumber(number: PhoneNumber) {
        componentScope.launch { localDataSource.deleteNumber(number) }
    }

    override fun addNumber() {
        val currentNumber = inputField.value
        if (!validatePhoneNumber(currentNumber)) {
            inputError.update { true }
            return
        }

        componentScope.launch { localDataSource.insertNumber(PhoneNumber(0, inputField.value)) }
    }

    companion object {
        private const val INPUT_FIELD_KEY = "input_field"
    }
}
package ru.kima.callprotector.feature.calls.ui.numbersedit.components

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import ru.kima.callprotector.data.local.datasource.LocalDataSource
import ru.kima.callprotector.feature.calls.ui.numbersedit.components.NumbersListComponent.Model


class DefaultNumbersListComponent(
    componentContext: ComponentContext
) : NumbersListComponent,
    ComponentContext by componentContext,
    KoinComponent {
    private val localDataSource: LocalDataSource by inject()
    override val model = MutableValue(Model.default())

    init {

//        stateKeeper.register()
    }
}
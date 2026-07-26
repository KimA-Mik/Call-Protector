package ru.kima.callprotector.feature.calls.ui.numbersedit.components

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.childContext
import kotlinx.coroutines.Dispatchers

interface NumbersEditComponent {
    val numbersListComponent: NumbersListComponent
}

class DefaultNumbersEditComponent(
    componentContext: ComponentContext
) : NumbersEditComponent, ComponentContext by componentContext {
    override val numbersListComponent = DefaultNumbersListComponent(
        componentContext = childContext(NUMBERS_LIST_COMPONENT_KEY),
        mainContext = Dispatchers.Main
    )

    companion object {
        private const val NUMBERS_LIST_COMPONENT_KEY = "numbers_list"
    }
}
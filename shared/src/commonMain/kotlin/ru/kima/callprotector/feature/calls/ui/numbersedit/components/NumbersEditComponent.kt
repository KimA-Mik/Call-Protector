package ru.kima.callprotector.feature.calls.ui.numbersedit.components

import com.arkivanov.decompose.ComponentContext

interface NumbersEditComponent

class DefaultNumbersEditComponent(
    componentContext: ComponentContext
) : NumbersEditComponent, ComponentContext by componentContext
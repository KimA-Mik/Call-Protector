package ru.kima.callprotector.feature.calls.ui.numbersedit.components

import com.arkivanov.decompose.value.Value

interface NumbersListComponent {
    val model: Value<Model>

    data class Model(
        val numbers: List<String>,
        val inputField: String
    ) {
        companion object {
            fun default(
                numbers: List<String> = emptyList(),
                inputField: String = ""
            ) = Model(
                numbers = numbers,
                inputField = inputField
            )
        }
    }
}

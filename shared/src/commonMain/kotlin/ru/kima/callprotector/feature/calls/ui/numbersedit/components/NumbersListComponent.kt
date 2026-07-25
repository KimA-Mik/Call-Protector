package ru.kima.callprotector.feature.calls.ui.numbersedit.components

import com.arkivanov.decompose.value.Value
import ru.kima.callprotector.data.model.PhoneNumber

interface NumbersListComponent {
    val model: Value<Model>

    data class Model(
        val numbers: List<PhoneNumber>,
        val inputField: String
    ) {
        companion object {
            fun default(
                numbers: List<PhoneNumber> = emptyList(),
                inputField: String = ""
            ) = Model(
                numbers = numbers,
                inputField = inputField
            )
        }
    }
}

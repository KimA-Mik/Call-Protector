package ru.kima.callprotector.feature.calls.ui.numbersedit.components

import com.arkivanov.decompose.value.Value
import ru.kima.callprotector.data.model.PhoneNumber

interface NumbersListComponent {
    val model: Value<Model>

    fun updateNumber(number: String)
    fun deleteNumber(number: PhoneNumber)
    fun addNumber()

    data class Model(
        val numbers: List<PhoneNumber>,
        val inputField: String,
        val inputError: Boolean
    ) {
        companion object {
            fun default(
                numbers: List<PhoneNumber> = emptyList(),
                inputField: String = "",
                inputError: Boolean = false
            ) = Model(
                numbers = numbers,
                inputField = inputField,
                inputError = inputError
            )
        }
    }
}

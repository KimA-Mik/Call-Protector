package ru.kima.callprotector.feature.calls.util

private val simplePhoneNumberRegex = "\\+?\\d+".toRegex()
fun validatePhoneNumber(number: String): Boolean {
    return simplePhoneNumberRegex.matches(number)
}
package ru.kima.callprotector

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
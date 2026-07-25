package ru.kima.callprotector.di

import org.koin.dsl.module
import ru.kima.callprotector.data.local.getRoomDatabase

val dataModule = module {
    single { getRoomDatabase(get()) }
}
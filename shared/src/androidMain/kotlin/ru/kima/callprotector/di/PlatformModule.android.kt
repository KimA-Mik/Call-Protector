package ru.kima.callprotector.di

import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import ru.kima.callprotector.data.local.getDatabaseBuilder

actual val platformModule = module {
    single { getDatabaseBuilder(androidContext()) }
}
package ru.kima.callprotector.di

import org.koin.dsl.module

val sharedModule = module {
    includes(platformModule)
    includes(dataModule)
}
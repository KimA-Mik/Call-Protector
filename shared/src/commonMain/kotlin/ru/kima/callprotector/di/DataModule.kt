package ru.kima.callprotector.di

import org.koin.dsl.bind
import org.koin.dsl.module
import org.koin.plugin.module.dsl.single
import ru.kima.callprotector.data.local.datasource.LocalDataSource
import ru.kima.callprotector.data.local.datasource.RoomDataSource
import ru.kima.callprotector.data.local.getRoomDatabase

val dataModule = module {
    single { getRoomDatabase(get()) }
    single<RoomDataSource>() bind LocalDataSource::class
}
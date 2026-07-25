package ru.kima.callprotector

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import ru.kima.callprotector.di.sharedModule

class CallProtectorApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@CallProtectorApplication)
            modules(
                sharedModule
            )
        }
    }
}
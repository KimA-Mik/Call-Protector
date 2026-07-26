package ru.kima.callprotector.feature.interceptor

import android.telecom.Call
import android.telecom.CallScreeningService
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import org.koin.android.ext.android.inject
import ru.kima.callprotector.data.local.datasource.LocalDataSource


class InterceptorService : CallScreeningService() {
    private val scope = CoroutineScope(SupervisorJob())
    private val localDataSource: LocalDataSource by inject()
    override fun onDestroy() {
        scope.cancel()
    }

    override fun onScreenCall(callDetails: Call.Details) {
        scope.launch {
            val number = callDetails.handle.schemeSpecificPart
            val block = localDataSource.findNumber(number) != null
            val response = CallResponse.Builder()
                .setDisallowCall(block)
                .setRejectCall(block)
                .build()

            respondToCall(callDetails, response)
        }
    }
}
package ru.kima.callprotector.feature.interceptor

import android.telecom.Call
import android.telecom.CallScreeningService

class InterceptorService : CallScreeningService() {
    override fun onScreenCall(callDetails: Call.Details) {
        val number = callDetails.handle.schemeSpecificPart

    }
}
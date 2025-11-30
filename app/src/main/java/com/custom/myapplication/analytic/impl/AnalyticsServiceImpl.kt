package com.custom.myapplication.analytic.impl

import com.custom.myapplication.analytic.contract.AnalyticsService
import javax.inject.Inject

class AnalyticsServiceImpl @Inject constructor() : AnalyticsService {
    override fun trackEvent(eventName: String) {
        println("TRACKING: Event '$eventName' sending by Analytics.")
    }
}
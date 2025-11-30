package com.custom.myapplication.analytic.contract

interface AnalyticsService {
    fun trackEvent(eventName: String)
}

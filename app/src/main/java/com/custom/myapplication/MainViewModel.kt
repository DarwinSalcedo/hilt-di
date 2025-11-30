package com.custom.myapplication

import androidx.lifecycle.ViewModel
import com.custom.myapplication.analytic.contract.AnalyticsService
import com.custom.myapplication.api.ApiClient
import com.custom.myapplication.logger.Logger
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val analyticsService: AnalyticsService,
    private val apiClient: ApiClient,
    private val logger: Logger
) : ViewModel() {

    fun trackEvent(value: String) {
        analyticsService.trackEvent(value)
    }

    fun log(value: String) {
        logger.log(value)
    }

    fun call(value: String) {
        apiClient.call(value)
    }


}
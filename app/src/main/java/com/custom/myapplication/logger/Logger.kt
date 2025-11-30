package com.custom.myapplication.logger

import android.util.Log
import javax.inject.Inject

class Logger @Inject constructor() {

    private val TAG = "HiltAppLogger"

    fun log(message: String) {
        Log.d(TAG, "LOGGER: $message")
    }
}
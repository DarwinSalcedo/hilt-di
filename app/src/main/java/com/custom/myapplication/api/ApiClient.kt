package com.custom.myapplication.api


class ApiClient(private val baseUrl: String) {
    fun call(endpoint: String) {
        println("API_CLIENT: fetching a $baseUrl$endpoint")
    }
}
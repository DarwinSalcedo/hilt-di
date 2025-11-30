package com.custom.myapplication.api.di

import com.custom.myapplication.api.ApiClient
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ApiModule {


    @Provides //use when you have build/configure your constructor arguments outside of the class
    @Singleton
    @Named(ApiQualifiers.API_KEY) // create a name to the String dependency in order to be recognize
    fun provideApiKey(): String {
        return "XYZ-123-SECRET-KEY"
    }

    @Provides
    @Singleton
    @Named(ApiQualifiers.BASE_URL)
    fun provideBaseUrl(): String {
        return "https://api.myapp.com/"
    }

    @Provides
    @Singleton
    fun provideApiClient(
        @Named(ApiQualifiers.BASE_URL) baseUrl: String // the way that hilt can identify the String dependency
    ): ApiClient {
        return ApiClient(baseUrl)
    }
}

object ApiQualifiers {
    const val API_KEY = "API_KEY"
    const val BASE_URL = "BASE_URL"

}
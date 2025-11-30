package com.custom.myapplication.api.di

import com.custom.myapplication.api.ApiClient
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityComponent
import dagger.hilt.android.scopes.ActivityScoped
import jakarta.inject.Named

@Module
@InstallIn(ActivityComponent::class) // this means, the module will life as long as the Activity
object ApiModule {


    @Provides //use when you have build/configure your constructor arguments outside of the class
    @ActivityScoped // this is related with the scope by ActivityComponent
    @Named(ApiQualifiers.API_KEY) // create a name to the String dependency in order to be recognize
    fun provideApiKey(): String {
        return "XYZ-123-SECRET-KEY"
    }

    @Provides
    @ActivityScoped
    @Named(ApiQualifiers.BASE_URL)
    fun provideBaseUrl(): String {
        return "https://api.myapp.com/"
    }

    @Provides
    @ActivityScoped
    fun provideApiClient(
        @Named(ApiQualifiers.BASE_URL) baseUrl: String // the way that hilt can identify the String dependency
    ): ApiClient {
        return ApiClient(baseUrl) //third-party class
    }
}

object ApiQualifiers {
    const val API_KEY = "API_KEY"
    const val BASE_URL = "BASE_URL"

}
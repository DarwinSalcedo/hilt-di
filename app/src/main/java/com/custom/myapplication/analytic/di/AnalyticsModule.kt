package com.custom.myapplication.analytic.di

import com.custom.myapplication.analytic.impl.AnalyticsServiceImpl
import com.custom.myapplication.analytic.contract.AnalyticsService
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module// this means that this class produces dependencies
@InstallIn(SingletonComponent::class) // this dependencies will be available by app life and its scope will be singleton and global
abstract class AnalyticsModule {

    @Singleton // optional a singleton instance
    @Binds // this means, analyticsServiceImpl doesn't have arguments in their constructor
    abstract fun bindAnalyticsService(
        analyticsServiceImpl: AnalyticsServiceImpl
    ): AnalyticsService

}
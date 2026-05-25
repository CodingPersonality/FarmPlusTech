package com.patel.farmplustech.di

import com.patel.farmplustech.domain.analytics.AnalyticsLogger
import com.patel.farmplustech.domain.analytics.FeatureFlagManager
import com.patel.farmplustech.core.analytics.FirebaseFeatureFlagManager
import com.patel.farmplustech.core.analytics.TimberAnalyticsLogger
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AnalyticsModule {

    @Binds
    @Singleton
    abstract fun bindAnalyticsLogger(
        timberAnalyticsLogger: TimberAnalyticsLogger
    ): AnalyticsLogger

    @Binds
    @Singleton
    abstract fun bindFeatureFlagManager(
        firebaseFeatureFlagManager: FirebaseFeatureFlagManager
    ): FeatureFlagManager
}

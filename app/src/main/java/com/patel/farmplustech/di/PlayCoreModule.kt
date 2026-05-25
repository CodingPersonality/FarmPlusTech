package com.patel.farmplustech.di

import com.patel.farmplustech.core.play.AppReviewManager
import com.patel.farmplustech.core.play.AppUpdateManager
import com.patel.farmplustech.core.play.DefaultAppReviewManager
import com.patel.farmplustech.core.play.DefaultAppUpdateManager
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class PlayCoreModule {

    @Binds
    @Singleton
    abstract fun bindAppUpdateManager(
        defaultAppUpdateManager: DefaultAppUpdateManager
    ): AppUpdateManager

    @Binds
    @Singleton
    abstract fun bindAppReviewManager(
        defaultAppReviewManager: DefaultAppReviewManager
    ): AppReviewManager
}

package com.patel.farmplustech.di

import com.patel.farmplustech.core.navigation.DefaultGlobalNavigator
import com.patel.farmplustech.core.navigation.GlobalNavigator
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class NavigationModule {

    @Binds
    @Singleton
    abstract fun bindGlobalNavigator(
        defaultGlobalNavigator: DefaultGlobalNavigator
    ): GlobalNavigator
}

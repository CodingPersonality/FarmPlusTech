// File: app/src/main/java/com/patel/farmplustech/di/AppModule.kt
// GENERATED SKELETON - DO NOT EDIT
package com.patel.farmplustech.di

import com.patel.farmplustech.core.util.DefaultDispatcherProvider
import com.patel.farmplustech.core.util.DispatcherProvider
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDispatcherProvider(): DispatcherProvider {
        return DefaultDispatcherProvider()
    }

    @Provides
    @Singleton
    fun provideJson(): Json {
        return Json {
            ignoreUnknownKeys = true
            coerceInputValues = true
        }
    }
}

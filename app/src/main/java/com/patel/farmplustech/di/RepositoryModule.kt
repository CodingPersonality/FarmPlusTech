// File: app/src/main/java/com/patel/farmplustech/di/RepositoryModule.kt
// GENERATED SKELETON - DO NOT EDIT
package com.patel.farmplustech.di

import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

import dagger.Binds
import com.patel.farmplustech.domain.repository.TokenRepository
import com.patel.farmplustech.core.datastore.TokenManager

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    
    @Binds
    abstract fun bindTokenRepository(
        impl: TokenManager
    ): TokenRepository
}

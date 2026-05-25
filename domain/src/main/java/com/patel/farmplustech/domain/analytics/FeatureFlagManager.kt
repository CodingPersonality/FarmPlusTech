package com.patel.farmplustech.domain.analytics

import kotlinx.coroutines.flow.Flow

/**
 * Interface for managing feature flags (remote configs, A/B testing).
 */
interface FeatureFlagManager {
    fun isFeatureEnabled(flagKey: String, defaultValue: Boolean = false): Boolean
    fun observeFeatureFlag(flagKey: String, defaultValue: Boolean = false): Flow<Boolean>
    suspend fun fetchAndActivate()
}

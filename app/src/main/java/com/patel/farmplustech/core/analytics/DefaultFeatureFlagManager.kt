package com.patel.farmplustech.core.analytics

import com.patel.farmplustech.domain.analytics.FeatureFlagManager
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

/**
 * A default, no-op feature flag manager that always returns the default value.
 */
@Singleton
class DefaultFeatureFlagManager @Inject constructor() : FeatureFlagManager {

    override fun isFeatureEnabled(flagKey: String, defaultValue: Boolean): Boolean {
        Timber.d("Feature Flag Checked: $flagKey | Returning Default: $defaultValue")
        return defaultValue
    }

    override fun observeFeatureFlag(flagKey: String, defaultValue: Boolean): Flow<Boolean> {
        return flowOf(defaultValue)
    }

    override suspend fun fetchAndActivate() {
        Timber.d("Feature Flags: fetchAndActivate called")
    }
}

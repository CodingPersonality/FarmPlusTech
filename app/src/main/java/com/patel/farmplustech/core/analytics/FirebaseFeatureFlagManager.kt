package com.patel.farmplustech.core.analytics

import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import timber.log.Timber
import android.content.Context
import com.patel.farmplustech.domain.analytics.FeatureFlagManager
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
@Suppress("MagicNumber")
class FirebaseFeatureFlagManager @Inject constructor() : FeatureFlagManager {

    private val remoteConfig: FirebaseRemoteConfig? by lazy {
        if (com.patel.farmplustech.core.util.FirebaseUtils.isInitialized) {
            FirebaseRemoteConfig.getInstance().apply {
                val configSettings = FirebaseRemoteConfigSettings.Builder()
                    .setMinimumFetchIntervalInSeconds(3600)
                    .build()
                setConfigSettingsAsync(configSettings)
            }
        } else {
            null
        }
    }

    // A simple state flow to trigger re-emits when fetch succeeds
    private val fetchTrigger = MutableStateFlow(0)

    override fun isFeatureEnabled(flagKey: String, defaultValue: Boolean): Boolean {
        val config = remoteConfig ?: return defaultValue
        return try {
            val value = config.getBoolean(flagKey)
            Timber.d("Feature Flag Checked: $flagKey | Value: $value")
            value
        } catch (e: IllegalArgumentException) {
            Timber.e(e, "Failed to get feature flag: $flagKey, returning default.")
            defaultValue
        }
    }

    override fun observeFeatureFlag(flagKey: String, defaultValue: Boolean): Flow<Boolean> {
        return fetchTrigger.map {
            isFeatureEnabled(flagKey, defaultValue)
        }
    }

    override suspend fun fetchAndActivate() {
        val config = remoteConfig ?: return
        config.fetchAndActivate().addOnCompleteListener { task ->
            if (task.isSuccessful) {
                val updated = task.result
                Timber.d("Feature Flags fetchAndActivate successful. Config params updated: $updated")
                // Trigger flow observers to fetch new values
                fetchTrigger.value += 1
            } else {
                Timber.e(task.exception, "Feature Flags fetchAndActivate failed")
            }
        }
    }
}

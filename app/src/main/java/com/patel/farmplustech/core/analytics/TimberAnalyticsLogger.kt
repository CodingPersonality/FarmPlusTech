package com.patel.farmplustech.core.analytics

import android.content.Context
import com.patel.farmplustech.domain.analytics.AnalyticsLogger
import android.os.Bundle
import com.google.firebase.analytics.FirebaseAnalytics
import dagger.hilt.android.qualifiers.ApplicationContext
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

/**
 * An analytics logger that routes events to Firebase Analytics and Logcat via Timber.
 */
@Singleton
class TimberAnalyticsLogger @Inject constructor(
    @ApplicationContext private val context: Context
) : AnalyticsLogger {

    private val firebaseAnalytics: FirebaseAnalytics? by lazy {
        if (com.patel.farmplustech.core.util.FirebaseUtils.isInitialized) {
            FirebaseAnalytics.getInstance(context)
        } else {
            null
        }
    }

    override fun logEvent(eventName: String, params: Map<String, Any>) {
        // Log to Timber
        if (params.isEmpty()) {
            Timber.d("Analytics Event: $eventName")
        } else {
            Timber.d("Analytics Event: $eventName | Params: $params")
        }

        // Log to Firebase
        val bundle = Bundle().apply {
            params.forEach { (key, value) ->
                when (value) {
                    is String -> putString(key, value)
                    is Int -> putInt(key, value)
                    is Long -> putLong(key, value)
                    is Double -> putDouble(key, value)
                    is Float -> putFloat(key, value)
                    is Boolean -> putBoolean(key, value)
                    else -> putString(key, value.toString())
                }
            }
        }
        firebaseAnalytics?.logEvent(eventName, bundle)
    }

    override fun setUserProperty(propertyName: String, value: String) {
        Timber.d("Analytics User Property: $propertyName = $value")
        firebaseAnalytics?.setUserProperty(propertyName, value)
    }

    override fun setUserId(userId: String?) {
        Timber.d("Analytics User ID: $userId")
        firebaseAnalytics?.setUserId(userId)
    }
}

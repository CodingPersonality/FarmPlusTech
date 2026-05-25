package com.patel.farmplustech.core.util

import com.google.firebase.FirebaseApp
import timber.log.Timber

/**
 * Utility to safely check if Firebase is initialized.
 * This prevents crashes when the application is compiled with the Firebase SDK
 * but executed without a valid google-services.json or google-services plugin applied.
 */
object FirebaseUtils {
    val isInitialized: Boolean by lazy {
        try {
            // This throws an IllegalStateException if Firebase is not initialized
            FirebaseApp.getInstance()
            true
        } catch (e: IllegalStateException) {
            Timber.w(e, "Firebase is not initialized. Falling back to safe/local behavior.")
            false
        }
    }
}

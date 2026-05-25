package com.patel.farmplustech.core.util

import com.google.firebase.crashlytics.FirebaseCrashlytics
import android.util.Log
import timber.log.Timber

/**
 * A Timber Tree designed for release builds.
 * It ignores VERBOSE and DEBUG logs, but intercepts INFO, WARN, and ERROR
 * and routes them to a crash reporting service (e.g., Firebase Crashlytics).
 */
class CrashReportingTree : Timber.Tree() {
    override fun log(priority: Int, tag: String?, message: String, t: Throwable?) {
        if (priority == Log.VERBOSE || priority == Log.DEBUG) {
            return
        }

        if (!com.patel.farmplustech.core.util.FirebaseUtils.isInitialized) {
            return
        }

        val crashlytics = FirebaseCrashlytics.getInstance()
        crashlytics.log(message)

        if (t != null && priority == Log.ERROR) {
            crashlytics.recordException(t)
        }
    }
}

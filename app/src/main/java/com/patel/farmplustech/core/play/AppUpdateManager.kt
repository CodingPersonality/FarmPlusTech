package com.patel.farmplustech.core.play

import android.app.Activity

/**
 * Abstraction for Google Play Core In-App Updates.
 */
interface AppUpdateManager {
    fun checkForUpdate(activity: Activity)
    fun completeUpdate()
}

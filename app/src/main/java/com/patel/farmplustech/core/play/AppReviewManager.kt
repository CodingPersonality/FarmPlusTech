package com.patel.farmplustech.core.play

import android.app.Activity

/**
 * Abstraction for Google Play Core In-App Reviews.
 */
interface AppReviewManager {
    fun requestReviewFlow(activity: Activity)
}

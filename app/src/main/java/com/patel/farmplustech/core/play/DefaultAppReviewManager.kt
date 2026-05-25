package com.patel.farmplustech.core.play

import android.app.Activity
import android.content.Context
import com.google.android.play.core.review.ReviewManagerFactory
import dagger.hilt.android.qualifiers.ApplicationContext
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DefaultAppReviewManager @Inject constructor(
    @ApplicationContext private val context: Context
) : AppReviewManager {

    private val reviewManager = ReviewManagerFactory.create(context)

    override fun requestReviewFlow(activity: Activity) {
        val request = reviewManager.requestReviewFlow()
        request.addOnCompleteListener { task ->
            if (task.isSuccessful) {
                val reviewInfo = task.result
                val flow = reviewManager.launchReviewFlow(activity, reviewInfo)
                flow.addOnCompleteListener { _ ->
                    Timber.d("In-App Review Flow completed")
                }
            } else {
                Timber.e(task.exception, "Failed to request in-app review flow")
            }
        }
    }
}

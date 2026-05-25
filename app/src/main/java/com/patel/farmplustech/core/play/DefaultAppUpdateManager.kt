package com.patel.farmplustech.core.play

import android.app.Activity
import android.content.Context
import com.google.android.play.core.appupdate.AppUpdateManagerFactory
import com.google.android.play.core.install.model.AppUpdateType
import com.google.android.play.core.install.model.UpdateAvailability
import dagger.hilt.android.qualifiers.ApplicationContext
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DefaultAppUpdateManager @Inject constructor(
    @ApplicationContext private val context: Context
) : AppUpdateManager {

    private val appUpdateManager = AppUpdateManagerFactory.create(context)
    private val updateType = AppUpdateType.FLEXIBLE // or IMMEDIATE

    override fun checkForUpdate(activity: Activity) {
        val appUpdateInfoTask = appUpdateManager.appUpdateInfo

        appUpdateInfoTask.addOnSuccessListener { appUpdateInfo ->
            if (appUpdateInfo.updateAvailability() == UpdateAvailability.UPDATE_AVAILABLE &&
                appUpdateInfo.isUpdateTypeAllowed(updateType)
            ) {
                try {
                    val options = com.google.android.play.core.appupdate.AppUpdateOptions.newBuilder(updateType).build()
                    appUpdateManager.startUpdateFlowForResult(
                        appUpdateInfo,
                        activity,
                        options,
                        UPDATE_REQUEST_CODE
                    )
                } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                    Timber.e(e, "Failed to start update flow")
                }
            }
        }.addOnFailureListener {
            Timber.e(it, "Failed to check for app updates")
        }
    }

    override fun completeUpdate() {
        appUpdateManager.completeUpdate()
    }

    companion object {
        private const val UPDATE_REQUEST_CODE = 1001
    }
}

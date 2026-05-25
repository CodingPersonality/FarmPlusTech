package com.patel.farmplustech.core.sync

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import timber.log.Timber

/**
 * A boilerplate template for background synchronization tasks.
 * Hilt is fully wired to allow injecting repositories or use cases.
 */
@HiltWorker
class BaseSyncWorker @AssistedInject constructor(
    @Assisted appContext: Context,
    @Assisted workerParams: WorkerParameters
    // @Inject your repositories here
) : CoroutineWorker(appContext, workerParams) {

    @Suppress("TooGenericExceptionCaught")
    override suspend fun doWork(): Result {
        return try {
            Timber.d("SyncWorker started")
            
            // NOTE: Perform your background sync logic here
            // e.g., fetching new data and updating the local database

            Timber.d("SyncWorker finished successfully")
            Result.success()
        } catch (e: Exception) {
            Timber.e(e, "SyncWorker failed")
            Result.retry()
        }
    }
}

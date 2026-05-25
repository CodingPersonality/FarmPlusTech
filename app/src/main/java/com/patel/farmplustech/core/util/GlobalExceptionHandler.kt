package com.patel.farmplustech.core.util

import android.content.Context
import android.content.Intent
import android.os.Process
import timber.log.Timber
import kotlin.system.exitProcess

/**
 * Catches all unhandled exceptions across the application to prevent
 * the default Android force-close dialog and provide a graceful exit.
 */
class GlobalExceptionHandler(
    @Suppress("UnusedPrivateProperty") private val context: Context,
    private val defaultHandler: Thread.UncaughtExceptionHandler?
) : Thread.UncaughtExceptionHandler {

    override fun uncaughtException(thread: Thread, exception: Throwable) {
        Timber.e(exception, "FATAL CRASH: Uncaught exception in thread ${thread.name}")
        
        // NOTE: Here you could launch a specific "CrashActivity" to tell the user what happened
        // For now, we will just cleanly exit the process.

        // Allow default handler to run if needed, or kill process
        defaultHandler?.uncaughtException(thread, exception) ?: run {
            Process.killProcess(Process.myPid())
            exitProcess(1)
        }
    }
}

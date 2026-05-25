package com.patel.farmplustech.core.startup

import android.content.Context
import androidx.startup.Initializer
import com.patel.farmplustech.core.util.GlobalExceptionHandler

class ExceptionHandlerInitializer : Initializer<Unit> {
    override fun create(context: Context) {
        val currentHandler = Thread.getDefaultUncaughtExceptionHandler()
        Thread.setDefaultUncaughtExceptionHandler(
            GlobalExceptionHandler(context, currentHandler)
        )
    }

    override fun dependencies(): List<Class<out Initializer<*>>> {
        // Exception handler relies on Timber being initialized first to log the crash
        return listOf(TimberInitializer::class.java)
    }
}

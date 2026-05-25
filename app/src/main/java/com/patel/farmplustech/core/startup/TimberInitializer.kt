package com.patel.farmplustech.core.startup

import android.content.Context
import androidx.startup.Initializer
import com.patel.farmplustech.BuildConfig
import com.patel.farmplustech.core.util.CrashReportingTree
import timber.log.Timber

class TimberInitializer : Initializer<Unit> {
    override fun create(context: Context) {
        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree())
        } else {
            Timber.plant(CrashReportingTree())
        }
    }

    override fun dependencies(): List<Class<out Initializer<*>>> {
        return emptyList()
    }
}

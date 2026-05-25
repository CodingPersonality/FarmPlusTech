package com.patel.farmplustech.core.localization

import android.os.LocaleList
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import java.util.Locale

/**
 * Manages per-app language preferences introduced in Android 13.
 * Allows the user to switch languages inside the app without changing the
 * system language.
 */
object LocaleManager {

    /**
     * Set the application's locale.
     * @param languageCode Standard language code (e.g., "en", "hi", "es"). 
     * Pass null or empty to reset to system default.
     */
    fun setLocale(languageCode: String?) {
        val appLocale: LocaleListCompat = if (languageCode.isNullOrBlank()) {
            LocaleListCompat.getEmptyLocaleList()
        } else {
            LocaleListCompat.forLanguageTags(languageCode)
        }
        AppCompatDelegate.setApplicationLocales(appLocale)
    }

    /**
     * Get the currently active application locale.
     */
    fun getCurrentLocale(): Locale {
        val locales = AppCompatDelegate.getApplicationLocales()
        return if (!locales.isEmpty) {
            locales.get(0) ?: Locale.getDefault()
        } else {
            Locale.getDefault()
        }
    }
}

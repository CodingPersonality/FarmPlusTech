// File: app/src/main/java/com/patel/farmplustech/data/local/UserPreferences.kt
// GENERATED SKELETON - DO NOT EDIT
package com.patel.farmplustech.data.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserPreferences @Inject constructor(
    private val dataStore: DataStore<Preferences>
) {

    companion object {
        private val KEY_IS_ONBOARDED = booleanPreferencesKey("is_onboarded")
    }

    val isOnboarded: Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[KEY_IS_ONBOARDED] ?: false
    }

    suspend fun setOnboarded(value: Boolean) {
        dataStore.edit { preferences ->
            preferences[KEY_IS_ONBOARDED] = value
        }
    }
}

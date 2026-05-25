// File: app/src/main/java/com/patel/farmplustech/data/local/AppDatabase.kt
// GENERATED SKELETON - DO NOT EDIT
package com.patel.farmplustech.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.patel.farmplustech.data.local.dao.AppConfigDao
import com.patel.farmplustech.data.local.entity.AppConfigEntity

@Database(
    entities = [AppConfigEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun appConfigDao(): AppConfigDao
}

// File: app/src/main/java/com/patel/farmplustech/data/local/entity/AppConfigEntity.kt
// GENERATED SKELETON - DO NOT EDIT
package com.patel.farmplustech.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * A generic entity to store internal app configuration.
 * This is primarily included to satisfy Room's requirement of having at least one @Entity
 * in a ZERO-FEATURE skeleton.
 */
@Entity(tableName = "app_config")
data class AppConfigEntity(
    @PrimaryKey val configKey: String,
    val configValue: String
)

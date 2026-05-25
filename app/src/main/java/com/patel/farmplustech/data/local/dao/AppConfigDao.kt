// File: app/src/main/java/com/patel/farmplustech/data/local/dao/AppConfigDao.kt
// GENERATED SKELETON - DO NOT EDIT
package com.patel.farmplustech.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.patel.farmplustech.data.local.entity.AppConfigEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AppConfigDao {
    @Query("SELECT * FROM app_config")
    fun getAllConfig(): Flow<List<AppConfigEntity>>

    @Query("SELECT * FROM app_config WHERE configKey = :key LIMIT 1")
    suspend fun getConfig(key: String): AppConfigEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertConfig(config: AppConfigEntity)
}

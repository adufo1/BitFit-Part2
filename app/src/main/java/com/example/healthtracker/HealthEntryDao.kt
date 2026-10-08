package com.example.healthtracker

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface HealthEntryDao {
    @Query("SELECT * FROM health_entry_table ORDER BY id DESC")
    fun getAll(): Flow<List<HealthEntry>>

    @Insert
    suspend fun insert(entry: HealthEntry)
}
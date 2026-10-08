package com.example.healthtracker

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "health_entry_table")
data class HealthEntry(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "date") val date: String,
    @ColumnInfo(name = "sleepHours") val sleepHours: Double,
    @ColumnInfo(name = "waterCups") val waterCups: Int
)
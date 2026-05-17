package com.reshmenammapride.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "climate_entries")
data class ClimateEntryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val batchId: Long,
    val temperature: Float,
    val humidity: Float,
    val timestamp: Long,
    val riskLevel: String // "Safe", "Caution", "Danger"
)

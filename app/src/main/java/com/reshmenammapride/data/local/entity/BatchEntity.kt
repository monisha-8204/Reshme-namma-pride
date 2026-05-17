package com.reshmenammapride.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "batches")
data class BatchEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val batchName: String,
    val breedType: String,
    val startDate: Long,
    val expectedHarvestDate: Long,
    val notes: String = ""
)

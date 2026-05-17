package com.reshmenammapride.data.local.dao

import androidx.room.*
import com.reshmenammapride.data.local.entity.BatchEntity
import com.reshmenammapride.data.local.entity.ClimateEntryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ReshmeDao {
    @Query("SELECT * FROM batches ORDER BY id DESC")
    fun getAllBatches(): Flow<List<BatchEntity>>

    @Query("SELECT * FROM batches WHERE id = :id")
    suspend fun getBatchById(id: Long): BatchEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBatch(batch: BatchEntity): Long

    @Update
    suspend fun updateBatch(batch: BatchEntity)

    @Delete
    suspend fun deleteBatch(batch: BatchEntity)

    @Query("SELECT * FROM climate_entries WHERE batchId = :batchId ORDER BY timestamp DESC")
    fun getClimateEntriesForBatch(batchId: Long): Flow<List<ClimateEntryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertClimateEntry(entry: ClimateEntryEntity)
}

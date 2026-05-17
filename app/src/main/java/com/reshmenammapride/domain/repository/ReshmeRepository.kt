package com.reshmenammapride.domain.repository

import com.reshmenammapride.data.local.entity.ClimateEntryEntity
import com.reshmenammapride.domain.model.SilkwormBatch
import kotlinx.coroutines.flow.Flow

interface ReshmeRepository {
    fun getAllBatches(): Flow<List<SilkwormBatch>>
    suspend fun getBatchById(id: Long): SilkwormBatch?
    suspend fun insertBatch(batch: SilkwormBatch): Long
    suspend fun updateBatch(batch: SilkwormBatch)
    suspend fun deleteBatch(batch: SilkwormBatch)
    fun getClimateEntriesForBatch(batchId: Long): Flow<List<ClimateEntryEntity>>
    suspend fun insertClimateEntry(entry: ClimateEntryEntity)
}

package com.reshmenammapride.data.repository

import com.reshmenammapride.data.local.dao.ReshmeDao
import com.reshmenammapride.data.local.entity.BatchEntity
import com.reshmenammapride.data.local.entity.ClimateEntryEntity
import com.reshmenammapride.domain.model.SilkwormBatch
import com.reshmenammapride.domain.repository.ReshmeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.Date
import javax.inject.Inject

class ReshmeRepositoryImpl @Inject constructor(
    private val dao: ReshmeDao
) : ReshmeRepository {

    override fun getAllBatches(): Flow<List<SilkwormBatch>> {
        return dao.getAllBatches().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun getBatchById(id: Long): SilkwormBatch? {
        return dao.getBatchById(id)?.toDomain()
    }

    override suspend fun insertBatch(batch: SilkwormBatch): Long {
        return dao.insertBatch(batch.toEntity())
    }

    override suspend fun updateBatch(batch: SilkwormBatch) {
        dao.updateBatch(batch.toEntity())
    }

    override suspend fun deleteBatch(batch: SilkwormBatch) {
        dao.deleteBatch(batch.toEntity())
    }

    override fun getClimateEntriesForBatch(batchId: Long): Flow<List<ClimateEntryEntity>> {
        return dao.getClimateEntriesForBatch(batchId)
    }

    override suspend fun insertClimateEntry(entry: ClimateEntryEntity) {
        dao.insertClimateEntry(entry)
    }

    private fun BatchEntity.toDomain() = SilkwormBatch(
        id = id,
        batchName = batchName,
        breedType = breedType,
        startDate = Date(startDate),
        expectedHarvestDate = Date(expectedHarvestDate),
        notes = notes
    )

    private fun SilkwormBatch.toEntity() = BatchEntity(
        id = id,
        batchName = batchName,
        breedType = breedType,
        startDate = startDate.time,
        expectedHarvestDate = expectedHarvestDate.time,
        notes = notes
    )
}

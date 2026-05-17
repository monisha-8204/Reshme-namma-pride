package com.reshmenammapride.presentation.screens.batch

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.reshmenammapride.data.local.entity.ClimateEntryEntity
import com.reshmenammapride.domain.model.SilkwormBatch
import com.reshmenammapride.domain.repository.ReshmeRepository
import com.reshmenammapride.domain.util.RecommendationEngine
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import javax.inject.Inject

@HiltViewModel
class BatchDetailsViewModel @Inject constructor(
    private val repository: ReshmeRepository
) : ViewModel() {

    private val _batch = MutableStateFlow<SilkwormBatch?>(null)
    val batch: StateFlow<SilkwormBatch?> = _batch.asStateFlow()

    private val _climateEntries = MutableStateFlow<List<ClimateEntryEntity>>(emptyList())
    val climateEntries: StateFlow<List<ClimateEntryEntity>> = _climateEntries.asStateFlow()

    val recommendation = combine(_batch, _climateEntries) { batch, entries ->
        if (batch != null && entries.isNotEmpty()) {
            val latest = entries.first()
            RecommendationEngine.getRecommendation(batch.currentInstar, latest.temperature, latest.humidity)
        } else {
            null
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    fun loadBatchDetails(batchId: Long) {
        repository.getAllBatches().map { list ->
            list.find { it.id == batchId }
        }.onEach { _batch.value = it }.launchIn(viewModelScope)

        repository.getClimateEntriesForBatch(batchId)
            .onEach { _climateEntries.value = it }
            .launchIn(viewModelScope)
    }
}

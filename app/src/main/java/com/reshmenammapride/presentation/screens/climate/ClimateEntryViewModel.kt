package com.reshmenammapride.presentation.screens.climate

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.reshmenammapride.data.local.entity.ClimateEntryEntity
import com.reshmenammapride.domain.repository.ReshmeRepository
import com.reshmenammapride.domain.util.RecommendationEngine
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ClimateEntryViewModel @Inject constructor(
    private val repository: ReshmeRepository
) : ViewModel() {

    fun saveClimateEntry(batchId: Long, temp: Float, humidity: Float, onComplete: () -> Unit) {
        viewModelScope.launch {
            val batch = repository.getBatchById(batchId)
            val riskLevel = if (batch != null) {
                RecommendationEngine.getRecommendation(batch.currentInstar, temp, humidity).riskLevel.name.lowercase().replaceFirstChar { it.uppercase() }
            } else "Safe"

            val entry = ClimateEntryEntity(
                batchId = batchId,
                temperature = temp,
                humidity = humidity,
                timestamp = System.currentTimeMillis(),
                riskLevel = riskLevel
            )
            repository.insertClimateEntry(entry)
            onComplete()
        }
    }
}

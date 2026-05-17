package com.reshmenammapride.presentation.screens.analytics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.reshmenammapride.data.local.entity.ClimateEntryEntity
import com.reshmenammapride.domain.repository.ReshmeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class AnalyticsViewModel @Inject constructor(
    private val repository: ReshmeRepository
) : ViewModel() {

    private val _entries = MutableStateFlow<List<ClimateEntryEntity>>(emptyList())
    val entries: StateFlow<List<ClimateEntryEntity>> = _entries.asStateFlow()

    fun loadAnalytics(batchId: Long) {
        repository.getClimateEntriesForBatch(batchId)
            .onEach { _entries.value = it }
            .launchIn(viewModelScope)
    }
}

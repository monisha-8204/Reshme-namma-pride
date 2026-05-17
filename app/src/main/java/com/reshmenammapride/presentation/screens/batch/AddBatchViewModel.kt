package com.reshmenammapride.presentation.screens.batch

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.reshmenammapride.domain.model.SilkwormBatch
import com.reshmenammapride.domain.repository.ReshmeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.util.Date
import javax.inject.Inject

@HiltViewModel
class AddBatchViewModel @Inject constructor(
    private val repository: ReshmeRepository
) : ViewModel() {

    fun addBatch(name: String, breed: String, startDate: Date, harvestDate: Date, onComplete: () -> Unit) {
        viewModelScope.launch {
            val batch = SilkwormBatch(
                batchName = name,
                breedType = breed,
                startDate = startDate,
                expectedHarvestDate = harvestDate
            )
            repository.insertBatch(batch)
            onComplete()
        }
    }
}

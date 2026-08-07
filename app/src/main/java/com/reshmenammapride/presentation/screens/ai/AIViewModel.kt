package com.reshmenammapride.presentation.screens.ai

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import dagger.hilt.android.lifecycle.HiltViewModel

@HiltViewModel
class AIViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow<AIUiState>(AIUiState.Idle)
    val uiState: StateFlow<AIUiState> = _uiState.asStateFlow()

    // In a real app, get this from a secure place or BuildConfig
    private val generativeModel = GenerativeModel(
        modelName = "models/gemini-1.5-flash",
        apiKey = "AIzaSyAi2m69A_JfYFNYBeMwzoZ0Oa1zg-wU48k"
    )

    fun askQuestion(prompt: String) {
        if (prompt.isBlank()) return

        viewModelScope.launch {
            _uiState.value = AIUiState.Loading
            try {
                val response = generativeModel.generateContent(
                    content {
                        text("You are a helpful sericulture expert for silkworm farmers in Karnataka. Answer this question: $prompt")
                    }
                )
                _uiState.value = AIUiState.Success(response.text ?: "No response from AI.")
            } catch (e: Exception) {
                _uiState.value = AIUiState.Error(e.localizedMessage ?: "An error occurred.")
            }
        }
    }
}

sealed class AIUiState {
    object Idle : AIUiState()
    object Loading : AIUiState()
    data class Success(val response: String) : AIUiState()
    data class Error(val message: String) : AIUiState()
}

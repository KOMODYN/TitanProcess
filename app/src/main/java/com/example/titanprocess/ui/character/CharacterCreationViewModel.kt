package com.example.titanprocess.ui.character

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

data class CharacterCreationUiState(
    val selectedClass: String = "",
    val weight: String = "",
    val age: String = "",
    val isInitialized: Boolean = false
)

@HiltViewModel
class CharacterCreationViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(CharacterCreationUiState())
    val uiState: StateFlow<CharacterCreationUiState> = _uiState.asStateFlow()

    fun onClassSelected(heroClass: String) {
        _uiState.update { it.copy(selectedClass = heroClass) }
    }

    fun onWeightChanged(weight: String) {
        _uiState.update { it.copy(weight = weight) }
    }

    fun onAgeChanged(age: String) {
        _uiState.update { it.copy(age = age) }
    }

    fun onInitialize() {
        // Here we would typically save to the domain layer
        // For now just mark as initialized
        _uiState.update { it.copy(isInitialized = true) }
    }
}

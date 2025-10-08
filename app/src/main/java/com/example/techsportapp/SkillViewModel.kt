package com.example.techsportapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.techsportapp.data.SkillsUiState
import com.example.techsportapp.model.Skill
import com.example.techsportapp.usecase.GetSkillsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlinx.coroutines.Job
import com.example.techsportapp.util.Result

/**
 * ViewModel - Presentation layer
 * Manages UI state and business logic
 */


@HiltViewModel
class SkillsViewModel @Inject constructor(
    private val getSkillsUseCase: GetSkillsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<SkillsUiState>(SkillsUiState.Loading)
    val uiState: StateFlow<SkillsUiState> = _uiState.asStateFlow()

    // 1. Hold a reference to the collection job
    private var skillsJob: Job? = null

    init {
        loadSkills()
    }

    // 2. Modify loadSkills to be cancellable
    private fun loadSkills() {
        // Cancel any existing job to avoid multiple collectors
        skillsJob?.cancel()

        // Start a new job and hold its reference
        skillsJob = viewModelScope.launch {
            getSkillsUseCase().collect { result ->
                _uiState.value = when (result) {
                    is Result.Success -> SkillsUiState.Success(result.data)
                    is Result.Error -> SkillsUiState.Error(
                        result.exception.message ?: "Unknown error occurred"
                    )
                    is Result.Loading -> SkillsUiState.Loading
                }
            }
        }
    }

    fun onSkillClick(skill: Skill) {
        viewModelScope.launch {
            // Add navigation logic here
        }
    }

    // 3. Simplify onRefresh to just call the new loadSkills
    fun onRefresh() {
        // The refresh logic is now self-contained in loadSkills()
        loadSkills()
    }
}

/**
 * UI State sealed class
 * Represents all possible UI states
 */





































/*
@HiltViewModel
class SkillsViewModel @Inject constructor(
    private val getSkillsUseCase: GetSkillsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<SkillsUiState>(SkillsUiState.Loading)
    val uiState: StateFlow<SkillsUiState> = _uiState.asStateFlow()

    init {
        loadSkills()
    }

    private fun loadSkills() {
        viewModelScope.launch {
            getSkillsUseCase().collect { result ->
                _uiState.value = when (result) {
                    is Result.Success -> SkillsUiState.Success(result.data)
                    is Result.Error -> SkillsUiState.Error(
                        result.exception.message ?: "Unknown error occurred"
                    )
                    is Result.Loading -> SkillsUiState.Loading
                }
            }
        }
    }

    fun onSkillClick(skill: Skill) {
        // Handle skill click - navigate to detail screen or show info
        viewModelScope.launch {
            // Add navigation logic here
        }
    }

    fun onRefresh() {
        viewModelScope.launch {
            _uiState.value = SkillsUiState.Loading
            getSkillsUseCase.refresh()
            loadSkills()
        }
    }
}

/**
 * UI State sealed class
 * Represents all possible UI states
 */
sealed class SkillsUiState {
    object Loading : SkillsUiState()
    data class Success(val groupedSkills: Map<SkillLevel, List<Skill>>) : SkillsUiState()
    data class Error(val message: String) : SkillsUiState()
}

 */
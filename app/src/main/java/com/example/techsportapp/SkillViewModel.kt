package com.example.techsportapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.techsportapp.util.Result
import com.example.techsportapp.model.Skill
import com.example.techsportapp.model.SkillLevel
import com.example.techsportapp.usecase.GetSkillsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * UI State sealed class - MUST BE DEFINED BEFORE ViewModel
 */
sealed class SkillsUiState {
    data object Loading : SkillsUiState()
    data class Success(val groupedSkills: Map<SkillLevel, List<Skill>>) : SkillsUiState()
    data class Error(val message: String) : SkillsUiState()
}

/**
 * ViewModel - Presentation layer
 */
@HiltViewModel
class SkillsViewModel @Inject constructor(
    private val getSkillsUseCase: GetSkillsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<SkillsUiState>(SkillsUiState.Loading)
    val uiState: StateFlow<SkillsUiState> = _uiState.asStateFlow()

    private var skillsJob: Job? = null

    init {
        loadSkills()
    }

    private fun loadSkills() {
        skillsJob?.cancel()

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
            println("Skill clicked: ${skill.name}")
        }
    }

    fun onRefresh() {
        loadSkills()
    }
}
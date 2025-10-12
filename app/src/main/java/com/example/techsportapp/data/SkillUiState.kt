package com.example.techsportapp.data

import com.example.techsportapp.model.Skill
import com.example.techsportapp.model.SkillLevel

sealed class SkillsUiState {
    data object Loading : SkillsUiState()
    data class Success(val groupedSkills: Map<SkillLevel, List<Skill>>) : SkillsUiState()
    data class Error(val message: String) : SkillsUiState()
}
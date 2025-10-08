package com.example.techsportapp.repository

import com.example.techsportapp.model.Skill
import com.example.techsportapp.util.Result
import kotlinx.coroutines.flow.Flow

/**
 * Domain Repository Interface
 * Defines contract for data operations
 */
interface SkillRepository {
    suspend fun getSkills(): Result<List<Skill>>
    fun getSkillsStream(): Flow<Result<List<Skill>>>
    suspend fun getSkillById(id: String): Result<Skill>
    suspend fun refreshSkills(): Result<Unit>
}
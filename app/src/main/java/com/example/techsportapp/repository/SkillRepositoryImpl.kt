package com.example.techsportapp.repository

import com.example.techsportapp.data.LocalDataSource
import com.example.techsportapp.data.SkillsApi
import com.example.techsportapp.dto.toDomain
import com.example.techsportapp.model.Skill
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton
import com.example.techsportapp.util.Result

/**
 * Repository Implementation
 * Coordinates data from multiple sources (API, Local DB, Cache)
 */


@Singleton
class SkillRepositoryImpl @Inject constructor(
    private val localDataSource: LocalDataSource,
    private val api: SkillsApi,  // Now using API
) : SkillRepository {

    private var cachedSkills: List<Skill>? = null

    override suspend fun getSkills(): Result<List<Skill>> {
        return try {
            // Return cached data if available
            cachedSkills?.let {
                return Result.Success(it)
            }

            // Try to fetch from API first
            try {
                val response = api.getSkills()
                val skills = response.record.toDomain()

                // Cache the results
                cachedSkills = skills

                return Result.Success(skills)
            } catch (apiException: Exception) {
                // If API fails, fall back to local data
                println("API failed, using local data: ${apiException.message}")
                val skillDtos = localDataSource.getSkills()
                val skills = skillDtos.toDomain()
                cachedSkills = skills
                Result.Success(skills)
            }
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    override fun getSkillsStream(): Flow<Result<List<Skill>>> = flow {
        emit(Result.Loading)

        try {
            // Check cache first
            cachedSkills?.let {
                emit(Result.Success(it))
                return@flow
            }

            // Try API first
            try {
                val response = api.getSkills()
                val skills = response.record.toDomain()

                // Update cache
                cachedSkills = skills

                emit(Result.Success(skills))
            } catch (apiException: Exception) {
                // Fallback to local data
                println("API failed, using local data: ${apiException.message}")
                val skillDtos = localDataSource.getSkills()
                val skills = skillDtos.toDomain()
                cachedSkills = skills
                emit(Result.Success(skills))
            }
        } catch (e: Exception) {
            emit(Result.Error(e))
        }
    }

    override suspend fun getSkillById(id: String): Result<Skill> {
        return try {
            val skills = when (val result = getSkills()) {
                is Result.Success -> result.data
                is Result.Error -> return Result.Error(result.exception)
                is Result.Loading -> return Result.Loading
            }

            val skill = skills.find { it.id == id }
                ?: return Result.Error(Exception("Skill not found"))

            Result.Success(skill)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    override suspend fun refreshSkills(): Result<Unit> {
        return try {
            // Clear cache to force refresh
            cachedSkills = null

            // Fetch fresh data
            val result = getSkills()

            when (result) {
                is Result.Success -> Result.Success(Unit)
                is Result.Error -> result
                is Result.Loading -> Result.Loading
            }
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
}




































/*

@Singleton
class SkillRepositoryImpl @Inject constructor(
    private val localDataSource: LocalDataSource,
    // private val api: SkillsApi, // Uncomment when API is ready
) : SkillRepository {

    private var cachedSkills: List<Skill>? = null

    // This function is correct.
    override suspend fun getSkills(): Result<List<Skill>> {
        return try {
            cachedSkills?.let {
                return Result.Success(it)
            }
            val skillDtos = localDataSource.getSkills()
            val skills = skillDtos.toDomain()
            cachedSkills = skills
            Result.Success(skills)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    // This function is correct.
    override fun getSkillsStream(): Flow<Result<List<Skill>>> = flow {
        emit(Result.Loading)
        try {
            cachedSkills?.let {
                emit(Result.Success(it))
                return@flow
            }
            val skillDtos = localDataSource.getSkills()
            val skills = skillDtos.toDomain()
            cachedSkills = skills
            emit(Result.Success(skills))
        } catch (e: Exception) {
            emit(Result.Error(e))
        }
    }

    // CORRECTED FUNCTION
    override suspend fun getSkillById(id: String): Result<Skill> {
        return try {
            val skills = when (val result = getSkills()) {
                is Result.Success -> result.data
                is Result.Error -> return Result.Error(result.exception)
                // The Loading case is removed because getSkills() doesn't return it
                is Result.Loading -> return Result.Loading
            }

            val skill = skills.find { it.id == id }
                ?: return Result.Error(Exception("Skill not found with id: $id"))

            Result.Success(skill)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    // CORRECTED FUNCTION
    override suspend fun refreshSkills(): Result<Unit> {
        return try {
            cachedSkills = null
            val result = getSkills()

            when (result) {
                is Result.Success -> Result.Success(Unit)
                is Result.Error -> result
                // The Loading case is removed because getSkills() doesn't return it
                is Result.Loading -> Result.Loading
            }
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
}



 */

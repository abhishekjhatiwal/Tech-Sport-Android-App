package com.example.techsportapp.usecase

import com.example.techsportapp.model.Skill
import com.example.techsportapp.model.SkillLevel
import com.example.techsportapp.repository.SkillRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import kotlin.comparisons.compareBy
import com.example.techsportapp.util.Result

/**
 * Use Case - Business logic for fetching and grouping skills
 * Single Responsibility: Get skills grouped by level
 */


/**
 * Use Case - Business logic for fetching and grouping skills.
 * Single Responsibility: Get skills grouped by level.
 */
class GetSkillsUseCase @Inject constructor(
    private val repository: SkillRepository
) {
    /**
     * Invokes the use case to get a flow of skills grouped by their level.
     */
    operator fun invoke(): Flow<Result<Map<SkillLevel, List<Skill>>>> {
        return repository.getSkillsStream().map { result ->
            // Because Result is a sealed class, 'when' is exhaustive without an 'else'
            when (result) {
                is Result.Success -> {
                    val groupedSkills = result.data
                        .groupBy { it.level }
                        .toSortedMap(compareBy { it.order })
                    Result.Success(groupedSkills)
                }
                is Result.Error -> Result.Error(result.exception)
                is Result.Loading -> Result.Loading
            }
        }
    }

    /**
     * Triggers a refresh of the skills data in the repository.
     */
    suspend fun refresh(): Result<Unit> {
        return repository.refreshSkills()
    }
}














































/*
class GetSkillsUseCase @Inject constructor(
    private val repository: SkillRepository
) {
    operator fun invoke(): Flow<Result<Map<SkillLevel, List<Skill>>>> {
//        return repository.getSkillsStream().map { result ->
//            when (result) {
//                is Result.Success -> {
//                    val groupedSkills = result.data
//                        .groupBy { it.level }
//                        .toSortedMap(compareBy { it.order })
//                    Result.Success(groupedSkills)
//                }
//                is Result.Error -> Result.Error(result.exception)
//                is Result.Loading -> Result.Loading
//            }
//        }
        // Assuming 'result' is of type Result<List<Skill>>
        // ...
        return repository.getSkillsStream().map { result ->
            when (result) {
                is Result.Success -> {
                    val groupedSkills = result.data
                        .groupBy { it.level }
                        .toSortedMap(compareBy { it.order })

                    Result.Success(groupedSkills)
                }

                is Result.Error -> Result.Error(result.exception)

                is Result.Loading -> Result.Loading

                // Add this else block to handle any other possible cases
                else -> {
                    // You can decide what to return here.
                    // Returning an error is often a safe choice for unexpected states.
                    Result.Error(IllegalStateException("Unknown result state: $result"))
                }
            }
        }
//...

    }

    suspend fun refresh(): Result<Unit> {
        return repository.refreshSkills()
    }
}

 */
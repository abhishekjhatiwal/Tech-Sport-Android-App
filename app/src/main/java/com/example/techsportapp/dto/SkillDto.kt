package com.example.techsportapp.dto

import com.example.techsportapp.model.Skill
import com.example.techsportapp.model.SkillLevel
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import java.util.UUID

/**
 * Data Transfer Object - API response model
 * Maps JSON to domain model
 */
@Serializable
data class SkillDto(
    @SerialName("name")
    val name: String,

    @SerialName("level")
    val level: String,

    @SerialName("image")
    val image: String,

    @SerialName("description")
    val description: String? = null
)

/**
 * Extension function to convert DTO to Domain Model
 */
fun SkillDto.toDomain(): Skill {
    return Skill(
        id = UUID.randomUUID().toString(),
        name = name,
        level = SkillLevel.fromString(level),
        imageUrl = image,
        description = description ?: ""
    )
}

fun List<SkillDto>.toDomain(): List<Skill> {
    return map { it.toDomain() }
}
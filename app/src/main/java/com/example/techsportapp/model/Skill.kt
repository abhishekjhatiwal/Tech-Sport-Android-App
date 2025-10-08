package com.example.techsportapp.model

/**
 * Domain Model - Core business entity
 * Independent of any framework or library
 */
data class Skill(
    val id: String,
    val name: String,
    val level: SkillLevel,
    val imageUrl: String,
    val description: String = ""
)

enum class SkillLevel(val displayName: String, val order: Int) {
    BASIC("Basic", 1),
    INTERMEDIATE("Intermediate", 2),
    ADVANCED("Advanced", 3);

    companion object {
        fun fromString(value: String): SkillLevel {
            return SkillLevel.entries.find {
                it.displayName.equals(value, ignoreCase = true)
            } ?: BASIC
        }
    }
}
package com.example.techsportapp.data

import com.example.techsportapp.dto.SkillDto
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Local Data Source - Provides fallback data
 * Can be replaced with Room database for caching
 */
@Singleton
class LocalDataSource @Inject constructor() {

    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
    }

    // Sample JSON data - In production, this would come from Room DB or assets
    private val sampleJsonData = """
    [
      {"name": "Dribbling", "level": "Basic", "image": "https://images.unsplash.com/photo-1579952363873-27f3bade9f55?w=400", "description": "Master ball control and movement"},
      {"name": "Passing", "level": "Basic", "image": "https://images.unsplash.com/photo-1511886929837-354d827aae26?w=400", "description": "Learn accurate passing techniques"},
      {"name": "Ball Control", "level": "Basic", "image": "https://images.unsplash.com/photo-1574629810360-7efbbe195018?w=400", "description": "Improve your first touch"},
      {"name": "Shooting", "level": "Basic", "image": "https://images.unsplash.com/photo-1551958219-acbc608c6377?w=400", "description": "Develop shooting accuracy"},
      {"name": "Vault", "level": "Intermediate", "image": "https://images.unsplash.com/photo-1552674605-db6ffd4facb5?w=400", "description": "Advanced jumping techniques"},
      {"name": "Sprinting", "level": "Intermediate", "image": "https://images.unsplash.com/photo-1461896836934-ffe607ba8211?w=400", "description": "Speed and acceleration training"},
      {"name": "Footwork", "level": "Intermediate", "image": "https://images.unsplash.com/photo-1571902943202-507ec2618e8f?w=400", "description": "Quick feet drills"},
      {"name": "Endurance", "level": "Intermediate", "image": "https://images.unsplash.com/photo-1476480862126-209bfaa8edc8?w=400", "description": "Build stamina and conditioning"},
      {"name": "Agility", "level": "Advanced", "image": "https://images.unsplash.com/photo-1517838277536-f5f99be501cd?w=400", "description": "Complex movement patterns"},
      {"name": "Tactical Play", "level": "Advanced", "image": "https://images.unsplash.com/photo-1489944440615-453fc2b6a9a9?w=400", "description": "Game strategy and positioning"},
      {"name": "Power Training", "level": "Advanced", "image": "https://images.unsplash.com/photo-1534438327276-14e5300c3a48?w=400", "description": "Explosive strength development"}
    ]
    """.trimIndent()

    suspend fun getSkills(): List<SkillDto> {
        return try {
            json.decodeFromString<List<SkillDto>>(sampleJsonData)
        } catch (e: Exception) {
            emptyList()
        }
    }
}
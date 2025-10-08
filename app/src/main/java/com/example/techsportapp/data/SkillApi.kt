package com.example.techsportapp.data

import com.example.techsportapp.dto.SkillDto
import retrofit2.http.GET

/**
 * Retrofit API interface
 * Defines network endpoints
 */
interface SkillsApi {

    @GET("skills")
    suspend fun getSkills(): List<SkillDto>

    companion object {
        const val BASE_URL = "https://api.sportsskills.com/v1/"
    }
}
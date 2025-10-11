package com.example.techsportapp.data

import com.example.techsportapp.dto.JsonBinResponse
import retrofit2.http.GET

interface SkillsApi {

    @GET("b/68ea9d5343b1c97be963108f")
    suspend fun getSkills(): JsonBinResponse

    companion object {
        const val BASE_URL = "https://api.jsonbin.io/v3/"
        const val API_KEY = "YOUR_API_KEY_IF_NEEDED"  // Optional: Add if you have one
    }
}























/*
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

 */
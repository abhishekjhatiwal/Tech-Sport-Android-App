package com.example.techsportapp.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class JsonBinResponse(
    @SerialName("record")
    val record: List<SkillDto>,

    @SerialName("metadata")
    val metadata: JsonBinMetadata? = null
)

@Serializable
data class JsonBinMetadata(
    @SerialName("id")
    val id: String? = null,

    @SerialName("createdAt")
    val createdAt: String? = null
)
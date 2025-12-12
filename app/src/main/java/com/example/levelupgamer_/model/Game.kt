package com.example.levelupgamer_.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RawgApiResponse(
    val results: List<Game>
)

@Serializable
data class Game(
    val id: Int,
    val name: String,
    @SerialName("background_image")
    val backgroundImage: String?,
    val rating: Double,
    val platforms: List<PlatformEntry>?
)

@Serializable
data class PlatformEntry(
    val platform: Platform
)

@Serializable
data class Platform(
    val id: Int,
    val name: String
)

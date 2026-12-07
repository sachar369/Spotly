package com.example.spotly.data.model

import kotlinx.serialization.Serializable

@Serializable
data class WikipediaSummaryApiResponse(
    val title: String = "",
    val extract: String = "",
    val coordinates: WikipediaSummaryCoordinates? = null,
)

@Serializable
data class WikipediaSummaryCoordinates(
    val lat: Double = 0.0,
    val lon: Double = 0.0,
)

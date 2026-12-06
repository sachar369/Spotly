package com.example.spotly.data.model

import kotlinx.serialization.Serializable

@Serializable
data class WikipediaSummaryApiResponse(
    val title: String,
    val extract: String,
    val coordinates: WikipediaSummaryCoordinates
)

@Serializable
data class WikipediaSummaryCoordinates(
    val lat: Double,
    val lon: Double
)

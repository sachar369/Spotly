package com.example.spotly.data.model

data class NearbyPlaceWithThumbnail(
    val otmApiResponse: OtmApiResponse,
    val thumbnailUrl: String?,
    val description: String = ""
)

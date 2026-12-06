package com.example.spotly.data.repository

import com.example.spotly.data.constants.OTM_API_KEY
import com.example.spotly.data.model.OtmApiResponse
import com.example.spotly.data.network.api.OtmApiService

interface NearbyPlacesRepository {
    suspend fun getNearbyPlaces(longitude: Double, latitude: Double): List<OtmApiResponse>
}

class OtmNearbyPlacesRepository(val apiService: OtmApiService): NearbyPlacesRepository {

    override suspend fun getNearbyPlaces(longitude: Double, latitude: Double): List<OtmApiResponse> {
        val nearbyPlaces = apiService.geNearbyPlaces(lat = latitude, lon = longitude, apiKey = OTM_API_KEY)
        return nearbyPlaces
            .filter {it.name.isNotBlank() && it.wikiEntityId.isNotBlank() }
            .distinctBy { it.name.lowercase() }
    }

}

class OfflineNearbyPlacesRepository(): NearbyPlacesRepository {
    val places = listOf(
        OtmApiResponse("W100873889", "Pfarrkirche St. Martin", 288.43504902, 7, "Q1300852")
    )
    override suspend fun getNearbyPlaces(longitude: Double, latitude: Double): List<OtmApiResponse> {
        return places
    }
}
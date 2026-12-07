package com.example.spotly.data.repository

import com.example.spotly.data.helper.prepareThumbnailUrl
import com.example.spotly.data.model.NearbyPlaceWithThumbnail
import com.example.spotly.data.model.firstImageFileName

class NearbyPlacesWithThumbnailRepository(
    val nearbyPlacesRepository: NearbyPlacesRepository,
    val wikidataPictureRepository: WikidataPictureRepository,
    val wikidataTitleRepository: WikidataTitleRepository
) {

    suspend fun getNearbyPlacesWithThumbnail(
        longitude: Double,
        latitude: Double,
        language: String = "en"): List<NearbyPlaceWithThumbnail> {
        val nearbyPlaces = nearbyPlacesRepository.getNearbyPlaces(longitude, latitude)
        val nearbyPlacesWithThumbnail = nearbyPlaces.map { otmApiResponse ->
            val thumbnailUrl = if (otmApiResponse.wikiEntityId.isNotBlank()) {
                try {
                    val wikidataResponse = wikidataPictureRepository.getWikidata(otmApiResponse.wikiEntityId)
                    wikidataResponse.firstImageFileName?.let { fileName ->
                        prepareThumbnailUrl(fileName)
                    }
                } catch (e: Exception) {
                    null
                }
            } else {
                null
            }
            val description: String = if (otmApiResponse.wikiEntityId.isNotBlank()) {
                try {
                    val titleResponse = wikidataTitleRepository.getWikidata(
                        otmApiResponse.wikiEntityId,
                        language
                    )
                    titleResponse.entities[otmApiResponse.wikiEntityId]?.descriptions?.get(language)?.value
                        ?: titleResponse.entities.values.firstOrNull()?.descriptions?.get(language)?.value
                        ?: ""
                } catch (e: Exception) {
                    ""
                }
            } else {
                ""
            }
            NearbyPlaceWithThumbnail(otmApiResponse, thumbnailUrl, description)
        }
        return nearbyPlacesWithThumbnail.sortedByDescending { it.otmApiResponse.rate }
    }
}
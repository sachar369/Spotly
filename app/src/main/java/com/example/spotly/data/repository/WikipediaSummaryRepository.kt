package com.example.spotly.data.repository

import com.example.spotly.data.model.WikipediaSummaryApiResponse
import com.example.spotly.data.network.api.WikipediaSummaryApiService

class WikipediaSummaryRepository(
    val apiService: WikipediaSummaryApiService,
) {
    suspend fun getWikipediaSummary(pageTitle: String): WikipediaSummaryApiResponse {
        val encodedTitle = pageTitle.replace(" ", "_")
        return apiService.getWikipediaSummary(pageTitle = encodedTitle)
    }

}
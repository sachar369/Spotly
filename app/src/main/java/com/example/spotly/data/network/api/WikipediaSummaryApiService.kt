package com.example.spotly.data.network.api

import com.example.spotly.data.model.WikipediaSummaryApiResponse
import retrofit2.http.GET

interface WikipediaSummaryApiService {
    @GET("api/rest_v1/page/summary/")
    suspend fun getWikipediaSummary( pageTitle: String): WikipediaSummaryApiResponse
}
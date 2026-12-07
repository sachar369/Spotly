package com.example.spotly.data.network.api

import com.example.spotly.data.model.WikipediaSummaryApiResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface WikipediaSummaryApiService {
    @GET("api/rest_v1/page/summary/{pageTitle}")
    suspend fun getWikipediaSummary(
        @Path("pageTitle") pageTitle: String
    ): WikipediaSummaryApiResponse
}
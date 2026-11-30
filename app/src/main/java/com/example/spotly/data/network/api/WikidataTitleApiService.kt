package com.example.spotly.data.network.api

import com.example.spotly.data.model.WikidataTitleApiResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface WikidataTitleApiService {
    @GET("w/api.php?action=wbgetentities&props=labels|descriptions|sitelinks&sitefilter=dewiki&format=json")
    suspend fun getWikidataTitle(
        @Query("ids") wikiEntityId: String,
        @Query("languages") language: String = "en"): WikidataTitleApiResponse
}
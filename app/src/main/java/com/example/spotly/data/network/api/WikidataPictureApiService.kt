package com.example.spotly.data.network.api

import com.example.spotly.data.model.WikidataPictureApiResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface WikidataPictureApiService {
    @GET("w/api.php?action=wbgetclaims&property=P18&format=json")
    suspend fun getWikipediaEntity(
        @Query("entity") wikiEntityId: String): WikidataPictureApiResponse
}
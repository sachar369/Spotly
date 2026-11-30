package com.example.spotly.data.network.api

import com.example.spotly.data.model.OtmApiResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface OtmApiService {
    @GET("0.1/en/places/radius")
    suspend fun geNearbyPlaces(
        @Query("lat") lat: Double,
        @Query("lon") lon: Double,
        @Query("radius") radius: Int = 5000,
        @Query("kinds") kinds: String = "interesting_places",
        @Query("rate") rate: String = "2",
        @Query("limit") limit: Int = 20,
        @Query("format") format: String = "json",
        @Query("apikey") apiKey: String): List<OtmApiResponse>

}
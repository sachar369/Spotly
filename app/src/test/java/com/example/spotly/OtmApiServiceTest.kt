package com.example.spotly

import com.example.spotly.data.constants.OTM_API_KEY
import com.example.spotly.data.network.api.OtmApiService
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import org.junit.Assert.assertNotNull
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

class OtmApiServiceTest {

    @Test
    fun testGetNearbyPlacesApiCall() = runBlocking {
        val json = Json { ignoreUnknownKeys = true }
        val okHttpClient = OkHttpClient.Builder().build()

        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.opentripmap.com/")
            .client(okHttpClient)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()

        val apiService = retrofit.create(OtmApiService::class.java)

        try {
            // Berlin (lat: 52.52, lon: 13.405)
            val response = apiService.geNearbyPlaces(
                lat = 50.036099,
                lon = 8.112,
                radius = 1000,
                apiKey = OTM_API_KEY
            )

            assertNotNull(response)
            println("Empfangene Orte (${response.size}):")
            response.forEach { place ->
                println("- Name: ${place.name} | WikiId: ${place.wikiEntityId} | Kinds: ${place.kinds}")
            }
        } catch (e: HttpException) {
            val errorBody = e.response()?.errorBody()?.string()
            println("HTTP Error ${e.code()}: $errorBody")
            throw e
        }
    }
}

package com.example.spotly

import com.example.spotly.data.network.api.WikidataPictureApiService
import junit.framework.TestCase.assertNotNull
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import org.junit.Test
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

class WikidataPictureApiServiceTest {


    @Test
    fun testGetWikipediaEntity() = runBlocking {

        val okHttpClient = OkHttpClient.Builder()
            .addInterceptor { chain ->
                val request = chain.request().newBuilder()
                    .header("User-Agent", "Spotly/1.0 (Android; spotly@example.com)")
                    .build()
                chain.proceed(request)
            }
            .build()
        val json = Json { ignoreUnknownKeys = true }

        val wikidataRetrofit = Retrofit.Builder()
            .baseUrl("https://www.wikidata.org/")
            .client(okHttpClient)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()

        val wikidataPictureApiService = wikidataRetrofit.create(WikidataPictureApiService::class.java)

        val response = wikidataPictureApiService.getWikipediaEntity("Q1877872")

        assertNotNull(response)
        println("Response: $response")
        val imageName = response.claims?.images?.firstOrNull()?.mainsnak?.datavalue?.value
        println("Image filename: $imageName")
    }

}
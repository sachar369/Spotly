package com.example.spotly


import com.example.spotly.data.network.api.WikipediaSummaryApiService
import com.example.spotly.data.repository.WikipediaSummaryRepository
import junit.framework.TestCase.assertNotNull
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import org.junit.Before
import org.junit.Test
import retrofit2.converter.kotlinx.serialization.asConverterFactory

class WikipediaSummaryTest {
    lateinit var wikipediaSummaryRepository: WikipediaSummaryRepository

    @Before
    fun setUp() {
        val json = Json { ignoreUnknownKeys = true }
        val okHttpClient = OkHttpClient.Builder()
            .addInterceptor { chain ->
                val request = chain.request().newBuilder()
                    .header("User-Agent", "Spotly/1.0 (Android; spotly@example.com)")
                    .build()
                chain.proceed(request)
            }
            .build()

        val wikidataRetrofit = retrofit2.Retrofit.Builder()
            .baseUrl("https://en.wikipedia.org/")
            .client(okHttpClient)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()

        wikipediaSummaryRepository = WikipediaSummaryRepository(wikidataRetrofit.create(
            WikipediaSummaryApiService::class.java))
    }

    @Test
    fun testWikipediaSummaryApiService(): Unit = runBlocking {
        val wikipediaResponse = wikipediaSummaryRepository.getWikipediaSummary("DDR Museum")
        assertNotNull(wikipediaResponse.extract)
        println(wikipediaResponse)
    }
}
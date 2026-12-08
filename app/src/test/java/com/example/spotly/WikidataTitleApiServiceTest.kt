package com.example.spotly

import com.example.spotly.data.network.api.WikidataTitleApiService
import com.example.spotly.data.repository.WikidataTitleRepository
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import org.junit.Before
import org.junit.Test
import retrofit2.converter.kotlinx.serialization.asConverterFactory

class WikidataTitleApiServiceTest {
    lateinit var wikidataTitleRepository: WikidataTitleRepository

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
            .baseUrl("https://www.wikidata.org/")
            .client(okHttpClient)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()

        wikidataTitleRepository = WikidataTitleRepository(wikidataRetrofit.create(WikidataTitleApiService::class.java), "en")
    }

    @Test
    fun testWikidataTitleApiService(): Unit = runBlocking {
        val wikidataResponse = wikidataTitleRepository.getWikidata("Q573322", language = "en")
        assert(wikidataResponse.entities["Q573322"] != null)

        println(wikidataResponse)

    }
}
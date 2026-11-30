package com.example.spotly

import com.example.spotly.data.model.firstImageFileName
import com.example.spotly.data.network.api.OtmApiService
import com.example.spotly.data.network.api.WikidataPictureApiService
import com.example.spotly.data.repository.NearbyPlacesWithThumbnailRepository
import com.example.spotly.data.repository.OtmNearbyPlacesRepository
import com.example.spotly.data.repository.WikidataPictureRepository
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import org.junit.Assert.assertNotNull
import org.junit.Before
import org.junit.Test
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

class WikidataWithOtmApiServiceTest {

    private lateinit var otmRepository: OtmNearbyPlacesRepository
    private lateinit var wikidataPictureRepository: WikidataPictureRepository

    private lateinit var nearbyPlacesWithThumbnailRepository: NearbyPlacesWithThumbnailRepository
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

        val otmRetrofit = Retrofit.Builder()
            .baseUrl("https://api.opentripmap.com/")
            .client(okHttpClient)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
        val otmApiService = otmRetrofit.create(OtmApiService::class.java)
        otmRepository = OtmNearbyPlacesRepository(otmApiService)

        val wikidataRetrofit = Retrofit.Builder()
            .baseUrl("https://www.wikidata.org/")
            .client(okHttpClient)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
        val wikidataPictureApiService = wikidataRetrofit.create(WikidataPictureApiService::class.java)
        wikidataPictureRepository = WikidataPictureRepository(wikidataPictureApiService)

        val wikidataTitleApiService = wikidataRetrofit.create(com.example.spotly.data.network.api.WikidataTitleApiService::class.java)
        val wikidataTitleRepository = com.example.spotly.data.repository.WikidataTitleRepository(wikidataTitleApiService)

        nearbyPlacesWithThumbnailRepository = NearbyPlacesWithThumbnailRepository(
            otmRepository,
            wikidataPictureRepository,
            wikidataTitleRepository
        )
    }

    @Test
    fun testFetchNearbyPlacesAndWikidataImage() = runBlocking {

        val places = otmRepository.getNearbyPlaces(longitude = 7.803803, latitude = 50.0465)
        assertNotNull(places)

        // Finde den ersten Ort mit einer gültigen Wikidata ID
        val placeWithWikiId = places.firstOrNull { it.wikiEntityId.isNotBlank() }
        assertNotNull("Kein Ort mit Wikidata-ID gefunden", placeWithWikiId)
        println("Found ${places.size} places!")

        places.forEach {
            println("Xid: ${it.xid} | Name: ${it.name} | Dist: ${it.dist} | WikiId: ${it.wikiEntityId} | Rate: ${it.rate} | Kinds: ${it.kinds}")
        }

        // Abfrage über das WikidataRepository
        val wikidataResponse = wikidataPictureRepository.getWikidata(placeWithWikiId!!.wikiEntityId)
        assertNotNull(wikidataResponse)

        val imageName = wikidataResponse.firstImageFileName
        println("Wikidata Bildname: $imageName")
    }

    @Test
    fun testNearbyPlacesWithThumbnailRepository() = runBlocking {
        val places = nearbyPlacesWithThumbnailRepository.getNearbyPlacesWithThumbnail(longitude = 8.113719, latitude = 50.0361005)
        assertNotNull(places)
        println(places[0].otmApiResponse.name + places[0].thumbnailUrl)

    }
}

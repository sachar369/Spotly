package com.example.spotly

import android.app.Application
import android.content.Context
import com.example.spotly.data.network.api.OtmApiService
import com.example.spotly.data.network.api.WikidataPictureApiService
import com.example.spotly.data.repository.DefaultLocationRepository
import com.example.spotly.data.repository.LocationRepository
import com.example.spotly.data.repository.NearbyPlacesWithThumbnailRepository
import com.example.spotly.data.repository.OtmNearbyPlacesRepository
import com.example.spotly.data.repository.WikidataPictureRepository
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import coil3.ImageLoader
import coil3.SingletonImageLoader
import coil3.network.okhttp.OkHttpNetworkFetcherFactory
import com.example.spotly.data.helper.getAppLanguage
import com.example.spotly.data.network.api.WikidataTitleApiService
import com.example.spotly.data.repository.FakeLocationRepository
import com.example.spotly.data.repository.OfflineNearbyPlacesRepository
import com.example.spotly.data.repository.WikidataTitleRepository


class AppContainer(val context: Context) {

    /*** User Preference ***/

    ///App language
    val appLanguage by lazy {
        getAppLanguage(context)
    }

    ///Username

    val username = "Sachar"

    /*** RETROFIT ***/
    val json = Json { ignoreUnknownKeys = true }
    val okHttpClient = OkHttpClient.Builder()
        .addInterceptor { chain ->
            val request = chain.request().newBuilder()
                .header("User-Agent", "Spotly/1.0 (Android; spotly@example.com)")
                .build()
            chain.proceed(request)
        }
        .build()

    /// OTM
    val otmRetrofit = Retrofit.Builder()
        .baseUrl("https://api.opentripmap.com/")
        .client(okHttpClient)
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()

    /// Wikidata
    val wikidataRetrofit = Retrofit.Builder()
        .baseUrl("https://www.wikidata.org/")
        .client(okHttpClient)
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()

    /*** OTM ***/
    val otmApiService: OtmApiService by lazy {
        otmRetrofit.create(OtmApiService::class.java)
        }

    /*** WIKIDATA ***/

    /// Wikidata picture (P18)
    val wikidataPictureApiService: WikidataPictureApiService by lazy {
        wikidataRetrofit.create(WikidataPictureApiService::class.java)
    }
    val wikidataPictureRepository = WikidataPictureRepository(apiService = wikidataPictureApiService)


    /// Wikidata title
    val wikidataTitleApiService: WikidataTitleApiService by lazy {
        wikidataRetrofit.create(WikidataTitleApiService::class.java)
    }
    val wikidataTitleRepository = WikidataTitleRepository(apiService = wikidataTitleApiService)


    /// Wikipedia REST API
    val wikipediaRetrofit = Retrofit.Builder()
        .baseUrl("https://$appLanguage.wikipedia.org/")
        .client(okHttpClient)
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()

    /*** Nearby places repository***/

    val nearbyPlacesRepository =
        OtmNearbyPlacesRepository(apiService = otmApiService)
    val nearbyPlacesWithThumbnailRepository = NearbyPlacesWithThumbnailRepository(
        nearbyPlacesRepository = nearbyPlacesRepository,
        wikidataPictureRepository = wikidataPictureRepository,
        wikidataTitleRepository = wikidataTitleRepository
    )


    /*** Location ***/
    val fusedLocationClient: FusedLocationProviderClient by lazy {
        LocationServices.getFusedLocationProviderClient(context)
    }
    val locationRepository: LocationRepository = DefaultLocationRepository(client = fusedLocationClient)

}

class SpotlyApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
        SingletonImageLoader.setSafe { context ->
            ImageLoader.Builder(context)
                .components {
                    add(OkHttpNetworkFetcherFactory(callFactory = { container.okHttpClient }))
                }
                .build()
        }
    }
}
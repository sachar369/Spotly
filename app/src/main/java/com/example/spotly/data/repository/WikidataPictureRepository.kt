package com.example.spotly.data.repository

import com.example.spotly.data.model.WikidataPictureApiResponse
import com.example.spotly.data.network.api.WikidataPictureApiService

class WikidataPictureRepository(private val apiService: WikidataPictureApiService) {

    suspend fun getWikidata(wikiEntityId: String): WikidataPictureApiResponse =
        apiService.getWikipediaEntity(wikiEntityId)
}




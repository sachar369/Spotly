package com.example.spotly.data.repository

import com.example.spotly.data.network.api.WikidataTitleApiService

class WikidataTitleRepository(
    private val apiService: WikidataTitleApiService,
) {
    suspend fun getWikidata(
        wikiEntityId: String,
        language: String = "en",
        sitefilter: String = "${language}wiki",
    ) = apiService.getWikidataTitle(
        wikiEntityId = wikiEntityId,
        language = language,
        sitefilter = sitefilter,
    )
}
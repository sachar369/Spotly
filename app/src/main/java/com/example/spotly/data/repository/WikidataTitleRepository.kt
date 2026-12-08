package com.example.spotly.data.repository

import com.example.spotly.data.network.api.WikidataTitleApiService

class WikidataTitleRepository(
    private val apiService: WikidataTitleApiService,
    val appLanguage: String
) {
    val sitefilter = "${appLanguage}wiki"
    suspend fun getWikidata(
        wikiEntityId: String,
        language: String = "en",
        sitefilter: String = "${language}wiki",
    ) = apiService.getWikidata(
        wikiEntityId = wikiEntityId,
        language = language,
        sitefilter = sitefilter,
    )

    suspend fun getTitle(
        wikiEntityId: String
    ): String {
        val response = apiService.getWikidata(
            wikiEntityId = wikiEntityId,
            language = appLanguage,
            sitefilter = sitefilter,
        )

        val entity = response.entities[wikiEntityId]
        val pageTitle = entity?.sitelinks?.get(sitefilter)?.title
            ?: entity?.labels?.get(appLanguage)?.value

        if (!pageTitle.isNullOrBlank()) {
            return pageTitle
        } else {
            return ""
        }
    }

    suspend fun getDescription(
        wikiEntityId: String
    ): String {
        val response = apiService.getWikidata(
            wikiEntityId,
            language = appLanguage,
            sitefilter = sitefilter)

        val description = response.entities[wikiEntityId]?.descriptions?.get(appLanguage)?.value
            ?: response.entities.values.firstOrNull()?.descriptions?.get(appLanguage)?.value
            ?: ""

        return description
    }
}
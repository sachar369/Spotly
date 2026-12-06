package com.example.spotly.data.model

import kotlinx.serialization.Serializable

@Serializable
data class WikidataTitleApiResponse(
    val entities: Map<String, WikidataEntity> = emptyMap(),
    val success: Int = 0
)

@Serializable
data class WikidataEntity(
    val type: String? = null,
    val id: String,
    val labels: Map<String, LanguageValue> = emptyMap(),
    val descriptions: Map<String, LanguageValue> = emptyMap(),
    val sitelinks: Map<String, SiteLink> = emptyMap()
)

@Serializable
data class LanguageValue(
    val language: String,
    val value: String
)
@Serializable
data class SiteLink(
    val site: String,
    val title: String,
    val badges: List<String> = emptyList()
)


package com.example.spotly.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class WikidataPictureApiResponse(
    val claims: Claims? = null
)

@Serializable
data class Claims(
    @SerialName("P18") val images: List<Statement> = emptyList()
)

@Serializable
data class Statement(
    val mainsnak: MainSnak? = null
)

@Serializable
data class MainSnak(
    val datavalue: DataValue? = null
)

@Serializable
data class DataValue(
    val value: String? = null
)

val WikidataPictureApiResponse.firstImageFileName: String?
    get() = claims?.images?.firstOrNull()?.mainsnak?.datavalue?.value
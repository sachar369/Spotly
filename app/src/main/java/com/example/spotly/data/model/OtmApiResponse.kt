package com.example.spotly.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class OtmApiResponse(
    val xid: String,
    val name: String = "",
    val dist: Double = 0.0,
    val rate: Int = 0,
    @SerialName("wikidata")
    val wikiEntityId: String = "",
    val kinds: String = ""
)



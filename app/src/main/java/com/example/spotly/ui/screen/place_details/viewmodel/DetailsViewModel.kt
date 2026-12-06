package com.example.spotly.ui.screen.place_details.viewmodel

import android.net.Uri
import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.spotly.data.model.PreloadedPlaceData
import com.example.spotly.ui.screen.place_details.PlaceDetailsDestination

class DetailsViewModel(
    val savedStateHandle: SavedStateHandle,
    val appLanguage: String
): ViewModel() {

    private val rawPlaceName: String = savedStateHandle.get<String>(PlaceDetailsDestination.placeNameArg) ?: ""
    private val rawWikiEntityId: String = savedStateHandle.get<String>(PlaceDetailsDestination.wikiEntitydArg) ?: ""
    private val rawThumbnailUrl: String = savedStateHandle.get<String>(PlaceDetailsDestination.thumbnailArg) ?: ""
    private val rawPlaceDescription: String = savedStateHandle.get<String>(PlaceDetailsDestination.placeDescriptionArg) ?: ""

    val placeName: String = Uri.decode(rawPlaceName).let { if (it == "none") "" else it }
    val wikiEntityId: String = Uri.decode(rawWikiEntityId).let { if (it == "none") "" else it }
    val thumbnailUrl: String = Uri.decode(rawThumbnailUrl).let { if (it == "none") "" else it }
    val placeDescription: String = Uri.decode(rawPlaceDescription).let { if (it == "none") "" else it }

    val preloadedPlaceData = PreloadedPlaceData(
        placeName = placeName,
        description = placeDescription,
        wikiEntityId = wikiEntityId,
        thumbnailUrl = thumbnailUrl
    )

}
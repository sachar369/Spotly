package com.example.spotly.ui.screen.place_details.viewmodel

import android.net.Uri
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.spotly.data.model.PreloadedPlaceData
import com.example.spotly.data.repository.WikidataTitleRepository
import com.example.spotly.data.repository.WikipediaSummaryRepository
import com.example.spotly.ui.screen.place_details.PlaceDetailsDestination
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DetailsViewModel(
    val savedStateHandle: SavedStateHandle,
    val appLanguage: String,
    val wikidataTitleRepository: WikidataTitleRepository,
    val wikipediaSummaryRepository: WikipediaSummaryRepository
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

    private val _wikipediaSummaryUiState: MutableStateFlow<WikipediaSummaryUiState> = MutableStateFlow(WikipediaSummaryUiState.Loading)
    val wikipediaSummaryUiState: StateFlow<WikipediaSummaryUiState> = _wikipediaSummaryUiState.asStateFlow()

    init {
        viewModelScope.launch {
            loadWikipediaSummary()
        }
    }

    suspend fun loadWikipediaSummary() {
        _wikipediaSummaryUiState.update { WikipediaSummaryUiState.Loading }
        if (wikiEntityId.isBlank()) {
            _wikipediaSummaryUiState.update { WikipediaSummaryUiState.Error("No Wikidata ID available") }
            return
        }
        try {
            val pageTitle = wikidataTitleRepository.getWikidata(
                wikiEntityId = wikiEntityId,
                language = appLanguage
            ).entities[wikiEntityId]?.labels?.get(appLanguage)?.value

            if (pageTitle != null) {
                try {
                    val wikipediaSummary = wikipediaSummaryRepository.getWikipediaSummary(pageTitle)
                    _wikipediaSummaryUiState.update {
                        WikipediaSummaryUiState.Success(
                            wikipediaSummary
                        )
                    }
                } catch (e: Exception) {
                    _wikipediaSummaryUiState.update { WikipediaSummaryUiState.Error(e.message.toString()) }
                }
            } else {
                _wikipediaSummaryUiState.update { WikipediaSummaryUiState.Error("No page title found") }
            }
        } catch(e: Exception) {
            _wikipediaSummaryUiState.update { WikipediaSummaryUiState.Error(e.message.toString()) }
        }
    }
}
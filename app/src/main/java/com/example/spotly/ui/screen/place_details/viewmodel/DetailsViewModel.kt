package com.example.spotly.ui.screen.place_details.viewmodel

import android.net.Uri
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.spotly.data.model.PreloadedPlaceData
import com.example.spotly.data.repository.WikidataTitleRepository
import com.example.spotly.data.repository.WikipediaSummaryRepository
import com.example.spotly.ui.screen.place_details.PlaceDetailsDestination
import androidx.lifecycle.viewModelScope
import com.example.spotly.R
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
            _wikipediaSummaryUiState.update { WikipediaSummaryUiState.Error(R.string.no_wikientityid) }
            return
        }
        try {
            val siteKey = "${appLanguage}wiki"
            val wikiData = wikidataTitleRepository.getWikidata(
                wikiEntityId = wikiEntityId,
                language = appLanguage,
                sitefilter = siteKey
            )
            val entity = wikiData.entities[wikiEntityId]

            // Exakten Wikipedia-Artikeltitel aus sitelinks bevorzugen, sonst Fallback auf label
            val pageTitle = entity?.sitelinks?.get(siteKey)?.title
                ?: entity?.labels?.get(appLanguage)?.value

            if (!pageTitle.isNullOrBlank()) {
                try {
                    val wikipediaSummary = wikipediaSummaryRepository.getWikipediaSummary(pageTitle)
                    _wikipediaSummaryUiState.update {
                        WikipediaSummaryUiState.Success(wikipediaSummary)
                    }
                } catch (_: Exception) {
                    _wikipediaSummaryUiState.update {
                        WikipediaSummaryUiState.Error(R.string.no_wikipedia_summary)
                    }
                }
            } else {
                _wikipediaSummaryUiState.update { WikipediaSummaryUiState.Error(R.string.no_wikipedia_article) }
            }
        } catch (e: Exception) {
            _wikipediaSummaryUiState.update { WikipediaSummaryUiState.Error(R.string.wikipedia_api_error) }
        }
    }
}
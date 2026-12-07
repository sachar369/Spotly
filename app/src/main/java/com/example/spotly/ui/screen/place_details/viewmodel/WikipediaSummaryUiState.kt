package com.example.spotly.ui.screen.place_details.viewmodel

import com.example.spotly.data.model.WikipediaSummaryApiResponse

sealed interface WikipediaSummaryUiState {
    data class Success(val wikipediaSummary: WikipediaSummaryApiResponse): WikipediaSummaryUiState
    data class Error(val error: String): WikipediaSummaryUiState
    object Loading: WikipediaSummaryUiState
}
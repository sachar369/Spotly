package com.example.spotly.ui.screen.home.viewmodel

sealed interface LocationProgressUiState {
    object Loading: LocationProgressUiState
    data class Success(val latitude: Double, val longitude: Double): LocationProgressUiState
    data class Error(val error: Int): LocationProgressUiState
}
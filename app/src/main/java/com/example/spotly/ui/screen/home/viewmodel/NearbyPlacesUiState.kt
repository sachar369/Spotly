package com.example.spotly.ui.screen.home.viewmodel

import com.example.spotly.data.model.NearbyPlaceWithThumbnail

sealed interface NearbyPlacesUiState {
    data class Success(val nearbyPlaces: List<NearbyPlaceWithThumbnail>): NearbyPlacesUiState
    data class Error(val error: Int): NearbyPlacesUiState
    object Loading: NearbyPlacesUiState
}
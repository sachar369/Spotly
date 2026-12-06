package com.example.spotly.ui.screen.home.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.spotly.R
import com.example.spotly.data.repository.LocationRepository
import com.example.spotly.data.repository.NearbyPlacesWithThumbnailRepository
import com.google.android.gms.location.FusedLocationProviderClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    val locationRepository: LocationRepository,
    val nearbyPlacesWithThumbnailRepository: NearbyPlacesWithThumbnailRepository,
    val appLanguage: String,
    val username: String
    ): ViewModel() {
    private val _locationProgressUiState: MutableStateFlow<LocationProgressUiState> =
        MutableStateFlow(LocationProgressUiState.Loading)
    val locationProgressUiState: StateFlow<LocationProgressUiState> =
        _locationProgressUiState.asStateFlow()

    private val _nearbyPlacesUiState: MutableStateFlow<NearbyPlacesUiState> =
        MutableStateFlow(NearbyPlacesUiState.Loading)
    val nearbyPlacesUiState: StateFlow<NearbyPlacesUiState> =
        _nearbyPlacesUiState.asStateFlow()

    suspend fun getCurrentLocation() =
        locationRepository.getCurrentLocation(_locationProgressUiState)
    suspend fun getNearbyPlaces(longitude: Double, latitude: Double) {
        _nearbyPlacesUiState.update { NearbyPlacesUiState.Loading }
        try {
            val nearbyPlaces = nearbyPlacesWithThumbnailRepository.getNearbyPlacesWithThumbnail(longitude, latitude, appLanguage)
            _nearbyPlacesUiState.update { NearbyPlacesUiState.Success(nearbyPlaces) }
        }
        catch (e: Exception) {
            _nearbyPlacesUiState.update { NearbyPlacesUiState.Error(R.string.error_fetching_places) }
        }
    }

    suspend fun updateLocation() {
        getCurrentLocation()
        when (val locationState = _locationProgressUiState.value) {
            is LocationProgressUiState.Success -> {
                getNearbyPlaces(locationState.longitude, locationState.latitude)
            }
            else -> { _nearbyPlacesUiState.update { NearbyPlacesUiState.Error(R.string.location_not_found) } }
        }

    }

    fun onRefresh() {
        viewModelScope.launch {
            updateLocation()
        }
    }

    init {
        viewModelScope.launch {
            updateLocation()
        }
    }
}




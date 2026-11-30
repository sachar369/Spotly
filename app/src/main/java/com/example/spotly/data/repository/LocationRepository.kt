package com.example.spotly.data.repository

import android.annotation.SuppressLint
import com.example.spotly.R
import com.example.spotly.ui.screen.home.viewmodel.LocationProgressUiState
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.Priority
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.tasks.await

interface LocationRepository {
    suspend fun getCurrentLocation(
        locationProgressUiState: MutableStateFlow<LocationProgressUiState>)
}

class DefaultLocationRepository(
    val client: FusedLocationProviderClient): LocationRepository {

    @SuppressLint("MissingPermission")
    override suspend fun getCurrentLocation(
        locationProgressUiState: MutableStateFlow<LocationProgressUiState>) {

        locationProgressUiState.update {LocationProgressUiState.Loading}
        try {
            val location = client
                .getCurrentLocation(Priority.PRIORITY_BALANCED_POWER_ACCURACY, null)
                .await()

            locationProgressUiState.update {
                if (location != null) {
                    LocationProgressUiState.Success(
                        latitude = location.latitude,
                        longitude = location.longitude
                    )

                } else {
                    LocationProgressUiState.Error(
                        error = R.string.location_not_found
                    )
                }
            }
        } catch (e: Exception) {
            locationProgressUiState.update { LocationProgressUiState.Error(error = R.string.location_not_found) }
        }
    }
}

class FakeLocationRepository(): LocationRepository {

    override suspend fun getCurrentLocation(locationProgressUiState: MutableStateFlow<LocationProgressUiState>) {
        locationProgressUiState.update {
            LocationProgressUiState.Success(
                latitude = 52.520008,
                longitude = 13.404954
            )
        }
    }
}
package com.example.spotly.ui.screen.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.spotly.ui.screen.components.CircularLoadingProgress
import com.example.spotly.ui.screen.components.ErrorScreen
import com.example.spotly.ui.screen.home.viewmodel.HomeViewModel
import com.example.spotly.ui.screen.home.viewmodel.LocationProgressUiState
import com.example.spotly.ui.screen.home.viewmodel.NearbyPlacesUiState

@Composable
fun HomeScreenBody(
    viewModel: HomeViewModel,
    onPlaceCardClicked: (String, String, String, String) -> Unit
) {
    val nearbyPlacesUiState by viewModel.nearbyPlacesUiState.collectAsStateWithLifecycle()
    val locationProgressUiState by viewModel.locationProgressUiState.collectAsStateWithLifecycle()


    Scaffold { innerPadding ->

        Box(
            modifier = Modifier
                .padding(innerPadding)
                .padding(8.dp)
                .fillMaxSize()
        ) {
            when (val state = nearbyPlacesUiState) {
                is NearbyPlacesUiState.Loading -> CircularLoadingProgress()
                is NearbyPlacesUiState.Success -> {
                    ShowNearbyPlaces(
                        nearbyPlaces = state.nearbyPlaces,
                        onRefresh = { viewModel.onRefresh() },
                        onCardClick = onPlaceCardClicked,
                        username = viewModel.username
                    )
                }
                is NearbyPlacesUiState.Error -> ErrorScreen(message = state.error)
            }
        }
    }
}

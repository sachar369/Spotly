package com.example.spotly.ui.screen.place_details

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.spotly.data.viewModel.ViewModelProvider
import com.example.spotly.ui.navigation.NavigationDestination
import com.example.spotly.ui.screen.place_details.viewmodel.DetailsViewModel


@Composable
fun PlaceDetails(
    viewModel: DetailsViewModel = viewModel(factory = ViewModelProvider.Factory),
    onReturnClicked: () -> Unit = {},
) {
    val wikipediaSummaryUiState by viewModel.wikipediaSummaryUiState.collectAsStateWithLifecycle()
    Scaffold { innerPadding ->
        ShowPlaceData(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = innerPadding.calculateBottomPadding()),
            preloadedPlaceData = viewModel.preloadedPlaceData,
            wikipediaSummaryUiState = wikipediaSummaryUiState,
            onReturnClicked = onReturnClicked
        )
    }
}
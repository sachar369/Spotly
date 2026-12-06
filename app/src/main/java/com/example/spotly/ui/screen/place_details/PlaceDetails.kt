package com.example.spotly.ui.screen.place_details

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.spotly.data.viewModel.ViewModelProvider
import com.example.spotly.ui.navigation.NavigationDestination
import com.example.spotly.ui.screen.place_details.viewmodel.DetailsViewModel


@Composable
fun PlaceDetails(
    viewModel: DetailsViewModel = viewModel(factory = ViewModelProvider.Factory),
    onReturnClicked: () -> Unit = {},
) {
    Scaffold { innerPadding ->
        ShowPreloadedPlaceData(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            preloadedPlaceData = viewModel.preloadedPlaceData,
            onReturnClicked = onReturnClicked
        )
    }
}
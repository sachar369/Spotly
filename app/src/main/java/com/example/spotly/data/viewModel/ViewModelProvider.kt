package com.example.spotly.data.viewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.spotly.SpotlyApplication
import com.example.spotly.ui.screen.home.viewmodel.HomeViewModel
import com.example.spotly.ui.screen.place_details.viewmodel.DetailsViewModel
import androidx.lifecycle.createSavedStateHandle

object ViewModelProvider {

    val Factory: ViewModelProvider.Factory = viewModelFactory {
        initializer {
            HomeViewModel(
                locationRepository = spotlyApplication().container.locationRepository,
                nearbyPlacesWithThumbnailRepository = spotlyApplication().container.nearbyPlacesWithThumbnailRepository,
                appLanguage = spotlyApplication().container.appLanguage,
                username = spotlyApplication().container.username
            )
        }
        initializer {
                DetailsViewModel(
                    savedStateHandle = createSavedStateHandle(),
                    appLanguage = spotlyApplication().container.appLanguage,
                    wikidataTitleRepository = spotlyApplication().container.wikidataTitleRepository,
                    wikipediaSummaryRepository = spotlyApplication().container.wikipediaSummaryRepository
                )
            }
        }
    }

fun CreationExtras.spotlyApplication(): SpotlyApplication =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as SpotlyApplication)
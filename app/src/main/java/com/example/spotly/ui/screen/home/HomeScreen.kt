package com.example.spotly.ui.screen.home

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel

import com.example.spotly.data.helper.checkForLocationPermission
import com.example.spotly.ui.navigation.NavigationDestination
import com.example.spotly.ui.screen.home.viewmodel.HomeViewModel
import com.example.spotly.ui.screen.request.RequestLocationPermissionScreen



@Composable
fun HomeScreen(
    viewModel: HomeViewModel = viewModel(),
    context: Context = LocalContext.current,
    onPlaceCardClicked: (String, String, String, String) -> Unit
) {
    val grantedPermission = rememberSaveable { mutableStateOf(checkForLocationPermission(context)) }
    if (grantedPermission.value) {
        HomeScreenBody(
            viewModel = viewModel,
            onPlaceCardClicked = onPlaceCardClicked
        )
    }
    else {
        RequestLocationPermissionScreen(
            grantedPermission = grantedPermission)
    }
}
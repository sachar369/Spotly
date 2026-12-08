package com.example.spotly.ui.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.spotly.data.viewModel.ViewModelProvider
import com.example.spotly.ui.screen.home.HomeScreen
import com.example.spotly.ui.screen.home.HomeScreenDestination
import com.example.spotly.ui.screen.place_details.PlaceDetails
import com.example.spotly.ui.screen.place_details.PlaceDetailsDestination


@Composable
fun NavigationGraph() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = HomeScreenDestination.destination) {
        composable(route = HomeScreenDestination.destination) {
            HomeScreen(
                viewModel = viewModel(factory = ViewModelProvider.Factory),
                onPlaceCardClicked = { wikiEntityId, placeName, thumbnailUrl, placeDescription ->
                    val encodedName = Uri.encode(placeName.ifBlank { "none" })
                    val encodedId = Uri.encode(wikiEntityId.ifBlank { "none" })
                    val encodedThumbnail = Uri.encode(thumbnailUrl.ifBlank { "none" })
                    val encodedDescription = Uri.encode(placeDescription.ifBlank { "none" })
                    navController.navigate("${PlaceDetailsDestination.route}/$encodedName/$encodedId/$encodedThumbnail/$encodedDescription")
                })
        }
        composable(route = PlaceDetailsDestination.routeWithArgs,
            arguments = listOf(
                navArgument(PlaceDetailsDestination.placeNameArg) { type = NavType.StringType },
                navArgument(PlaceDetailsDestination.wikiEntitydArg) { type = NavType.StringType },
                navArgument(PlaceDetailsDestination.thumbnailArg) { type = NavType.StringType },
                navArgument(PlaceDetailsDestination.placeDescriptionArg) { type = NavType.StringType },
            )) {
            PlaceDetails(onReturnClicked = { navController.popBackStack() })
        }
    }
}

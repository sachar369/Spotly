package com.example.spotly.ui.screen.place_details

import com.example.spotly.ui.navigation.NavigationDestination

object PlaceDetailsDestination: NavigationDestination {

        override val destination: String = "Details"
        val route = "Details"
        val wikiEntitydArg = "placeId"
        val thumbnailArg = "thumbnailUrl"
        val placeNameArg = "placeDetails"

        val placeDescriptionArg = "placeDescription"
        val routeWithArgs = "$route/{$placeNameArg}/{$wikiEntitydArg}/{$thumbnailArg}/{$placeDescriptionArg}"

}
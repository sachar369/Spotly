package com.example.spotly.data.helper

import android.net.Uri

fun prepareThumbnailUrl(
    thumbnailName: String,
    width: Int = 400): String {
    val preparedThumbnailName = thumbnailName.replace(" ", "_")
    return "https://commons.wikimedia.org/wiki/Special:FilePath/" +
            preparedThumbnailName + "?width=$width"
}
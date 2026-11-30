package com.example.spotly

import com.example.spotly.data.helper.prepareThumbnailUrl
import kotlinx.coroutines.runBlocking
import org.junit.Test

class PrepareThumbnailUrlTest {

    @Test
    fun testPrepareThumbnailUrlFunction() = runBlocking {
        val thumbnailName = "Berlin Lutherdenkmal um 1900.png"
        val thumbnailUrl = prepareThumbnailUrl(thumbnailName)
        println(thumbnailUrl)
    }
}
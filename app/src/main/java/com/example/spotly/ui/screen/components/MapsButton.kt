package com.example.spotly.ui.screen.components

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Map
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.spotly.R

@Composable
fun MapsButton(
    modifier: Modifier = Modifier,
    lat: Double,
    lon: Double,
    label: String = ""
) {
    val context = LocalContext.current

    FilledTonalButton(
        onClick = {
            val query = if (label.isNotBlank()) "($label)" else ""
            val geoUri = Uri.parse("geo:$lat,$lon?q=$lat,$lon${Uri.encode(query)}")
            val mapsIntent = Intent(Intent.ACTION_VIEW, geoUri).apply {
                setPackage("com.google.android.apps.maps")
            }
            try {
                context.startActivity(mapsIntent)
            } catch (_: ActivityNotFoundException) {
                val webUri = Uri.parse("https://www.google.com/maps/search/?api=1&query=$lat,$lon")
                context.startActivity(Intent(Intent.ACTION_VIEW, webUri))
            }
        },
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.filledTonalButtonColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
        )
    ) {
        Icon(
            imageVector = Icons.Default.Map,
            contentDescription = null,
            modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = stringResource(R.string.open_in_maps),
            style = MaterialTheme.typography.labelLarge
        )
    }
}
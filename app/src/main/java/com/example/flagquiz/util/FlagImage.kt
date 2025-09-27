package com.example.flagquiz.util

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import coil.ImageLoader
import coil.compose.AsyncImage
import coil.decode.SvgDecoder
import coil.request.ImageRequest


@Composable
fun FlagImage(imageName: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current

    val imageLoader = ImageLoader.Builder(context)
        .components {
            add(SvgDecoder.Factory()) // For SVG support
        }
        .build()

    // Check if image is in drawable (PNG)
    val drawableResId = context.resources.getIdentifier(
        imageName,
        "drawable",
        context.packageName
    )

    // Compose-safe state for asset existence
    val svgAssetExists = remember(imageName) {
        try {
            context.assets.open("flags/$imageName.svg").close()
            true
        } catch (e: Exception) {
            false
        }
    }

    when {
        drawableResId != 0 -> {
            // PNG from drawable
            val imageUri = "android.resource://${context.packageName}/$drawableResId"
            AsyncImage(
                model = ImageRequest.Builder(context)
                    .data(imageUri)
                    .crossfade(true)
                    .build(),
                imageLoader = imageLoader,
                contentDescription = "Flag of $imageName",
                modifier = modifier
            )
        }

        svgAssetExists -> {
            // SVG from assets
            val imageUri = "file:///android_asset/flags/$imageName.svg"
            AsyncImage(
                model = ImageRequest.Builder(context)
                    .data(imageUri)
                    .crossfade(true)
                    .build(),
                imageLoader = imageLoader,
                contentDescription = "Flag of $imageName",
                modifier = modifier
            )
        }

        else -> {
            // Fallback if image not found
            Text(
                text = "Image not found: $imageName",
                color = Color.Red,
                modifier = modifier
            )
        }
    }
}
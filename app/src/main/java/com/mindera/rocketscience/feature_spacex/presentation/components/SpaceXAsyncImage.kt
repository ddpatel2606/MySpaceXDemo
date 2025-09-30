package com.mindera.rocketscience.feature_spacex.presentation.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import coil.compose.AsyncImage
import coil.request.ImageRequest

@Composable
fun SpaceXAsyncImage(
    modifier: Modifier,
    data: Any?,
    contentDescription: String = "",
    contentScale: ContentScale = ContentScale.Fit,
    error: Painter? = null,
    grayscale: Boolean = false,
    onError:()->Unit = {}
) {

    AsyncImage(
        model = ImageRequest.Builder(LocalContext.current)
            .data(data)
            .crossfade(true)
            .crossfade(50)
            .allowHardware(false)
            .build(),
        contentDescription = contentDescription,
        contentScale = contentScale,
        modifier = modifier,
        error = error,
        onError = { onError() },
        colorFilter = if (grayscale) ColorFilter.colorMatrix(ColorMatrix().apply { setToSaturation(0f) }) else null
    )
}
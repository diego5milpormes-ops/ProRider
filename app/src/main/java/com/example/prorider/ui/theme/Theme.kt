package com.prorider.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = RiderBlue,
    secondary = RiderGreen,
    tertiary = RiderYellow,
    error = RiderRed
)

private val DarkColors = darkColorScheme(
    primary = RiderBlue,
    secondary = RiderGreen,
    tertiary = RiderYellow,
    error = RiderRed
)

@Composable
fun ProRiderTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content
    )
}

package com.zineddine.habittracker.mainStructure.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color



val PrimaryColor = Color(46, 69, 103)
val SecondColor = Color(74, 100, 141, 255)

val LightBackground = Color(0xFFF8F9FC)
val LightSurface = Color(0xFFFFFFFF)

val DarkPrimaryColor = Color(0xFF9EB4D8)
val DarkSecondColor = Color(0xFFB8C9E6)
val DarkBackground = Color(0xFF11161D)
val DarkSurface = Color(0xFF1A222D)




private val LightColors = lightColorScheme(
    primary = PrimaryColor,
    onPrimary = Color.White,
    secondary = SecondColor,
    onSecondary = Color.White,
    background = LightBackground,
    surface = LightSurface,
    onBackground = Color(0xFF1A1C1E),
    onSurface = Color(0xFF1A1C1E),
)

private val DarkColors = darkColorScheme(
    primary = DarkPrimaryColor,
    onPrimary = Color(0xFF102542),
    secondary = DarkSecondColor,
    onSecondary = Color(0xFF1D3354),
    background = DarkBackground,
    surface = DarkSurface,
    onBackground = Color(0xFFE2E2E6),
    onSurface = Color(0xFFE2E2E6),
)

@Composable
fun HabitTrackerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColors else LightColors

    MaterialTheme(
        colorScheme = colors,
        content = content
    )
}
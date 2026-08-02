package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val NosColorScheme = darkColorScheme(
    primary = VioletAccent,
    onPrimary = Color.White,
    primaryContainer = StarlightPurple,
    onPrimaryContainer = LavenderStardust,
    secondary = GoldStar,
    onSecondary = SpaceDark,
    secondaryContainer = MidnightViolet,
    onSecondaryContainer = GoldStar,
    tertiary = RoseGold,
    onTertiary = SpaceDark,
    background = SpaceDark,
    onBackground = Color.White,
    surface = CelestialNavy,
    onSurface = Color.White,
    surfaceVariant = StarlightPurple,
    onSurfaceVariant = LavenderStardust,
    outline = GlassBorder
)

@Composable
fun NosTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = NosColorScheme,
        typography = Typography,
        content = content
    )
}

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    NosTheme(content = content)
}

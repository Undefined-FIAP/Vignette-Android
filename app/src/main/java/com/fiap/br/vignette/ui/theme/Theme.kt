package com.fiap.br.vignette.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = VignettePrimaryDark,
    onPrimary = VignetteOnPrimaryDark,
    secondary = VignetteSecondaryDark,
    onSecondary = VignetteOnSecondaryDark,
    tertiary = VignetteTertiaryDark,
    onTertiary = VignetteOnTertiaryDark,
    background = VignetteBackgroundDark,
    onBackground = VignetteOnBackgroundDark,
    surface = VignetteSurfaceDark,
    onSurface = VignetteOnSurfaceDark,
    surfaceVariant = VignetteSurfaceVariantDark,
    onSurfaceVariant = VignetteOnSurfaceVariantDark,
    outline = VignetteOutlineDark
)

private val LightColorScheme = lightColorScheme(
    primary = VignettePrimary,
    onPrimary = VignetteOnPrimary,
    secondary = VignetteSecondary,
    onSecondary = VignetteOnSecondary,
    tertiary = VignetteTertiary,
    onTertiary = VignetteOnTertiary,
    background = VignetteBackground,
    onBackground = VignetteOnBackground,
    surface = VignetteSurface,
    onSurface = VignetteOnSurface,
    surfaceVariant = VignetteSurfaceVariant,
    onSurfaceVariant = VignetteOnSurfaceVariant,
    outline = VignetteOutline
)

@Composable
fun VignetteTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val SophisticatedColorScheme = darkColorScheme(
    primary = SophisticatedPrimary,
    onPrimary = SophisticatedOnPrimary,
    background = SophisticatedBackground,
    onBackground = SophisticatedTextPrimary,
    surface = SophisticatedSurface,
    onSurface = SophisticatedTextPrimary,
    surfaceVariant = SophisticatedSurface,
    onSurfaceVariant = SophisticatedTextSecondary,
    outline = SophisticatedBorder,
    secondaryContainer = SophisticatedNavSelectedBg,
    onSecondaryContainer = SophisticatedNavSelectedText,
    secondary = SophisticatedNavUnselected,
    surfaceContainerLow = SophisticatedNavBg
)

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = true,
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  MaterialTheme(colorScheme = SophisticatedColorScheme, typography = Typography, content = content)
}

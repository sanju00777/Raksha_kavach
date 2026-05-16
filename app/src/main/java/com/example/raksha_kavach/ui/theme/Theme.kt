package com.example.raksha_kavach.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val RakshaColorScheme = darkColorScheme(
    primary = IndustrialYellow,
    onPrimary = Black,
    primaryContainer = IndustrialYellowDark,
    onPrimaryContainer = Black,
    secondary = IndustrialYellowLight,
    onSecondary = Black,
    tertiary = WarningOrange,
    onTertiary = Black,
    background = DarkGrey,
    onBackground = White,
    surface = SurfaceDark,
    onSurface = White,
    surfaceVariant = SurfaceVariantDark,
    onSurfaceVariant = LightGrey,
    outline = CardBorder,
    error = ErrorRed,
    onError = Black
)

@Composable
fun RakshakavachTheme(
    darkTheme: Boolean = true,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = RakshaColorScheme,
        typography = Typography,
        content = content
    )
}
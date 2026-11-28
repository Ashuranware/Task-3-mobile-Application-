package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val AgroLightColorScheme = lightColorScheme(
    primary = AgroDarkGreen,
    onPrimary = AgroWhite,
    primaryContainer = AgroSoftGreenContainer,
    onPrimaryContainer = AgroForestGreen,
    secondary = AgroLeafGreen,
    onSecondary = AgroWhite,
    secondaryContainer = ColorTokens.SecondaryContainer,
    onSecondaryContainer = AgroForestGreen,
    tertiary = AgroHarvestYellow,
    onTertiary = AgroOnWarmYellow,
    tertiaryContainer = AgroWarmYellowContainer,
    onTertiaryContainer = AgroOnWarmYellow,
    background = AgroMintSurface,
    onBackground = AgroCharcoal,
    surface = AgroWhite,
    onSurface = AgroCharcoal,
    surfaceVariant = AgroSurfaceVariant,
    onSurfaceVariant = AgroCharcoalMuted,
    outline = AgroOutline,
    error = AgroErrorRed,
    onError = AgroWhite,
    errorContainer = AgroErrorBg,
    onErrorContainer = AgroErrorRed
)

private object ColorTokens {
    val SecondaryContainer = androidx.compose.ui.graphics.Color(0xFFE6F4E7)
}

private val AgroDarkColorScheme = darkColorScheme(
    primary = AgroDarkPrimary,
    onPrimary = AgroDarkOnPrimary,
    primaryContainer = AgroDarkPrimaryContainer,
    onPrimaryContainer = AgroSoftGreenContainer,
    secondary = AgroDarkSecondary,
    onSecondary = AgroDarkOnPrimary,
    secondaryContainer = AgroDarkSurfaceVariant,
    onSecondaryContainer = AgroDarkText,
    tertiary = AgroSunYellow,
    onTertiary = AgroOnWarmYellow,
    tertiaryContainer = androidx.compose.ui.graphics.Color(0xFF4A3800),
    onTertiaryContainer = AgroWarmYellowContainer,
    background = AgroDarkBackground,
    onBackground = AgroDarkText,
    surface = AgroDarkSurface,
    onSurface = AgroDarkText,
    surfaceVariant = AgroDarkSurfaceVariant,
    onSurfaceVariant = androidx.compose.ui.graphics.Color(0xFFB7C7B9),
    outline = androidx.compose.ui.graphics.Color(0xFF435345),
    error = androidx.compose.ui.graphics.Color(0xFFEF9A9A),
    onError = androidx.compose.ui.graphics.Color(0xFF690005)
)

val AgroShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun AgroSathiTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) AgroDarkColorScheme else AgroLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AgroTypography,
        shapes = AgroShapes,
        content = content
    )
}

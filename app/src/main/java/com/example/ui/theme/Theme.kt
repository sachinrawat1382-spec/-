package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val DevbhoomiDarkColorScheme = darkColorScheme(
    primary = AlpinePineDark,
    onPrimary = AlpineOnPineDark,
    primaryContainer = AlpinePineContainerDark,
    onPrimaryContainer = AlpineOnPineContainerDark,
    secondary = LanternAmberDark,
    onSecondary = LanternOnAmberDark,
    secondaryContainer = LanternAmberContainerDark,
    onSecondaryContainer = LanternOnAmberContainerDark,
    tertiary = TerracottaGlowDark,
    onTertiary = TerracottaOnGlowDark,
    tertiaryContainer = TerracottaContainerDark,
    onTertiaryContainer = TerracottaOnContainerDark,
    background = TwilightBackground,
    onBackground = MistOnTwilight,
    surface = TwilightSurface,
    onSurface = MistOnTwilight,
    surfaceVariant = TwilightSurfaceVariant,
    onSurfaceVariant = MistMuted,
    outline = TwilightOutline,
    outlineVariant = TwilightOutlineVariant,
    error = ErrorCrimsonContainer,
    onError = ErrorOnContainer,
    errorContainer = ErrorCrimson,
    onErrorContainer = ErrorCrimsonContainer
)

private val DevbhoomiLightColorScheme = lightColorScheme(
    primary = PinePrimary,
    onPrimary = PineOnPrimary,
    primaryContainer = PinePrimaryContainer,
    onPrimaryContainer = PineOnPrimaryContainer,
    secondary = MarigoldSecondary,
    onSecondary = MarigoldOnSecondary,
    secondaryContainer = MarigoldSecondaryContainer,
    onSecondaryContainer = MarigoldOnSecondaryContainer,
    tertiary = AipanTertiary,
    onTertiary = AipanOnTertiary,
    tertiaryContainer = AipanTertiaryContainer,
    onTertiaryContainer = AipanOnTertiaryContainer,
    background = ParchmentBackground,
    onBackground = SlateOnBackground,
    surface = IvorySurface,
    onSurface = SlateOnBackground,
    surfaceVariant = StoneSurfaceVariant,
    onSurfaceVariant = MutedOnSurfaceVariant,
    outline = SandOutline,
    outlineVariant = SoftOutlineVariant,
    error = ErrorCrimson,
    onError = PineOnPrimary,
    errorContainer = ErrorCrimsonContainer,
    onErrorContainer = ErrorOnContainer
)

val DevbhoomiShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun DevbhoomiTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DevbhoomiDarkColorScheme else DevbhoomiLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = DevbhoomiTypography,
        shapes = DevbhoomiShapes,
        content = content
    )
}

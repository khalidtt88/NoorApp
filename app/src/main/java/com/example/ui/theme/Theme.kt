package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val NoorLightColorScheme = lightColorScheme(
    primary = EmeraldPrimary,
    onPrimary = Color.White,
    primaryContainer = EmeraldContainerLight,
    onPrimaryContainer = OnEmeraldContainerLight,
    secondary = GoldSecondary,
    onSecondary = Color.White,
    secondaryContainer = GoldSoftContainer,
    onSecondaryContainer = OnGoldContainerLight,
    tertiary = JadeTertiary,
    onTertiary = Color.White,
    tertiaryContainer = JadeContainerLight,
    onTertiaryContainer = OnJadeContainerLight,
    background = IvoryBackground,
    onBackground = WarmInk,
    surface = IvorySurface,
    onSurface = WarmInk,
    surfaceVariant = AlabasterSurfaceVariant,
    onSurfaceVariant = MutedSageText,
    outline = EmeraldOutline,
    outlineVariant = GoldHairline,
    error = ErrorCrimson,
    onError = Color.White
)

private val NoorDarkColorScheme = darkColorScheme(
    primary = DarkEmeraldPrimary,
    onPrimary = DarkOnEmeraldPrimary,
    primaryContainer = DarkEmeraldContainer,
    onPrimaryContainer = DarkOnEmeraldContainer,
    secondary = DarkGoldSecondary,
    onSecondary = DarkOnGoldSecondary,
    secondaryContainer = DarkGoldContainer,
    onSecondaryContainer = DarkOnGoldContainer,
    tertiary = DarkJadeTertiary,
    onTertiary = DarkOnEmeraldPrimary,
    tertiaryContainer = DarkJadeContainer,
    onTertiaryContainer = DarkOnEmeraldContainer,
    background = ObsidianBackground,
    onBackground = WarmParchmentText,
    surface = ObsidianSurface,
    onSurface = WarmParchmentText,
    surfaceVariant = ObsidianSurfaceElevated,
    onSurfaceVariant = SoftSageDarkText,
    outline = SoftSageDarkText.copy(alpha = 0.35f),
    outlineVariant = DarkGoldOutline,
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005)
)

@Composable
fun NoorTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) NoorDarkColorScheme else NoorLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = NoorTypography,
        shapes = NoorShapes,
        content = content
    )
}

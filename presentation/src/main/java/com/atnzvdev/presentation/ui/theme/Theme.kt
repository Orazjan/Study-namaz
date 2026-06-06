package com.atnzvdev.presentation.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = MintLightPrimaryAccent,
    onPrimary = Color.White,
    primaryContainer = MintLightSecondary,
    onPrimaryContainer = MintLightDarkText,

    secondary = MintLightSecondary,
    onSecondary = MintLightDarkText,

    tertiary = MintLightTertiary,
    onTertiary = MintLightDarkText,

    background = MintLightBg,
    onBackground = MintLightDarkText,

    surface = MintLightSurface,
    onSurface = MintLightDarkText
)

private val DarkColorScheme = darkColorScheme(
    primary = EmeraldDarkPrimary,
    onPrimary = SlateDarkBg,
    primaryContainer = EmeraldDarkSecondary,
    onPrimaryContainer = SlateDarkBg,

    secondary = EmeraldDarkSecondary,
    onSecondary = SlateDarkBg,

    tertiary = EmeraldDarkTertiary,
    onTertiary = SlateDarkBg,

    background = SlateDarkBg,
    onBackground = Color.White,

    surface = SlateDarkBg,
    onSurface = Color.White
)

@Composable
fun NamazhanaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
//        typography = Typography, // Убедись, что шрифты Outfit и Inter настроены в Typography.kt
        content = content
    )
}
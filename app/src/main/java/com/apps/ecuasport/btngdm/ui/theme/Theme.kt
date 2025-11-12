package com.apps.ecuasport.btngdm.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = YellowPrimary,
    secondary = YellowSecondary,
    tertiary = YellowLight,
    background = Black,
    surface = BlackLight,
    onPrimary = Black,
    onSecondary = Black,
    onTertiary = Black,
    onBackground = YellowPrimary,
    onSurface = YellowPrimary,
)

private val LightColorScheme = lightColorScheme(
    primary = YellowPrimary,
    secondary = YellowSecondary,
    tertiary = YellowLight,
    background = BlackLight,
    surface = BlackGray,
    onPrimary = Black,
    onSecondary = Black,
    onTertiary = Black,
    onBackground = YellowPrimary,
    onSurface = YellowPrimary,
)

@Composable
fun EcuaSportTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
package com.xsoin.babygrowth.core.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFF4E86F6),
    secondary = Color(0xFF77BCF2),
    tertiary = Color(0xFFAC6CF6)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFADC7FF),
    secondary = Color(0xFF5CB5E9),
    tertiary = Color(0xFFD8BFFF)
)

@Composable
fun GrowthTheme(
    useDarkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (useDarkTheme) DarkColors else LightColors

    MaterialTheme(
        colorScheme = colorScheme,
        typography = MaterialTheme.typography,
        content = content
    )
}

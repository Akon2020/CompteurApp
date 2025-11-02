package com.example.compteursimple.ui.theme

import androidx.compose.material3.Typography

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color


val AppBlue = Color(0xFF4A90E2)
val AppRed = Color(0xFFE94E77)
val AppGreen = Color(0xFF50E3C2)

private val LightColors = lightColorScheme(
    primary = AppBlue,
    secondary = AppGreen,
    error = AppRed
)

@Composable
fun CompteurTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = Typography(),
        content = content
    )
}

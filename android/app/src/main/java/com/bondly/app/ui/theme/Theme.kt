package com.bondly.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val BondlyColors = lightColorScheme(
    primary = Color(0xFFB44C65),
    secondary = Color(0xFF875A67),
    tertiary = Color(0xFF8D6E63),
    background = Color(0xFFFFF8F7),
)

@Composable
fun BondlyTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = BondlyColors, content = content)
}

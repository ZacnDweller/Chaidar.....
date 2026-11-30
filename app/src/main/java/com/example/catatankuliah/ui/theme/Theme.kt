package com.example.catatankuliah.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = Burgundy40,
    onPrimary = Color.White,
    secondary = Gold40,
    background = Color(0xFFF7F2F2),
    surface = Color.White,
    onBackground = Color(0xFF2F2325),
    onSurface = Color(0xFF2F2325)
)

@Composable
fun CatatanKuliahTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}

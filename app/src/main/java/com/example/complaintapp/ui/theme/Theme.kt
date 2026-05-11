package com.example.complaintapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val navyDark = Color(0xFF1a1a2e)
private val navyLight = Color(0xFF16213e)
private val bgLight = Color(0xFff6f7fb)
private val bgWhite = Color(0xFFffffff)
private val textPrimary = Color(0xFF1e293b)
private val textSecondary = Color(0xFF64748b)
private val accentBlue = Color(0xFF4a6fa5)

private val ColorScheme = lightColorScheme(
    primary = navyDark,
    onPrimary = Color.White,
    secondary = accentBlue,
    onSecondary = Color.White,
    background = bgLight,
    surface = bgWhite,
    onSurface = textPrimary,
    outline = Color(0xFFe2e8f0)
)

@Composable
fun ComplaintAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ColorScheme,
        typography = Typography,
        content = content
    )
}

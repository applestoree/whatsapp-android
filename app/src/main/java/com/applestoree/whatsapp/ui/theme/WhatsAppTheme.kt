package com.applestoree.whatsapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Green = Color(0xFF087F5B)
private val LightScheme = lightColorScheme(
    primary = Green,
    onPrimary = Color.White,
    secondary = Color(0xFF3A8D73),
    background = Color(0xFFF6F8F7),
    surface = Color.White,
    onSurface = Color(0xFF17211D),
    onBackground = Color(0xFF17211D)
)
private val DarkScheme = darkColorScheme(
    primary = Color(0xFF67D6AE),
    secondary = Color(0xFF8CCDB5)
)

@Composable
fun WhatsAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightScheme,
        typography = MaterialTheme.typography,
        content = content
    )
}

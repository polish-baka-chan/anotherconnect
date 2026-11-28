package com.anotherconnect.ui.theme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
private val DarkColors = darkColorScheme(primary = Color(0xFFD0BCFF))
@Composable
fun AnotherConnectTheme(content: @Composable () -> Unit) { MaterialTheme(colorScheme = DarkColors, content = content) }

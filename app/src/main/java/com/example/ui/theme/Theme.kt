package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DuelMindColorScheme = darkColorScheme(
  primary = DuelMindCyan,
  secondary = DuelMindAmber,
  tertiary = DuelMindEmerald,
  background = DuelMindBg,
  surface = DuelMindSurface,
  onPrimary = DuelMindBg,
  onSecondary = DuelMindBg,
  onBackground = DuelMindText,
  onSurface = DuelMindText
)

@Composable
fun MyApplicationTheme(content: @Composable () -> Unit) {
  MaterialTheme(
    colorScheme = DuelMindColorScheme,
    typography = Typography,
    content = content
  )
}

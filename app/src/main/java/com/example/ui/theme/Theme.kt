package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme =
  darkColorScheme(
    primary = GovindaRedDark,
    secondary = GovindaGoldDark,
    tertiary = GovindaSaffronDark,
    background = GovindaBgDark,
    surface = GovindaSurfaceDark,
    onPrimary = Color.White,
    onSecondary = Color(0xFF2C1E11),
    onTertiary = Color(0xFF2C1E11),
    onBackground = Color(0xFFE1E3DE),
    onSurface = Color(0xFFE1E3DE)
  )

private val LightColorScheme =
  lightColorScheme(
    primary = GovindaRed,
    secondary = GovindaGold,
    tertiary = GovindaSaffron,
    background = GovindaCreamBg,
    surface = GovindaSandSurface,
    onPrimary = Color.White,
    onSecondary = Color(0xFF2B201A),
    onTertiary = Color.White,
    onBackground = GovindaDarkText,
    onSurface = GovindaDarkText
  )

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  // Disable dynamic color by default to preserve the rich earthy agricultural branding
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme =
    when {
      dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
        val context = LocalContext.current
        if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
      }

      darkTheme -> DarkColorScheme
      else -> LightColorScheme
    }

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}

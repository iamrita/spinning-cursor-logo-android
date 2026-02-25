package com.cursor.spinninglogo.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val CursorColorScheme = darkColorScheme(
    primary = Color(0xFFF54E00),
    secondary = Color(0xFFF54E00),
    tertiary = Color(0xFFF54E00),
    background = Color(0xFF0A6E2D),
    surface = Color(0xFF1B1913),
    onPrimary = Color(0xFFEDECEC),
    onSecondary = Color(0xFFEDECEC),
    onTertiary = Color(0xFFEDECEC),
    onBackground = Color(0xFFEDECEC),
    onSurface = Color(0xFFEDECEC)
)

@Composable
fun SpinningCursorLogoTheme(
    content: @Composable () -> Unit
) {
    val colorScheme = CursorColorScheme
    val view = LocalView.current
    
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            window.navigationBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}

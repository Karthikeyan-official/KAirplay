package io.github.jqssun.airplay.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val AirPlayDarkColors: ColorScheme = darkColorScheme(
    primary = Color(0xFF71D7FF),
    onPrimary = Color(0xFF002534),
    secondary = Color(0xFFA5B8FF),
    onSecondary = Color(0xFF1B2552),
    tertiary = Color(0xFFB6F2D8),
    background = Color(0xFF070B14),
    onBackground = Color(0xFFE5ECFF),
    surface = Color(0xFF0F1628),
    onSurface = Color(0xFFE5ECFF),
    surfaceVariant = Color(0xFF17213A),
    onSurfaceVariant = Color(0xFFC8D4F5),
    error = Color(0xFFFF8A9D)
)

@Composable
fun AirPlayTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    useDynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        useDynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val ctx = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(ctx) else dynamicLightColorScheme(ctx)
        }
        darkTheme -> AirPlayDarkColors
        else -> lightColorScheme()
    }

    MaterialTheme(colorScheme = colorScheme, content = content)
}

package ng.fitech.app.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val FitechNavy = Color(0xFF0B2545)
val FitechBlue = Color(0xFF1366D6)

private val Light = lightColorScheme(
    primary = FitechBlue,
    onPrimary = Color.White,
    secondary = FitechNavy,
    primaryContainer = Color(0xFFD9E6FB),
    onPrimaryContainer = FitechNavy,
    background = Color(0xFFF7F9FC),
    surface = Color.White
)

private val Dark = darkColorScheme(
    primary = Color(0xFF8AB4F8),
    onPrimary = FitechNavy,
    secondary = Color(0xFFB7C9E8),
    primaryContainer = Color(0xFF123B73),
    onPrimaryContainer = Color(0xFFD9E6FB),
    background = Color(0xFF0A1424),
    surface = Color(0xFF0F1D33)
)

@Composable
fun FitechTheme(dark: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = if (dark) Dark else Light, content = content)
}

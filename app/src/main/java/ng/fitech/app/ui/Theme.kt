package ng.fitech.app.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import ng.fitech.app.R

// Brand colours taken from the Fitech logo (indigo -> blue -> green gradient)
val FitechIndigo = Color(0xFF2A3586)
val FitechBlue = Color(0xFF1F5FA0)
val FitechGreen = Color(0xFF2F8F5B)

val FitechGradient = Brush.horizontalGradient(listOf(FitechIndigo, FitechBlue, FitechGreen))

private val Light = lightColorScheme(
    primary = FitechBlue,
    onPrimary = Color.White,
    secondary = FitechGreen,
    onSecondary = Color.White,
    tertiary = FitechIndigo,
    primaryContainer = Color(0xFFDCE8F7),
    onPrimaryContainer = FitechIndigo,
    background = Color(0xFFF6F9FC),
    surface = Color.White
)

private val Dark = darkColorScheme(
    primary = Color(0xFF8FB8E8),
    onPrimary = Color(0xFF0C1B3A),
    secondary = Color(0xFF7FD0A3),
    onSecondary = Color(0xFF06281A),
    tertiary = Color(0xFFA9B4F0),
    primaryContainer = Color(0xFF1B3F6B),
    onPrimaryContainer = Color(0xFFDCE8F7),
    background = Color(0xFF0A1424),
    surface = Color(0xFF0F1D33)
)

@Composable
fun FitechTheme(dark: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = if (dark) Dark else Light, content = content)
}

/** The Fitech logo on a white circle, so it looks right in light and dark mode. */
@Composable
fun FitechLogo(size: Dp, modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(R.drawable.fitech_logo),
        contentDescription = "Fitech Nig Ltd logo",
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(Color.White)
            .padding(size * 0.04f)
    )
}

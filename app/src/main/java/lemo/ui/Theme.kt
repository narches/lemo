package lemo.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = GreenPrimary,
    onPrimary = TextWhite,
    background = TextWhite,
    onBackground = TextBlack
)

private val DarkColors = darkColorScheme(
    primary = GreenDark,
    onPrimary = TextWhite,
    background = TextBlack,
    onBackground = TextWhite
)

@Composable
fun LemoTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}

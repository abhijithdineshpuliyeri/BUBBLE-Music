package com.example.musify.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val BubbleLightColorScheme = lightColorScheme(
    primary = YellowWarm,
    onPrimary = AlmostBlack,
    primaryContainer = YellowLightLemon,
    onPrimaryContainer = AlmostBlack,
    secondary = YellowGolden,
    onSecondary = AlmostBlack,
    secondaryContainer = YellowSoftPastel,
    onSecondaryContainer = AlmostBlack,
    tertiary = YellowAccent,
    onTertiary = PureWhite,
    background = BgGradientStart,
    onBackground = AlmostBlack,
    surface = PureWhite,
    onSurface = AlmostBlack,
    surfaceVariant = TranslucentYellowBg,
    onSurfaceVariant = DarkGrey,
    outline = SoftBorderGrey
)

@Composable
fun BubbleMusicTheme(
    content: @Composable () -> Unit
) {
    val colorScheme = BubbleLightColorScheme
    val view = LocalView.current

    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = BgGradientStart.toArgb()
            window.navigationBarColor = BgGradientStart.toArgb()
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = true
                isAppearanceLightNavigationBars = true
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
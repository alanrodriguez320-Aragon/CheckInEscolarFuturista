package com.alansanchez.checkinescolar.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color

private val LightAppleScheme = lightColorScheme(
    primary = NeonCyan,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE6F2FF),
    onPrimaryContainer = TextPrimary,
    secondary = ElectricBlue,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFEDEBFF),
    onSecondaryContainer = TextPrimary,
    tertiary = AttendanceGreen,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFE8F8EE),
    onTertiaryContainer = TextPrimary,
    background = Midnight,
    onBackground = TextPrimary,
    surface = Panel,
    onSurface = TextPrimary,
    surfaceVariant = PanelHigh,
    onSurfaceVariant = TextMuted,
    error = AbsenceRed,
    onError = Color.White,
    outline = Color(0xFFD9DEE8)
)

@Composable
fun CheckInEscolarTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightAppleScheme,
        typography = AppTypography,
        content = {
            CompositionLocalProvider(LocalContentColor provides TextPrimary) {
                content()
            }
        }
    )
}

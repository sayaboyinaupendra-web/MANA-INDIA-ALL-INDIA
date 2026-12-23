package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import com.example.data.AppLanguage

private val ManaIndiaLightColorScheme = lightColorScheme(
    primary = GodavariTeal,
    onPrimary = Color.White,
    primaryContainer = GodavariTealContainer,
    onPrimaryContainer = OnGodavariTealContainer,
    secondary = TurmericGold,
    onSecondary = Color.White,
    secondaryContainer = TurmericGoldContainer,
    onSecondaryContainer = OnTurmericGoldContainer,
    tertiary = RiverSage,
    onTertiary = Color.White,
    tertiaryContainer = RiverSageContainer,
    onTertiaryContainer = OnRiverSageContainer,
    background = IvoryBackground,
    onBackground = DeepInk,
    surface = IvorySurface,
    onSurface = DeepInk,
    surfaceVariant = IvorySurfaceVariant,
    onSurfaceVariant = MutedInk,
    surfaceContainerLowest = IvorySurface,
    surfaceContainerLow = IvorySurfaceContainerLow,
    surfaceContainer = IvorySurfaceVariant,
    surfaceContainerHigh = IvorySurfaceContainerHigh,
    surfaceContainerHighest = WarmOutlineVariant,
    outline = WarmOutline,
    outlineVariant = WarmOutlineVariant,
    error = TerracottaError,
    onError = Color.White,
    errorContainer = TerracottaErrorContainer,
    onErrorContainer = OnTerracottaErrorContainer
)

private val ManaIndiaDarkColorScheme = darkColorScheme(
    primary = DarkPrimary,
    onPrimary = DarkOnPrimary,
    primaryContainer = DarkPrimaryContainer,
    onPrimaryContainer = DarkOnPrimaryContainer,
    secondary = DarkSecondary,
    onSecondary = DarkOnSecondary,
    secondaryContainer = DarkSecondaryContainer,
    onSecondaryContainer = DarkOnSecondaryContainer,
    tertiary = DarkTertiary,
    onTertiary = DarkOnTertiary,
    tertiaryContainer = DarkTertiaryContainer,
    onTertiaryContainer = DarkOnTertiaryContainer,
    background = DarkBackground,
    onBackground = DarkInk,
    surface = DarkSurface,
    onSurface = DarkInk,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkMutedInk,
    surfaceContainerLowest = DarkBackground,
    surfaceContainerLow = DarkSurfaceContainerLow,
    surfaceContainer = DarkSurface,
    surfaceContainerHigh = DarkSurfaceContainerHigh,
    surfaceContainerHighest = DarkSurfaceVariant,
    outline = DarkOutline,
    outlineVariant = DarkOutlineVariant,
    error = DarkError,
    onError = Color(0xFF601410),
    errorContainer = DarkErrorContainer,
    onErrorContainer = DarkOnErrorContainer
)

val ManaIndiaShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun ManaIndiaHubTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    language: AppLanguage = AppLanguage.TELUGU,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) ManaIndiaDarkColorScheme else ManaIndiaLightColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                val controller = WindowCompat.getInsetsController(window, view)
                controller.isAppearanceLightStatusBars = !darkTheme
                controller.isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = appTypographyFor(language),
        shapes = ManaIndiaShapes,
        content = content
    )
}

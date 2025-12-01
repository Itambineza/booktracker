// com.rine044.rine16book.ui.theme/Rine16BookTheme.kt (Corrected)

package com.rine044.rine16book.ui.theme // <-- This line establishes the current package

//import android.app.Activity
//import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
//import androidx.compose.material3.dynamicDarkColorScheme
//import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
//import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
    primary = PrimaryBrandPurple, // <-- Use the new brand color
    secondary = PurpleGrey40,
    tertiary = Pink40,
    background = AppBackground,   // <-- Set the background color
    surface = AppBackground       // <-- Set the surface color
    /* Other default colors to override */
)

@Composable
fun Rine16BookTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
//    dynamicColor: Boolean = false, // <-- Set to false to use your custom palette
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        // ... (dynamic color logic remains but won't run if dynamicColor=false)
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography, // Assumes you have this file
        content = content
    )
}
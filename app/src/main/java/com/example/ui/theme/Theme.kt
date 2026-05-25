package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

// Esquema de color oscuro refinado con verdes suaves y fondos oscuros elegantes
private val DarkColorScheme = darkColorScheme(
    primary = MintPrimary,
    onPrimary = Color(0xFF022C22),
    primaryContainer = Color(0xFF065F46),
    onPrimaryContainer = Color(0xFFD1FAE5),
    secondary = MintPrimary,
    onSecondary = Color(0xFF042F1A),
    background = Color(0xFF0F172A), // Azul pizarra oscuro
    onBackground = Color(0xFFF9FAFB),
    surface = Color(0xFF1E293B),
    onSurface = Color(0xFFF9FAFB),
    surfaceVariant = Color(0xFF334155),
    onSurfaceVariant = Color(0xFFCBD5E1),
    outline = Color(0xFF475569),
    error = ErrorRed,
    onError = Color.White,
    errorContainer = Color(0xFF7F1D1D),
    onErrorContainer = Color(0xFFFECACA)
)

// Esquema de color claro minimalista verde y blanco (Identidad de MiGasto)
private val LightColorScheme = lightColorScheme(
    primary = MintPrimary,
    onPrimary = Color.White,
    primaryContainer = MintLightContainer,
    onPrimaryContainer = OnMintContainer,
    secondary = MintDarkActive,
    onSecondary = Color.White,
    background = MintBackground,
    onBackground = SlateDarkText,
    surface = MintSurface,
    onSurface = SlateDarkText,
    surfaceVariant = MintLightContainer,
    onSurfaceVariant = OnMintContainer,
    outline = SlateBorder,
    error = ErrorRed,
    onError = Color.White,
    errorContainer = ErrorLightContainer,
    onErrorContainer = OnErrorRed
)

/**
 * Tema principal de MiGasto que empaqueta tipografía y esquema de colores adaptados.
 */
@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

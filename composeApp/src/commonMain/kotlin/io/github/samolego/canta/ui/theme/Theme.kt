package io.github.samolego.canta.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

@Composable
fun CantaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        // 小安清理: always use the static emerald scheme instead of
        // Material You dynamic color, so the brand color stays emerald.
        colorScheme = if (darkTheme) StaticDarkColorScheme else StaticLightColorScheme,
        typography = Typography,
        content = content
    )
}

package io.github.samolego.canta.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// Light palette — 小安清理 emerald (variable names kept from upstream Canta)
private val CantaRed40 = Color(0xFF0B7A55)
private val CantaRedContainer90 = Color(0xFFB9F0D8)
private val CantaRedOnContainer10 = Color(0xFF00311F)
private val CantaRose40 = Color(0xFF3E6B57)
private val CantaRoseContainer90 = Color(0xFFD2E9DC)
private val CantaRoseOnContainer10 = Color(0xFF0C2016)
private val CantaGold40 = Color(0xFF8A6D00)
private val CantaGoldContainer90 = Color(0xFFFFE58A)
private val CantaGoldOnContainer10 = Color(0xFF241B00)
private val CantaLightSurface = Color(0xFFF5FBF7)
private val CantaLightOnSurface = Color(0xFF122019)

// Dark palette
private val CantaRed80 = Color(0xFF6FE3B4)
private val CantaOnRed20 = Color(0xFF003824)
private val CantaRedContainer30 = Color(0xFF005C3D)
private val CantaRose80 = Color(0xFFA9D3BC)
private val CantaOnRose20 = Color(0xFF173527)
private val CantaRoseContainer30 = Color(0xFF2C4A3A)
private val CantaGold80 = Color(0xFFE8C95A)
private val CantaOnGold20 = Color(0xFF3A2E00)
private val CantaGoldContainer30 = Color(0xFF574500)
private val CantaDarkSurface = Color(0xFF0E1712)
private val CantaDarkOnSurface = Color(0xFFDDEBE2)

internal val StaticDarkColorScheme = darkColorScheme(
    primary = CantaRed80,
    onPrimary = CantaOnRed20,
    primaryContainer = CantaRedContainer30,
    onPrimaryContainer = CantaRedContainer90,
    secondary = CantaRose80,
    onSecondary = CantaOnRose20,
    secondaryContainer = CantaRoseContainer30,
    onSecondaryContainer = CantaRoseContainer90,
    tertiary = CantaGold80,
    onTertiary = CantaOnGold20,
    tertiaryContainer = CantaGoldContainer30,
    onTertiaryContainer = CantaGoldContainer90,
    background = CantaDarkSurface,
    onBackground = CantaDarkOnSurface,
    surface = CantaDarkSurface,
    onSurface = CantaDarkOnSurface,
)

internal val StaticLightColorScheme = lightColorScheme(
    primary = CantaRed40,
    onPrimary = Color.White,
    primaryContainer = CantaRedContainer90,
    onPrimaryContainer = CantaRedOnContainer10,
    secondary = CantaRose40,
    onSecondary = Color.White,
    secondaryContainer = CantaRoseContainer90,
    onSecondaryContainer = CantaRoseOnContainer10,
    tertiary = CantaGold40,
    onTertiary = Color.White,
    tertiaryContainer = CantaGoldContainer90,
    onTertiaryContainer = CantaGoldOnContainer10,
    background = CantaLightSurface,
    onBackground = CantaLightOnSurface,
    surface = CantaLightSurface,
    onSurface = CantaLightOnSurface,
)

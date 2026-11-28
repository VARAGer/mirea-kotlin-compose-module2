package ru.mirea.module3.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import ru.mirea.module3.R

private val manrope = FontFamily(Font(R.font.manrope))
private val defaults = Typography()

internal val moduleTypography = Typography(
    displayLarge = defaults.displayLarge.copy(fontFamily = manrope),
    displayMedium = defaults.displayMedium.copy(fontFamily = manrope),
    displaySmall = defaults.displaySmall.copy(fontFamily = manrope),
    headlineLarge = defaults.headlineLarge.copy(fontFamily = manrope),
    headlineMedium = defaults.headlineMedium.copy(fontFamily = manrope),
    headlineSmall = defaults.headlineSmall.copy(fontFamily = manrope),
    titleLarge = defaults.titleLarge.copy(fontFamily = manrope),
    titleMedium = defaults.titleMedium.copy(fontFamily = manrope),
    titleSmall = defaults.titleSmall.copy(fontFamily = manrope),
    bodyLarge = defaults.bodyLarge.copy(fontFamily = manrope),
    bodyMedium = defaults.bodyMedium.copy(fontFamily = manrope),
    bodySmall = defaults.bodySmall.copy(fontFamily = manrope),
    labelLarge = defaults.labelLarge.copy(fontFamily = manrope),
    labelMedium = defaults.labelMedium.copy(fontFamily = manrope),
    labelSmall = defaults.labelSmall.copy(fontFamily = manrope)
)

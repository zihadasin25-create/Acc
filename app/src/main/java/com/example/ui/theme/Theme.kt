package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Immutable
data class LedgerExtendedColors(
    val warningBg: Color,
    val warningBorder: Color,
    val warningText: Color,
    val successBg: Color,
    val successBorder: Color,
    val debitInk: Color,
    val creditInk: Color,
    val tableHeaderBg: Color,
    val tableHeaderInk: Color,
    val tableAltRow: Color,
    val highlightRow: Color,
    val ledgerRule: Color,
    val brassAccent: Color
)

private val LightExtendedColors = LedgerExtendedColors(
    warningBg = LightWarningBg,
    warningBorder = LightWarningBorder,
    warningText = LightWarningText,
    successBg = LightSuccessBg,
    successBorder = LightSuccessBorder,
    debitInk = LightDebitInk,
    creditInk = LightCreditInk,
    tableHeaderBg = LightTableHeaderBg,
    tableHeaderInk = LightTableHeaderInk,
    tableAltRow = LightTableAltRow,
    highlightRow = LightHighlightRow,
    ledgerRule = LightLedgerRule,
    brassAccent = BrassTertiary
)

private val DarkExtendedColors = LedgerExtendedColors(
    warningBg = DarkWarningBg,
    warningBorder = DarkWarningBorder,
    warningText = DarkWarningText,
    successBg = DarkSuccessBg,
    successBorder = DarkSuccessBorder,
    debitInk = DarkDebitInk,
    creditInk = DarkCreditInk,
    tableHeaderBg = DarkTableHeaderBg,
    tableHeaderInk = DarkTableHeaderInk,
    tableAltRow = DarkTableAltRow,
    highlightRow = DarkHighlightRow,
    ledgerRule = DarkLedgerRule,
    brassAccent = WarmBrassTertiary
)

val LocalLedgerColors = staticCompositionLocalOf { LightExtendedColors }

private val LightColorScheme = lightColorScheme(
    primary = NavyPrimary,
    onPrimary = Color.White,
    primaryContainer = NavyContainer,
    onPrimaryContainer = OnNavyContainer,
    secondary = EmeraldSecondary,
    onSecondary = Color.White,
    secondaryContainer = EmeraldContainer,
    onSecondaryContainer = OnEmeraldContainer,
    tertiary = BrassTertiary,
    onTertiary = Color.White,
    tertiaryContainer = BrassContainer,
    onTertiaryContainer = OnBrassContainer,
    background = LedgerPaperBackground,
    onBackground = InkPrimary,
    surface = CrispIvorySurface,
    onSurface = InkPrimary,
    surfaceVariant = ParchmentVariant,
    onSurfaceVariant = InkMuted,
    outline = LedgerOutline,
    outlineVariant = LedgerOutlineVariant,
    error = CrimsonError,
    onError = Color.White,
    errorContainer = CrimsonContainer,
    onErrorContainer = OnCrimsonContainer
)

private val DarkColorScheme = darkColorScheme(
    primary = SkyNavyPrimary,
    onPrimary = OnSkyNavy,
    primaryContainer = SkyNavyContainer,
    onPrimaryContainer = OnSkyNavyContainer,
    secondary = MintTealSecondary,
    onSecondary = OnMintTeal,
    secondaryContainer = MintTealContainer,
    onSecondaryContainer = OnMintTealContainer,
    tertiary = WarmBrassTertiary,
    onTertiary = OnWarmBrass,
    tertiaryContainer = WarmBrassContainer,
    onTertiaryContainer = OnWarmBrassContainer,
    background = MidnightBackground,
    onBackground = CreamInk,
    surface = MidnightSurface,
    onSurface = CreamInk,
    surfaceVariant = MidnightSurfaceVariant,
    onSurfaceVariant = CreamMutedInk,
    outline = MidnightOutline,
    outlineVariant = MidnightOutlineVariant,
    error = DarkCrimsonError,
    onError = Color(0xFF4C0D0E),
    errorContainer = DarkCrimsonContainer,
    onErrorContainer = OnDarkCrimsonContainer
)

val LedgerShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(22.dp)
)

@Composable
fun LedgerCh4Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors
    CompositionLocalProvider(LocalLedgerColors provides extendedColors) {
        MaterialTheme(
            colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
            typography = AppTypography,
            shapes = LedgerShapes,
            content = content
        )
    }
}

object LedgerTheme {
    val extended: LedgerExtendedColors
        @Composable get() = LocalLedgerColors.current
}

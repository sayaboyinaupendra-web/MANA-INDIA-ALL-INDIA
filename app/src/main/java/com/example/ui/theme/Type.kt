package com.example.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.AppLanguage

// Single Font entry per family avoids duplicate font-table allocations
val OutfitFontFamily = FontFamily(Font(R.font.outfit))
val PlusJakartaSansFontFamily = FontFamily(Font(R.font.plus_jakarta_sans))
val NotoSansTeluguFontFamily = FontFamily(Font(R.font.noto_sans_telugu))

private fun buildTypography(
    display: FontFamily,
    body: FontFamily,
    lineHeightBoost: Float
): Typography = Typography(
    displaySmall = TextStyle(
        fontFamily = display,
        fontWeight = FontWeight.Bold,
        fontSize = 30.sp,
        lineHeight = (38 * lineHeightBoost).sp,
        letterSpacing = (-0.5).sp
    ),
    headlineLarge = TextStyle(
        fontFamily = display,
        fontWeight = FontWeight.Bold,
        fontSize = 26.sp,
        lineHeight = (33 * lineHeightBoost).sp,
        letterSpacing = (-0.3).sp
    ),
    headlineMedium = TextStyle(
        fontFamily = display,
        fontWeight = FontWeight.SemiBold,
        fontSize = 22.sp,
        lineHeight = (29 * lineHeightBoost).sp,
        letterSpacing = (-0.2).sp
    ),
    headlineSmall = TextStyle(
        fontFamily = display,
        fontWeight = FontWeight.SemiBold,
        fontSize = 19.sp,
        lineHeight = (26 * lineHeightBoost).sp
    ),
    titleLarge = TextStyle(
        fontFamily = display,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
        lineHeight = (24 * lineHeightBoost).sp
    ),
    titleMedium = TextStyle(
        fontFamily = body,
        fontWeight = FontWeight.SemiBold,
        fontSize = 15.sp,
        lineHeight = (21 * lineHeightBoost).sp,
        letterSpacing = 0.05.sp
    ),
    titleSmall = TextStyle(
        fontFamily = body,
        fontWeight = FontWeight.SemiBold,
        fontSize = 13.sp,
        lineHeight = (18 * lineHeightBoost).sp,
        letterSpacing = 0.1.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = body,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = (22 * lineHeightBoost).sp
    ),
    bodyMedium = TextStyle(
        fontFamily = body,
        fontWeight = FontWeight.Normal,
        fontSize = 13.sp,
        lineHeight = (19 * lineHeightBoost).sp
    ),
    bodySmall = TextStyle(
        fontFamily = body,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = (16 * lineHeightBoost).sp
    ),
    labelLarge = TextStyle(
        fontFamily = body,
        fontWeight = FontWeight.SemiBold,
        fontSize = 13.sp,
        lineHeight = (18 * lineHeightBoost).sp,
        letterSpacing = 0.1.sp
    ),
    labelMedium = TextStyle(
        fontFamily = body,
        fontWeight = FontWeight.Medium,
        fontSize = 11.5.sp,
        lineHeight = (15 * lineHeightBoost).sp,
        letterSpacing = 0.2.sp
    ),
    labelSmall = TextStyle(
        fontFamily = body,
        fontWeight = FontWeight.Medium,
        fontSize = 10.5.sp,
        lineHeight = (14 * lineHeightBoost).sp,
        letterSpacing = 0.25.sp
    )
)

// Cached singleton Typography instances — zero allocation during recompositions
private val TeluguTypography: Typography = buildTypography(
    display = NotoSansTeluguFontFamily,
    body = NotoSansTeluguFontFamily,
    lineHeightBoost = 1.12f
)

private val LatinTypography: Typography = buildTypography(
    display = OutfitFontFamily,
    body = PlusJakartaSansFontFamily,
    lineHeightBoost = 1.0f
)

private val IndicSystemTypography: Typography = buildTypography(
    display = FontFamily.Default,
    body = FontFamily.Default,
    lineHeightBoost = 1.12f
)

fun appTypographyFor(language: AppLanguage): Typography = when (language) {
    AppLanguage.TELUGU -> TeluguTypography
    AppLanguage.ENGLISH -> LatinTypography
    else -> IndicSystemTypography
}

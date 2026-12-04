package com.walsoup.linen

import androidx.compose.material3.Typography
import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * Type voice for one dialect. Families are the app's choice.
 * The scale is the family rule: one display, one body, monospace for every number.
 */
@Immutable
data class LinenTypography(
    val displayFamily: FontFamily,
    val bodyFamily: FontFamily,
    val monoFamily: FontFamily,
    val display: TextStyle,
    val headline: TextStyle,
    val title: TextStyle,
    val body: TextStyle,
    val bodySecondary: TextStyle,
    val caption: TextStyle,
    val overline: TextStyle,
    val label: TextStyle,
    val monoHero: TextStyle,
    val monoDock: TextStyle,
    val monoSmall: TextStyle,
    val monoDense: TextStyle,
    val monoTiny: TextStyle,
)

fun linenTypography(
    displayFamily: FontFamily = FontFamily.Default,
    bodyFamily: FontFamily = FontFamily.Default,
    monoFamily: FontFamily = FontFamily.Monospace,
    displayWeight: FontWeight = FontWeight.SemiBold,
): LinenTypography {
    val sans = bodyFamily
    val display = displayFamily
    val mono = monoFamily
    return LinenTypography(
        displayFamily = display,
        bodyFamily = sans,
        monoFamily = mono,
        display = TextStyle(fontFamily = display, fontWeight = displayWeight, fontSize = 44.sp, lineHeight = 46.sp, letterSpacing = (-2).sp),
        headline = TextStyle(fontFamily = display, fontWeight = displayWeight, fontSize = 34.sp, lineHeight = 38.sp, letterSpacing = (-1.2).sp),
        title = TextStyle(fontFamily = sans, fontWeight = FontWeight.SemiBold, fontSize = 19.sp, lineHeight = 24.sp, letterSpacing = (-0.4).sp),
        body = TextStyle(fontFamily = sans, fontWeight = FontWeight.Normal, fontSize = 15.sp, lineHeight = 21.sp),
        bodySecondary = TextStyle(fontFamily = sans, fontWeight = FontWeight.Normal, fontSize = 14.sp, lineHeight = 20.sp),
        caption = TextStyle(fontFamily = sans, fontWeight = FontWeight.Normal, fontSize = 12.sp, lineHeight = 16.sp),
        overline = TextStyle(fontFamily = sans, fontWeight = FontWeight.Medium, fontSize = 12.sp, lineHeight = 16.sp, letterSpacing = 0.8.sp),
        label = TextStyle(fontFamily = sans, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, lineHeight = 18.sp),
        monoHero = TextStyle(fontFamily = mono, fontWeight = FontWeight.SemiBold, fontSize = 54.sp, lineHeight = 60.sp, letterSpacing = (-1).sp, fontFeatureSettings = "tnum"),
        monoDock = TextStyle(fontFamily = mono, fontWeight = FontWeight.SemiBold, fontSize = 17.sp, lineHeight = 22.sp, fontFeatureSettings = "tnum"),
        monoSmall = TextStyle(fontFamily = mono, fontWeight = FontWeight.Medium, fontSize = 13.sp, lineHeight = 18.sp, fontFeatureSettings = "tnum"),
        monoDense = TextStyle(fontFamily = mono, fontWeight = FontWeight.Medium, fontSize = 11.sp, lineHeight = 14.sp, fontFeatureSettings = "tnum"),
        monoTiny = TextStyle(fontFamily = mono, fontWeight = FontWeight.Medium, fontSize = 12.sp, lineHeight = 16.sp, fontFeatureSettings = "tnum"),
    )
}

internal fun materialTypography(type: LinenTypography) = Typography(
    titleLarge = type.title,
    bodyLarge = type.body,
    bodyMedium = type.bodySecondary,
    bodySmall = type.caption,
    labelLarge = type.label,
)

package com.walsoup.linen.overlay

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import com.walsoup.linen.LinenColorScheme
import com.walsoup.linen.LinenDialect
import com.walsoup.linen.LinenDimens

/**
 * Plain Android colors and metrics for a classic View overlay.
 * Derived from a [LinenDialect] so a HUD does not keep a second copy of the hex values.
 */
data class LinenOverlayPalette(
    val ground: Int,
    val surface: Int,
    val surfaceMuted: Int,
    val hairline: Int,
    val ink: Int,
    val inkMuted: Int,
    val inkSubtle: Int,
    val accent: Int,
    val onAccent: Int,
    val accentMuted: Int,
    val accentContainer: Int,
    val danger: Int,
    val onDanger: Int,
    val positive: Int,
    val onPositive: Int,
    val scrim: Int,
    /** Accent mixed toward black, for a pressed View that cannot use ripple. */
    val accentPressed: Int,
    val isDark: Boolean,
    val screenMarginDp: Float,
    val hairlineDp: Float,
    val touchTargetDp: Float,
    val rowMinHeightDp: Float,
    val radiusSmallDp: Float,
    val radiusMediumDp: Float,
    val radiusLargeDp: Float,
    val radiusPillDp: Float,
    val bodySp: Float,
    val captionSp: Float,
    val labelSp: Float,
    val overlineSp: Float,
    val monoSp: Float,
)

data class LinenOverlayPalettes(
    val light: LinenOverlayPalette,
    val dark: LinenOverlayPalette,
)

/** Both light and dark View palettes, plus the dialect's dp/sp metrics. */
fun LinenDialect.toOverlayPalette(): LinenOverlayPalettes = LinenOverlayPalettes(
    light = lightColors.toOverlay(this, dark = false),
    dark = darkColors.toOverlay(this, dark = true),
)

private fun LinenColorScheme.toOverlay(dialect: LinenDialect, dark: Boolean): LinenOverlayPalette {
    val type = dialect.typography
    val shapes = dialect.shapes
    return LinenOverlayPalette(
        ground = ground.toArgb(),
        surface = surface.toArgb(),
        surfaceMuted = surfaceMuted.toArgb(),
        hairline = hairline.toArgb(),
        ink = ink.toArgb(),
        inkMuted = inkMuted.toArgb(),
        inkSubtle = inkSubtle.toArgb(),
        accent = accent.toArgb(),
        onAccent = onAccent.toArgb(),
        accentMuted = accentMuted.toArgb(),
        accentContainer = accentContainer.toArgb(),
        danger = danger.toArgb(),
        onDanger = onDanger.toArgb(),
        positive = positive.toArgb(),
        onPositive = onPositive.toArgb(),
        scrim = scrim.toArgb(),
        accentPressed = accent.darken(0.82f).toArgb(),
        isDark = dark,
        screenMarginDp = LinenDimens.ScreenMargin.value,
        hairlineDp = LinenDimens.Hairline.value,
        touchTargetDp = LinenDimens.TouchTarget.value,
        rowMinHeightDp = LinenDimens.RowMinHeight.value,
        radiusSmallDp = shapes.small.value,
        radiusMediumDp = shapes.medium.value,
        radiusLargeDp = shapes.large.value,
        radiusPillDp = shapes.pill.value,
        bodySp = type.body.fontSize.value,
        captionSp = type.caption.fontSize.value,
        labelSp = type.label.fontSize.value,
        overlineSp = type.overline.fontSize.value,
        monoSp = type.monoSmall.fontSize.value,
    )
}

private fun Color.darken(scale: Float) = Color(
    red = red * scale,
    green = green * scale,
    blue = blue * scale,
    alpha = alpha,
)

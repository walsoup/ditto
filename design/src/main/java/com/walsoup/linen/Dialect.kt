package com.walsoup.linen

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp

/**
 * One app's skin. Colors, type voice, and corner scale only.
 * Widget behavior stays on the components. Hero screens stay in the host app.
 *
 * There is no house dialect. [LinenTheme] requires a [LinenDialect], and the
 * showcase dialects are not part of this library.
 */
@Immutable
data class LinenDialect(
    val lightColors: LinenColorScheme,
    val darkColors: LinenColorScheme,
    val typography: LinenTypography,
    val shapes: LinenShapes = DefaultLinenShapes,
)

/**
 * Semantic color slots. A host decides what each role means:
 * forest + terracotta, vermilion for both accent and danger, cobalt + coral, and so on.
 */
@Immutable
data class LinenColorScheme(
    val ground: Color,
    val surface: Color,
    val surfaceMuted: Color,
    val hairline: Color,
    val ink: Color,
    val inkMuted: Color,
    val inkSubtle: Color,
    val accent: Color,
    val onAccent: Color,
    val accentMuted: Color,
    val accentContainer: Color,
    val danger: Color,
    val onDanger: Color,
    val positive: Color,
    val onPositive: Color,
    val scrim: Color,
    val isDark: Boolean,
)

/** Corner scale. Spacing and touch targets live on [LinenDimens], not here. */
@Immutable
data class LinenShapes(
    val small: Dp,
    val medium: Dp,
    val large: Dp,
    val pill: Dp,
)

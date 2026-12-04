package com.walsoup.linen

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.dp

private fun linenMissing(name: String): Nothing = throw IllegalStateException(
    "Linen.$name was read outside LinenTheme. Pass an explicit LinenDialect. " +
        "There is no default skin, and a missing theme must not fall back to another app's palette.",
)

val LocalLinenDialect = staticCompositionLocalOf<LinenDialect> { linenMissing("dialect") }
val LocalLinenColors = staticCompositionLocalOf<LinenColorScheme> { linenMissing("colors") }
val LocalLinenType = staticCompositionLocalOf<LinenTypography> { linenMissing("type") }
val LocalLinenShapes = staticCompositionLocalOf<LinenShapes> { linenMissing("shapes") }

/**
 * Tokens inside [LinenTheme]. [dimens] is the shared rhythm and does not require a theme.
 * [colors], [type], [shapes], and [dialect] throw if no dialect was provided.
 */
object Linen {
    val dialect: LinenDialect
        @Composable @ReadOnlyComposable get() = LocalLinenDialect.current
    val colors: LinenColorScheme
        @Composable @ReadOnlyComposable get() = LocalLinenColors.current
    val type: LinenTypography
        @Composable @ReadOnlyComposable get() = LocalLinenType.current
    val shapes: LinenShapes
        @Composable @ReadOnlyComposable get() = LocalLinenShapes.current
    val dimens: LinenDimens
        get() = LinenDimens
}

/** Spacing, hairline, and touch rhythm shared by every dialect. */
object LinenDimens {
    val ScreenMargin = 24.dp
    val RowMinHeight = 52.dp
    val TouchTarget = 44.dp
    val ButtonHeight = 48.dp
    val PillHeight = 44.dp
    val DockHeight = 64.dp
    val Hairline = 1.dp
    val HandleWidth = 36.dp
    val HandleHeight = 4.dp
}

val DefaultLinenShapes = LinenShapes(
    small = 7.dp,
    medium = 12.dp,
    large = 24.dp,
    pill = 23.dp,
)

val ScreenMargin = LinenDimens.ScreenMargin

/**
 * Applies [dialect] and maps it onto Material 3 so stock dialogs, menus, and sliders follow.
 * [dialect] has no default. Callers name the app's own dialect.
 */
@Composable
fun LinenTheme(
    dialect: LinenDialect,
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colors = if (darkTheme) dialect.darkColors else dialect.lightColors
    CompositionLocalProvider(
        LocalLinenDialect provides dialect,
        LocalLinenColors provides colors,
        LocalLinenType provides dialect.typography,
        LocalLinenShapes provides dialect.shapes,
    ) {
        MaterialTheme(
            colorScheme = colors.toMaterial(),
            typography = materialTypography(dialect.typography),
            content = content,
        )
    }
}

fun LinenColorScheme.toMaterial(): ColorScheme {
    val base = if (isDark) darkColorScheme() else lightColorScheme()
    return base.copy(
        primary = accent,
        onPrimary = onAccent,
        primaryContainer = accentContainer,
        onPrimaryContainer = accent,
        secondary = accent,
        onSecondary = onAccent,
        secondaryContainer = accentContainer,
        onSecondaryContainer = accent,
        tertiary = positive,
        onTertiary = onPositive,
        tertiaryContainer = surfaceMuted,
        onTertiaryContainer = positive,
        background = ground,
        onBackground = ink,
        surface = ground,
        onSurface = ink,
        surfaceVariant = surfaceMuted,
        onSurfaceVariant = inkMuted,
        surfaceContainer = surface,
        surfaceContainerHigh = surface,
        surfaceContainerHighest = surfaceMuted,
        surfaceContainerLow = surface,
        surfaceContainerLowest = ground,
        inverseSurface = ink,
        inverseOnSurface = ground,
        inversePrimary = accent,
        outline = hairline,
        outlineVariant = hairline,
        error = danger,
        onError = onDanger,
        errorContainer = surfaceMuted,
        onErrorContainer = danger,
        scrim = scrim,
    )
}

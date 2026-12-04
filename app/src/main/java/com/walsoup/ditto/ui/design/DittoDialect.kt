package com.walsoup.ditto.ui.design

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.walsoup.linen.Linen
import com.walsoup.linen.LinenColorScheme
import com.walsoup.linen.LinenDialect
import com.walsoup.linen.LinenShapes
import com.walsoup.linen.LinenTypography

/**
 * Ditto's Botanical skin. Hex values are the light and dark sets this app already shipped.
 * `accentMuted` and `positive` were not separate tokens; they follow the botanical reference
 * and are not used by the current screens.
 */
val DittoDialect = LinenDialect(
    lightColors = botanical(
        ground = 0xFFFAF9F6, surface = 0xFFFFFFFF, surfaceMuted = 0xFFF1F5F2, hairline = 0xFFE0E6E2,
        ink = 0xFF1F2421, inkMuted = 0xFF526058, inkSubtle = 0xFF8A9A90,
        accent = 0xFF2D6A4F, onAccent = 0xFFFFFFFF, accentMuted = 0xFF3E7A62, accentContainer = 0xFFE8F1EC,
        danger = 0xFFD47255, onDanger = 0xFFFFFFFF, positive = 0xFF1F7A4D, onPositive = 0xFFFFFFFF,
        scrim = 0x611F2421, dark = false,
    ),
    darkColors = botanical(
        ground = 0xFF121513, surface = 0xFF1A1E1B, surfaceMuted = 0xFF1D2520, hairline = 0xFF2A322D,
        ink = 0xFFE8ECE9, inkMuted = 0xFFA3B0A8, inkSubtle = 0xFF6F7D75,
        accent = 0xFF7DBB9B, onAccent = 0xFF0F1A14, accentMuted = 0xFF9FCBB4, accentContainer = 0xFF22302A,
        danger = 0xFFE08A6E, onDanger = 0xFFFFFFFF, positive = 0xFF8FCBAA, onPositive = 0xFF0F1A14,
        scrim = 0x80000000, dark = true,
    ),
    typography = dittoType(),
    shapes = LinenShapes(small = 7.dp, medium = 12.dp, large = 24.dp, pill = 23.dp),
)

/** Previous `recSoft`. An opaque wash, not `danger` with an alpha. */
val DittoDangerSoftLight = Color(0xFFFBF0EC)
val DittoDangerSoftDark = Color(0xFF33241F)

/** Previous `inactive` meter and handle color. */
val DittoInactiveLight = Color(0xFFD0D7D3)
val DittoInactiveDark = Color(0xFF3A433E)

val DittoDangerSoft: Color
    @Composable get() = if (Linen.colors.isDark) DittoDangerSoftDark else DittoDangerSoftLight

val DittoInactive: Color
    @Composable get() = if (Linen.colors.isDark) DittoInactiveDark else DittoInactiveLight

/**
 * Settings chip from Ditto's previous Pill: 36dp, 10dp corners, check when selected.
 * Linen v2 has one `pill` radius, shared with buttons, and a leading slot that is an icon.
 * This keeps the color swatch and the old chip shape.
 */
@Composable
fun DittoChoice(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leading: (@Composable () -> Unit)? = null,
) {
    val c = Linen.colors
    val shape = RoundedCornerShape(10.dp)
    val textStyle = (if (selected) Linen.type.label else Linen.type.bodySecondary)
        .copy(fontSize = Linen.type.caption.fontSize.times(1.08f))
    Row(
        modifier = modifier
            .height(36.dp)
            .clip(shape)
            .background(if (selected) c.accentContainer else c.surface)
            .border(1.dp, if (selected) c.accent else c.hairline, shape)
            .clickable(role = Role.RadioButton, onClick = onClick)
            .padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
    ) {
        if (selected) {
            Icon(Icons.Default.Check, contentDescription = null, tint = c.accent, modifier = Modifier.size(15.dp))
            Spacer(Modifier.width(5.dp))
        } else if (leading != null) {
            leading()
            Spacer(Modifier.width(6.dp))
        }
        Text(text, style = textStyle, color = if (selected) c.accent else c.ink, maxLines = 1)
    }
}

/** Green period, pulled back over the 8dp slot gap so it sits against the word. */
@Composable
fun DittoPeriodMark() {
    Text(
        ".",
        style = Linen.type.display,
        color = Linen.colors.accent,
        modifier = Modifier.offset(x = (-8).dp),
    )
}

private fun botanical(
    ground: Long,
    surface: Long,
    surfaceMuted: Long,
    hairline: Long,
    ink: Long,
    inkMuted: Long,
    inkSubtle: Long,
    accent: Long,
    onAccent: Long,
    accentMuted: Long,
    accentContainer: Long,
    danger: Long,
    onDanger: Long,
    positive: Long,
    onPositive: Long,
    scrim: Long,
    dark: Boolean,
) = LinenColorScheme(
    ground = Color(ground),
    surface = Color(surface),
    surfaceMuted = Color(surfaceMuted),
    hairline = Color(hairline),
    ink = Color(ink),
    inkMuted = Color(inkMuted),
    inkSubtle = Color(inkSubtle),
    accent = Color(accent),
    onAccent = Color(onAccent),
    accentMuted = Color(accentMuted),
    accentContainer = Color(accentContainer),
    danger = Color(danger),
    onDanger = Color(onDanger),
    positive = Color(positive),
    onPositive = Color(onPositive),
    scrim = Color(scrim),
    isDark = dark,
)

private fun dittoType(): LinenTypography {
    val sans = FontFamily.Default
    val mono = FontFamily.Monospace
    return LinenTypography(
        displayFamily = sans,
        bodyFamily = sans,
        monoFamily = mono,
        display = TextStyle(fontFamily = sans, fontWeight = FontWeight.SemiBold, fontSize = 44.sp, lineHeight = 46.sp, letterSpacing = (-2).sp),
        headline = TextStyle(fontFamily = sans, fontWeight = FontWeight.SemiBold, fontSize = 34.sp, lineHeight = 38.sp, letterSpacing = (-1.2).sp),
        title = TextStyle(fontFamily = sans, fontWeight = FontWeight.SemiBold, fontSize = 19.sp, lineHeight = 24.sp, letterSpacing = (-0.4).sp),
        body = TextStyle(fontFamily = sans, fontWeight = FontWeight.Normal, fontSize = 15.sp, lineHeight = 21.sp),
        bodySecondary = TextStyle(fontFamily = sans, fontWeight = FontWeight.Normal, fontSize = 14.sp, lineHeight = 20.sp),
        caption = TextStyle(fontFamily = sans, fontWeight = FontWeight.Normal, fontSize = 12.sp, lineHeight = 16.sp),
        overline = TextStyle(fontFamily = sans, fontWeight = FontWeight.Medium, fontSize = 12.sp, lineHeight = 16.sp, letterSpacing = 0.5.sp),
        label = TextStyle(fontFamily = sans, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, lineHeight = 18.sp),
        monoHero = TextStyle(fontFamily = mono, fontWeight = FontWeight.SemiBold, fontSize = 54.sp, lineHeight = 60.sp, letterSpacing = (-1).sp),
        monoDock = TextStyle(fontFamily = mono, fontWeight = FontWeight.SemiBold, fontSize = 17.sp, lineHeight = 22.sp),
        monoSmall = TextStyle(fontFamily = mono, fontWeight = FontWeight.Medium, fontSize = 13.sp, lineHeight = 18.sp),
        monoDense = TextStyle(fontFamily = mono, fontWeight = FontWeight.Medium, fontSize = 11.sp, lineHeight = 14.sp),
        monoTiny = TextStyle(fontFamily = mono, fontWeight = FontWeight.Medium, fontSize = 12.sp, lineHeight = 16.sp),
    )
}

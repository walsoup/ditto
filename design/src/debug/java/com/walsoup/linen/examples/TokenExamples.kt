package com.walsoup.linen.examples

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import com.walsoup.linen.Linen
import com.walsoup.linen.ScreenMargin
import com.walsoup.linen.TopBar

private fun Color.hex(): String {
    val argb = toArgb().toUInt().toString(16).padStart(8, '0').uppercase()
    return if (argb.startsWith("FF")) "#" + argb.drop(2) else "#$argb"
}

/** Every color role in the active dialect. The values change when the dialect or the theme changes. */
@Composable
fun ColorsExample() {
    val c = Linen.colors
    val roles = listOf(
        "ground" to c.ground,
        "surface" to c.surface,
        "surfaceMuted" to c.surfaceMuted,
        "hairline" to c.hairline,
        "ink" to c.ink,
        "inkMuted" to c.inkMuted,
        "inkSubtle" to c.inkSubtle,
        "accent" to c.accent,
        "onAccent" to c.onAccent,
        "accentMuted" to c.accentMuted,
        "accentContainer" to c.accentContainer,
        "danger" to c.danger,
        "onDanger" to c.onDanger,
        "positive" to c.positive,
        "onPositive" to c.onPositive,
        "scrim" to c.scrim,
    )
    Column(
        Modifier
            .fillMaxSize()
            .background(c.ground)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = ScreenMargin),
    ) {
        TopBar(onBack = {}, title = "Colors")
        Spacer(Modifier.padding(top = 8.dp))
        roles.chunked(2).forEach { pair ->
            Row(Modifier.padding(vertical = 8.dp)) {
                pair.forEach { (name, color) ->
                    Row(Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
                        BoxSwatch(color)
                        Spacer(Modifier.width(10.dp))
                        Column {
                            Text(name, style = Linen.type.label, color = c.ink)
                            Text(color.hex(), style = Linen.type.monoTiny, color = c.inkMuted)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun BoxSwatch(color: Color) {
    val c = Linen.colors
    androidx.compose.foundation.layout.Box(
        Modifier
            .size(40.dp)
            .clip(RoundedCornerShape(Linen.shapes.medium))
            .background(color)
            .border(1.dp, c.hairline, RoundedCornerShape(Linen.shapes.medium)),
    )
}

/** The type scale of the active dialect, each style set in its own sample. */
@Composable
fun TypeExample() {
    val c = Linen.colors
    val t = Linen.type
    val styles: List<Triple<String, String, TextStyle>> = listOf(
        Triple("display", "Library", t.display),
        Triple("headline", "North window", t.headline),
        Triple("title", "Settings", t.title),
        Triple("body", "Entries stay on this device", t.body),
        Triple("bodySecondary", "4 entries", t.bodySecondary),
        Triple("caption", "Today, 09:12", t.caption),
        Triple("overline", "TUESDAY 14 OCTOBER", t.overline),
        Triple("label", "Save", t.label),
        Triple("monoHero", "01:23", t.monoHero),
        Triple("monoDock", "00:42", t.monoDock),
        Triple("monoSmall", "01:11", t.monoSmall),
        Triple("monoDense", "rtt 42 ms", t.monoDense),
        Triple("monoTiny", "07", t.monoTiny),
    )
    Column(
        Modifier
            .fillMaxSize()
            .background(c.ground)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = ScreenMargin),
    ) {
        TopBar(onBack = {}, title = "Type")
        styles.forEach { (name, sample, style) ->
            Column(Modifier.padding(vertical = 6.dp)) {
                Text(sample, style = style, color = c.ink, maxLines = 1)
                Text(
                    "$name  ${style.fontSize.value.toInt()}/${style.lineHeight.value.toInt()}",
                    style = t.monoTiny,
                    color = c.inkSubtle,
                )
            }
        }
    }
}

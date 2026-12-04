package com.walsoup.linen.choice

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.walsoup.linen.BadgeTone
import com.walsoup.linen.Linen
import com.walsoup.linen.LinenDimens
import com.walsoup.linen.StatusBadge

/**
 * Selectable tile. [glyph] is whatever the app draws in the slot: a letter, an icon, a monogram.
 * Selected tiles take an accent frame and a quiet accent wash.
 */
@Composable
fun SelectionTile(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    glyph: @Composable () -> Unit,
) {
    val c = Linen.colors
    val shape = RoundedCornerShape(Linen.shapes.medium)
    Column(
        modifier
            .width(108.dp)
            .heightIn(min = 96.dp)
            .clip(shape)
            .background(if (selected) c.accentContainer else c.surface)
            .border(
                width = if (selected) 1.5.dp else LinenDimens.Hairline,
                color = if (selected) c.accent else c.hairline,
                shape = shape,
            )
            .selectable(selected = selected, role = Role.RadioButton, onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        glyph()
        Spacer(Modifier.height(6.dp))
        Text(
            label,
            style = Linen.type.caption,
            color = if (selected) c.accent else c.inkMuted,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center,
        )
    }
}

/** Horizontal strip of [SelectionTile]s. */
@Composable
fun <T> TileStrip(
    items: List<T>,
    selected: T,
    label: (T) -> String,
    onSelect: (T) -> Unit,
    modifier: Modifier = Modifier,
    glyph: @Composable (T) -> Unit,
) {
    Row(
        modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items.forEach { item ->
            SelectionTile(
                label = label(item),
                selected = item == selected,
                onClick = { onSelect(item) },
                glyph = { glyph(item) },
            )
        }
    }
}

/**
 * Bordered choice with a title, a sentence, and an optional badge.
 * [selected] draws the accent frame. Use for a short list of modes, not a feed.
 */
@Composable
fun OptionCard(
    title: String,
    body: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    badge: String? = null,
    badgeTone: BadgeTone = BadgeTone.Neutral,
    icon: (@Composable () -> Unit)? = null,
) {
    val c = Linen.colors
    val shape = RoundedCornerShape(Linen.shapes.medium)
    Row(
        modifier
            .fillMaxWidth()
            .clip(shape)
            .background(if (selected) c.accentContainer else c.surface)
            .border(
                width = if (selected) 1.5.dp else LinenDimens.Hairline,
                color = if (selected) c.accent else c.hairline,
                shape = shape,
            )
            .selectable(selected = selected, role = Role.RadioButton, onClick = onClick)
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (icon != null) {
            icon()
            Spacer(Modifier.width(12.dp))
        }
        Column(Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(title, style = Linen.type.label, color = c.ink, modifier = Modifier.weight(1f, fill = false))
                if (badge != null) {
                    Spacer(Modifier.width(8.dp))
                    StatusBadge(badge, badgeTone)
                }
            }
            Text(body, style = Linen.type.bodySecondary, color = c.inkMuted)
        }
    }
}

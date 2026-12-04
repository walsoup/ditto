package com.walsoup.linen.audio

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.walsoup.linen.Hairline
import com.walsoup.linen.Linen
import com.walsoup.linen.LinenDimens
import kotlin.math.abs

/** `mm:ss`. Draw it with a `mono*` style. */
fun formatClock(ms: Long): String {
    val totalSec = (ms / 1000).coerceAtLeast(0)
    return "${(totalSec / 60).twoDigits()}:${(totalSec % 60).twoDigits()}"
}

internal fun Long.twoDigits(): String = toString().padStart(2, '0')

/**
 * Pill button for record and stop. Idle uses the accent container.
 * Live uses danger. It is not a circular FAB.
 */
@Composable
fun RecordButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    recording: Boolean = false,
    icon: ImageVector? = null,
    enabled: Boolean = true,
) {
    val c = Linen.colors
    val shape = RoundedCornerShape(Linen.shapes.pill)
    val bg = when {
        !enabled -> c.surfaceMuted
        recording -> c.danger
        else -> c.accentContainer
    }
    val fg = when {
        !enabled -> c.inkSubtle
        recording -> c.onDanger
        else -> c.accent
    }
    Row(
        modifier = modifier
            .heightIn(min = LinenDimens.TouchTarget)
            .clip(shape)
            .background(bg)
            .clickable(enabled = enabled, role = Role.Button, onClick = onClick)
            .padding(PaddingValues(horizontal = 18.dp)),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
    ) {
        if (icon != null) {
            Icon(icon, contentDescription = null, tint = fg, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(7.dp))
        }
        Text(text, style = Linen.type.label, color = fg, maxLines = 1, softWrap = false)
    }
}

/**
 * Thumb-zone dock for an app that actually records: status dot, mono timer, level meter, pill button.
 * [elapsedMs] and [level] are lambdas so per-frame values only redraw the timer and meter.
 */
@Composable
fun RecordDock(
    elapsedMs: () -> Long,
    level: () -> Float,
    isRecording: Boolean,
    onRecord: () -> Unit,
    modifier: Modifier = Modifier,
    label: String = "Record",
    icon: ImageVector? = null,
) {
    val c = Linen.colors
    val shape = RoundedCornerShape(Linen.shapes.pill)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 6.dp)
            .height(LinenDimens.DockHeight)
            .clip(shape)
            .background(c.surface)
            .border(LinenDimens.Hairline, c.hairline, shape)
            .padding(start = 20.dp, end = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier
                    .size(9.dp)
                    .clip(CircleShape)
                    .background(if (isRecording) c.danger else c.hairline)
            )
            Spacer(Modifier.width(9.dp))
            Text(
                if (isRecording) formatClock(elapsedMs()) else "00:00",
                style = Linen.type.monoDock,
                color = c.ink,
            )
        }
        LevelMeter(level, isRecording)
        RecordButton(
            text = label,
            onClick = onRecord,
            recording = isRecording,
            icon = icon,
        )
    }
}

/** Vertical bars driven by a 0..1 input level, tallest in the middle. */
@Composable
fun LevelMeter(
    level: () -> Float,
    active: Boolean,
    modifier: Modifier = Modifier,
    bars: Int = 5,
) {
    val c = Linen.colors
    val amplitude = level().coerceIn(0f, 1f)
    Row(
        horizontalArrangement = Arrangement.spacedBy(3.dp),
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .height(22.dp)
            .semantics { contentDescription = "Input level" },
    ) {
        repeat(bars) { i ->
            val weight = 1f - abs(i - (bars - 1) / 2f) / bars
            val target = if (active) (6f + amplitude * 18f * weight * 1.6f).coerceIn(4f, 22f) else 6f
            val height by animateDpAsState(target.dp, tween(60), label = "meter$i")
            Box(
                Modifier
                    .width(3.dp)
                    .height(height)
                    .clip(RoundedCornerShape(1.5.dp))
                    .background(if (active) c.accent else c.hairline)
            )
        }
    }
}

/**
 * 3dp bars, 2dp gaps. [levels] are 0..1.
 * [alignEnd] keeps the newest sample on the right. Bars before [progress] use [playedColor].
 */
@Composable
fun Waveform(
    levels: List<Float>,
    modifier: Modifier = Modifier,
    color: Color = Linen.colors.hairline,
    playedColor: Color = Linen.colors.accent,
    progress: Float = 0f,
    alignEnd: Boolean = false,
) {
    Canvas(modifier) {
        val barW = 3.dp.toPx()
        val gap = 2.dp.toPx()
        val count = ((size.width + gap) / (barW + gap)).toInt().coerceAtLeast(1)
        val minH = 3.dp.toPx()
        val samples: List<Float> = when {
            levels.isEmpty() -> emptyList()
            alignEnd -> levels.takeLast(count)
            else -> List(count) { i ->
                val from = i * levels.size / count
                val to = ((i + 1) * levels.size / count).coerceAtLeast(from + 1).coerceAtMost(levels.size)
                levels.subList(from, to).max()
            }
        }
        val offset = if (alignEnd) count - samples.size else 0
        for (i in 0 until count) {
            val v = samples.getOrNull(i - offset) ?: 0f
            val h = (minH + (size.height - minH) * v.coerceIn(0f, 1f)).coerceAtMost(size.height)
            val played = progress > 0f && i.toFloat() / count < progress
            drawRoundRect(
                color = if (played) playedColor else color,
                topLeft = Offset(i * (barW + gap), (size.height - h) / 2f),
                size = Size(barW, h),
                cornerRadius = CornerRadius(barW / 2f),
            )
        }
    }
}

/** Numbered timed row: `01  Title / subtitle  00:42`. For lists of recordings, not generic content. */
@Composable
fun TrackRow(
    index: Int,
    title: String,
    subtitle: String,
    durationMs: Long,
    highlighted: Boolean = false,
    showHairline: Boolean = true,
    onClick: (() -> Unit)? = null,
) {
    val c = Linen.colors
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = LinenDimens.RowMinHeight)
                .then(if (onClick != null) Modifier.clickable(role = Role.Button, onClick = onClick) else Modifier)
                .padding(vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = index.toLong().twoDigits(),
                style = Linen.type.monoTiny,
                color = c.inkSubtle,
                modifier = Modifier.width(30.dp),
            )
            Column(Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = if (highlighted) Linen.type.label else Linen.type.body,
                    color = if (highlighted) c.accent else c.ink,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(subtitle, style = Linen.type.caption, color = c.inkMuted, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
            Text(formatClock(durationMs), style = Linen.type.monoSmall, color = c.inkMuted)
        }
        if (showHairline) Hairline()
    }
}

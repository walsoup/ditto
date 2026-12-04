package com.walsoup.linen.telemetry

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.walsoup.linen.BadgeTone
import com.walsoup.linen.Linen
import com.walsoup.linen.LinenDimens
import com.walsoup.linen.StatusBadge

/** One cell in [MetricGrid]. [value] is the tabular number. [unit] sits beside it, quieter. */
data class MetricReading(
    val label: String,
    val value: String,
    val unit: String = "",
    val note: String? = null,
)

/**
 * Hairline-divided metric matrix. No card per stat.
 * [columns] is usually 2. A last odd cell spans the row.
 */
@Composable
fun MetricGrid(
    metrics: List<MetricReading>,
    modifier: Modifier = Modifier,
    columns: Int = 2,
) {
    val c = Linen.colors
    val shape = RoundedCornerShape(Linen.shapes.medium)
    val cols = columns.coerceAtLeast(1)
    Column(
        modifier
            .fillMaxWidth()
            .clip(shape)
            .background(c.surface)
            .border(LinenDimens.Hairline, c.hairline, shape),
    ) {
        metrics.chunked(cols).forEachIndexed { rowIndex, row ->
            if (rowIndex > 0) {
                Box(Modifier.fillMaxWidth().height(LinenDimens.Hairline).background(c.hairline))
            }
            Row(
                Modifier
                    .fillMaxWidth()
                    .height(IntrinsicSize.Min),
            ) {
                row.forEachIndexed { index, metric ->
                    if (index > 0) {
                        Box(
                            Modifier
                                .width(LinenDimens.Hairline)
                                .fillMaxHeight()
                                .background(c.hairline)
                        )
                    }
                    MetricCell(metric, Modifier.weight(1f))
                }
                repeat(cols - row.size) {
                    Box(
                        Modifier
                            .width(LinenDimens.Hairline)
                            .fillMaxHeight()
                            .background(c.hairline)
                    )
                    Spacer(Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun MetricCell(metric: MetricReading, modifier: Modifier) {
    val c = Linen.colors
    Column(modifier.padding(14.dp)) {
        Text(metric.label.uppercase(), style = Linen.type.overline, color = c.inkSubtle, maxLines = 1)
        Spacer(Modifier.height(6.dp))
        Row(verticalAlignment = Alignment.Bottom) {
            Text(metric.value, style = Linen.type.monoDock, color = c.ink, maxLines = 1)
            if (metric.unit.isNotEmpty()) {
                Text(
                    metric.unit,
                    style = Linen.type.monoTiny,
                    color = c.inkSubtle,
                    modifier = Modifier.padding(start = 5.dp, bottom = 2.dp),
                    maxLines = 1,
                )
            }
        }
        if (metric.note != null) {
            Spacer(Modifier.height(2.dp))
            Text(metric.note, style = Linen.type.monoTiny, color = c.inkMuted, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
    }
}

/**
 * Sunken monospace well: optional title, trailing actions, then [content] (usually log lines).
 */
@Composable
fun MonoSurface(
    modifier: Modifier = Modifier,
    title: String? = null,
    actions: @Composable RowScope.() -> Unit = {},
    content: @Composable ColumnScope.() -> Unit,
) {
    val c = Linen.colors
    val shape = RoundedCornerShape(Linen.shapes.medium)
    Column(modifier.fillMaxWidth()) {
        if (title != null) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(bottom = 6.dp),
            ) {
                Text(
                    title.uppercase(),
                    style = Linen.type.overline,
                    color = c.inkSubtle,
                    modifier = Modifier.weight(1f),
                )
                actions()
            }
        }
        Column(
            Modifier
                .fillMaxWidth()
                .clip(shape)
                .background(c.surfaceMuted)
                .border(LinenDimens.Hairline, c.hairline, shape)
                .padding(horizontal = 12.dp, vertical = 10.dp),
            content = content,
        )
    }
}

/**
 * Compact status line: optional mark, title, mono subtitle, semantic badge, trailing slot.
 * The mark is the app's own glyph. This component does not draw a logo.
 */
@Composable
fun StatusHeader(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    state: String? = null,
    stateTone: BadgeTone = BadgeTone.Neutral,
    mark: (@Composable () -> Unit)? = null,
    trailing: (@Composable () -> Unit)? = null,
) {
    val c = Linen.colors
    Row(modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        if (mark != null) {
            mark()
            Spacer(Modifier.width(12.dp))
        }
        Column(Modifier.weight(1f)) {
            Text(title, style = Linen.type.title, color = c.ink, maxLines = 1, overflow = TextOverflow.Ellipsis)
            if (subtitle != null) {
                Text(subtitle, style = Linen.type.monoTiny, color = c.inkMuted, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
        }
        if (state != null) {
            Spacer(Modifier.width(8.dp))
            StatusBadge(state, stateTone)
        }
        if (trailing != null) {
            Spacer(Modifier.width(8.dp))
            trailing()
        }
    }
}

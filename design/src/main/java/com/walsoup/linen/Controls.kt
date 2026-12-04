package com.walsoup.linen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/** Primary is the one thumb-zone action. Destructive is danger. Outlined is a hairline pill. */
enum class ActionStyle { Primary, Tonal, Outlined, Ghost, Destructive }

/** 48dp button. Labels stay on one line. Recording controls live in `com.walsoup.linen.audio`. */
@Composable
fun ActionButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    style: ActionStyle = ActionStyle.Primary,
    icon: ImageVector? = null,
    enabled: Boolean = true,
) {
    val c = Linen.colors
    val shape = RoundedCornerShape(Linen.shapes.pill)
    val bg = when {
        !enabled -> c.surfaceMuted
        style == ActionStyle.Primary -> c.accent
        style == ActionStyle.Tonal -> c.accentContainer
        style == ActionStyle.Destructive -> c.danger
        else -> Color.Transparent
    }
    val fg = when {
        !enabled -> c.inkSubtle
        style == ActionStyle.Primary -> c.onAccent
        style == ActionStyle.Tonal -> c.accent
        style == ActionStyle.Destructive -> c.onDanger
        style == ActionStyle.Outlined -> c.ink
        else -> c.inkMuted
    }
    val border = when (style) {
        ActionStyle.Outlined -> BorderStroke(LinenDimens.Hairline, if (enabled) c.hairline else c.surfaceMuted)
        else -> null
    }
    Row(
        modifier = modifier
            .heightIn(min = LinenDimens.ButtonHeight)
            .clip(shape)
            .background(bg)
            .then(if (border != null) Modifier.border(border, shape) else Modifier)
            .clickable(enabled = enabled, role = Role.Button, onClick = onClick)
            .padding(horizontal = 18.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
    ) {
        if (icon != null) {
            Icon(icon, contentDescription = null, tint = fg, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(7.dp))
        }
        Text(
            text,
            style = Linen.type.label,
            color = fg,
            maxLines = 1,
            softWrap = false,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

/** 44dp icon button. [contentDescription] is required. */
@Composable
fun RoundIconButton(
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: Dp = LinenDimens.TouchTarget,
    container: Color = Linen.colors.accentContainer,
    tint: Color = Linen.colors.accent,
) {
    IconButton(
        onClick = onClick,
        colors = IconButtonDefaults.iconButtonColors(containerColor = container, contentColor = tint),
        modifier = modifier.size(size),
    ) {
        Icon(icon, contentDescription = contentDescription, modifier = Modifier.size(size * 0.45f))
    }
}

/** Outlined field on [LinenColorScheme.surface]. The border turns accent while focused. */
@Composable
fun LinenTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    singleLine: Boolean = true,
    minLines: Int = 1,
) {
    val c = Linen.colors
    val labelSlot: (@Composable () -> Unit)? =
        if (label == null) null else { { Text(label, style = Linen.type.bodySecondary) } }
    val placeholderSlot: (@Composable () -> Unit)? =
        if (placeholder == null) null else { { Text(placeholder, style = Linen.type.body, color = c.inkSubtle) } }
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier.fillMaxWidth(),
        label = labelSlot,
        placeholder = placeholderSlot,
        singleLine = singleLine,
        minLines = minLines,
        textStyle = Linen.type.body,
        shape = RoundedCornerShape(Linen.shapes.medium),
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = c.ink,
            unfocusedTextColor = c.ink,
            focusedContainerColor = c.surface,
            unfocusedContainerColor = c.surface,
            focusedBorderColor = c.accent,
            unfocusedBorderColor = c.hairline,
            focusedLabelColor = c.accent,
            unfocusedLabelColor = c.inkMuted,
            cursorColor = c.accent,
        ),
    )
}

/**
 * How a selected pill sits.
 * [Inverted] is solid ink on ground. [Tinted] is an accent container. [Outlined] is a hairline that turns accent.
 */
enum class PillStyle { Inverted, Tinted, Outlined }

/**
 * One option in a short set. Pass [leading] for an icon, or [showCheck] for a check when selected.
 * Neither is implied.
 */
@Composable
fun Pill(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    style: PillStyle = PillStyle.Tinted,
    leading: ImageVector? = null,
    showCheck: Boolean = false,
) {
    val c = Linen.colors
    val shape = RoundedCornerShape(Linen.shapes.pill)
    val bg = when {
        !selected -> c.surface
        style == PillStyle.Inverted -> c.ink
        style == PillStyle.Tinted -> c.accentContainer
        else -> Color.Transparent
    }
    val borderColor = when {
        !selected -> c.hairline
        style == PillStyle.Inverted -> c.ink
        else -> c.accent
    }
    val fg = when {
        selected && style == PillStyle.Inverted -> c.ground
        selected -> c.accent
        else -> c.ink
    }
    val icon: ImageVector? = when {
        showCheck && selected -> Icons.Default.Check
        leading != null -> leading
        else -> null
    }
    Row(
        modifier = modifier
            .heightIn(min = LinenDimens.PillHeight)
            .clip(shape)
            .background(bg)
            .border(LinenDimens.Hairline, borderColor, shape)
            .clickable(role = Role.RadioButton, onClick = onClick)
            .padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
    ) {
        if (icon != null) {
            Icon(icon, contentDescription = null, tint = fg, modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(6.dp))
        }
        Text(
            text = text,
            style = if (selected) Linen.type.label else Linen.type.bodySecondary,
            color = fg,
            maxLines = 1,
            softWrap = false,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

/** Horizontal scroller for a strip of pills that may not fit one row. */
@Composable
fun <T> PillStrip(
    options: List<T>,
    selected: T,
    label: (T) -> String,
    onSelect: (T) -> Unit,
    modifier: Modifier = Modifier,
    style: PillStyle = PillStyle.Tinted,
) {
    Row(
        modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        options.forEach { option ->
            Pill(
                text = label(option),
                selected = option == selected,
                onClick = { onSelect(option) },
                style = style,
            )
        }
    }
}

/** Wrapping set of pills for four or more options. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun <T> ChipFlow(
    options: List<T>,
    selected: Set<T>,
    label: (T) -> String,
    onToggle: (T) -> Unit,
    modifier: Modifier = Modifier,
    style: PillStyle = PillStyle.Outlined,
) {
    FlowRow(
        modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        options.forEach { option ->
            Pill(
                text = label(option),
                selected = option in selected,
                onClick = { onToggle(option) },
                style = style,
            )
        }
    }
}

/**
 * Two to four equal segments in a hairline frame.
 * The selected segment is ink on ground so it stays legible in every dialect.
 */
@Composable
fun SegmentedControl(
    options: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val c = Linen.colors
    val outer = RoundedCornerShape(Linen.shapes.medium)
    val inner = RoundedCornerShape(Linen.shapes.small)
    Row(
        modifier
            .fillMaxWidth()
            .heightIn(min = LinenDimens.ButtonHeight)
            .clip(outer)
            .border(LinenDimens.Hairline, c.hairline, outer)
            .background(c.surfaceMuted)
            .padding(3.dp),
        horizontalArrangement = Arrangement.spacedBy(3.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        options.forEachIndexed { index, label ->
            val selected = index == selectedIndex
            Box(
                Modifier
                    .weight(1f)
                    .heightIn(min = LinenDimens.TouchTarget)
                    .clip(inner)
                    .background(if (selected) c.ink else Color.Transparent)
                    .selectable(selected = selected, role = Role.RadioButton) { onSelect(index) }
                    .padding(horizontal = 8.dp, vertical = 8.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    label,
                    style = if (selected) Linen.type.label else Linen.type.bodySecondary,
                    color = if (selected) c.ground else c.inkMuted,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}

/** Bottom navigation as words with a short accent underline. */
@Composable
fun <T> TextTabs(
    tabs: List<T>,
    selected: T,
    label: (T) -> String,
    onSelect: (T) -> Unit,
    modifier: Modifier = Modifier,
) {
    val c = Linen.colors
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(LinenDimens.TouchTarget),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        tabs.forEach { tab ->
            val isSelected = tab == selected
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .clip(RoundedCornerShape(Linen.shapes.small))
                    .clickable(role = Role.Tab) { onSelect(tab) }
                    .padding(horizontal = 14.dp, vertical = 8.dp),
            ) {
                Text(
                    text = label(tab),
                    style = if (isSelected) Linen.type.label else Linen.type.bodySecondary,
                    color = if (isSelected) c.ink else c.inkSubtle,
                )
                Spacer(Modifier.height(4.dp))
                Box(
                    Modifier
                        .width(22.dp)
                        .height(2.dp)
                        .clip(RoundedCornerShape(1.dp))
                        .background(if (isSelected) c.accent else Color.Transparent)
                )
            }
        }
    }
}

/**
 * Flat slider. [valueText] is the tabular readout; pass the formatted number, not a raw float.
 * [steps] is 0 for a continuous slider, or the count of discrete stops between the ends.
 */
@Composable
fun LinenSlider(
    value: Float,
    onValueChange: (Float) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    valueText: String? = null,
    valueRange: ClosedFloatingPointRange<Float> = 0f..1f,
    steps: Int = 0,
) {
    val c = Linen.colors
    Column(modifier.fillMaxWidth()) {
        if (label != null || valueText != null) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (label != null) {
                    Text(label, style = Linen.type.body, color = c.ink, modifier = Modifier.weight(1f))
                } else {
                    Spacer(Modifier.weight(1f))
                }
                if (valueText != null) {
                    Text(valueText, style = Linen.type.monoSmall, color = c.inkMuted)
                }
            }
        }
        Slider(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth().heightIn(min = LinenDimens.TouchTarget),
            valueRange = valueRange,
            steps = steps,
            colors = SliderDefaults.colors(
                thumbColor = c.accent,
                activeTrackColor = c.accent,
                inactiveTrackColor = c.hairline,
                activeTickColor = c.onAccent,
                inactiveTickColor = c.inkSubtle,
            ),
        )
    }
}

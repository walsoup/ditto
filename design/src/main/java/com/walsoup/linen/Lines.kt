package com.walsoup.linen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

@Composable
internal fun LineScaffold(
    onClick: (() -> Unit)?,
    showHairline: Boolean,
    role: Role? = null,
    content: @Composable RowScope.() -> Unit,
) {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = LinenDimens.RowMinHeight)
                .then(if (onClick != null) Modifier.clickable(role = role, onClick = onClick) else Modifier)
                .padding(vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            content = content,
        )
        if (showHairline) Hairline()
    }
}

@Composable
internal fun LineLabel(
    label: String,
    subtitle: String?,
    modifier: Modifier = Modifier,
    labelColor: Color = Linen.colors.ink,
) {
    Column(modifier) {
        Text(label, style = Linen.type.body, color = labelColor, maxLines = 2, overflow = TextOverflow.Ellipsis)
        if (subtitle != null) {
            Text(subtitle, style = Linen.type.caption, color = Linen.colors.inkMuted)
        }
    }
}

/**
 * Settings row: label, optional value, chevron when it navigates.
 * [warning] uses [LinenColorScheme.danger] for a row that needs attention.
 * Read-only facts belong on [FactRow], not here.
 */
@Composable
fun SettingLine(
    label: String,
    value: String? = null,
    subtitle: String? = null,
    emphasis: Boolean = false,
    warning: Boolean = false,
    showHairline: Boolean = true,
    showChevron: Boolean = true,
    onClick: (() -> Unit)? = null,
) {
    val c = Linen.colors
    LineScaffold(onClick, showHairline, Role.Button) {
        LineLabel(label, subtitle, Modifier.weight(1f), if (warning) c.danger else c.ink)
        if (value != null) {
            Text(
                text = value,
                style = if (emphasis || warning) Linen.type.label else Linen.type.bodySecondary,
                color = when {
                    warning -> c.danger
                    emphasis -> c.accent
                    else -> c.inkMuted
                },
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(start = 12.dp).widthIn(max = 180.dp),
            )
        }
        if (showChevron && onClick != null) {
            Icon(
                Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = c.inkSubtle,
                modifier = Modifier.padding(start = 2.dp).size(20.dp),
            )
        }
    }
}

/** Settings row with a switch. The whole row toggles. */
@Composable
fun SwitchLine(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    subtitle: String? = null,
    showHairline: Boolean = true,
) {
    LineScaffold({ onCheckedChange(!checked) }, showHairline, Role.Switch) {
        LineLabel(label, subtitle, Modifier.weight(1f))
        Spacer(Modifier.width(12.dp))
        LinenSwitch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
fun LinenSwitch(checked: Boolean, onCheckedChange: ((Boolean) -> Unit)?) {
    val c = Linen.colors
    Switch(
        checked = checked,
        onCheckedChange = onCheckedChange,
        colors = SwitchDefaults.colors(
            checkedThumbColor = c.onAccent,
            checkedTrackColor = c.accent,
            checkedBorderColor = c.accent,
            uncheckedThumbColor = c.surface,
            uncheckedTrackColor = c.hairline,
            uncheckedBorderColor = c.hairline,
        ),
    )
}

/**
 * Read-only row. [value] is a tabular fact (a size, an address, a count).
 * [meta] is a second mono line under the title. [badge] sits beside the title.
 */
@Composable
fun FactRow(
    title: String,
    value: String? = null,
    subtitle: String? = null,
    meta: String? = null,
    badge: String? = null,
    badgeTone: BadgeTone = BadgeTone.Neutral,
    showHairline: Boolean = true,
) {
    val c = Linen.colors
    LineScaffold(onClick = null, showHairline = showHairline) {
        Column(Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(title, style = Linen.type.body, color = c.ink, modifier = Modifier.weight(1f, fill = false))
                if (badge != null) {
                    Spacer(Modifier.width(8.dp))
                    StatusBadge(badge, badgeTone)
                }
            }
            if (subtitle != null) {
                Text(subtitle, style = Linen.type.caption, color = c.inkMuted)
            }
            if (meta != null) {
                Text(meta, style = Linen.type.monoTiny, color = c.inkSubtle)
            }
        }
        if (value != null) {
            Text(
                text = value,
                style = Linen.type.monoSmall,
                color = c.ink,
                maxLines = 1,
                textAlign = TextAlign.End,
                modifier = Modifier.padding(start = 12.dp).widthIn(max = 160.dp),
            )
        }
    }
}

/**
 * Row that does something. Trailing slot is either a compact action or a chevron, not both.
 */
@Composable
fun ActionRow(
    title: String,
    subtitle: String? = null,
    meta: String? = null,
    badge: String? = null,
    badgeTone: BadgeTone = BadgeTone.Neutral,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null,
    actionStyle: ActionStyle = ActionStyle.Tonal,
    showChevron: Boolean = false,
    onClick: (() -> Unit)? = null,
    showHairline: Boolean = true,
) {
    val c = Linen.colors
    LineScaffold(onClick, showHairline, if (onClick != null) Role.Button else null) {
        Column(Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    title,
                    style = Linen.type.body,
                    color = c.ink,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f, fill = false),
                )
                if (badge != null) {
                    Spacer(Modifier.width(8.dp))
                    StatusBadge(badge, badgeTone)
                }
            }
            if (subtitle != null) {
                Text(subtitle, style = Linen.type.caption, color = c.inkMuted, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
            if (meta != null) {
                Text(meta, style = Linen.type.monoTiny, color = c.inkSubtle, maxLines = 1)
            }
        }
        if (actionLabel != null && onAction != null) {
            Spacer(Modifier.width(12.dp))
            ActionButton(
                text = actionLabel,
                onClick = onAction,
                style = actionStyle,
                modifier = Modifier.widthIn(max = 148.dp),
            )
        } else if (showChevron && onClick != null) {
            Icon(
                Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = c.inkSubtle,
                modifier = Modifier.padding(start = 8.dp).size(20.dp),
            )
        }
    }
}

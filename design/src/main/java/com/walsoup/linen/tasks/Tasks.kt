package com.walsoup.linen.tasks

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.walsoup.linen.ActionButton
import com.walsoup.linen.ActionStyle
import com.walsoup.linen.BadgeTone
import com.walsoup.linen.Hairline
import com.walsoup.linen.Linen
import com.walsoup.linen.LinenProgress
import com.walsoup.linen.StatusBadge

/**
 * A downloadable or removable thing: title, badge, mono metadata, optional progress, trailing action.
 * [progress] is 0..1 when [showProgress] is set. [indeterminate] draws the sliding bar instead.
 */
@Composable
fun ResourceRow(
    title: String,
    modifier: Modifier = Modifier,
    badge: String? = null,
    badgeTone: BadgeTone = BadgeTone.Neutral,
    meta: String? = null,
    showProgress: Boolean = false,
    progress: Float = 0f,
    indeterminate: Boolean = false,
    actionLabel: String? = null,
    actionStyle: ActionStyle = ActionStyle.Tonal,
    onAction: (() -> Unit)? = null,
    showHairline: Boolean = true,
) {
    val c = Linen.colors
    Column(modifier.fillMaxWidth().padding(vertical = 10.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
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
                if (meta != null) {
                    Text(meta, style = Linen.type.monoTiny, color = c.inkMuted, maxLines = 1)
                }
            }
            if (actionLabel != null && onAction != null) {
                Spacer(Modifier.width(12.dp))
                ActionButton(
                    text = actionLabel,
                    onClick = onAction,
                    style = actionStyle,
                    modifier = Modifier.widthIn(max = 132.dp),
                )
            }
        }
        if (showProgress) {
            Spacer(Modifier.height(8.dp))
            LinenProgress(progress = if (indeterminate) null else progress.coerceIn(0f, 1f))
        }
        if (showHairline) {
            Spacer(Modifier.height(10.dp))
            Hairline()
        }
    }
}

enum class StepState { Pending, Active, Completed }

data class LinenStep(
    val title: String,
    val body: String? = null,
    val state: StepState = StepState.Pending,
)

/** Numbered steps. Pending is quiet, active uses accent, completed uses positive. */
@Composable
fun StepList(
    steps: List<LinenStep>,
    modifier: Modifier = Modifier,
) {
    val c = Linen.colors
    Column(modifier.fillMaxWidth()) {
        steps.forEachIndexed { index, step ->
            val tone = when (step.state) {
                StepState.Pending -> c.inkSubtle
                StepState.Active -> c.accent
                StepState.Completed -> c.positive
            }
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = (index + 1).toString().padStart(2, '0'),
                    style = Linen.type.monoSmall,
                    color = tone,
                    modifier = Modifier.width(36.dp),
                )
                Column(Modifier.weight(1f)) {
                    Text(step.title, style = Linen.type.body, color = c.ink)
                    if (step.body != null) {
                        Text(step.body, style = Linen.type.caption, color = c.inkMuted)
                    }
                }
                if (step.state == StepState.Completed) {
                    Icon(
                        Icons.Default.Check,
                        contentDescription = "Completed",
                        tint = c.positive,
                        modifier = Modifier.size(18.dp),
                    )
                }
            }
            if (index < steps.lastIndex) Hairline()
        }
    }
}

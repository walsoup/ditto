package com.walsoup.linen

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Yes/no dialog. [destructive] uses the danger role. [text] says what will be lost.
 */
@Composable
fun ConfirmDialog(
    title: String,
    text: String,
    confirmLabel: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    dismissLabel: String = "Cancel",
    destructive: Boolean = false,
) {
    val c = Linen.colors
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            ActionButton(
                confirmLabel,
                onConfirm,
                style = if (destructive) ActionStyle.Destructive else ActionStyle.Primary,
            )
        },
        dismissButton = {
            ActionButton(dismissLabel, onDismiss, style = ActionStyle.Ghost)
        },
        title = { Text(title, style = Linen.type.title, color = c.ink) },
        text = { Text(text, style = Linen.type.bodySecondary, color = c.inkMuted) },
        shape = RoundedCornerShape(Linen.shapes.large),
        containerColor = c.surface,
        tonalElevation = 0.dp,
    )
}

/** Short confirmation above the thumb zone. One optional action. */
@Composable
fun LinenSnackbar(
    message: String,
    modifier: Modifier = Modifier,
    actionLabel: String? = null,
    onAction: () -> Unit = {},
) {
    val c = Linen.colors
    Row(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .clip(RoundedCornerShape(Linen.shapes.medium))
            .background(c.ink)
            .padding(start = 16.dp, end = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = message,
            style = Linen.type.bodySecondary,
            color = c.ground,
            modifier = Modifier
                .weight(1f)
                .padding(vertical = 12.dp),
        )
        if (actionLabel != null) {
            Text(
                text = actionLabel,
                style = Linen.type.label,
                color = c.accentMuted,
                maxLines = 1,
                modifier = Modifier
                    .clip(RoundedCornerShape(Linen.shapes.small))
                    .clickable(role = Role.Button, onClick = onAction)
                    .padding(horizontal = 10.dp, vertical = 8.dp),
            )
        }
    }
}

enum class BadgeTone { Neutral, Accent, Positive, Danger }

/** Compact status tag. The tone is semantic, not a brand color. */
@Composable
fun StatusBadge(
    text: String,
    tone: BadgeTone = BadgeTone.Neutral,
    modifier: Modifier = Modifier,
) {
    val c = Linen.colors
    val shape = RoundedCornerShape(Linen.shapes.small)
    val fg = when (tone) {
        BadgeTone.Neutral -> c.inkMuted
        BadgeTone.Accent -> c.accent
        BadgeTone.Positive -> c.positive
        BadgeTone.Danger -> c.danger
    }
    val bg = when (tone) {
        BadgeTone.Accent -> c.accentContainer
        else -> c.surfaceMuted
    }
    val border = when (tone) {
        BadgeTone.Neutral -> c.hairline
        BadgeTone.Accent -> c.accentMuted
        BadgeTone.Positive -> c.positive
        BadgeTone.Danger -> c.danger
    }
    Text(
        text = text,
        style = Linen.type.monoTiny,
        color = fg,
        maxLines = 1,
        softWrap = false,
        modifier = modifier
            .clip(shape)
            .background(bg)
            .border(LinenDimens.Hairline, border, shape)
            .padding(horizontal = 8.dp, vertical = 3.dp),
    )
}

/**
 * Thin flat progress. Null [progress] is indeterminate.
 * Determinate values are 0..1.
 */
@Composable
fun LinenProgress(
    progress: Float?,
    modifier: Modifier = Modifier,
    height: Dp = 4.dp,
) {
    val c = Linen.colors
    val shape = RoundedCornerShape(Linen.shapes.pill)
    Box(
        modifier
            .fillMaxWidth()
            .height(height)
            .clip(shape)
            .background(c.hairline),
    ) {
        if (progress != null) {
            Box(
                Modifier
                    .fillMaxWidth(progress.coerceIn(0f, 1f))
                    .fillMaxHeight()
                    .background(c.accent)
            )
        } else {
            val transition = rememberInfiniteTransition(label = "linen-progress")
            val offset by transition.animateFloat(
                initialValue = -0.35f,
                targetValue = 1f,
                animationSpec = infiniteRepeatable(
                    animation = tween(durationMillis = 1050, easing = LinearEasing),
                    repeatMode = RepeatMode.Restart,
                ),
                label = "linen-progress-slide",
            )
            val start = offset.coerceIn(0f, 1f)
            val end = (offset + 0.35f).coerceIn(0f, 1f)
            val widthFraction = (end - start).coerceAtLeast(0f)
            if (widthFraction > 0f) {
                Row(Modifier.fillMaxSize()) {
                    if (start > 0f) Spacer(Modifier.weight(start))
                    Box(
                        Modifier
                            .weight(widthFraction)
                            .fillMaxHeight()
                            .background(c.accent)
                    )
                    val tail = (1f - end).coerceAtLeast(0f)
                    if (tail > 0f) Spacer(Modifier.weight(tail))
                }
            }
        }
    }
}

/**
 * Flat bottom sheet: scrim, hairline handle, surface, no elevation.
 * Tapping the scrim calls [onDismiss].
 */
@Composable
fun LinenSheet(
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    title: String? = null,
    lede: String? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val c = Linen.colors
    val shape = RoundedCornerShape(topStart = Linen.shapes.large, topEnd = Linen.shapes.large)
    Box(Modifier.fillMaxSize()) {
        Box(
            Modifier
                .fillMaxSize()
                .background(c.scrim)
                .clickable(onClick = onDismiss)
        )
        Column(
            modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .heightIn(max = 720.dp)
                .clip(shape)
                .background(c.surface)
                .pointerInput(Unit) { detectTapGestures { } }
                .navigationBarsPadding()
                .imePadding(),
        ) {
            Box(
                Modifier
                    .padding(top = 10.dp, bottom = 6.dp)
                    .align(Alignment.CenterHorizontally)
                    .size(width = LinenDimens.HandleWidth, height = LinenDimens.HandleHeight)
                    .clip(RoundedCornerShape(Linen.shapes.small))
                    .background(c.hairline)
            )
            Column(
                Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = ScreenMargin)
                    .padding(bottom = 16.dp),
            ) {
                if (title != null) {
                    Text(title, style = Linen.type.title, color = c.ink)
                }
                if (lede != null) {
                    Spacer(Modifier.height(4.dp))
                    Text(lede, style = Linen.type.bodySecondary, color = c.inkMuted)
                }
                if (title != null || lede != null) Spacer(Modifier.height(12.dp))
                content()
            }
        }
    }
}

package com.walsoup.linen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

/**
 * Top of a secondary screen. Main screens use [PageHeader].
 * [onBack] null omits the back control (a root tab, a sheet).
 */
@Composable
fun TopBar(
    onBack: (() -> Unit)?,
    modifier: Modifier = Modifier,
    title: String? = null,
    actions: @Composable RowScope.() -> Unit = {},
) {
    val c = Linen.colors
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (onBack != null) {
            RoundIconButton(
                Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                onClick = onBack,
                container = Color.Transparent,
                tint = c.ink,
            )
        }
        if (title != null) {
            Text(
                text = title,
                style = Linen.type.title,
                color = c.ink,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 4.dp),
            )
        } else {
            Spacer(Modifier.weight(1f))
        }
        actions()
    }
}

/** 1dp rule. Sections are separated by hairlines, not by cards or shadows. */
@Composable
fun Hairline(modifier: Modifier = Modifier) {
    Box(
        modifier
            .fillMaxWidth()
            .height(LinenDimens.Hairline)
            .background(Linen.colors.hairline)
    )
}

/**
 * Display title. No trailing mark unless the app passes one.
 * A colored period is not part of Linen.
 */
@Composable
fun Wordmark(
    text: String,
    modifier: Modifier = Modifier,
    mark: (@Composable () -> Unit)? = null,
) {
    Row(modifier, verticalAlignment = Alignment.CenterVertically) {
        Text(text, style = Linen.type.display, color = Linen.colors.ink)
        if (mark != null) {
            Spacer(Modifier.size(8.dp))
            mark()
        }
    }
}

/** Top of a main screen: tracked overline, wordmark, optional lede, hairline. */
@Composable
fun PageHeader(
    overline: String,
    title: String,
    lede: String? = null,
    mark: (@Composable () -> Unit)? = null,
) {
    val c = Linen.colors
    Column(Modifier.padding(top = 16.dp)) {
        Text(overline.uppercase(), style = Linen.type.overline, color = c.inkMuted)
        Spacer(Modifier.height(6.dp))
        Wordmark(title, mark = mark)
        if (lede != null) {
            Spacer(Modifier.height(6.dp))
            Text(lede, style = Linen.type.bodySecondary, color = c.inkMuted)
        }
        Spacer(Modifier.height(18.dp))
        Hairline()
    }
}

/** Uppercase tracked label that opens a section. */
@Composable
fun SectionTitle(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text.uppercase(),
        style = Linen.type.overline,
        color = Linen.colors.inkMuted,
        modifier = modifier.padding(top = 28.dp, bottom = 8.dp),
    )
}

/** Smaller uppercase label above a group of rows. */
@Composable
fun GroupLabel(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text.uppercase(),
        style = Linen.type.overline,
        color = Linen.colors.inkSubtle,
        modifier = modifier.padding(top = 20.dp, bottom = 2.dp),
    )
}

/** One line that says what is missing and how to fill it. */
@Composable
fun EmptyState(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        style = Linen.type.bodySecondary,
        color = Linen.colors.inkMuted,
        modifier = modifier.padding(vertical = 16.dp),
    )
}

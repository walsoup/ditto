package com.walsoup.linen.editorial

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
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
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.walsoup.linen.BadgeTone
import com.walsoup.linen.Hairline
import com.walsoup.linen.Linen
import com.walsoup.linen.LinenDimens

/**
 * Centered set piece: optional symbol, headline, short accent rule, tracked kicker.
 * The symbol is the app's, passed in as text. This is not a logo component.
 */
@Composable
fun HeroCallout(
    headline: String,
    kicker: String,
    modifier: Modifier = Modifier,
    symbol: String? = null,
) {
    val c = Linen.colors
    Column(
        modifier.fillMaxWidth().padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        if (symbol != null) {
            Text(symbol, style = Linen.type.display, color = c.ink, textAlign = TextAlign.Center)
            Spacer(Modifier.height(8.dp))
        }
        Text(headline, style = Linen.type.headline, color = c.ink, textAlign = TextAlign.Center)
        Spacer(Modifier.height(12.dp))
        Box(
            Modifier
                .width(36.dp)
                .height(LinenDimens.Hairline)
                .background(c.accent)
        )
        Spacer(Modifier.height(12.dp))
        Text(
            kicker.uppercase(),
            style = Linen.type.overline,
            color = c.inkMuted,
            textAlign = TextAlign.Center,
        )
    }
}

/** Read-only spec block. Values are monospace. Rows are split by hairlines. */
@Composable
fun KeyValueTable(
    rows: List<Pair<String, String>>,
    modifier: Modifier = Modifier,
) {
    val c = Linen.colors
    Column(modifier.fillMaxWidth()) {
        rows.forEachIndexed { index, (key, value) ->
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(key, style = Linen.type.body, color = c.inkMuted, modifier = Modifier.weight(1f))
                Text(value, style = Linen.type.monoSmall, color = c.ink)
            }
            if (index < rows.lastIndex) Hairline()
        }
    }
}

/**
 * Inline note. A hairline frame plus a short tone bar. Not a filled Material banner.
 */
@Composable
fun CalloutBanner(
    text: String,
    modifier: Modifier = Modifier,
    tone: BadgeTone = BadgeTone.Neutral,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null,
) {
    val c = Linen.colors
    val bar = when (tone) {
        BadgeTone.Neutral -> c.inkSubtle
        BadgeTone.Accent -> c.accent
        BadgeTone.Positive -> c.positive
        BadgeTone.Danger -> c.danger
    }
    val shape = RoundedCornerShape(Linen.shapes.medium)
    Row(
        modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
            .clip(shape)
            .background(c.surface)
            .border(LinenDimens.Hairline, c.hairline, shape),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            Modifier
                .width(3.dp)
                .fillMaxHeight()
                .background(bar)
        )
        Text(
            text,
            style = Linen.type.bodySecondary,
            color = c.ink,
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 12.dp, vertical = 12.dp),
        )
        if (actionLabel != null && onAction != null) {
            Text(
                actionLabel,
                style = Linen.type.label,
                color = c.accent,
                modifier = Modifier
                    .clip(RoundedCornerShape(Linen.shapes.small))
                    .clickable(role = Role.Button, onClick = onAction)
                    .padding(horizontal = 12.dp, vertical = 8.dp),
            )
        }
    }
}

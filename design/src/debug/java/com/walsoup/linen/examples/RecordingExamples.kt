package com.walsoup.linen.examples

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.walsoup.linen.ActionButton
import com.walsoup.linen.ActionStyle
import com.walsoup.linen.Linen
import com.walsoup.linen.LinenSheet
import com.walsoup.linen.RoundIconButton
import com.walsoup.linen.ScreenMargin
import com.walsoup.linen.TopBar
import com.walsoup.linen.audio.LevelMeter
import com.walsoup.linen.audio.RecordButton
import com.walsoup.linen.audio.Waveform
import com.walsoup.linen.audio.formatClock

internal val sampleLevels = List(120) { i ->
    (0.15f + 0.75f * kotlin.math.abs(kotlin.math.sin(i * 0.37f))) * (0.6f + 0.4f * ((i * 7) % 5) / 4f)
}

/**
 * Optional pack study (.audio). Live take: danger status, hero timer, waveform, stop in the thumb zone.
 * Apps that do not record do not import this pack.
 */
@Composable
fun LiveRecordingExample() {
    val c = Linen.colors
    Column(
        Modifier
            .fillMaxSize()
            .background(c.ground)
            .padding(horizontal = ScreenMargin),
    ) {
        TopBar(onBack = {})
        Spacer(Modifier.weight(1f))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(10.dp).clip(CircleShape).background(c.danger))
            Spacer(Modifier.width(8.dp))
            Text("RECORDING", style = Linen.type.overline, color = c.danger)
            Spacer(Modifier.weight(1f))
            LevelMeter(level = { 0.7f }, active = true)
        }
        Spacer(Modifier.height(6.dp))
        Text(formatClock(83_000), style = Linen.type.monoHero, color = c.ink)
        Spacer(Modifier.height(28.dp))
        Waveform(
            levels = sampleLevels.take(64),
            modifier = Modifier.fillMaxWidth().height(72.dp),
            color = c.danger,
            alignEnd = true,
        )
        Spacer(Modifier.weight(1.4f))
        Row(Modifier.padding(bottom = 20.dp)) {
            ActionButton("Pause", onClick = {}, style = ActionStyle.Tonal)
            Spacer(Modifier.width(8.dp))
            RecordButton(
                text = "Stop and keep",
                onClick = {},
                recording = true,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

/**
 * Optional pack study (.audio). Review sheet over the library: mono timer, waveform, one primary action.
 */
@Composable
fun ReviewSheetExample() {
    Box(Modifier.fillMaxSize()) {
        ListScreenExample()
        LinenSheet(onDismiss = {}) {
            Text("NEW TAKE", style = Linen.type.overline, color = Linen.colors.inkMuted)
            Text(formatClock(42_000), style = Linen.type.monoHero, color = Linen.colors.ink)
            Spacer(Modifier.height(16.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                RoundIconButton(Icons.Default.PlayArrow, contentDescription = "Play", onClick = {})
                Spacer(Modifier.width(12.dp))
                Waveform(sampleLevels, Modifier.weight(1f).height(40.dp), progress = 0.35f)
            }
            Spacer(Modifier.height(24.dp))
            Row {
                ActionButton("Discard", onClick = {}, style = ActionStyle.Ghost, icon = Icons.Default.Delete)
                Spacer(Modifier.width(8.dp))
                ActionButton("Share", onClick = {}, style = ActionStyle.Tonal, icon = Icons.Default.Share)
                Spacer(Modifier.width(8.dp))
                ActionButton("Send", onClick = {}, modifier = Modifier.weight(1f))
            }
        }
    }
}

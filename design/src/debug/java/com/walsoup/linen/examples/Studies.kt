package com.walsoup.linen.examples

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.walsoup.linen.ActionButton
import com.walsoup.linen.ActionStyle
import com.walsoup.linen.BadgeTone
import com.walsoup.linen.ChipFlow
import com.walsoup.linen.GroupLabel
import com.walsoup.linen.Linen
import com.walsoup.linen.LinenProgress
import com.walsoup.linen.LinenSheet
import com.walsoup.linen.LinenSlider
import com.walsoup.linen.PageHeader
import com.walsoup.linen.Pill
import com.walsoup.linen.PillStrip
import com.walsoup.linen.PillStyle
import com.walsoup.linen.ScreenMargin
import com.walsoup.linen.SectionTitle
import com.walsoup.linen.SegmentedControl
import com.walsoup.linen.SettingLine
import com.walsoup.linen.StatusBadge
import com.walsoup.linen.SwitchLine
import com.walsoup.linen.choice.OptionCard
import com.walsoup.linen.choice.TileStrip
import com.walsoup.linen.editorial.CalloutBanner
import com.walsoup.linen.editorial.HeroCallout
import com.walsoup.linen.tasks.ResourceRow
import com.walsoup.linen.telemetry.MetricGrid
import com.walsoup.linen.telemetry.MetricReading
import com.walsoup.linen.telemetry.MonoSurface
import com.walsoup.linen.telemetry.StatusHeader

/**
 * The same compact stack, drawn by whoever wraps it in a dialect.
 * The comparison screen nests four themes around this one composable.
 */
@Composable
fun DialectSampleStack() {
    var on by remember { mutableStateOf(true) }
    Column(Modifier.fillMaxWidth().padding(horizontal = ScreenMargin, vertical = 12.dp)) {
        SectionTitle("Status")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Pill("Ink", selected = true, onClick = {}, style = PillStyle.Inverted)
            Pill("Tint", selected = true, onClick = {}, style = PillStyle.Tinted)
            Pill("Line", selected = true, onClick = {}, style = PillStyle.Outlined)
        }
        Spacer(Modifier.height(10.dp))
        BadgeRow()
        SwitchLine("Keep history", checked = on, onCheckedChange = { on = it }, showHairline = false)
        Spacer(Modifier.height(8.dp))
        LinenProgress(0.62f)
        Spacer(Modifier.height(12.dp))
        ActionButton("Primary", onClick = {}, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        ActionButton("Outlined", onClick = {}, style = ActionStyle.Outlined, modifier = Modifier.fillMaxWidth())
    }
}

/**
 * Telemetry study. Status header, metric matrix, monospace log, thumb-zone action.
 * Screenshot default is the Graphite dialect. The screen itself does not name a dialect.
 */
@Composable
fun TelemetryDashboardScreen() {
    Column(Modifier.fillMaxSize().background(Linen.colors.ground)) {
        Column(
            Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = ScreenMargin),
        ) {
            Spacer(Modifier.height(16.dp))
            StatusHeader(
                title = "North line",
                subtitle = "AA:BB:CC:11:22:33",
                state = "Connected",
                stateTone = BadgeTone.Positive,
            )
            Spacer(Modifier.height(16.dp))
            MetricGrid(
                metrics = listOf(
                    MetricReading("BT RTT", "42", "ms"),
                    MetricReading("TCP streams", "7"),
                    MetricReading("DNS cache", "128", "hits"),
                    MetricReading("Transfer", "1.4", "MB", note = "up 0.3 / down 1.1"),
                ),
            )
            Spacer(Modifier.height(16.dp))
            MonoSurface(title = "Live log", modifier = Modifier.height(220.dp)) {
                listOf(
                    "09:00:01  link up",
                    "09:00:02  rtt 42 ms",
                    "09:00:04  stream 7 open",
                    "09:00:06  dns hit 128",
                ).forEach { line ->
                    Text(line, style = Linen.type.monoDense, color = Linen.colors.inkMuted)
                }
            }
        }
        Column(Modifier.padding(horizontal = ScreenMargin, vertical = 12.dp)) {
            ActionButton("Disconnect", onClick = {}, style = ActionStyle.Destructive, modifier = Modifier.fillMaxWidth())
        }
    }
}

/**
 * Control study. Hero, selectable tiles, pill mode, settings rows, thumb-zone action.
 * Screenshot default is the Hanko dialect.
 */
@Composable
fun ControlHubScreen() {
    var mode by remember { mutableStateOf("Day") }
    var tile by remember { mutableStateOf("A") }
    Column(Modifier.fillMaxSize().background(Linen.colors.ground)) {
        Column(
            Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = ScreenMargin),
        ) {
            HeroCallout(headline = "Quiet hours", kicker = "Until 07:00", symbol = "Hh")
            TileStrip(
                items = listOf("A", "B", "C", "D"),
                selected = tile,
                label = { "Set $it" },
                onSelect = { tile = it },
            ) { letter ->
                Text(letter, style = Linen.type.title, color = Linen.colors.ink)
            }
            Spacer(Modifier.height(16.dp))
            PillStrip(
                options = listOf("Day", "Dusk", "Night"),
                selected = mode,
                label = { it },
                onSelect = { mode = it },
                style = PillStyle.Inverted,
            )
            SectionTitle("Config")
            SettingLine("Hold", value = "450 ms", emphasis = true, onClick = {})
            SettingLine("Source", value = "On device", onClick = {})
            SettingLine("Haptics", value = "On", showChevron = false, showHairline = false)
        }
        Column(Modifier.padding(horizontal = ScreenMargin, vertical = 12.dp)) {
            ActionButton("Apply", onClick = {}, modifier = Modifier.fillMaxWidth())
        }
    }
}

/**
 * Resource study. Filter strip, a switch, rows for ready, fetching, and removable states.
 * Screenshot default is the Ochre dialect.
 */
@Composable
fun ResourceManagerScreen() {
    var filter by remember { mutableStateOf("All") }
    var wifi by remember { mutableStateOf(true) }
    Column(
        Modifier
            .fillMaxSize()
            .background(Linen.colors.ground)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = ScreenMargin),
    ) {
        PageHeader(overline = "On device", title = "Packs", lede = "3 packs, 86 MB")
        PillStrip(
            options = listOf("All", "Ready", "Fetching"),
            selected = filter,
            label = { it },
            onSelect = { filter = it },
        )
        Spacer(Modifier.height(8.dp))
        SwitchLine("Download on Wi-Fi only", checked = wifi, onCheckedChange = { wifi = it })
        GroupLabel("Installed")
        ResourceRow(
            title = "Terrain",
            badge = "Ready",
            badgeTone = BadgeTone.Positive,
            meta = "42 MB  ·  on device",
            actionLabel = "Open",
            actionStyle = ActionStyle.Tonal,
            onAction = {},
        )
        ResourceRow(
            title = "Coastline",
            badge = "Fetching",
            badgeTone = BadgeTone.Accent,
            meta = "18 / 40 MB",
            showProgress = true,
            progress = 0.45f,
        )
        ResourceRow(
            title = "Old survey",
            badge = "Idle",
            badgeTone = BadgeTone.Neutral,
            meta = "26 MB",
            actionLabel = "Remove",
            actionStyle = ActionStyle.Outlined,
            onAction = {},
            showHairline = false,
        )
    }
}

/**
 * Controls lab inside a sheet: slider, segments, wrapping chips, option cards, a callout.
 * Screenshot default is the Botanical dialect.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun BadgeRow() {
    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        StatusBadge("Neutral")
        StatusBadge("Accent", BadgeTone.Accent)
        StatusBadge("Ready", BadgeTone.Positive)
        StatusBadge("Fault", BadgeTone.Danger)
    }
}

@Composable
fun ControlsSheetLabScreen() {
    var level by remember { mutableFloatStateOf(0.4f) }
    var segment by remember { mutableIntStateOf(1) }
    var chips by remember { mutableStateOf(setOf("Field")) }
    var option by remember { mutableStateOf("Local") }
    Box(Modifier.fillMaxSize().background(Linen.colors.ground)) {
        Column(Modifier.padding(horizontal = ScreenMargin)) {
            PageHeader(overline = "Lab", title = "Adjust")
        }
        LinenSheet(
            onDismiss = {},
            title = "Adjust",
            lede = "These controls share the dialect. They do not share a product.",
        ) {
            LinenSlider(
                value = level,
                onValueChange = { level = it },
                label = "Threshold",
                valueText = "${(level * 100).toInt()}%",
            )
            Spacer(Modifier.height(8.dp))
            SegmentedControl(
                options = listOf("Low", "Medium", "High"),
                selectedIndex = segment,
                onSelect = { segment = it },
            )
            Spacer(Modifier.height(16.dp))
            ChipFlow(
                options = listOf("Field", "Studio", "Archive", "Shared"),
                selected = chips,
                label = { it },
                onToggle = { name ->
                    chips = if (name in chips) chips - name else chips + name
                },
            )
            Spacer(Modifier.height(16.dp))
            OptionCard(
                title = "On device",
                body = "Work stays on this phone.",
                selected = option == "Local",
                onClick = { option = "Local" },
                badge = "Default",
                badgeTone = BadgeTone.Positive,
            )
            Spacer(Modifier.height(8.dp))
            OptionCard(
                title = "Remote",
                body = "Send a copy when the link is up.",
                selected = option == "Remote",
                onClick = { option = "Remote" },
                badge = "Optional",
            )
            Spacer(Modifier.height(16.dp))
            CalloutBanner(
                text = "Remote is off until a link is chosen.",
                tone = BadgeTone.Accent,
            )
        }
    }
}

package com.walsoup.linen.examples

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.walsoup.linen.ActionButton
import com.walsoup.linen.ActionRow
import com.walsoup.linen.ActionStyle
import com.walsoup.linen.EmptyState
import com.walsoup.linen.GroupLabel
import com.walsoup.linen.Linen
import com.walsoup.linen.PageHeader
import com.walsoup.linen.PillStrip
import com.walsoup.linen.ScreenMargin
import com.walsoup.linen.SectionTitle
import com.walsoup.linen.SegmentedControl
import com.walsoup.linen.SettingLine
import com.walsoup.linen.StatusBadge
import com.walsoup.linen.BadgeTone
import com.walsoup.linen.SwitchLine
import com.walsoup.linen.TextTabs

/**
 * Generic list study. Header, grouped rows, word tabs, one thumb-zone action.
 * Not a recording screen. The host app names the rows.
 */
@Composable
fun ListScreenExample() {
    var tab by remember { mutableStateOf("Library") }
    Column(Modifier.fillMaxSize().background(Linen.colors.ground)) {
        Column(
            Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = ScreenMargin),
        ) {
            PageHeader(overline = "Tuesday 14 October", title = "Library", lede = "4 entries")
            GroupLabel("Today")
            ActionRow(
                title = "North window",
                subtitle = "Skylight, morning",
                meta = "09:12",
                showChevron = true,
                onClick = {},
            )
            ActionRow(
                title = "Field list",
                subtitle = "Things to measure again",
                meta = "08:40",
                showChevron = true,
                onClick = {},
            )
            GroupLabel("Yesterday")
            ActionRow(
                title = "Studio mark",
                subtitle = "A note on the door",
                meta = "22:03",
                showChevron = true,
                onClick = {},
                showHairline = false,
            )
        }
        Column(Modifier.padding(horizontal = ScreenMargin, vertical = 8.dp)) {
            ActionButton("Add entry", onClick = {}, modifier = Modifier.fillMaxWidth())
        }
        TextTabs(
            tabs = listOf("Library", "Settings"),
            selected = tab,
            label = { it },
            onSelect = { tab = it },
        )
    }
}

/**
 * Settings study. Switches, a segmented choice, a status row, an attention row.
 */
@Composable
fun SettingsScreenExample() {
    var keep by remember { mutableStateOf(true) }
    var quiet by remember { mutableStateOf(false) }
    var theme by remember { mutableIntStateOf(0) }
    var density by remember { mutableStateOf("Regular") }
    Column(
        Modifier
            .fillMaxSize()
            .background(Linen.colors.ground)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = ScreenMargin),
    ) {
        PageHeader(overline = "Version 1.4", title = "Settings")
        SectionTitle("Appearance")
        SegmentedControl(
            options = listOf("System", "Light", "Dark"),
            selectedIndex = theme,
            onSelect = { theme = it },
        )
        Spacer(Modifier.height(12.dp))
        PillStrip(
            options = listOf("Compact", "Regular", "Roomy"),
            selected = density,
            label = { it },
            onSelect = { density = it },
        )
        SectionTitle("Library")
        SwitchLine("Keep a history", checked = keep, onCheckedChange = { keep = it }, subtitle = "Entries stay on this device")
        SwitchLine("Quiet hours", checked = quiet, onCheckedChange = { quiet = it })
        SettingLine("Storage", value = "12 MB", onClick = {})
        SettingLine(
            label = "Folder access",
            value = "Not granted",
            warning = true,
            onClick = {},
            showHairline = false,
        )
        Spacer(Modifier.height(16.dp))
        StatusBadge("Local only", BadgeTone.Positive)
    }
}

/** Every button style, an empty line, and a badge row. No recording control. */
@Composable
fun ControlsExample() {
    Column(
        Modifier
            .fillMaxSize()
            .background(Linen.colors.ground)
            .padding(ScreenMargin),
    ) {
        ActionButton("Save", onClick = {}, style = ActionStyle.Primary, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        ActionButton("Rename", onClick = {}, style = ActionStyle.Tonal, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        ActionButton("Details", onClick = {}, style = ActionStyle.Outlined, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        ActionButton("Cancel", onClick = {}, style = ActionStyle.Ghost, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        ActionButton("Delete", onClick = {}, style = ActionStyle.Destructive, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        ActionButton("Disabled", onClick = {}, enabled = false, modifier = Modifier.fillMaxWidth())
        EmptyState("Nothing here yet. Add an entry to fill this list.")
    }
}

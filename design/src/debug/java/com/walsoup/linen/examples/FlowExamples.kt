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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.walsoup.linen.ActionButton
import com.walsoup.linen.ActionRow
import com.walsoup.linen.ActionStyle
import com.walsoup.linen.GroupLabel
import com.walsoup.linen.Linen
import com.walsoup.linen.LinenTextField
import com.walsoup.linen.PillStrip
import com.walsoup.linen.ScreenMargin
import com.walsoup.linen.SectionTitle
import com.walsoup.linen.SwitchLine
import com.walsoup.linen.TopBar
import com.walsoup.linen.editorial.CalloutBanner
import com.walsoup.linen.editorial.KeyValueTable
import com.walsoup.linen.tasks.LinenStep
import com.walsoup.linen.tasks.StepList
import com.walsoup.linen.tasks.StepState
import com.walsoup.linen.BadgeTone

/**
 * Detail study. Back bar, callout, read-only spec table. No player and no waveform.
 */
@Composable
fun NoteDetailExample() {
    val c = Linen.colors
    Column(
        Modifier
            .fillMaxSize()
            .background(c.ground)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = ScreenMargin),
    ) {
        TopBar(onBack = {}, title = "Entry")
        Spacer(Modifier.height(8.dp))
        Text("North window", style = Linen.type.headline, color = c.ink)
        Spacer(Modifier.height(6.dp))
        Text("TUESDAY 14 OCTOBER", style = Linen.type.overline, color = c.inkMuted)
        Spacer(Modifier.height(16.dp))
        CalloutBanner(
            text = "The folder this entry points at is missing on this device.",
            tone = BadgeTone.Danger,
        )
        SectionTitle("Spec")
        KeyValueTable(
            rows = listOf(
                "Room" to "Studio",
                "Updated" to "09:12",
                "Size" to "84 KB",
                "Kept" to "On device",
            ),
        )
    }
}

/**
 * First-run study. Numbered steps from the tasks pack, one next action, a way out.
 */
@Composable
fun OnboardingExample() {
    val c = Linen.colors
    Column(
        Modifier
            .fillMaxSize()
            .background(c.ground)
            .padding(horizontal = ScreenMargin),
    ) {
        Spacer(Modifier.height(48.dp))
        Text("Set up", style = Linen.type.display, color = c.ink)
        Spacer(Modifier.height(8.dp))
        Text(
            "Three steps, then the library is ready. You can leave and come back.",
            style = Linen.type.body,
            color = c.inkMuted,
        )
        Spacer(Modifier.height(12.dp))
        StepList(
            steps = listOf(
                LinenStep("Storage", "So entries can be saved on this device", StepState.Completed),
                LinenStep("Notifications", "A single line when a long task finishes", StepState.Active),
                LinenStep("Finish", "Open the library", StepState.Pending),
            ),
        )
        Spacer(Modifier.weight(1f))
        ActionButton("Continue", onClick = {}, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        ActionButton("Not now", onClick = {}, style = ActionStyle.Ghost, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(20.dp))
    }
}

/** Search study. Field, pill strip, result rows. */
@Composable
fun SearchExample() {
    var query by remember { mutableStateOf("north") }
    var filter by remember { mutableStateOf("All") }
    Column(
        Modifier
            .fillMaxSize()
            .background(Linen.colors.ground)
            .padding(horizontal = ScreenMargin),
    ) {
        TopBar(onBack = {}, title = "Search")
        LinenTextField(query, onValueChange = { query = it }, placeholder = "Search entries")
        Spacer(Modifier.height(12.dp))
        PillStrip(
            options = listOf("All", "Today", "Kept", "Missing"),
            selected = filter,
            label = { it },
            onSelect = { filter = it },
            style = com.walsoup.linen.PillStyle.Outlined,
        )
        GroupLabel("2 results")
        ActionRow(title = "North window", subtitle = "Today, 09:12", meta = "84 KB", showChevron = true, onClick = {})
        ActionRow(
            title = "North stair",
            subtitle = "3 October",
            meta = "12 KB",
            showChevron = true,
            onClick = {},
            showHairline = false,
        )
    }
}

/** Editor study. Fields, one switch, cancel and save in the thumb zone. */
@Composable
fun EditorExample() {
    var title by remember { mutableStateOf("North window") }
    var notes by remember { mutableStateOf("Measure the light again after lunch.") }
    var pinned by remember { mutableStateOf(true) }
    Column(Modifier.fillMaxSize().background(Linen.colors.ground)) {
        Column(
            Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = ScreenMargin),
        ) {
            TopBar(onBack = {}, title = "Edit entry")
            LinenTextField(title, onValueChange = { title = it }, label = "Title")
            Spacer(Modifier.height(12.dp))
            LinenTextField(notes, onValueChange = { notes = it }, label = "Notes", singleLine = false, minLines = 4)
            SectionTitle("Options")
            SwitchLine("Pin to top", checked = pinned, onCheckedChange = { pinned = it }, showHairline = false)
        }
        Column(Modifier.padding(horizontal = ScreenMargin, vertical = 16.dp)) {
            ActionButton("Save", onClick = {}, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(8.dp))
            ActionButton("Cancel", onClick = {}, style = ActionStyle.Outlined, modifier = Modifier.fillMaxWidth())
        }
    }
}

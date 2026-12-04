# Linen

Familial UI foundation for Walsoup apps. Jetpack Compose, package `com.walsoup.linen`, all rights reserved.

Apps that use it are siblings. They share flat surfaces, hairlines, a 60-30-10 split, monospace numbers, and a thumb-zone action. They do not share a palette, a wordmark, or a main screen. Ditto, Serifu, and EasyPan already diverge on purpose. Copying a showcase screen into the next app is the failure this library is built to prevent.

There is no default dialect. `LinenTheme` takes an explicit `LinenDialect`. The four dialects below exist only in the showcase app. They are not in the library artifact.

## The same stack, four dialects

`DialectComparisonScreen` draws one compact stack (pills, badges, a switch, progress, two buttons) in Botanical, Hanko, Graphite, and Ochre. CI captures it on every push to `main`.

| | Light | Dark |
|---|---|---|
| Comparison | ![](screenshots/compare-light.webp) | ![](screenshots/compare-dark.webp) |

| Dialect | Ground | Accent | Danger | Positive | Default shots |
|---|---|---|---|---|---|
| Botanical | cool linen | forest | terracotta | leaf green | List, editor, audio pack, lab, colors |
| Hanko | warm washi | vermilion | vermilion | green | Detail, onboarding, snackbar, control hub |
| Graphite | cool slate | cobalt | coral | live green | Settings, dialog, telemetry, type |
| Ochre | warm sand | brass | brick | moss | Search, sheet, resources, controls |

Shots for new screens land when CI on `main` runs `.github/ci-host/screenshots.sh`. Until then, a missing webp is that capture, not a missing screen.

## Studies

Generic screens are spread across the four dialects so the catalogue is not a wall of one green. Recording screens are an optional pack study, not baseline chrome.

**Screens**

| | List | Detail | Settings | Search | Editor | Onboarding |
|---|---|---|---|---|---|---|
| Dialect | Botanical | Hanko | Graphite | Ochre | Botanical | Hanko |
| Light | ![](screenshots/list-light.webp) | ![](screenshots/detail-light.webp) | ![](screenshots/settings-light.webp) | ![](screenshots/search-light.webp) | ![](screenshots/editor-light.webp) | ![](screenshots/onboarding-light.webp) |
| Dark | ![](screenshots/list-dark.webp) | ![](screenshots/detail-dark.webp) | ![](screenshots/settings-dark.webp) | ![](screenshots/search-dark.webp) | ![](screenshots/editor-dark.webp) | ![](screenshots/onboarding-dark.webp) |

**Overlays**

| | Dialog | Sheet | Snackbar |
|---|---|---|---|
| Dialect | Graphite | Ochre | Hanko |
| Light | ![](screenshots/dialog-light.webp) | ![](screenshots/sheet-light.webp) | ![](screenshots/snackbar-light.webp) |
| Dark | ![](screenshots/dialog-dark.webp) | ![](screenshots/sheet-dark.webp) | ![](screenshots/snackbar-dark.webp) |

**Optional `.audio` pack**

| | Live recording | Review sheet |
|---|---|---|
| Light | ![](screenshots/live-light.webp) | ![](screenshots/review-light.webp) |
| Dark | ![](screenshots/live-dark.webp) | ![](screenshots/review-dark.webp) |

**Pack studies**

| | Telemetry | Control hub | Resources | Controls lab |
|---|---|---|---|---|
| Dialect | Graphite | Hanko | Ochre | Botanical |
| Light | ![](screenshots/telemetry-light.webp) | ![](screenshots/hub-light.webp) | ![](screenshots/resources-light.webp) | ![](screenshots/lab-light.webp) |
| Dark | ![](screenshots/telemetry-dark.webp) | ![](screenshots/hub-dark.webp) | ![](screenshots/resources-dark.webp) | ![](screenshots/lab-dark.webp) |

**Tokens** (whatever dialect the shot used; the switcher can show the others)

| | Controls | Colors | Type | Catalogue |
|---|---|---|---|---|
| Light | ![](screenshots/controls-light.webp) | ![](screenshots/colors-light.webp) | ![](screenshots/type-light.webp) | ![](screenshots/catalog-light.webp) |
| Dark | ![](screenshots/controls-dark.webp) | ![](screenshots/colors-dark.webp) | ![](screenshots/type-dark.webp) | ![](screenshots/catalog-dark.webp) |

The showcase app (`.github/ci-host/showcase`) is the browser: a dialect switcher, then the studies. CI uploads its APK as `showcase-apk`.

## Rules

These outrank any screenshot.

1. **Family DNA.** Flat surfaces, 1dp hairlines, 60-30-10, uppercase tracked section labels, tabular mono for every number, thumb-zone primary action, light and dark together. No purple, no gradients, no glow, no giant round record button.
2. **A dialect is required.** Pass the app's `LinenDialect`. Reading `Linen.colors` outside `LinenTheme` throws. There is no cream fallback.
3. **Roles have meanings the app assigns.** `accent` is the one action. `danger` is destructive or fault. `positive` is ready or connected. Hanko uses vermilion for both accent and danger. Graphite uses cobalt, coral, and a live green. Do not collapse those into "primary and error" without deciding.
4. **Heroes stay in the app.** Shared bones are rows, controls, sheets, progress. The main screen's signature widget is local, built on Linen tokens.
5. **Packs are optional.** `audio`, `telemetry`, `choice`, `editorial`, `tasks`, `overlay`. Import the ones the job needs. Refuse the rest in `DIALECT.md`.

## Using it

Follow [`AGENTS.md`](AGENTS.md). Short version:

1. Put this folder in the host as `linen/` or `design/`. Do not rename a module the app already has.
2. Write `DIALECT.md` and an `AppDialect` before screens.
3. Wrap `setContent` in `LinenTheme(appDialect) { … }`.
4. Build the main screen's hero in the host. Use Linen for the bones.

Do not delete the app's theme files if they describe that app. Do not point the app at a showcase dialect. Syncing this folder must not overwrite `AppDialect`, `DIALECT.md`, or `ui/design/`.

### Requirements

- Compose host. Android application plugin and Compose compiler plugin declared `apply false` in the root `build.gradle.kts`. This module applies `com.android.library` and `org.jetbrains.kotlin.plugin.compose` without versions.
- AGP 9 (built-in Kotlin). On AGP 8, add `id("org.jetbrains.kotlin.android")` here.
- JDK 21, compileSdk 36, minSdk 24.

## Examples

Studies live in [`src/debug/java/com/walsoup/linen/examples/`](src/debug/java/com/walsoup/linen/examples/). The comparison screen lives in the showcase module, because the reference dialects are not library API. Debug source compiles with debug builds and is absent from a release AAR.

`.github/ci-host/readme_examples.py` rewrites the block between the markers. Edit the Kotlin, not the generated snippets. The snippets show how a study is built. They are not screens to paste.

<!-- examples:start -->

### Screens

#### List

Generic list study. Header, grouped rows, word tabs, one thumb-zone action. Not a recording screen. The host app names the rows.

<img src="screenshots/list-light.webp" width="250" alt="List, light"> <img src="screenshots/list-dark.webp" width="250" alt="List, dark">

<details><summary><code>ListScreenExample()</code> in <a href="src/debug/java/com/walsoup/linen/examples/Examples.kt#L41">Examples.kt</a></summary>

```kotlin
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
```

</details>

#### Detail

Detail study. Back bar, callout, read-only spec table. No player and no waveform.

<img src="screenshots/detail-light.webp" width="250" alt="Detail, light"> <img src="screenshots/detail-dark.webp" width="250" alt="Detail, dark">

<details><summary><code>NoteDetailExample()</code> in <a href="src/debug/java/com/walsoup/linen/examples/FlowExamples.kt#L41">FlowExamples.kt</a></summary>

```kotlin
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
```

</details>

#### Settings

Settings study. Switches, a segmented choice, a status row, an attention row.

<img src="screenshots/settings-light.webp" width="250" alt="Settings, light"> <img src="screenshots/settings-dark.webp" width="250" alt="Settings, dark">

<details><summary><code>SettingsScreenExample()</code> in <a href="src/debug/java/com/walsoup/linen/examples/Examples.kt#L92">Examples.kt</a></summary>

```kotlin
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
```

</details>

#### Search

Search study. Field, pill strip, result rows.

<img src="screenshots/search-light.webp" width="250" alt="Search, light"> <img src="screenshots/search-dark.webp" width="250" alt="Search, dark">

<details><summary><code>SearchExample()</code> in <a href="src/debug/java/com/walsoup/linen/examples/FlowExamples.kt#L110">FlowExamples.kt</a></summary>

```kotlin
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
```

</details>

#### Editor

Editor study. Fields, one switch, cancel and save in the thumb zone.

<img src="screenshots/editor-light.webp" width="250" alt="Editor, light"> <img src="screenshots/editor-dark.webp" width="250" alt="Editor, dark">

<details><summary><code>EditorExample()</code> in <a href="src/debug/java/com/walsoup/linen/examples/FlowExamples.kt#L144">FlowExamples.kt</a></summary>

```kotlin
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
```

</details>

#### Onboarding

First-run study. Numbered steps from the tasks pack, one next action, a way out.

<img src="screenshots/onboarding-light.webp" width="250" alt="Onboarding, light"> <img src="screenshots/onboarding-dark.webp" width="250" alt="Onboarding, dark">

<details><summary><code>OnboardingExample()</code> in <a href="src/debug/java/com/walsoup/linen/examples/FlowExamples.kt#L76">FlowExamples.kt</a></summary>

```kotlin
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
```

</details>

#### Confirm dialog

Destructive confirmation over the list. The dialog names what will be lost.

<img src="screenshots/dialog-light.webp" width="250" alt="Confirm dialog, light"> <img src="screenshots/dialog-dark.webp" width="250" alt="Confirm dialog, dark">

<details><summary><code>ConfirmDialogExample()</code> in <a href="src/debug/java/com/walsoup/linen/examples/OverlayExamples.kt#L24">OverlayExamples.kt</a></summary>

```kotlin
@Composable
fun ConfirmDialogExample() {
    Box(Modifier.fillMaxSize()) {
        ListScreenExample()
        ConfirmDialog(
            title = "Delete this entry?",
            text = "North window and its notes will be removed from this device.",
            confirmLabel = "Delete",
            onConfirm = {},
            onDismiss = {},
            destructive = true,
        )
    }
}
```

</details>

#### Picker sheet

Picker study. The sheet component owns the scrim, handle, and insets.

<img src="screenshots/sheet-light.webp" width="250" alt="Picker sheet, light"> <img src="screenshots/sheet-dark.webp" width="250" alt="Picker sheet, dark">

<details><summary><code>PickerSheetExample()</code> in <a href="src/debug/java/com/walsoup/linen/examples/OverlayExamples.kt#L40">OverlayExamples.kt</a></summary>

```kotlin
@Composable
fun PickerSheetExample() {
    var chosen by remember {
        mutableStateOf(mapOf("Mail" to true, "Calendar" to true, "Tasks" to false, "Notes" to false))
    }
    Box(Modifier.fillMaxSize()) {
        SettingsScreenExample()
        LinenSheet(
            onDismiss = {},
            title = "Notify",
            lede = "Only the places you pick get a line when an entry changes.",
        ) {
            chosen.entries.forEachIndexed { i, (name, on) ->
                SwitchLine(
                    name,
                    checked = on,
                    onCheckedChange = { chosen = chosen + (name to it) },
                    showHairline = i < chosen.size - 1,
                )
            }
            Spacer(Modifier.height(16.dp))
            ActionButton("Done", onClick = {}, modifier = Modifier.fillMaxWidth())
        }
    }
}
```

</details>

#### Snackbar

Snackbar above the thumb-zone action.

<img src="screenshots/snackbar-light.webp" width="250" alt="Snackbar, light"> <img src="screenshots/snackbar-dark.webp" width="250" alt="Snackbar, dark">

<details><summary><code>SnackbarExample()</code> in <a href="src/debug/java/com/walsoup/linen/examples/OverlayExamples.kt#L67">OverlayExamples.kt</a></summary>

```kotlin
@Composable
fun SnackbarExample() {
    Box(Modifier.fillMaxSize()) {
        ListScreenExample()
        LinenSnackbar(
            message = "Entry copied.",
            actionLabel = "Undo",
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(horizontal = 14.dp)
                .padding(bottom = 120.dp),
        )
    }
}
```

</details>

### Audio pack

#### Live recording

Optional pack study (.audio). Live take: danger status, hero timer, waveform, stop in the thumb zone. Apps that do not record do not import this pack.

<img src="screenshots/live-light.webp" width="250" alt="Live recording, light"> <img src="screenshots/live-dark.webp" width="250" alt="Live recording, dark">

<details><summary><code>LiveRecordingExample()</code> in <a href="src/debug/java/com/walsoup/linen/examples/RecordingExamples.kt#L45">RecordingExamples.kt</a></summary>

```kotlin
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
```

</details>

#### Review sheet

Optional pack study (.audio). Review sheet over the library: mono timer, waveform, one primary action.

<img src="screenshots/review-light.webp" width="250" alt="Review sheet, light"> <img src="screenshots/review-dark.webp" width="250" alt="Review sheet, dark">

<details><summary><code>ReviewSheetExample()</code> in <a href="src/debug/java/com/walsoup/linen/examples/RecordingExamples.kt#L89">RecordingExamples.kt</a></summary>

```kotlin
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
```

</details>

### Studies

#### Dialect comparison

The same stack four times. This is the picture of familial DNA: structure stays, skin changes, and none of the four is a host app.

<img src="screenshots/compare-light.webp" width="250" alt="Dialect comparison, light"> <img src="screenshots/compare-dark.webp" width="250" alt="Dialect comparison, dark">

<details><summary><code>DialectComparisonScreen()</code> in <a href=".github/ci-host/showcase/src/main/java/com/walsoup/linen/showcase/Comparison.kt#L24">Comparison.kt</a></summary>

```kotlin
@Composable
fun DialectComparisonScreen() {
    val dark = isSystemInDarkTheme()
    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
    ) {
        ShowcaseDialects.forEach { (name, dialect) ->
            LinenTheme(dialect = dialect, darkTheme = dark) {
                Column(
                    Modifier
                        .fillMaxWidth()
                        .background(Linen.colors.ground),
                ) {
                    Text(
                        text = name.uppercase(),
                        style = Linen.type.overline,
                        color = Linen.colors.inkSubtle,
                        modifier = Modifier.padding(start = ScreenMargin, top = ScreenMargin),
                    )
                    DialectSampleStack()
                    Hairline()
                }
            }
        }
    }
}
```

</details>

#### Telemetry

Telemetry study. Status header, metric matrix, monospace log, thumb-zone action. Screenshot default is the Graphite dialect. The screen itself does not name a dialect.

<img src="screenshots/telemetry-light.webp" width="250" alt="Telemetry, light"> <img src="screenshots/telemetry-dark.webp" width="250" alt="Telemetry, dark">

<details><summary><code>TelemetryDashboardScreen()</code> in <a href="src/debug/java/com/walsoup/linen/examples/Studies.kt#L86">Studies.kt</a></summary>

```kotlin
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
```

</details>

#### Control hub

Control study. Hero, selectable tiles, pill mode, settings rows, thumb-zone action. Screenshot default is the Hanko dialect.

<img src="screenshots/hub-light.webp" width="250" alt="Control hub, light"> <img src="screenshots/hub-dark.webp" width="250" alt="Control hub, dark">

<details><summary><code>ControlHubScreen()</code> in <a href="src/debug/java/com/walsoup/linen/examples/Studies.kt#L133">Studies.kt</a></summary>

```kotlin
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
```

</details>

#### Resources

Resource study. Filter strip, a switch, rows for ready, fetching, and removable states. Screenshot default is the Ochre dialect.

<img src="screenshots/resources-light.webp" width="250" alt="Resources, light"> <img src="screenshots/resources-dark.webp" width="250" alt="Resources, dark">

<details><summary><code>ResourceManagerScreen()</code> in <a href="src/debug/java/com/walsoup/linen/examples/Studies.kt#L176">Studies.kt</a></summary>

```kotlin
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
```

</details>

#### Controls lab

<img src="screenshots/lab-light.webp" width="250" alt="Controls lab, light"> <img src="screenshots/lab-dark.webp" width="250" alt="Controls lab, dark">

<details><summary><code>ControlsSheetLabScreen()</code> in <a href="src/debug/java/com/walsoup/linen/examples/Studies.kt#L242">Studies.kt</a></summary>

```kotlin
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
```

</details>

### Tokens

#### Controls

Every button style, an empty line, and a badge row. No recording control.

<img src="screenshots/controls-light.webp" width="250" alt="Controls, light"> <img src="screenshots/controls-dark.webp" width="250" alt="Controls, dark">

<details><summary><code>ControlsExample()</code> in <a href="src/debug/java/com/walsoup/linen/examples/Examples.kt#L136">Examples.kt</a></summary>

```kotlin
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
```

</details>

#### Colors

Every color role in the active dialect. The values change when the dialect or the theme changes.

<img src="screenshots/colors-light.webp" width="250" alt="Colors, light"> <img src="screenshots/colors-dark.webp" width="250" alt="Colors, dark">

<details><summary><code>ColorsExample()</code> in <a href="src/debug/java/com/walsoup/linen/examples/TokenExamples.kt#L34">TokenExamples.kt</a></summary>

```kotlin
@Composable
fun ColorsExample() {
    val c = Linen.colors
    val roles = listOf(
        "ground" to c.ground,
        "surface" to c.surface,
        "surfaceMuted" to c.surfaceMuted,
        "hairline" to c.hairline,
        "ink" to c.ink,
        "inkMuted" to c.inkMuted,
        "inkSubtle" to c.inkSubtle,
        "accent" to c.accent,
        "onAccent" to c.onAccent,
        "accentMuted" to c.accentMuted,
        "accentContainer" to c.accentContainer,
        "danger" to c.danger,
        "onDanger" to c.onDanger,
        "positive" to c.positive,
        "onPositive" to c.onPositive,
        "scrim" to c.scrim,
    )
    Column(
        Modifier
            .fillMaxSize()
            .background(c.ground)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = ScreenMargin),
    ) {
        TopBar(onBack = {}, title = "Colors")
        Spacer(Modifier.padding(top = 8.dp))
        roles.chunked(2).forEach { pair ->
            Row(Modifier.padding(vertical = 8.dp)) {
                pair.forEach { (name, color) ->
                    Row(Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
                        BoxSwatch(color)
                        Spacer(Modifier.width(10.dp))
                        Column {
                            Text(name, style = Linen.type.label, color = c.ink)
                            Text(color.hex(), style = Linen.type.monoTiny, color = c.inkMuted)
                        }
                    }
                }
            }
        }
    }
}
```

</details>

#### Type

The type scale of the active dialect, each style set in its own sample.

<img src="screenshots/type-light.webp" width="250" alt="Type, light"> <img src="screenshots/type-dark.webp" width="250" alt="Type, dark">

<details><summary><code>TypeExample()</code> in <a href="src/debug/java/com/walsoup/linen/examples/TokenExamples.kt#L94">TokenExamples.kt</a></summary>

```kotlin
@Composable
fun TypeExample() {
    val c = Linen.colors
    val t = Linen.type
    val styles: List<Triple<String, String, TextStyle>> = listOf(
        Triple("display", "Library", t.display),
        Triple("headline", "North window", t.headline),
        Triple("title", "Settings", t.title),
        Triple("body", "Entries stay on this device", t.body),
        Triple("bodySecondary", "4 entries", t.bodySecondary),
        Triple("caption", "Today, 09:12", t.caption),
        Triple("overline", "TUESDAY 14 OCTOBER", t.overline),
        Triple("label", "Save", t.label),
        Triple("monoHero", "01:23", t.monoHero),
        Triple("monoDock", "00:42", t.monoDock),
        Triple("monoSmall", "01:11", t.monoSmall),
        Triple("monoDense", "rtt 42 ms", t.monoDense),
        Triple("monoTiny", "07", t.monoTiny),
    )
    Column(
        Modifier
            .fillMaxSize()
            .background(c.ground)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = ScreenMargin),
    ) {
        TopBar(onBack = {}, title = "Type")
        styles.forEach { (name, sample, style) ->
            Column(Modifier.padding(vertical = 6.dp)) {
                Text(sample, style = style, color = c.ink, maxLines = 1)
                Text(
                    "$name  ${style.fontSize.value.toInt()}/${style.lineHeight.value.toInt()}",
                    style = t.monoTiny,
                    color = c.inkSubtle,
                )
            }
        }
    }
}
```

</details>

<!-- examples:end -->

## Tokens

[`tokens.json`](tokens.json) is the same contract for non-Compose ports, including GTK on the `desktop` branch.

Role names changed in v2. Map old names across, then delete them:

| Old | New |
|---|---|
| `bg` | `ground` |
| `container` | `accentContainer` |
| `containerLow` | `surfaceMuted` |
| `text` / `textSecondary` / `muted` | `ink` / `inkMuted` / `inkSubtle` |
| `primary` / `onPrimary` | `accent` / `onAccent` |
| `rec` | `danger` |
| `recSoft` | removed. Use `danger` as ink or a bar |
| `inactive` | `hairline` or `surfaceMuted` |

`positive` / `onPositive` and `accentMuted` are new. Botanical's forest/terracotta values are under `dialects.botanical` as a reference, not as the root palette.

### Type

| Style | Size / line | Weight | Use |
|---|---|---|---|
| `display` | 44 / 46, tracking -2 | SemiBold, or the dialect's display weight | Wordmark |
| `headline` | 34 / 38 | display weight | Large heading |
| `title` | 19 / 24 | SemiBold | Screen and sheet titles |
| `body` | 15 / 21 | Regular | Rows, prose |
| `bodySecondary` | 14 / 20 | Regular | Ledes, secondary sentences |
| `caption` | 12 / 16 | Regular | Subtitles |
| `overline` | 12 / 16, tracking +0.8, uppercase | Medium | Section and group labels |
| `label` | 14 / 18 | SemiBold | Buttons, pills |
| `monoHero` | 54 / 60, tnum | SemiBold | One live number |
| `monoDock` | 17 / 22, tnum | SemiBold | A metric or a dock timer |
| `monoSmall` | 13 / 18, tnum | Medium | Facts, durations |
| `monoDense` | 11 / 14, tnum | Medium | Log lines |
| `monoTiny` | 12 / 16, tnum | Medium | Indexes, addresses |

Families (`display`, `body`, `mono`) belong to the dialect. The scale does not.

### Shape and spacing

Default corners: `small` 7, `medium` 12, `large` 24, `pill` 23. A dialect may override them. Hanko, Graphite, and Ochre do.

| Token | Value |
|---|---|
| `ScreenMargin` | 24dp |
| `RowMinHeight` | 52dp |
| `TouchTarget` | 44dp |
| `ButtonHeight` | 48dp |
| `PillHeight` | 44dp |
| `DockHeight` | 64dp |
| `Hairline` | 1dp |

## Components

Core, `com.walsoup.linen`:

| Component | What it is |
|---|---|
| `LinenDialect` | Colors, type voice, corner scale. Required. |
| `LinenTheme(dialect)` | Applies the dialect. No default argument. |
| `PageHeader` / `TopBar` / `Wordmark` | Titles. `Wordmark` takes an optional mark slot and does not draw a period. |
| `SectionTitle` / `GroupLabel` / `Hairline` / `EmptyState` | Structure. |
| `SettingLine` / `SwitchLine` | Settings. |
| `FactRow` / `ActionRow` | A mono fact, or a row with a badge and a trailing action or chevron. |
| `ActionButton` | `Primary`, `Tonal`, `Outlined`, `Ghost`, `Destructive`. |
| `RoundIconButton` | 44dp. Real content description. |
| `Pill` / `PillStrip` / `ChipFlow` | `Inverted`, `Tinted`, `Outlined`. Check and leading icon are opt-in. |
| `SegmentedControl` | 2–4 segments, hairline frame, ink-on-ground selection. |
| `StatusBadge` | `Neutral`, `Accent`, `Positive`, `Danger`. |
| `LinenTextField` / `LinenSlider` / `LinenProgress` | Field, flat slider with a mono readout, thin bar. Null progress is indeterminate. |
| `LinenSheet` | Scrim, handle, surface, no elevation. |
| `ConfirmDialog` / `LinenSnackbar` | Confirm what is lost. Snackbar is ink on the dialect's ink, not a hardcoded cream. |
| `Linen.dimens` | Rhythm. Safe to read without a theme. Colors, type, and shapes are not. |

Optional packs:

| Pack | Components |
|---|---|
| `.audio` | `RecordDock`, `RecordButton`, `LevelMeter`, `Waveform`, `TrackRow`, `formatClock` |
| `.telemetry` | `StatusHeader`, `MetricGrid`, `MonoSurface` |
| `.choice` | `SelectionTile`, `TileStrip`, `OptionCard` |
| `.editorial` | `HeroCallout`, `KeyValueTable`, `CalloutBanner` |
| `.tasks` | `ResourceRow`, `StepList` |
| `.overlay` | `LinenDialect.toOverlayPalette()` → light and dark ARGB plus dp/sp |

No host mark belongs in any of these. No セ, no crossed arrows, no recorder chrome outside `.audio`.

## Files

| File | Contents |
|---|---|
| `Dialect.kt` | `LinenDialect`, `LinenColorScheme`, `LinenShapes` |
| `Type.kt` | `linenTypography`, the shared scale |
| `Theme.kt` | `LinenTheme`, `Linen`, `LinenDimens` |
| `Structure.kt` | Headers, hairline, empty state |
| `Lines.kt` | Setting, switch, fact, and action rows |
| `Controls.kt` | Buttons, pills, segments, slider, tabs, field |
| `Overlays.kt` | Dialog, snackbar, badge, progress, sheet |
| `audio/` `telemetry/` `choice/` `editorial/` `tasks/` `overlay/` | Optional packs |
| `examples/` | Debug studies. Not a screen kit |
| `tokens.json` | The contract, plus the four reference dialects |
| `AGENTS.md` | The appropriation gate |
| `.github/ci-host/showcase/` | Dialect switcher and the comparison screen |

## Changing Linen

Edit the system in [walsoup/linen](https://github.com/walsoup/linen), then copy this folder over a host's `:linen` or `:design` module. That copy must not replace the host's dialect, `DIALECT.md`, or hero UI. When a role or a dimens changes, update `tokens.json` in the same commit, and the GTK stylesheet on `desktop` if a role it binds has moved.

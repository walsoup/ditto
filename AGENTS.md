# Workspace Guidelines & Project Rules

## 1. Developer Identity & Licensing
- **Developer Name**: `walsoup`
- **Default License**: MIT License
- All "About", "Legal", Settings screens, or open source metadata must attribute `walsoup` and use the MIT License.
- **Package & Application ID**: Always use `com.walsoup.<appname_lowercase>` (never use boilerplate `com.example.*`).
- **FileProvider Authority**: Use `${applicationId}.provider` in `AndroidManifest.xml` and `"${context.packageName}.provider"` in Kotlin.

## 2. UI

Linen v2 lives in `design/` (`com.walsoup.linen`, module `:design`). Read `design/AGENTS.md` for the family rules and `app/src/main/java/com/walsoup/ditto/ui/design/DIALECT.md` for this app.

- Wrap the root in `LinenTheme(dialect = DittoDialect)`. There is no default dialect.
- Do not import the showcase dialects. Do not start a screen from a showcase study.
- Do not migrate screens onto Tumble / Shore. Do not add files under `ui/tumble/`.
- Banned: purple, gradients, glow, neon, a giant circular record button.
- The green period on the wordmark is Ditto's mark. Pass `DittoPeriodMark`. It is not drawn automatically.
- Syncing `~/side/linen` replaces `design/` only. It must not overwrite `DittoDialect`, `DIALECT.md`, or the bubble.

## 3. Ergonomics & Audio Recording Controls

Recording UI is `com.walsoup.linen.audio`.

- **NO Large Circular Record Buttons**: Do not generate oversized circular FABs for recording.
- **Thumb-Zone Recording Dock**: `RecordDock`, a horizontal pill in the bottom thumb zone:
  1. Monospace digital elapsed timer (`00:00`).
  2. Vertical real-time amplitude/level meter.
  3. Compact pill button (44dp) with explicit padding and `maxLines = 1`.

## 4. Communication Style (/i-have-adhd)
- **Action First**: Lead directly with the immediate next action.
- **Structured**: Use numbered task lists with fewer than 5 items.
- **Time Estimates**: Provide specific time estimates for each task (e.g., `(~1 minute)`).
- **Zero Filler**: No preamble, conversational pleasantries, or recaps.

## 5. Build Environment & Hardware Deployment
- **Java Home**: Android Gradle builds require JDK 21 at `~/.local/jdk-21`.
  - Always export:
    ```bash
    export JAVA_HOME="$HOME/.local/jdk-21"
    export PATH="$JAVA_HOME/bin:$PATH"
    ```
- **Device Deployment**:
  - Detect attached devices via `adb devices`.
  - Install built debug APKs with `adb install -r -d <apk-path>`.
  - Launch main activity with `adb shell am start -n <applicationId>/<namespace>.MainActivity` (debug id is `com.walsoup.ditto.debug`; the `.MainActivity` shorthand does not resolve with the debug suffix).

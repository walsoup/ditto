# Linen

Linen is the familial UI foundation for Walsoup apps (`com.walsoup.linen`). Siblings share structural DNA. They do not share a skin.

Ditto, Serifu, and EasyPan already prove the point: same bones, different dialects. A screen that still looks like Ditto after you swap the app name is a failed use of this folder.

Reference dialects in the showcase (`Botanical`, `Hanko`, `Graphite`, `Ochre`) are pictures of that idea. They are not in the library. Do not import them. Do not reproduce one of them as the host app.

## Appropriation gate

Before writing screens, the host app needs both of these. If either is missing, write it before any UI:

1. `DIALECT.md` in the host app (next to its UI code, not inside this module).
2. An `AppDialect : LinenDialect` the app actually passes to `LinenTheme`.

`DIALECT.md` names:

- The physical metaphor and the core object (a take, a page, a link). Not "item".
- Light and dark palettes, and what `accent`, `danger`, and `positive` mean here. They may be the same hue. They may not be forest green.
- Typography voice: `display` and `body` families. `mono` stays monospace for every number, timer, size, and address.
- The brand mark and the top bar. A colored wordmark period is not the default. Pass a mark only if the app has one.
- The hero widget the main screen needs, which you will build in the host app.
- Which optional packs the app adopts, and which it refuses.

`LinenTheme` has no default dialect. `Linen.colors`, `Linen.type`, `Linen.shapes`, and `Linen.dialect` throw outside `LinenTheme`. That is intentional. A missing theme must not paint another app's palette.

## Three layers

**Layer 1, family DNA. Not optional.**

- Flat surfaces. No elevation, no drop shadow as decoration.
- 1dp hairlines between sections. A card only when something actually floats (dialog, sheet, overlay).
- 60-30-10: most of the screen is `ground` and `surface`, structure is hairline and ink, one accent does the work.
- Generous row rhythm. Use `Linen.dimens`. Do not invent a tighter density to look custom.
- Section labels are uppercase and tracked.
- Every metric, timer, size, count, and address uses a `mono*` style.
- The primary action sits in the thumb zone.
- Light and dark are both first class. Read tokens. Do not put hex in a screen.
- Banned: purple, gradients, glow, neon, a giant circular record button.

**Layer 2, shared bones.**

Import `com.walsoup.linen` for settings, rows, pills, segmented controls, badges, sliders, progress, sheets, dialogs, snackbars, fields, headers.

Pull an optional pack only when the app's job needs it:

| Pack | Use when | Refuse when |
|---|---|---|
| `com.walsoup.linen.audio` | The app records or plays timed audio | It does not. No dock "for later". |
| `com.walsoup.linen.telemetry` | The screen is a live instrument: metrics, a log, a link state | The screen is a library or a reader |
| `com.walsoup.linen.choice` | A short set of modes with a glyph or a sentence | You only need a pill or a segment |
| `com.walsoup.linen.editorial` | A set piece, a spec block, a quiet note | You are decorating a form |
| `com.walsoup.linen.tasks` | Downloads, installs, or a numbered setup | The list is not work-in-progress |
| `com.walsoup.linen.overlay` | A classic `View` / `WindowManager` HUD | The UI is Compose. Use `Linen.colors` |

`LinenDialect.toOverlayPalette()` gives both light and dark ARGB palettes plus dp/sp metrics. Do not hand-copy hex into a View.

**Layer 3, hero craft. Required on the main screen.**

Do not build the app's main screen out of a generic settings list. Build the hero in the host app from `Linen.colors`, `Linen.type`, `Linen.shapes`, and `Linen.dimens`. The seal, the logotype, the tunnel mark, the record bubble: those stay in the app. Do not add them to this module.

## Anti-clone

- Do not start from the closest showcase screen. The studies are there to show the bones under four skins, and to show the audio pack as optional.
- Do not default to forest, sage, or terracotta unless this app's domain earns that palette. Botanical is a reference, not the house style.
- Do not retint Botanical with `copy(accent = …)` and call it a dialect. Write the roles.
- Do not delete the host's theme, color, or type files to "comply". If they describe this app, they are the dialect. Point them at `LinenTheme(appDialect)`.
- Do not add a host's branding, copy, or glyph to this module.

## Module and sync

- Mount this folder as `:linen` or `:design`. Do not rename a module the app already has.
- Syncing `~/side/linen` over a host replaces this library only. It must not overwrite `AppDialect`, `DIALECT.md`, or the host's `ui/design/`.
- Change shared bones here. Change the app's hero in the app. A new semantic color is a dialect field, not a hex in a screen.
- When a token changes, update `tokens.json` in the same edit. The desktop/GTK stylesheet on the `desktop` branch speaks these role names (`ground`, `accent`, `danger`, `positive`, …). Old names (`bg`, `primary`, `rec`, `recSoft`, `container`, `muted`) are retired. There is no `recSoft` slot; a danger note uses `danger` as ink or as a bar, not a second washed red.

## Color roles

| Role | Use |
|---|---|
| `ground` | Screen background |
| `surface` | Sheets, dialogs, docks, raised wells |
| `surfaceMuted` | Sunken wells, segmented track, quiet badge fill |
| `hairline` | 1dp rules and borders |
| `ink` / `inkMuted` / `inkSubtle` | Primary text, secondary text, kickers and hints |
| `accent` / `onAccent` | The one main action and selection |
| `accentMuted` | Accent used as a border or as text on `ground` |
| `accentContainer` | Quiet fill behind accent content (a tonal button, a tinted pill) |
| `danger` / `onDanger` | Destructive, fault, live-stop. Not a second accent for decoration |
| `positive` / `onPositive` | Ready, connected, completed. Distinct from `accent` when the app needs both |
| `scrim` | Behind sheets and dialogs |

## Components

| Need | Use |
|---|---|
| Main screen title | `PageHeader`. Pass `mark` only for the app's own mark |
| Secondary screen title | `TopBar` |
| Wordmark | `Wordmark`. No automatic period |
| Section / group | `SectionTitle` / `GroupLabel` |
| Divider | `Hairline` |
| Setting that navigates or toggles | `SettingLine` / `SwitchLine` |
| Read-only fact | `FactRow` |
| Row that acts | `ActionRow` |
| Buttons | `ActionButton`: `Primary`, `Tonal`, `Outlined`, `Ghost`, `Destructive` |
| Icon button | `RoundIconButton` with a real description |
| One of a few | `Pill` (`Inverted`, `Tinted`, `Outlined`), `PillStrip`, `ChipFlow`, `SegmentedControl` |
| Status | `StatusBadge` (`Neutral`, `Accent`, `Positive`, `Danger`) |
| Progress | `LinenProgress` (null = indeterminate) |
| Slider | `LinenSlider` with a tabular `valueText` |
| Field | `LinenTextField` |
| Sheet | `LinenSheet` |
| Confirm | `ConfirmDialog`. Say what will be lost |
| Brief confirmation | `LinenSnackbar` |
| Empty | `EmptyState` |
| Record / stop | `com.walsoup.linen.audio.RecordButton` or `RecordDock`. Never a round FAB |

Screen padding is `LinenDimens.ScreenMargin` (24dp). Rows run inside it.

Showcase studies and the screenshot catalogue live in debug sources and in `.github/ci-host/showcase`. They are not templates.

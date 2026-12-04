# Ditto dialect

Ditto is a voice notebook. The object is a take: a short recording that pastes into a chat. The look is Botanical. It is not the showcase `BotanicalDialect`, and it is not Tumble or Shore.

## Color

Light ground is linen `#FAF9F6`. Dark ground is `#121513`. Forest is `accent` (`#2D6A4F` / `#7DBB9B`). Terracotta is `danger` (`#D47255` / `#E08A6E`), including stop. `onDanger` stays white in both themes, which is how the stop button was drawn.

`recSoft` is not a Linen v2 role. The old wash is still `#FBF0EC` in light and `#33241F` in dark (`DittoDangerSoft`). Idle meters use the old inactive gray (`#D0D7D3` / `#3A433E`).

`positive` is leaf green from the botanical reference. Current screens do not use it.

## Type and mark

System sans for words, monospace for timers, durations, and counts. The wordmark keeps Ditto's green period. `Wordmark` no longer draws one on its own. Pass `DittoPeriodMark` through `PageHeader`'s `mark` slot.

Settings chips stay 36dp with 10dp corners and a check when selected (`DittoChoice`). Linen v2 has a single `pill` radius shared with buttons, and its leading slot is an icon, so the color swatch cannot live there. Buttons use the 23dp pill radius this app already used.

## Packs

Adopt `com.walsoup.linen.audio`: `RecordDock`, `RecordButton`, `Waveform`, `LevelMeter`, `TrackRow`, `formatClock`. The dock is a horizontal pill in the thumb zone. Never a large round record button.

Refuse `.telemetry`, `.choice`, `.editorial`, `.tasks`, and `.overlay`. The bubble is app code. It reads `DittoDialect.lightColors` the way it used to read the light palette. Do not rebuild it as a Linen showcase screen.

## Sync

`design/` is the vendored library, module `:design`. Syncing `~/side/linen` replaces that library only. It must not overwrite this file, `DittoDialect`, or the bubble. Do not add files under `ui/tumble/`.

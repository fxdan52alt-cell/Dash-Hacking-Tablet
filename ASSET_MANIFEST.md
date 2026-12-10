# ASSET_MANIFEST.md

Namespace `dashtablet`. Root: `src/main/resources/assets/dashtablet/textures/`. Format for all: **PNG, RGBA 8-bit, no interlace**.
Every file below **already exists as a generated placeholder** (see MISSING_ASSETS.md). Replace in place; keep the filename and path.
Resource-location form: `dashtablet:<path without textures/ and .png>`; GUI sprites use `dashtablet:tablet/button` style IDs relative to `gui/sprites/`.

| # | File (relative to textures/) | Size | Purpose | Feature |
|---|---|---|---|---|
| 1 | `item/hacking_tablet.png` | 16x16 | Tablet item icon (inventory, hand) | TAB-01 |
| 2 | `gui/tablet/background.png` | 256x256 | Tablet screen backdrop | TAB-03 |
| 3 | `gui/tablet/scanline.png` | 256x16 | Animated scanline strip (optional .mcmeta animation, frames stacked vertically as 256x16 each) | TAB-04 |
| 4 | `gui/sprites/tablet/panel.png` | 32x32 (nine-slice, border 4) | Generic panel | TAB-03 |
| 5 | `gui/sprites/tablet/button.png` | 200x20 (nine-slice, border 3) | Button, normal | TAB-09 |
| 6 | `gui/sprites/tablet/button_highlighted.png` | 200x20 (nine-slice, border 3) | Button, hovered | TAB-09 |
| 7 | `gui/sprites/tablet/button_disabled.png` | 200x20 (nine-slice, border 3) | Button, disabled | TAB-09 |
| 8 | `gui/sprites/tablet/tab.png` | 32x24 (nine-slice, border 3) | Category tab, normal | TAB-05 |
| 9 | `gui/sprites/tablet/tab_selected.png` | 32x24 (nine-slice, border 3) | Category tab, selected | TAB-05 |
| 10 | `gui/sprites/tablet/search_field.png` | 200x20 (nine-slice, border 3) | Search box background | TAB-07 |
| 11 | `gui/sprites/tablet/status_online.png` | 8x8 | Status: player available / consented | TAB-08 |
| 12 | `gui/sprites/tablet/status_offline.png` | 8x8 | Status: unavailable | TAB-08 |
| 13 | `gui/sprites/tablet/status_active.png` | 8x8 | Status: effect running | TAB-08 |
| 14 | `gui/sprites/tablet/status_error.png` | 8x8 | Status: error | TAB-08 |
| 15 | `gui/sprites/tablet/icon_infection_access.png` | 16x16 | Category icon 1 | TAB-05 |
| 16 | `gui/sprites/tablet/icon_player_effects.png` | 16x16 | Category icon 2 | TAB-05 |
| 17 | `gui/sprites/tablet/icon_inventory_visual.png` | 16x16 | Category icon 3 | TAB-05 |
| 18 | `gui/sprites/tablet/icon_fake_events_chat.png` | 16x16 | Category icon 4 | TAB-05 |
| 19 | `gui/sprites/tablet/icon_pc_pranks.png` | 16x16 | Category icon 5 | TAB-05 |
| 20 | `gui/sprites/tablet/icon_world_server.png` | 16x16 | Category icon 6 | TAB-05 |
| 21 | `gui/sprites/tablet/icon_settings.png` | 16x16 | Settings icon | TAB-10 |
| 22 | `gui/sprites/tablet/icon_logs.png` | 16x16 | Activity log icon | TAB-11 |
| 23 | `gui/overlay/corruption_purple.png` | 256x256 (tileable, semi-transparent) | Purple corruption overlay | IVX-01 |
| 24 | `gui/overlay/distortion_noise.png` | 256x256 (tileable, semi-transparent) | Screen distortion noise | PFX-03 |
| 25 | `gui/overlay/missing_texture.png` | 16x16 | Simulated missing-texture pattern | IVX-02 |
| 26 | `gui/sprites/overlay/fake_error_window.png` | 32x32 (nine-slice, border 4) | Fake error window frame | PCP-02 |
| 27 | `gui/sprites/overlay/usb_toast.png` | 160x32 (nine-slice, border 4) | Fake USB notification toast | PCP-03 |
| 28 | `gui/sprites/overlay/terminal_bg.png` | 32x32 (nine-slice, border 3) | Fake terminal background | PCP-01 |
| 29 | `particle/corruption.png` | 8x8 | Corruption particle (used if/when particle added, Phase 5) | IVX-01 |

## Not required / not used yet
Block textures, animation frames beyond `scanline.png`, extra particles, extra item textures: the mod defines none. If you want more
(e.g. a block), tell the developer; the manifest will be extended first, code second.

## Rules
- Nine-slice sprites keep their `.png.mcmeta` next to the PNG (`gui.scaling.type = nine_slice`, `width`, `height`, `border`). If you change
  a nine-slice PNG's size, edit its `.mcmeta` `width`/`height` to match.
- Animated textures use a standard `.png.mcmeta` `animation` block; tall PNG, square frames.
- All references live in `asset/ModTextures.java` (Phase 2). Adding a new texture = add a row here, add a constant there.
- If a file is missing at runtime the mod draws a programmatic fallback (Phase 2) instead of the pink/black checker.
- A resource pack can override any path above without editing the jar.

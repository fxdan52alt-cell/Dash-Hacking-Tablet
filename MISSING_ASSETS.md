# MISSING_ASSETS.md

All 29 textures are currently **generated placeholders** (flat dark-purple boxes, dots, diamonds). Tick a row when you replace it with your own art.

| Done | File | Size |
|---|---|---|
| [ ] | `item/hacking_tablet.png` | 16x16 |
| [ ] | `gui/tablet/background.png` | 256x256 |
| [ ] | `gui/tablet/scanline.png` | 256x16 |
| [ ] | `gui/sprites/tablet/panel.png` | 32x32 (nine-slice, border 4) |
| [ ] | `gui/sprites/tablet/button.png` | 200x20 (nine-slice, border 3) |
| [ ] | `gui/sprites/tablet/button_highlighted.png` | 200x20 (nine-slice, border 3) |
| [ ] | `gui/sprites/tablet/button_disabled.png` | 200x20 (nine-slice, border 3) |
| [ ] | `gui/sprites/tablet/tab.png` | 32x24 (nine-slice, border 3) |
| [ ] | `gui/sprites/tablet/tab_selected.png` | 32x24 (nine-slice, border 3) |
| [ ] | `gui/sprites/tablet/search_field.png` | 200x20 (nine-slice, border 3) |
| [ ] | `gui/sprites/tablet/status_online.png` | 8x8 |
| [ ] | `gui/sprites/tablet/status_offline.png` | 8x8 |
| [ ] | `gui/sprites/tablet/status_active.png` | 8x8 |
| [ ] | `gui/sprites/tablet/status_error.png` | 8x8 |
| [ ] | `gui/sprites/tablet/icon_infection_access.png` | 16x16 |
| [ ] | `gui/sprites/tablet/icon_player_effects.png` | 16x16 |
| [ ] | `gui/sprites/tablet/icon_inventory_visual.png` | 16x16 |
| [ ] | `gui/sprites/tablet/icon_fake_events_chat.png` | 16x16 |
| [ ] | `gui/sprites/tablet/icon_pc_pranks.png` | 16x16 |
| [ ] | `gui/sprites/tablet/icon_world_server.png` | 16x16 |
| [ ] | `gui/sprites/tablet/icon_settings.png` | 16x16 |
| [ ] | `gui/sprites/tablet/icon_logs.png` | 16x16 |
| [ ] | `gui/overlay/corruption_purple.png` | 256x256 (tileable, semi-transparent) |
| [ ] | `gui/overlay/distortion_noise.png` | 256x256 (tileable, semi-transparent) |
| [ ] | `gui/overlay/missing_texture.png` | 16x16 |
| [ ] | `gui/sprites/overlay/fake_error_window.png` | 32x32 (nine-slice, border 4) |
| [ ] | `gui/sprites/overlay/usb_toast.png` | 160x32 (nine-slice, border 4) |
| [ ] | `gui/sprites/overlay/terminal_bg.png` | 32x32 (nine-slice, border 3) |
| [ ] | `particle/corruption.png` | 8x8 |

Regenerate placeholders any time with `python3 tools/generate_placeholders.py` (never overwrites existing files; `--force` does).
No artwork blocks any programming phase.

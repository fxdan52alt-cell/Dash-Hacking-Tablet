package com.example.dashtablet.asset;

import java.util.List;

/**
 * Pure (Minecraft-free) list of every texture the mod references, relative to
 * {@code assets/dashtablet/textures/}. Mirrors ASSET_MANIFEST.md; a unit test keeps them in sync.
 * To replace artwork, overwrite the PNG at the same path. No Java change needed.
 * GUI sprites live under {@code gui/sprites/} and are addressed by id (path below that folder, no extension).
 */
public final class TexturePaths {
    private TexturePaths() {}

    public static final String SPRITE_ROOT = "gui/sprites/";

    public static final String ITEM_HACKING_TABLET = "item/hacking_tablet.png";
    public static final String GUI_TABLET_BACKGROUND = "gui/tablet/background.png";
    public static final String GUI_TABLET_SCANLINE = "gui/tablet/scanline.png";
    public static final String SPRITE_TABLET_PANEL = "tablet/panel";
    public static final String SPRITE_TABLET_BUTTON = "tablet/button";
    public static final String SPRITE_TABLET_BUTTON_HIGHLIGHTED = "tablet/button_highlighted";
    public static final String SPRITE_TABLET_BUTTON_DISABLED = "tablet/button_disabled";
    public static final String SPRITE_TABLET_TAB = "tablet/tab";
    public static final String SPRITE_TABLET_TAB_SELECTED = "tablet/tab_selected";
    public static final String SPRITE_TABLET_SEARCH_FIELD = "tablet/search_field";
    public static final String SPRITE_TABLET_STATUS_ONLINE = "tablet/status_online";
    public static final String SPRITE_TABLET_STATUS_OFFLINE = "tablet/status_offline";
    public static final String SPRITE_TABLET_STATUS_ACTIVE = "tablet/status_active";
    public static final String SPRITE_TABLET_STATUS_ERROR = "tablet/status_error";
    public static final String SPRITE_TABLET_ICON_INFECTION_ACCESS = "tablet/icon_infection_access";
    public static final String SPRITE_TABLET_ICON_PLAYER_EFFECTS = "tablet/icon_player_effects";
    public static final String SPRITE_TABLET_ICON_INVENTORY_VISUAL = "tablet/icon_inventory_visual";
    public static final String SPRITE_TABLET_ICON_FAKE_EVENTS_CHAT = "tablet/icon_fake_events_chat";
    public static final String SPRITE_TABLET_ICON_PC_PRANKS = "tablet/icon_pc_pranks";
    public static final String SPRITE_TABLET_ICON_WORLD_SERVER = "tablet/icon_world_server";
    public static final String SPRITE_TABLET_ICON_SETTINGS = "tablet/icon_settings";
    public static final String SPRITE_TABLET_ICON_LOGS = "tablet/icon_logs";
    public static final String GUI_OVERLAY_CORRUPTION_PURPLE = "gui/overlay/corruption_purple.png";
    public static final String GUI_OVERLAY_DISTORTION_NOISE = "gui/overlay/distortion_noise.png";
    public static final String GUI_OVERLAY_MISSING_TEXTURE = "gui/overlay/missing_texture.png";
    public static final String SPRITE_OVERLAY_FAKE_ERROR_WINDOW = "overlay/fake_error_window";
    public static final String SPRITE_OVERLAY_USB_TOAST = "overlay/usb_toast";
    public static final String SPRITE_OVERLAY_TERMINAL_BG = "overlay/terminal_bg";
    public static final String PARTICLE_CORRUPTION = "particle/corruption.png";

    /** Every texture file path (29), identical to the rows of ASSET_MANIFEST.md. */
    public static final List<String> ALL_FILES = List.of(
        ITEM_HACKING_TABLET,
        GUI_TABLET_BACKGROUND,
        GUI_TABLET_SCANLINE,
        spriteFile(SPRITE_TABLET_PANEL),
        spriteFile(SPRITE_TABLET_BUTTON),
        spriteFile(SPRITE_TABLET_BUTTON_HIGHLIGHTED),
        spriteFile(SPRITE_TABLET_BUTTON_DISABLED),
        spriteFile(SPRITE_TABLET_TAB),
        spriteFile(SPRITE_TABLET_TAB_SELECTED),
        spriteFile(SPRITE_TABLET_SEARCH_FIELD),
        spriteFile(SPRITE_TABLET_STATUS_ONLINE),
        spriteFile(SPRITE_TABLET_STATUS_OFFLINE),
        spriteFile(SPRITE_TABLET_STATUS_ACTIVE),
        spriteFile(SPRITE_TABLET_STATUS_ERROR),
        spriteFile(SPRITE_TABLET_ICON_INFECTION_ACCESS),
        spriteFile(SPRITE_TABLET_ICON_PLAYER_EFFECTS),
        spriteFile(SPRITE_TABLET_ICON_INVENTORY_VISUAL),
        spriteFile(SPRITE_TABLET_ICON_FAKE_EVENTS_CHAT),
        spriteFile(SPRITE_TABLET_ICON_PC_PRANKS),
        spriteFile(SPRITE_TABLET_ICON_WORLD_SERVER),
        spriteFile(SPRITE_TABLET_ICON_SETTINGS),
        spriteFile(SPRITE_TABLET_ICON_LOGS),
        GUI_OVERLAY_CORRUPTION_PURPLE,
        GUI_OVERLAY_DISTORTION_NOISE,
        GUI_OVERLAY_MISSING_TEXTURE,
        spriteFile(SPRITE_OVERLAY_FAKE_ERROR_WINDOW),
        spriteFile(SPRITE_OVERLAY_USB_TOAST),
        spriteFile(SPRITE_OVERLAY_TERMINAL_BG),
        PARTICLE_CORRUPTION
    );

    /** @return texture file path (relative to textures/) for a GUI sprite id */
    public static String spriteFile(String spriteId) {
        return SPRITE_ROOT + spriteId + ".png";
    }
}

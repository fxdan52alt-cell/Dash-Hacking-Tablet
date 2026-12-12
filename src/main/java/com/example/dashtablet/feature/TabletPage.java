package com.example.dashtablet.feature;

import com.example.dashtablet.asset.TexturePaths;

/**
 * Pages reachable from the tablet sidebar. {@code category} pages hold feature lists from FEATURE_MATRIX.md.
 * Lang keys: {@code page.dashtablet.<key>} and {@code page.dashtablet.<key>.desc}.
 */
public enum TabletPage {
    DASHBOARD("dashboard", "[]", null, false, 2),
    PLAYERS("players", "@", null, false, 4),
    INFECTION_ACCESS("infection_access", "#", TexturePaths.SPRITE_TABLET_ICON_INFECTION_ACCESS, true, 4),
    PLAYER_EFFECTS("player_effects", "#", TexturePaths.SPRITE_TABLET_ICON_PLAYER_EFFECTS, true, 5),
    INVENTORY_VISUAL("inventory_visual", "#", TexturePaths.SPRITE_TABLET_ICON_INVENTORY_VISUAL, true, 6),
    FAKE_EVENTS_CHAT("fake_events_chat", "#", TexturePaths.SPRITE_TABLET_ICON_FAKE_EVENTS_CHAT, true, 6),
    PC_PRANKS("pc_pranks", "#", TexturePaths.SPRITE_TABLET_ICON_PC_PRANKS, true, 6),
    WORLD_CONTROLS("world_controls", "#", TexturePaths.SPRITE_TABLET_ICON_WORLD_SERVER, true, 7),
    SETTINGS("settings", "*", TexturePaths.SPRITE_TABLET_ICON_SETTINGS, false, 3),
    LOGS("logs", ">", TexturePaths.SPRITE_TABLET_ICON_LOGS, false, 4);

    private final String key;
    private final String glyph;
    private final String iconSprite;
    private final boolean category;
    private final int availableStage;

    TabletPage(String key, String glyph, String iconSprite, boolean category, int availableStage) {
        this.key = key;
        this.glyph = glyph;
        this.iconSprite = iconSprite;
        this.category = category;
        this.availableStage = availableStage;
    }

    public String key() { return key; }
    /** ASCII fallback drawn when no icon sprite exists. */
    public String glyph() { return glyph; }
    /** GUI sprite id (relative to textures/gui/sprites/, no extension) or null. */
    public String iconSprite() { return iconSprite; }
    public boolean isCategory() { return category; }
    /** Build stage in which this page becomes functional. */
    public int availableStage() { return availableStage; }
    public String nameKey() { return "page.dashtablet." + key; }
    public String descKey() { return "page.dashtablet." + key + ".desc"; }
}

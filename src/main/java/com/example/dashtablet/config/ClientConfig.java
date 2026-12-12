package com.example.dashtablet.config;

import com.example.dashtablet.client.ui.SidebarMode;
import com.example.dashtablet.client.ui.UiSettings;
import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * Local interface settings persisted to {@code config/dashtablet-client.toml}. Registered as a CLIENT config, so a
 * dedicated server never loads it. Contains no Minecraft client classes. Defaults come from {@link UiSettings#DEFAULT}
 * so the model and the file cannot drift.
 */
public final class ClientConfig {
    private ClientConfig() {}

    public static final ModConfigSpec SPEC;
    private static final ModConfigSpec.BooleanValue ANIMATIONS;
    private static final ModConfigSpec.BooleanValue SCANLINE;
    private static final ModConfigSpec.BooleanValue CLICK_SOUND;
    private static final ModConfigSpec.BooleanValue RECORD_ACTIVITY;
    private static final ModConfigSpec.EnumValue<SidebarMode> SIDEBAR;

    /** Last values seen or saved; used when the config file is not loaded yet. */
    private static volatile UiSettings current = UiSettings.DEFAULT;

    static {
        UiSettings d = UiSettings.DEFAULT;
        ModConfigSpec.Builder b = new ModConfigSpec.Builder();
        b.comment("Dash Hacking Tablet local interface settings. Stored only on this computer.").push("interface");
        ANIMATIONS = b.comment("Animated tablet effects (typing, pulsing, scanline).").define("animations", d.animations());
        SCANLINE = b.comment("Moving scanline over the content area (needs animations).").define("scanline", d.scanline());
        CLICK_SOUND = b.comment("Play the click sound when using tablet controls.").define("clickSound", d.clickSound());
        RECORD_ACTIVITY = b.comment("Keep the in-memory activity log while the game runs.").define("recordActivity", d.recordActivity());
        SIDEBAR = b.comment("Sidebar layout: AUTO, COMPACT or FULL.").defineEnum("sidebarMode", d.sidebar());
        b.pop();
        SPEC = b.build();
    }

    /** Reads the stored settings, or the last known/default ones if the file is not loaded yet. */
    public static UiSettings load() {
        try {
            current = new UiSettings(ANIMATIONS.get(), SCANLINE.get(), CLICK_SOUND.get(), RECORD_ACTIVITY.get(), SIDEBAR.get());
        } catch (RuntimeException notLoaded) {
            // Config not loaded yet (NeoForge reports this as IllegalStateException or NullPointerException): keep `current`
        }
        return current;
    }

    /**
     * Stores the settings.
     *
     * @return true if they were written to the config file, false if only kept in memory for this session
     */
    public static boolean save(UiSettings s) {
        current = s;
        try {
            ANIMATIONS.set(s.animations());
            SCANLINE.set(s.scanline());
            CLICK_SOUND.set(s.clickSound());
            RECORD_ACTIVITY.set(s.recordActivity());
            SIDEBAR.set(s.sidebar());
            SPEC.save();
            return true;
        } catch (RuntimeException notLoaded) {
            return false;
        }
    }
}

package com.example.dashtablet.client.ui;

/**
 * Immutable local interface settings. These affect only how this client draws the tablet and what it keeps in its own
 * in-memory activity log. They never change gameplay and are never sent anywhere.
 */
public record UiSettings(boolean animations, boolean scanline, boolean clickSound, boolean recordActivity,
                         SidebarMode sidebar) {
    public static final UiSettings DEFAULT = new UiSettings(true, true, true, true, SidebarMode.AUTO);

    /** Flips a boolean setting or advances the sidebar mode. */
    public UiSettings toggled(SettingId id) {
        return switch (id) {
            case ANIMATIONS -> new UiSettings(!animations, scanline, clickSound, recordActivity, sidebar);
            case SCANLINE -> new UiSettings(animations, !scanline, clickSound, recordActivity, sidebar);
            case CLICK_SOUND -> new UiSettings(animations, scanline, !clickSound, recordActivity, sidebar);
            case RECORD_ACTIVITY -> new UiSettings(animations, scanline, clickSound, !recordActivity, sidebar);
            case SIDEBAR_MODE -> new UiSettings(animations, scanline, clickSound, recordActivity, sidebar.next());
        };
    }

    /** Lang key for the current value of a setting (on/off or the sidebar mode name). */
    public String valueKey(SettingId id) {
        return switch (id) {
            case ANIMATIONS -> onOff(animations);
            case SCANLINE -> onOff(scanline);
            case CLICK_SOUND -> onOff(clickSound);
            case RECORD_ACTIVITY -> onOff(recordActivity);
            case SIDEBAR_MODE -> sidebar.langKey();
        };
    }

    private static String onOff(boolean v) {
        return v ? "setting.dashtablet.on" : "setting.dashtablet.off";
    }
}

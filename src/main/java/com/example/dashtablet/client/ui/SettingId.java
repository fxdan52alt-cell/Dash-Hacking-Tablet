package com.example.dashtablet.client.ui;

import java.util.Locale;

/** Identifiers of the local interface settings shown on the Settings page. Every one has a real effect. */
public enum SettingId {
    ANIMATIONS, SCANLINE, CLICK_SOUND, RECORD_ACTIVITY, SIDEBAR_MODE;

    public String nameKey() { return "setting.dashtablet." + name().toLowerCase(Locale.ROOT); }

    public String descKey() { return nameKey() + ".desc"; }
}

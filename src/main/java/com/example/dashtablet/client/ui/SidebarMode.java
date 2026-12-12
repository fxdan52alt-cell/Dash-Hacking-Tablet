package com.example.dashtablet.client.ui;

/** How the sidebar is laid out. AUTO picks compact on narrow windows. */
public enum SidebarMode {
    AUTO, COMPACT, FULL;

    public SidebarMode next() {
        SidebarMode[] v = values();
        return v[(ordinal() + 1) % v.length];
    }

    public String langKey() {
        return "setting.dashtablet.sidebar." + name().toLowerCase(java.util.Locale.ROOT);
    }
}

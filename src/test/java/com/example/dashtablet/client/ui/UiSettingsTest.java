package com.example.dashtablet.client.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class UiSettingsTest {
    @Test
    void defaultsAreEverythingOnAndAutoSidebar() {
        UiSettings d = UiSettings.DEFAULT;
        assertTrue(d.animations() && d.scanline() && d.clickSound() && d.recordActivity());
        assertEquals(SidebarMode.AUTO, d.sidebar());
    }

    @Test
    void everySettingActuallyChangesTheSettings() {
        for (SettingId id : SettingId.values()) assertNotEquals(UiSettings.DEFAULT, UiSettings.DEFAULT.toggled(id), id.name());
    }

    @Test
    void eachToggleChangesOnlyItsOwnField() {
        UiSettings d = UiSettings.DEFAULT;
        assertEquals(new UiSettings(false, true, true, true, SidebarMode.AUTO), d.toggled(SettingId.ANIMATIONS));
        assertEquals(new UiSettings(true, false, true, true, SidebarMode.AUTO), d.toggled(SettingId.SCANLINE));
        assertEquals(new UiSettings(true, true, false, true, SidebarMode.AUTO), d.toggled(SettingId.CLICK_SOUND));
        assertEquals(new UiSettings(true, true, true, false, SidebarMode.AUTO), d.toggled(SettingId.RECORD_ACTIVITY));
        assertEquals(new UiSettings(true, true, true, true, SidebarMode.COMPACT), d.toggled(SettingId.SIDEBAR_MODE));
    }

    @Test
    void togglingABooleanTwiceRestoresIt() {
        for (SettingId id : new SettingId[] {SettingId.ANIMATIONS, SettingId.SCANLINE, SettingId.CLICK_SOUND, SettingId.RECORD_ACTIVITY}) {
            assertEquals(UiSettings.DEFAULT, UiSettings.DEFAULT.toggled(id).toggled(id));
        }
    }

    @Test
    void sidebarModeCyclesThroughAllThreeAndBack() {
        UiSettings s = UiSettings.DEFAULT;
        assertEquals(SidebarMode.COMPACT, (s = s.toggled(SettingId.SIDEBAR_MODE)).sidebar());
        assertEquals(SidebarMode.FULL, (s = s.toggled(SettingId.SIDEBAR_MODE)).sidebar());
        assertEquals(SidebarMode.AUTO, s.toggled(SettingId.SIDEBAR_MODE).sidebar());
    }

    @Test
    void valueKeysDescribeTheCurrentValue() {
        assertEquals("setting.dashtablet.on", UiSettings.DEFAULT.valueKey(SettingId.ANIMATIONS));
        assertEquals("setting.dashtablet.off", UiSettings.DEFAULT.toggled(SettingId.ANIMATIONS).valueKey(SettingId.ANIMATIONS));
        assertEquals("setting.dashtablet.sidebar.auto", UiSettings.DEFAULT.valueKey(SettingId.SIDEBAR_MODE));
    }
}

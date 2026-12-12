package com.example.dashtablet.client.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.dashtablet.client.ui.PlayerListTracker.Link;
import java.util.List;
import org.junit.jupiter.api.Test;

class StatusModelTest {
    private static StatusModel.Entry entry(List<StatusModel.Entry> l, String label) {
        return l.stream().filter(e -> e.labelKey().equals(label)).findFirst().orElseThrow();
    }

    @Test
    void plannedFeaturesAreNeverShownAsOnlineOrActive() {
        for (Link link : Link.values()) {
            for (StatusModel.Entry e : StatusModel.build(link, 5, UiSettings.DEFAULT)) {
                if (!e.real()) {
                    assertEquals(StatusKind.OFFLINE, e.kind(), e.labelKey());
                    assertEquals("status.value.planned", e.valueKey());
                }
            }
        }
    }

    @Test
    void consentEffectsAndWorldAreAlwaysPlannedWithTheirStages() {
        List<StatusModel.Entry> l = StatusModel.build(Link.MULTIPLAYER, 3, UiSettings.DEFAULT);
        assertEquals(List.of(4), entry(l, "status.label.consent").args());
        assertEquals(List.of(5), entry(l, "status.label.effects").args());
        assertEquals(List.of(7), entry(l, "status.label.world").args());
        assertFalse(entry(l, "status.label.consent").real());
    }

    @Test
    void offlineConnectionIsReportedAsSuch() {
        List<StatusModel.Entry> l = StatusModel.build(Link.OFFLINE, 0, UiSettings.DEFAULT);
        assertEquals(StatusKind.OFFLINE, entry(l, "status.label.connection").kind());
        assertEquals("status.net.offline", entry(l, "status.label.connection").valueKey());
        assertEquals("status.value.na", entry(l, "status.label.players").valueKey());
        assertEquals(StatusKind.OFFLINE, entry(l, "status.label.players").kind());
    }

    @Test
    void connectedStateAndPlayerCountAreReflected() {
        List<StatusModel.Entry> sp = StatusModel.build(Link.SINGLEPLAYER, 1, UiSettings.DEFAULT);
        assertEquals("status.net.singleplayer", entry(sp, "status.label.connection").valueKey());
        assertEquals(StatusKind.ONLINE, entry(sp, "status.label.connection").kind());
        assertEquals(List.of(1), entry(sp, "status.label.players").args());
        assertEquals(StatusKind.ONLINE, entry(sp, "status.label.players").kind());
        assertEquals("status.net.multiplayer",
            entry(StatusModel.build(Link.MULTIPLAYER, 0, UiSettings.DEFAULT), "status.label.connection").valueKey());
        assertEquals(StatusKind.OFFLINE,
            entry(StatusModel.build(Link.MULTIPLAYER, 0, UiSettings.DEFAULT), "status.label.players").kind());
    }

    @Test
    void settingsDrivenRowsFollowTheSettings() {
        UiSettings off = UiSettings.DEFAULT.toggled(SettingId.ANIMATIONS).toggled(SettingId.RECORD_ACTIVITY);
        List<StatusModel.Entry> l = StatusModel.build(Link.OFFLINE, 0, off);
        assertEquals(StatusKind.OFFLINE, entry(l, "status.label.animations").kind());
        assertEquals("setting.dashtablet.off", entry(l, "status.label.animations").valueKey());
        assertEquals(StatusKind.OFFLINE, entry(l, "status.label.logging").kind());
        assertTrue(entry(l, "status.label.logging").real());
    }
}

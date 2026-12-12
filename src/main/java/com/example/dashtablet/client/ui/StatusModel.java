package com.example.dashtablet.client.ui;

import java.util.ArrayList;
import java.util.List;

/**
 * Builds the status rows. Each row says whether its value is REAL (measured now from this client or the local
 * settings) or a PLANNED placeholder. Planned rows are always {@link StatusKind#OFFLINE}: an unimplemented feature
 * can never be shown as online or operational.
 */
public final class StatusModel {
    private StatusModel() {}

    public record Entry(String labelKey, StatusKind kind, String valueKey, List<Object> args, boolean real) {}

    public static List<Entry> build(PlayerListTracker.Link link, int visiblePlayers, UiSettings s) {
        List<Entry> out = new ArrayList<>();
        out.add(new Entry("status.label.interface", StatusKind.ONLINE, "status.value.active", List.of(), true));

        boolean connected = link != PlayerListTracker.Link.OFFLINE;
        String linkKey = switch (link) {
            case OFFLINE -> "status.net.offline";
            case SINGLEPLAYER -> "status.net.singleplayer";
            case MULTIPLAYER -> "status.net.multiplayer";
        };
        out.add(new Entry("status.label.connection", connected ? StatusKind.ONLINE : StatusKind.OFFLINE, linkKey, List.of(), true));
        out.add(new Entry("status.label.players", connected && visiblePlayers > 0 ? StatusKind.ONLINE : StatusKind.OFFLINE,
            connected ? "status.value.visible" : "status.value.na", connected ? List.of(visiblePlayers) : List.of(), true));
        out.add(new Entry("status.label.animations", s.animations() ? StatusKind.ACTIVE : StatusKind.OFFLINE,
            s.valueKey(SettingId.ANIMATIONS), List.of(), true));
        out.add(new Entry("status.label.logging", s.recordActivity() ? StatusKind.ACTIVE : StatusKind.OFFLINE,
            s.valueKey(SettingId.RECORD_ACTIVITY), List.of(), true));

        out.add(planned("status.label.consent", 4));
        out.add(planned("status.label.effects", 5));
        out.add(planned("status.label.world", 7));
        return out;
    }

    private static Entry planned(String label, int stage) {
        return new Entry(label, StatusKind.OFFLINE, "status.value.planned", List.of(stage), false);
    }
}

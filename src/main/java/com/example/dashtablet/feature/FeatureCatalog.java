package com.example.dashtablet.feature;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;

/**
 * Every feature in FEATURE_MATRIX.md (the authoritative inventory; ids are the matrix ids lower-cased, e.g. pfx_02 = PFX-02). This is metadata only; a feature
 * listed here is NOT implemented until FEATURE_MATRIX.md says so. The tablet shows them as "planned".
 */
public final class FeatureCatalog {
    private FeatureCatalog() {}

    public static final List<FeatureInfo> ALL = List.of(
        new FeatureInfo("inf_01", TabletPage.INFECTION_ACCESS, "Trojan Ability", 4),
        new FeatureInfo("inf_02", TabletPage.INFECTION_ACCESS, "Host Access", 4),
        new FeatureInfo("inf_03", TabletPage.INFECTION_ACCESS, "Ban/Kick Protection", 4),
        new FeatureInfo("inf_04", TabletPage.INFECTION_ACCESS, "Live Screen", 3),
        new FeatureInfo("pfx_01", TabletPage.PLAYER_EFFECTS, "Remote Control challenge", 5),
        new FeatureInfo("pfx_02", TabletPage.PLAYER_EFFECTS, "Spin", 5),
        new FeatureInfo("pfx_03", TabletPage.PLAYER_EFFECTS, "Invert", 5),
        new FeatureInfo("pfx_04", TabletPage.PLAYER_EFFECTS, "Upside Down", 5),
        new FeatureInfo("pfx_05", TabletPage.PLAYER_EFFECTS, "Auto Walk", 5),
        new FeatureInfo("pfx_06", TabletPage.PLAYER_EFFECTS, "Freeze", 5),
        new FeatureInfo("pfx_07", TabletPage.PLAYER_EFFECTS, "Position Editing", 5),
        new FeatureInfo("pfx_08", TabletPage.PLAYER_EFFECTS, "Flight", 5),
        new FeatureInfo("pfx_09", TabletPage.PLAYER_EFFECTS, "Speed", 5),
        new FeatureInfo("pfx_10", TabletPage.PLAYER_EFFECTS, "X-Ray", 5),
        new FeatureInfo("ivx_01", TabletPage.INVENTORY_VISUAL, "Open Inventory", 6),
        new FeatureInfo("ivx_02", TabletPage.INVENTORY_VISUAL, "Drop Items", 6),
        new FeatureInfo("ivx_03", TabletPage.INVENTORY_VISUAL, "GPU Glitch", 6),
        new FeatureInfo("ivx_04", TabletPage.INVENTORY_VISUAL, "Missing Textures", 6),
        new FeatureInfo("ivx_05", TabletPage.INVENTORY_VISUAL, "Inventory Animations", 6),
        new FeatureInfo("fec_01", TabletPage.FAKE_EVENTS_CHAT, "Target Lag simulation", 6),
        new FeatureInfo("fec_02", TabletPage.FAKE_EVENTS_CHAT, "Fake Server Lag", 6),
        new FeatureInfo("fec_03", TabletPage.FAKE_EVENTS_CHAT, "Chat Inject", 6),
        new FeatureInfo("fec_04", TabletPage.FAKE_EVENTS_CHAT, "Server Messages", 6),
        new FeatureInfo("fec_05", TabletPage.FAKE_EVENTS_CHAT, "Fake Crash", 6),
        new FeatureInfo("fec_06", TabletPage.FAKE_EVENTS_CHAT, "Fake Death", 6),
        new FeatureInfo("pcp_01", TabletPage.PC_PRANKS, "Command Prompt", 6),
        new FeatureInfo("pcp_02", TabletPage.PC_PRANKS, "Ghost USB", 6),
        new FeatureInfo("pcp_03", TabletPage.PC_PRANKS, "Blue Screen", 6),
        new FeatureInfo("wsc_01", TabletPage.WORLD_CONTROLS, "Delete Chunk", 7),
        new FeatureInfo("wsc_02", TabletPage.WORLD_CONTROLS, "Mob Waves", 7),
        new FeatureInfo("wsc_03", TabletPage.WORLD_CONTROLS, "Corruption", 7),
        new FeatureInfo("wsc_04", TabletPage.WORLD_CONTROLS, "World Backup", 7),
        new FeatureInfo("wsc_05", TabletPage.WORLD_CONTROLS, "Delete World", 7),
        new FeatureInfo("wsc_06", TabletPage.WORLD_CONTROLS, "Restore and Recovery", 7)
    );

    public static List<FeatureInfo> forPage(TabletPage page) {
        List<FeatureInfo> out = new ArrayList<>();
        for (FeatureInfo f : ALL) if (f.category() == page) out.add(f);
        return out;
    }

    /**
     * Case-insensitive substring search over display name, id and category key.
     *
     * @param nameResolver supplies the (possibly translated) display name; tests pass the English name
     * @return matches in catalog order; empty for a blank query
     */
    public static List<FeatureInfo> search(String query, Function<FeatureInfo, String> nameResolver) {
        if (query == null) return List.of();
        String q = query.trim().toLowerCase(Locale.ROOT);
        if (q.isEmpty()) return List.of();
        List<FeatureInfo> out = new ArrayList<>();
        for (FeatureInfo f : ALL) {
            String name = nameResolver.apply(f).toLowerCase(Locale.ROOT);
            String id = f.id().replace('_', ' ');
            String cat = f.category().key().replace('_', ' ');
            if (name.contains(q) || id.contains(q) || cat.contains(q)) out.add(f);
        }
        return out;
    }
}

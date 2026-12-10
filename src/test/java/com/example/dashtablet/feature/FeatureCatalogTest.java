package com.example.dashtablet.feature;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

class FeatureCatalogTest {
    private static List<String> ids(List<FeatureInfo> l) {
        return l.stream().map(FeatureInfo::id).toList();
    }

    @Test
    void catalogMatchesSpecificationCount() {
        // FEATURE_MATRIX.md lists 34 category features: INF 4, PFX 10, IVX 5, FEC 6, PCP 3, WSC 6.
        assertEquals(34, FeatureCatalog.ALL.size());
        assertEquals(4, FeatureCatalog.forPage(TabletPage.INFECTION_ACCESS).size());
        assertEquals(10, FeatureCatalog.forPage(TabletPage.PLAYER_EFFECTS).size());
        assertEquals(5, FeatureCatalog.forPage(TabletPage.INVENTORY_VISUAL).size());
        assertEquals(6, FeatureCatalog.forPage(TabletPage.FAKE_EVENTS_CHAT).size());
        assertEquals(3, FeatureCatalog.forPage(TabletPage.PC_PRANKS).size());
        assertEquals(6, FeatureCatalog.forPage(TabletPage.WORLD_CONTROLS).size());
    }

    @Test
    void idsAreUnique() {
        Set<String> seen = new HashSet<>();
        for (FeatureInfo f : FeatureCatalog.ALL) assertTrue(seen.add(f.id()), "duplicate id " + f.id());
    }

    @Test
    void everyCategoryPageHasFeaturesAndNonCategoryPagesHaveNone() {
        for (TabletPage p : TabletPage.values()) {
            if (p.isCategory()) assertFalse(FeatureCatalog.forPage(p).isEmpty(), p.name());
            else assertTrue(FeatureCatalog.forPage(p).isEmpty(), p.name());
        }
    }

    @Test
    void sixCategoryPagesExist() {
        long n = java.util.Arrays.stream(TabletPage.values()).filter(TabletPage::isCategory).count();
        assertEquals(6, n);
    }

    @Test
    void searchFindsByNameIdAndCategoryCaseInsensitively() {
        assertTrue(ids(FeatureCatalog.search("SPIN", FeatureInfo::englishName)).contains("pfx_02"));
        assertTrue(ids(FeatureCatalog.search("x-ray", FeatureInfo::englishName)).contains("pfx_10"));
        assertTrue(ids(FeatureCatalog.search("auto walk", FeatureInfo::englishName)).contains("pfx_05"));
        assertEquals(6, FeatureCatalog.search("world controls", FeatureInfo::englishName).size());
    }

    @Test
    void blankOrNullQueryReturnsNothing() {
        assertTrue(FeatureCatalog.search("", FeatureInfo::englishName).isEmpty());
        assertTrue(FeatureCatalog.search("   ", FeatureInfo::englishName).isEmpty());
        assertTrue(FeatureCatalog.search(null, FeatureInfo::englishName).isEmpty());
    }

    @Test
    void searchUsesTheSuppliedNameResolver() {
        List<FeatureInfo> r = FeatureCatalog.search("zzz-translated", f -> f.id().equals("pfx_06") ? "zzz-translated" : "x");
        assertEquals(List.of("pfx_06"), ids(r));
    }

    @Test
    void matrixIdsAndStagesFollowFeatureMatrix() {
        for (FeatureInfo f : FeatureCatalog.ALL) {
            assertTrue(f.matrixId().matches("(INF|PFX|IVX|FEC|PCP|WSC)-\\d\\d"), f.id());
            assertTrue(f.plannedStage() >= 3 && f.plannedStage() <= 7, f.id());
        }
        assertEquals("PFX-02", FeatureCatalog.forPage(TabletPage.PLAYER_EFFECTS).get(1).matrixId());
        assertEquals("Spin", FeatureCatalog.forPage(TabletPage.PLAYER_EFFECTS).get(1).englishName());
    }

    @Test
    void invalidFeatureDefinitionsAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> new FeatureInfo("Bad Id", TabletPage.PC_PRANKS, "x", 6));
        assertThrows(IllegalArgumentException.class, () -> new FeatureInfo("ok", TabletPage.DASHBOARD, "x", 6));
        assertThrows(IllegalArgumentException.class, () -> new FeatureInfo("ok", TabletPage.PC_PRANKS, " ", 6));
    }
}

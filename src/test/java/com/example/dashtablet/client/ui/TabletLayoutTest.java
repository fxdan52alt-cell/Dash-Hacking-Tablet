package com.example.dashtablet.client.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TabletLayoutTest {
    private static final int[][] SIZES = {
        {320, 180}, {427, 240}, {480, 270}, {640, 360}, {854, 480}, {1920, 1080}, {240, 135}, {200, 120}, {100, 60}
    };

    @Test
    void regionsStayInsidePanelAndScreen() {
        for (int[] s : SIZES) {
            TabletLayout l = TabletLayout.compute(s[0], s[1]);
            Rect screen = new Rect(0, 0, s[0], s[1]);
            String msg = s[0] + "x" + s[1];
            assertTrue(screen.containsRect(l.panel()), msg + " panel in screen");
            for (Rect r : List.of(l.header(), l.footer(), l.sidebar(), l.content())) {
                assertTrue(l.panel().containsRect(r), msg + " region in panel: " + r);
            }
            assertTrue(l.header().containsRect(l.search()), msg + " search in header");
        }
    }

    @Test
    void mainRegionsDoNotOverlap() {
        for (int[] s : SIZES) {
            TabletLayout l = TabletLayout.compute(s[0], s[1]);
            List<Rect> rs = List.of(l.header(), l.footer(), l.sidebar(), l.content());
            for (int i = 0; i < rs.size(); i++) {
                for (int j = i + 1; j < rs.size(); j++) {
                    if (rs.get(i).w() == 0 || rs.get(i).h() == 0 || rs.get(j).w() == 0 || rs.get(j).h() == 0) continue;
                    assertFalse(rs.get(i).intersects(rs.get(j)), s[0] + "x" + s[1] + " overlap " + i + "/" + j);
                }
            }
        }
    }

    @Test
    void panelIsCenteredAndCapped() {
        TabletLayout l = TabletLayout.compute(1920, 1080);
        assertEquals(TabletLayout.MAX_W, l.panel().w());
        assertEquals(TabletLayout.MAX_H, l.panel().h());
        assertEquals((1920 - TabletLayout.MAX_W) / 2, l.panel().x());
        assertEquals((1080 - TabletLayout.MAX_H) / 2, l.panel().y());
    }

    @Test
    void narrowScreensUseCompactSidebar() {
        assertTrue(TabletLayout.compute(240, 135).compact());
        assertEquals(TabletLayout.SIDEBAR_COMPACT_W, TabletLayout.compute(240, 135).sidebar().w());
        assertFalse(TabletLayout.compute(854, 480).compact());
        assertEquals(TabletLayout.SIDEBAR_W, TabletLayout.compute(854, 480).sidebar().w());
    }

    @Test
    void smallestCommonGuiScaleStillShowsNavigationRows() {
        // 1280x720 at GUI scale 4 is 320x180.
        assertTrue(TabletLayout.compute(320, 180).navVisibleRows() >= 8);
    }

    @Test
    void degenerateSizesDoNotThrowAndKeepAtLeastOneNavRow() {
        for (int[] s : new int[][] {{0, 0}, {1, 1}, {-5, -5}, {30, 20}}) {
            TabletLayout l = TabletLayout.compute(s[0], s[1]);
            assertTrue(l.navVisibleRows() >= 1);
            assertTrue(l.panel().w() >= 0 && l.panel().h() >= 0);
        }
    }

    @Test
    void sidebarModeOverridesTheAutomaticChoice() {
        assertFalse(TabletLayout.compute(240, 135, SidebarMode.FULL).compact());
        assertEquals(TabletLayout.SIDEBAR_W, TabletLayout.compute(854, 480, SidebarMode.FULL).sidebar().w());
        assertTrue(TabletLayout.compute(854, 480, SidebarMode.COMPACT).compact());
        assertEquals(TabletLayout.SIDEBAR_COMPACT_W, TabletLayout.compute(854, 480, SidebarMode.COMPACT).sidebar().w());
        assertEquals(TabletLayout.compute(427, 240), TabletLayout.compute(427, 240, SidebarMode.AUTO));
    }

    @Test
    void forcedModesStillKeepRegionsInsideThePanel() {
        for (SidebarMode m : SidebarMode.values()) {
            for (int[] s : SIZES) {
                TabletLayout l = TabletLayout.compute(s[0], s[1], m);
                for (Rect r : List.of(l.header(), l.footer(), l.sidebar(), l.content())) {
                    assertTrue(l.panel().containsRect(r), m + " " + s[0] + "x" + s[1]);
                }
            }
        }
    }
}

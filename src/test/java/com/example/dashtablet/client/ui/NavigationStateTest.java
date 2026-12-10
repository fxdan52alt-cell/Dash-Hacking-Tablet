package com.example.dashtablet.client.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavigationStateTest {
    @Test
    void movesWrapAroundBothEnds() {
        NavigationState n = new NavigationState(10, 4);
        n.move(-1);
        assertEquals(9, n.selected());
        n.move(1);
        assertEquals(0, n.selected());
    }

    @Test
    void selectionAlwaysStaysInVisibleWindow() {
        NavigationState n = new NavigationState(10, 4);
        for (int i = 0; i < 25; i++) {
            n.move(1);
            assertTrue(n.selected() >= n.first() && n.selected() < n.first() + n.visibleRows(), "step " + i);
        }
        n.move(-1);
        assertTrue(n.selected() >= n.first() && n.selected() < n.first() + n.visibleRows());
    }

    @Test
    void selectClampsToRange() {
        NavigationState n = new NavigationState(10, 4);
        n.select(99);
        assertEquals(9, n.selected());
        n.select(-3);
        assertEquals(0, n.selected());
        assertEquals(0, n.first());
    }

    @Test
    void scrollByClampsAndDoesNotChangeSelection() {
        NavigationState n = new NavigationState(10, 4);
        n.scrollBy(100);
        assertEquals(6, n.first());
        assertEquals(0, n.selected());
        n.scrollBy(-100);
        assertEquals(0, n.first());
    }

    @Test
    void moreAboveAndBelowIndicators() {
        NavigationState n = new NavigationState(10, 4);
        assertFalse(n.hasMoreAbove());
        assertTrue(n.hasMoreBelow());
        n.scrollBy(6);
        assertTrue(n.hasMoreAbove());
        assertFalse(n.hasMoreBelow());
    }

    @Test
    void shrinkingTheWindowKeepsSelectionVisible() {
        NavigationState n = new NavigationState(10, 10);
        n.select(8);
        n.setVisibleRows(3);
        assertTrue(n.selected() >= n.first() && n.selected() < n.first() + 3);
    }

    @Test
    void rejectsEmptyList() {
        assertThrows(IllegalArgumentException.class, () -> new NavigationState(0, 3));
    }
}

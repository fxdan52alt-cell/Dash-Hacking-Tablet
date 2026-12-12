package com.example.dashtablet.client.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.dashtablet.client.ui.PlayerListTracker.Change;
import com.example.dashtablet.client.ui.PlayerListTracker.Link;
import java.util.Optional;
import java.util.Set;
import org.junit.jupiter.api.Test;

class PlayerListTrackerTest {
    @Test
    void firstObservationReportsTheInitialState() {
        Optional<Change> c = new PlayerListTracker().observe(Link.SINGLEPLAYER, Set.of("a"));
        assertTrue(c.isPresent());
        assertTrue(c.get().linkChanged());
        assertEquals(1, c.get().count());
    }

    @Test
    void identicalObservationsReportNothing() {
        PlayerListTracker t = new PlayerListTracker();
        t.observe(Link.MULTIPLAYER, Set.of("a", "b"));
        assertFalse(t.observe(Link.MULTIPLAYER, Set.of("b", "a")).isPresent());
    }

    @Test
    void detectsJoinsAndLeaves() {
        PlayerListTracker t = new PlayerListTracker();
        t.observe(Link.MULTIPLAYER, Set.of("a"));
        Change join = t.observe(Link.MULTIPLAYER, Set.of("a", "b")).orElseThrow();
        assertEquals(1, join.joined());
        assertEquals(0, join.left());
        assertEquals(2, join.count());
        assertFalse(join.linkChanged());
        Change leave = t.observe(Link.MULTIPLAYER, Set.of("b")).orElseThrow();
        assertEquals(0, leave.joined());
        assertEquals(1, leave.left());
    }

    @Test
    void aSwapWithTheSameCountIsStillAChange() {
        PlayerListTracker t = new PlayerListTracker();
        t.observe(Link.MULTIPLAYER, Set.of("a"));
        Change c = t.observe(Link.MULTIPLAYER, Set.of("b")).orElseThrow();
        assertEquals(1, c.joined());
        assertEquals(1, c.left());
        assertEquals(1, c.count());
    }

    @Test
    void disconnectingClearsThePlayersAndReportsTheLinkChange() {
        PlayerListTracker t = new PlayerListTracker();
        t.observe(Link.MULTIPLAYER, Set.of("a", "b"));
        Change c = t.observe(Link.OFFLINE, Set.of("a", "b")).orElseThrow();
        assertTrue(c.linkChanged());
        assertEquals(0, c.count());
        assertEquals(2, c.left());
        assertFalse(t.observe(Link.OFFLINE, Set.of()).isPresent());
    }

    @Test
    void nullNameSetIsTreatedAsEmpty() {
        PlayerListTracker t = new PlayerListTracker();
        assertEquals(0, t.observe(Link.OFFLINE, null).orElseThrow().count());
    }
}

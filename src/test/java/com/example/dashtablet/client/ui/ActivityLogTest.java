package com.example.dashtablet.client.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.ZoneId;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.Test;

class ActivityLogTest {
    @Test
    void startsEmpty() {
        assertTrue(new ActivityLog(5).entries().isEmpty());
        assertEquals(0, new ActivityLog(5).size());
    }

    @Test
    void recordsNewestFirstWithTimestampsAndArgs() {
        AtomicLong now = new AtomicLong(1000);
        ActivityLog log = new ActivityLog(10, now::get);
        log.record("a");
        now.set(2000);
        log.record("b", "x", "y");
        List<ActivityLog.Entry> e = log.entries();
        assertEquals("b", e.get(0).key());
        assertEquals(List.of("x", "y"), e.get(0).args());
        assertEquals(2000, e.get(0).epochMillis());
        assertEquals("a", e.get(1).key());
        assertEquals(1000, e.get(1).epochMillis());
    }

    @Test
    void dropsTheOldestEntriesBeyondCapacity() {
        ActivityLog log = new ActivityLog(3);
        for (int i = 0; i < 10; i++) log.record("k" + i);
        assertEquals(3, log.size());
        assertEquals(List.of("k9", "k8", "k7"), log.entries().stream().map(ActivityLog.Entry::key).toList());
    }

    @Test
    void clearEmptiesTheLog() {
        ActivityLog log = new ActivityLog(3);
        log.record("a");
        log.clear();
        assertTrue(log.entries().isEmpty());
    }

    @Test
    void returnedListIsACopy() {
        ActivityLog log = new ActivityLog(3);
        log.record("a");
        log.entries().clear();
        assertEquals(1, log.size());
    }

    @Test
    void formatsTimeAsHoursMinutesSeconds() {
        assertEquals("01:02:03", ActivityLog.formatTime(3_723_000L, ZoneId.of("UTC")));
        assertEquals("00:00:00", ActivityLog.formatTime(0L, ZoneId.of("UTC")));
    }

    @Test
    void rejectsNonPositiveCapacity() {
        assertThrows(IllegalArgumentException.class, () -> new ActivityLog(0));
    }
}

package com.example.dashtablet.client.ui;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.function.LongSupplier;

/**
 * Bounded, in-memory log of real interface events (tablet opened, page viewed, setting changed, connection or
 * player-count changes seen while the tablet is open). It is never written to disk, never sent anywhere and never
 * stores player names or typed search text. Entries hold a lang key plus string args and are translated for display.
 */
public final class ActivityLog {
    public record Entry(long epochMillis, String key, List<String> args) {}

    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm:ss");

    private final int capacity;
    private final LongSupplier clock;
    private final Deque<Entry> entries = new ArrayDeque<>();

    public ActivityLog(int capacity, LongSupplier clock) {
        if (capacity <= 0) throw new IllegalArgumentException("capacity must be > 0");
        this.capacity = capacity;
        this.clock = clock;
    }

    public ActivityLog(int capacity) {
        this(capacity, System::currentTimeMillis);
    }

    public synchronized void record(String key, String... args) {
        entries.addFirst(new Entry(clock.getAsLong(), key, List.of(args)));
        while (entries.size() > capacity) entries.removeLast();
    }

    /** Newest first. */
    public synchronized List<Entry> entries() {
        return new ArrayList<>(entries);
    }

    public synchronized int size() {
        return entries.size();
    }

    public synchronized void clear() {
        entries.clear();
    }

    public static String formatTime(long epochMillis, ZoneId zone) {
        return TIME.format(Instant.ofEpochMilli(epochMillis).atZone(zone));
    }
}

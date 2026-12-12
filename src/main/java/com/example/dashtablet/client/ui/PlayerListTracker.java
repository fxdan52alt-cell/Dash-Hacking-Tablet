package com.example.dashtablet.client.ui;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

/**
 * Detects real changes in the connection mode and in the set of visible players between frames. Names are compared in
 * memory only; the produced {@link Change} contains counts, never names.
 */
public final class PlayerListTracker {
    public enum Link { OFFLINE, SINGLEPLAYER, MULTIPLAYER }

    public record Change(Link link, int count, int joined, int left, boolean linkChanged) {}

    private Link link;
    private Set<String> names = Set.of();

    /** Call once per frame/tick. Returns a change only when something actually changed (or on the first observation). */
    public Optional<Change> observe(Link newLink, Set<String> newNames) {
        Set<String> now = newNames == null ? Set.of() : new HashSet<>(newNames);
        if (newLink == Link.OFFLINE) now = Set.of();
        boolean first = link == null;
        boolean linkChanged = first || link != newLink;
        int joined = 0;
        int left = 0;
        for (String n : now) if (!names.contains(n)) joined++;
        for (String n : names) if (!now.contains(n)) left++;
        link = newLink;
        names = now;
        if (!linkChanged && joined == 0 && left == 0) return Optional.empty();
        return Optional.of(new Change(newLink, now.size(), joined, left, linkChanged));
    }
}

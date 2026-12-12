package com.example.dashtablet.client.ui;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;

/** Pure player-name search used by the Players page. Read-only: it never affects any player. */
public final class PlayerFilter {
    private PlayerFilter() {}

    /**
     * @return names sorted case-insensitively; if {@code query} is non-blank only names that contain it
     *         (case-insensitive, whitespace-trimmed) are kept. Null names are ignored.
     */
    public static List<String> filter(Collection<String> names, String query) {
        String q = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        List<String> out = new ArrayList<>();
        if (names == null) return out;
        for (String n : names) {
            if (n == null) continue;
            if (q.isEmpty() || n.toLowerCase(Locale.ROOT).contains(q)) out.add(n);
        }
        out.sort(String.CASE_INSENSITIVE_ORDER);
        return out;
    }
}

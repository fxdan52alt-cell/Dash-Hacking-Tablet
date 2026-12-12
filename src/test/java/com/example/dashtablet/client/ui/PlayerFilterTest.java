package com.example.dashtablet.client.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

class PlayerFilterTest {
    private static final List<String> NAMES = List.of("zed", "Alice", "bob", "AliceTwo", "CHARLIE");

    @Test
    void blankQueryReturnsEveryoneSortedCaseInsensitively() {
        assertEquals(List.of("Alice", "AliceTwo", "bob", "CHARLIE", "zed"), PlayerFilter.filter(NAMES, ""));
        assertEquals(PlayerFilter.filter(NAMES, ""), PlayerFilter.filter(NAMES, "   "));
        assertEquals(PlayerFilter.filter(NAMES, ""), PlayerFilter.filter(NAMES, null));
    }

    @Test
    void matchingIsCaseInsensitiveSubstring() {
        assertEquals(List.of("Alice", "AliceTwo"), PlayerFilter.filter(NAMES, "ali"));
        assertEquals(List.of("Alice", "AliceTwo"), PlayerFilter.filter(NAMES, "ALICE"));
        assertEquals(List.of("CHARLIE"), PlayerFilter.filter(NAMES, "arl"));
        assertEquals(List.of("bob"), PlayerFilter.filter(NAMES, "  Bo "));
    }

    @Test
    void updatesAsTheQueryGrowsOneCharacterAtATime() {
        assertEquals(5, PlayerFilter.filter(NAMES, "").size());
        assertEquals(3, PlayerFilter.filter(NAMES, "a").size());
        assertEquals(2, PlayerFilter.filter(NAMES, "al").size());
        assertEquals(1, PlayerFilter.filter(NAMES, "alicet").size());
        assertTrue(PlayerFilter.filter(NAMES, "alicetx").isEmpty());
    }

    @Test
    void emptyListsAndNoMatchesGiveEmptyResults() {
        assertTrue(PlayerFilter.filter(List.of(), "x").isEmpty());
        assertTrue(PlayerFilter.filter(List.of(), "").isEmpty());
        assertTrue(PlayerFilter.filter(null, "x").isEmpty());
        assertTrue(PlayerFilter.filter(NAMES, "nobody").isEmpty());
    }

    @Test
    void nullNamesAreIgnoredAndInputIsNotModified() {
        List<String> in = Arrays.asList("b", null, "a");
        assertEquals(List.of("a", "b"), PlayerFilter.filter(in, ""));
        assertEquals(Arrays.asList("b", null, "a"), in);
    }
}

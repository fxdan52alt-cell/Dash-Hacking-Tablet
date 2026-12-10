package com.example.dashtablet.client.ui;

/** Selection and scroll window for the sidebar. Pure logic. */
public final class NavigationState {
    private final int count;
    private int selected;
    private int first;
    private int visibleRows;

    public NavigationState(int count, int visibleRows) {
        if (count <= 0) throw new IllegalArgumentException("count must be > 0");
        this.count = count;
        this.visibleRows = Math.max(1, visibleRows);
    }

    public int count() { return count; }
    public int selected() { return selected; }
    public int first() { return first; }
    public int visibleRows() { return visibleRows; }

    public void select(int index) {
        selected = Math.max(0, Math.min(count - 1, index));
        ensureVisible();
    }

    /** Moves the selection, wrapping around both ends. */
    public void move(int delta) {
        selected = Math.floorMod(selected + delta, count);
        ensureVisible();
    }

    public void setVisibleRows(int rows) {
        visibleRows = Math.max(1, rows);
        ensureVisible();
    }

    /** Scrolls the window without changing the selection (mouse wheel). */
    public void scrollBy(int delta) {
        first = clampFirst(first + delta);
    }

    public boolean hasMoreAbove() { return first > 0; }

    public boolean hasMoreBelow() { return first + visibleRows < count; }

    private void ensureVisible() {
        if (selected < first) first = selected;
        else if (selected >= first + visibleRows) first = selected - visibleRows + 1;
        first = clampFirst(first);
    }

    private int clampFirst(int f) {
        return Math.max(0, Math.min(Math.max(0, count - visibleRows), f));
    }
}

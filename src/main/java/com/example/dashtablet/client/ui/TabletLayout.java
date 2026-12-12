package com.example.dashtablet.client.ui;

/**
 * Responsive layout of the tablet window. Pure math so it can be unit tested.
 * Regions never overlap: header, sidebar, content and footer tile the panel.
 */
public record TabletLayout(Rect panel, Rect header, Rect footer, Rect sidebar, Rect content,
                           Rect search, boolean compact, int navRowHeight, int navVisibleRows) {
    public static final int MAX_W = 400;
    public static final int MAX_H = 250;
    public static final int HEADER_H = 24;
    public static final int FOOTER_H = 14;
    public static final int NAV_ROW_H = 14;
    public static final int SIDEBAR_W = 100;
    public static final int SIDEBAR_COMPACT_W = 26;
    public static final int COMPACT_BELOW = 280;
    public static final int MAX_SEARCH_W = 130;

    /** @param sw scaled GUI width @param sh scaled GUI height */
    public static TabletLayout compute(int sw, int sh) {
        return compute(sw, sh, SidebarMode.AUTO);
    }

    /** @param mode AUTO uses a compact sidebar below {@link #COMPACT_BELOW} wide; COMPACT/FULL force it */
    public static TabletLayout compute(int sw, int sh, SidebarMode mode) {
        sw = Math.max(sw, 0);
        sh = Math.max(sh, 0);
        int margin = (sw < 260 || sh < 160) ? 2 : 8;
        int pw = Math.min(MAX_W, Math.max(0, sw - 2 * margin));
        int ph = Math.min(MAX_H, Math.max(0, sh - 2 * margin));
        int px = (sw - pw) / 2;
        int py = (sh - ph) / 2;

        int headerH = Math.min(HEADER_H, ph);
        int footerH = Math.min(FOOTER_H, ph - headerH);
        int midY = py + headerH;
        int midH = ph - headerH - footerH;

        boolean compact = switch (mode) {
            case AUTO -> pw < COMPACT_BELOW;
            case COMPACT -> true;
            case FULL -> false;
        };
        int sbW = Math.min(compact ? SIDEBAR_COMPACT_W : SIDEBAR_W, pw);

        Rect panel = new Rect(px, py, pw, ph);
        Rect header = new Rect(px, py, pw, headerH);
        Rect footer = new Rect(px, py + ph - footerH, pw, footerH);
        Rect sidebar = new Rect(px, midY, sbW, midH);
        Rect content = new Rect(px + sbW, midY, pw - sbW, midH);

        int searchW = Math.min(pw / 3, MAX_SEARCH_W);
        int searchX = Math.max(px, header.right() - searchW - 6);
        Rect search = new Rect(searchX, py + 4, searchW, Math.max(headerH - 8, 0));

        int rows = Math.max(1, (midH - 4) / NAV_ROW_H);
        return new TabletLayout(panel, header, footer, sidebar, content, search, compact, NAV_ROW_H, rows);
    }
}

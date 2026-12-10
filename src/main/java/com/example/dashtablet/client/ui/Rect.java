package com.example.dashtablet.client.ui;

/** Minecraft-free integer rectangle used by pure layout logic (unit-testable). */
public record Rect(int x, int y, int w, int h) {
    public Rect {
        if (w < 0 || h < 0) {
            throw new IllegalArgumentException("negative size: " + w + "x" + h);
        }
    }

    public int right() { return x + w; }

    public int bottom() { return y + h; }

    public boolean contains(double px, double py) {
        return px >= x && px < right() && py >= y && py < bottom();
    }

    public boolean containsRect(Rect o) {
        return o.x >= x && o.y >= y && o.right() <= right() && o.bottom() <= bottom();
    }

    public boolean intersects(Rect o) {
        return x < o.right() && o.x < right() && y < o.bottom() && o.y < bottom();
    }

    public Rect inset(int n) {
        int nw = Math.max(0, w - 2 * n);
        int nh = Math.max(0, h - 2 * n);
        return new Rect(x + n, y + n, nw, nh);
    }
}

package com.example.dashtablet.client.ui;

/** Central ARGB palette (dark terminal, purple/neon accents). Pure constants, no Minecraft types. */
public final class TabletTheme {
    private TabletTheme() {}

    public static final int DIM_OVERLAY   = 0xC0040208;
    public static final int PANEL_BG      = 0xFF0E0A18;
    public static final int HEADER_BG     = 0xFF150C26;
    public static final int SIDEBAR_BG    = 0xFF100820;
    public static final int FOOTER_BG     = 0xFF0A0614;
    public static final int CARD_BG       = 0xFF1C1033;
    public static final int ROW_HOVER     = 0xFF2A1650;
    public static final int ROW_SELECTED  = 0xFF3A1D70;

    public static final int NEON_PURPLE   = 0xFFA03CFF;
    public static final int NEON_MAGENTA  = 0xFFFF3CE0;
    public static final int NEON_CYAN     = 0xFF3CF0FF;
    public static final int NEON_GREEN    = 0xFF39FF88;

    public static final int TEXT          = 0xFFE6DDFB;
    public static final int TEXT_DIM      = 0xFF8A7BA8;
    public static final int WARN          = 0xFFFFC857;
    public static final int ERROR         = 0xFFFF4D6D;

    public static int withAlpha(int argb, int alpha) {
        return (Math.max(0, Math.min(255, alpha)) << 24) | (argb & 0x00FFFFFF);
    }
}

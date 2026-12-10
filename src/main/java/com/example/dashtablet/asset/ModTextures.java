package com.example.dashtablet.asset;

import com.example.dashtablet.DashTabletMod;
import com.example.dashtablet.client.ui.StatusKind;
import com.example.dashtablet.client.ui.TabletTheme;
import com.example.dashtablet.feature.TabletPage;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

/**
 * CLIENT ONLY (planned location per ARCHITECTURE; no common code may reference it). The single place that draws mod
 * artwork. Paths come from {@link TexturePaths}.
 *
 * <p>Every draw method checks that the PNG exists in the active resources (jar placeholder, user file, or
 * resource pack) and otherwise paints a programmatic fallback, so the interface works with no artwork at all and
 * replacing a PNG never needs a Java change.
 */
public final class ModTextures {
    private ModTextures() {}

    private static final Map<String, Boolean> PRESENT = new HashMap<>();

    private static ResourceLocation rl(String path) {
        return ResourceLocation.fromNamespaceAndPath(DashTabletMod.MOD_ID, path);
    }

    /** Resource location of a texture file path relative to textures/. */
    public static ResourceLocation texture(String file) {
        return rl("textures/" + file);
    }

    /** Resource location of a GUI sprite id (as used by blitSprite). */
    public static ResourceLocation sprite(String spriteId) {
        return rl(spriteId);
    }

    /** Called on resource reload so replaced or removed PNGs are noticed. */
    public static void clearCache() {
        PRESENT.clear();
    }

    public static boolean exists(String file) {
        return PRESENT.computeIfAbsent(file,
            f -> Minecraft.getInstance().getResourceManager().getResource(texture(f)).isPresent());
    }

    private static boolean spriteExists(String spriteId) {
        return exists(TexturePaths.spriteFile(spriteId));
    }

    public static void outline(GuiGraphics g, int x, int y, int w, int h, int color) {
        g.fill(x, y, x + w, y + 1, color);
        g.fill(x, y + h - 1, x + w, y + h, color);
        g.fill(x, y, x + 1, y + h, color);
        g.fill(x + w - 1, y, x + w, y + h, color);
    }

    /** Full-window backdrop. Texture stretched over the area, or a flat fill. */
    public static void background(GuiGraphics g, int x, int y, int w, int h) {
        g.fill(x, y, x + w, y + h, TabletTheme.PANEL_BG);
        if (exists(TexturePaths.GUI_TABLET_BACKGROUND)) {
            RenderSystem.enableBlend();
            g.blit(texture(TexturePaths.GUI_TABLET_BACKGROUND), x, y, w, h, 0f, 0f, 256, 256, 256, 256);
        }
    }

    /** Nine-slice panel (card). */
    public static void panel(GuiGraphics g, int x, int y, int w, int h, int accent) {
        if (spriteExists(TexturePaths.SPRITE_TABLET_PANEL)) {
            g.blitSprite(sprite(TexturePaths.SPRITE_TABLET_PANEL), x, y, w, h);
        } else {
            g.fill(x, y, x + w, y + h, TabletTheme.CARD_BG);
            outline(g, x, y, w, h, TabletTheme.withAlpha(accent, 0xB0));
        }
    }

    /** Sidebar row / tab background. */
    public static void tab(GuiGraphics g, int x, int y, int w, int h, boolean selected, boolean hovered) {
        String id = selected ? TexturePaths.SPRITE_TABLET_TAB_SELECTED : TexturePaths.SPRITE_TABLET_TAB;
        if (spriteExists(id)) {
            g.blitSprite(sprite(id), x, y, w, h);
            if (hovered && !selected) g.fill(x, y, x + w, y + h, TabletTheme.withAlpha(TabletTheme.NEON_PURPLE, 0x30));
        } else if (selected) {
            g.fill(x, y, x + w, y + h, TabletTheme.ROW_SELECTED);
        } else if (hovered) {
            g.fill(x, y, x + w, y + h, TabletTheme.ROW_HOVER);
        }
    }

    public static void searchField(GuiGraphics g, int x, int y, int w, int h, boolean focused) {
        if (spriteExists(TexturePaths.SPRITE_TABLET_SEARCH_FIELD)) {
            g.blitSprite(sprite(TexturePaths.SPRITE_TABLET_SEARCH_FIELD), x, y, w, h);
            if (focused) outline(g, x, y, w, h, TabletTheme.NEON_CYAN);
        } else {
            g.fill(x, y, x + w, y + h, 0xFF07040F);
            outline(g, x, y, w, h, focused ? TabletTheme.NEON_CYAN : TabletTheme.withAlpha(TabletTheme.NEON_PURPLE, 0xC0));
        }
    }

    /** 8x8 status dot. {@code pulse} in [0,1] animates the halo of ACTIVE dots. */
    public static void statusDot(GuiGraphics g, int x, int y, StatusKind kind, float pulse) {
        String id = switch (kind) {
            case ONLINE -> TexturePaths.SPRITE_TABLET_STATUS_ONLINE;
            case OFFLINE -> TexturePaths.SPRITE_TABLET_STATUS_OFFLINE;
            case ACTIVE -> TexturePaths.SPRITE_TABLET_STATUS_ACTIVE;
            case ERROR -> TexturePaths.SPRITE_TABLET_STATUS_ERROR;
        };
        if (kind == StatusKind.ACTIVE) {
            g.fill(x - 1, y - 1, x + 9, y + 9, TabletTheme.withAlpha(TabletTheme.NEON_PURPLE, (int) (30 + 60 * pulse)));
        }
        if (spriteExists(id)) {
            g.blitSprite(sprite(id), x, y, 8, 8);
        } else {
            int c = switch (kind) {
                case ONLINE -> TabletTheme.NEON_GREEN;
                case OFFLINE -> TabletTheme.TEXT_DIM;
                case ACTIVE -> TabletTheme.NEON_PURPLE;
                case ERROR -> TabletTheme.ERROR;
            };
            g.fill(x + 1, y + 1, x + 7, y + 7, c);
        }
    }

    /** Page icon scaled to {@code size}; falls back to the page's ASCII glyph. */
    public static void icon(GuiGraphics g, Font font, TabletPage page, int x, int y, int size, int glyphColor) {
        String id = page.iconSprite();
        if (id != null && spriteExists(id)) {
            g.blitSprite(sprite(id), x, y, size, size);
        } else {
            g.drawString(font, page.glyph(), x + (size - font.width(page.glyph())) / 2, y + (size - font.lineHeight) / 2 + 1,
                glyphColor, false);
        }
    }

    /** Horizontal scanline strip. Does nothing if the PNG is absent (a procedural scanline is drawn by the screen). */
    public static boolean scanlineTexture(GuiGraphics g, int x, int y, int w) {
        if (!exists(TexturePaths.GUI_TABLET_SCANLINE)) return false;
        RenderSystem.enableBlend();
        ResourceLocation tex = texture(TexturePaths.GUI_TABLET_SCANLINE);
        for (int tx = x; tx < x + w; tx += 256) {
            g.blit(tex, tx, y, 0, 0, Math.min(256, x + w - tx), 16, 256, 16);
        }
        return true;
    }
}

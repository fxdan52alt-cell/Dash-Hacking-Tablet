package com.example.dashtablet.asset;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.dashtablet.feature.TabletPage;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

class TexturePathsTest {
    private static final String ROOT = "/assets/dashtablet/textures/";

    private static byte[] read(String file) throws IOException {
        try (InputStream in = TexturePathsTest.class.getResourceAsStream(ROOT + file)) {
            assertNotNull(in, "missing resource: " + file);
            return in.readAllBytes();
        }
    }

    @Test
    void thereAre29UniqueTextures() {
        assertEquals(29, TexturePaths.ALL_FILES.size());
        assertEquals(29, new HashSet<>(TexturePaths.ALL_FILES).size());
    }

    @Test
    void everyTextureShipsAsAValidPng() throws IOException {
        byte[] sig = {(byte) 0x89, 'P', 'N', 'G', 0x0D, 0x0A, 0x1A, 0x0A};
        for (String f : TexturePaths.ALL_FILES) {
            byte[] d = read(f);
            assertTrue(d.length > 33, f);
            for (int i = 0; i < 8; i++) assertEquals(sig[i], d[i], f + " signature");
        }
    }

    @Test
    void pngDimensionsMatchTheManifestForFixedSizeTextures() throws IOException {
        assertEquals(List.of(16, 16), dims(TexturePaths.ITEM_HACKING_TABLET));
        assertEquals(List.of(256, 256), dims(TexturePaths.GUI_TABLET_BACKGROUND));
        assertEquals(List.of(256, 16), dims(TexturePaths.GUI_TABLET_SCANLINE));
        assertEquals(List.of(16, 16), dims(TexturePaths.GUI_OVERLAY_MISSING_TEXTURE));
        for (String s : List.of(TexturePaths.SPRITE_TABLET_STATUS_ONLINE, TexturePaths.SPRITE_TABLET_STATUS_OFFLINE,
            TexturePaths.SPRITE_TABLET_STATUS_ACTIVE, TexturePaths.SPRITE_TABLET_STATUS_ERROR)) {
            assertEquals(List.of(8, 8), dims(TexturePaths.spriteFile(s)), s);
        }
        for (TabletPage p : TabletPage.values()) {
            if (p.iconSprite() != null) assertEquals(List.of(16, 16), dims(TexturePaths.spriteFile(p.iconSprite())), p.name());
        }
    }

    private static List<Integer> dims(String file) throws IOException {
        ByteBuffer b = ByteBuffer.wrap(read(file));
        return List.of(b.getInt(16), b.getInt(20));
    }

    @Test
    void everyPageIconIsARegisteredTexture() {
        Set<String> all = new HashSet<>(TexturePaths.ALL_FILES);
        for (TabletPage p : TabletPage.values()) {
            if (p.iconSprite() != null) assertTrue(all.contains(TexturePaths.spriteFile(p.iconSprite())), p.name());
        }
    }

    @Test
    void pageIconsUseTheCentralisedSpriteConstants() throws IOException {
        // No literal sprite ids in TabletPage: every icon must come from TexturePaths.
        String src = Files.readString(Path.of("src/main/java/com/example/dashtablet/feature/TabletPage.java"));
        assertTrue(!src.contains("\"tablet/"), "TabletPage must not hard-code sprite ids");
        Set<String> constants = Set.of(TexturePaths.SPRITE_TABLET_ICON_INFECTION_ACCESS,
            TexturePaths.SPRITE_TABLET_ICON_PLAYER_EFFECTS, TexturePaths.SPRITE_TABLET_ICON_INVENTORY_VISUAL,
            TexturePaths.SPRITE_TABLET_ICON_FAKE_EVENTS_CHAT, TexturePaths.SPRITE_TABLET_ICON_PC_PRANKS,
            TexturePaths.SPRITE_TABLET_ICON_WORLD_SERVER, TexturePaths.SPRITE_TABLET_ICON_SETTINGS,
            TexturePaths.SPRITE_TABLET_ICON_LOGS);
        for (TabletPage p : TabletPage.values()) {
            if (p.iconSprite() != null) assertTrue(constants.contains(p.iconSprite()), p.name());
        }
    }

    @Test
    void nineSliceSpritesShipTheirMcmeta() throws IOException {
        for (String s : List.of(TexturePaths.SPRITE_TABLET_PANEL, TexturePaths.SPRITE_TABLET_BUTTON,
            TexturePaths.SPRITE_TABLET_BUTTON_HIGHLIGHTED, TexturePaths.SPRITE_TABLET_BUTTON_DISABLED,
            TexturePaths.SPRITE_TABLET_TAB, TexturePaths.SPRITE_TABLET_TAB_SELECTED, TexturePaths.SPRITE_TABLET_SEARCH_FIELD,
            TexturePaths.SPRITE_OVERLAY_FAKE_ERROR_WINDOW, TexturePaths.SPRITE_OVERLAY_USB_TOAST,
            TexturePaths.SPRITE_OVERLAY_TERMINAL_BG)) {
            String meta = new String(read(TexturePaths.spriteFile(s) + ".mcmeta"), StandardCharsets.UTF_8);
            assertTrue(meta.contains("nine_slice"), s);
        }
    }

    @Test
    void assetManifestListsExactlyTheCodeTextures() throws IOException {
        Path manifest = Path.of("ASSET_MANIFEST.md");
        assertTrue(Files.exists(manifest), "ASSET_MANIFEST.md must be found from the project directory");
        String text = Files.readString(manifest);
        for (String f : TexturePaths.ALL_FILES) assertTrue(text.contains("`" + f + "`"), "manifest lacks " + f);
        long rows = text.lines().filter(l -> l.matches("^\\| \\d+ \\| `.*")).count();
        assertEquals(TexturePaths.ALL_FILES.size(), rows);
    }
}

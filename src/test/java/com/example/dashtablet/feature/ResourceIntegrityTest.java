package com.example.dashtablet.feature;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.junit.jupiter.api.Test;

class ResourceIntegrityTest {
    private static String resource(String path) throws IOException {
        try (InputStream in = ResourceIntegrityTest.class.getResourceAsStream(path)) {
            assertNotNull(in, "missing resource " + path);
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    private static Set<String> langKeys() throws IOException {
        Set<String> keys = new HashSet<>();
        Matcher m = Pattern.compile("\"([^\"]+)\"\\s*:\\s*\"").matcher(resource("/assets/dashtablet/lang/en_us.json"));
        while (m.find()) keys.add(m.group(1));
        return keys;
    }

    @Test
    void everyPageAndFeatureHasAnEnglishName() throws IOException {
        Set<String> keys = langKeys();
        for (TabletPage p : TabletPage.values()) {
            assertTrue(keys.contains(p.nameKey()), p.nameKey());
            assertTrue(keys.contains(p.descKey()), p.descKey());
        }
        for (FeatureInfo f : FeatureCatalog.ALL) assertTrue(keys.contains(f.nameKey()), f.nameKey());
    }

    @Test
    void everyFeatureRowShowsAnExplicitPlannedStatus() throws IOException {
        String planned = resource("/assets/dashtablet/lang/en_us.json");
        assertTrue(planned.contains("\"category.badge.planned\": \"PLANNED - STAGE %s\""));
        // The screen must use that key for feature rows, not a bare stage number.
        String screen = java.nio.file.Files.readString(
            java.nio.file.Path.of("src/main/java/com/example/dashtablet/client/screen/TabletScreen.java"));
        assertTrue(screen.contains("category.badge.planned"));
        assertTrue(!screen.contains("category.badge.stage"));
    }

    @Test
    void itemAndCreativeTabAreNamed() throws IOException {
        Set<String> keys = langKeys();
        assertTrue(keys.contains("item.dashtablet.hacking_tablet"));
        assertTrue(keys.contains("itemGroup.dashtablet.main"));
    }

    @Test
    void itemModelPointsAtTheTabletTexture() throws IOException {
        assertTrue(resource("/assets/dashtablet/models/item/hacking_tablet.json").contains("dashtablet:item/hacking_tablet"));
    }

    @Test
    void recipeCraftsTheTablet() throws IOException {
        String r = resource("/data/dashtablet/recipe/hacking_tablet.json");
        assertTrue(r.contains("minecraft:crafting_shaped"));
        assertTrue(r.contains("\"id\": \"dashtablet:hacking_tablet\""));
    }

    @Test
    void modsTomlTemplateDeclaresTheModId() throws IOException {
        // The template is not on the classpath; read it from the project directory instead.
        String toml = java.nio.file.Files.readString(java.nio.file.Path.of("src/main/templates/META-INF/neoforge.mods.toml"));
        assertTrue(toml.contains("modId=\"${mod_id}\""));
    }
}

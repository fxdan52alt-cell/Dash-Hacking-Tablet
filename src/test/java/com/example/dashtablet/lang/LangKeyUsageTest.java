package com.example.dashtablet.lang;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import com.example.dashtablet.client.ui.SettingId;
import com.example.dashtablet.client.ui.SidebarMode;
import com.example.dashtablet.client.ui.StatusModel;
import com.example.dashtablet.client.ui.PlayerListTracker.Link;
import com.example.dashtablet.client.ui.UiSettings;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;

/** Every language key referenced from Java source or produced by pure logic must exist in en_us.json. */
class LangKeyUsageTest {
    private static final Pattern LITERAL = Pattern.compile(
        "\"((?:screen|setting|settings|status|players|logs|log|dash|category|search|page|feature|item|itemGroup)\\.[a-z0-9_.]*[a-z0-9_])\"");

    private static Set<String> langKeys() throws IOException {
        try (InputStream in = LangKeyUsageTest.class.getResourceAsStream("/assets/dashtablet/lang/en_us.json")) {
            assertNotNull(in);
            Set<String> keys = new HashSet<>();
            Matcher m = Pattern.compile("\"([^\"]+)\"\\s*:\\s*\"").matcher(new String(in.readAllBytes(), StandardCharsets.UTF_8));
            while (m.find()) keys.add(m.group(1));
            return keys;
        }
    }

    @Test
    void everyKeyLiteralInTheSourceExistsInTheLangFile() throws IOException {
        Set<String> keys = langKeys();
        List<String> missing = new ArrayList<>();
        try (Stream<Path> files = Files.walk(Path.of("src/main/java"))) {
            for (Path p : files.filter(f -> f.toString().endsWith(".java")).toList()) {
                Matcher m = LITERAL.matcher(Files.readString(p));
                while (m.find()) if (!keys.contains(m.group(1))) missing.add(p.getFileName() + ": " + m.group(1));
            }
        }
        assertEquals(List.of(), missing);
    }

    @Test
    void keysProducedByPureLogicExist() throws IOException {
        Set<String> keys = langKeys();
        List<String> missing = new ArrayList<>();
        for (SettingId id : SettingId.values()) {
            for (String k : List.of(id.nameKey(), id.descKey())) if (!keys.contains(k)) missing.add(k);
        }
        for (SidebarMode m : SidebarMode.values()) if (!keys.contains(m.langKey())) missing.add(m.langKey());
        for (Link l : Link.values()) {
            for (StatusModel.Entry e : StatusModel.build(l, 2, UiSettings.DEFAULT)) {
                if (!keys.contains(e.labelKey())) missing.add(e.labelKey());
                if (!keys.contains(e.valueKey())) missing.add(e.valueKey());
            }
        }
        for (String k : List.of("setting.dashtablet.on", "setting.dashtablet.off")) if (!keys.contains(k)) missing.add(k);
        assertEquals(List.of(), missing);
    }
}

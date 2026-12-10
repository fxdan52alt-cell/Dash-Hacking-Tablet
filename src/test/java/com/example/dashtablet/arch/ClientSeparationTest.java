package com.example.dashtablet.arch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;

/**
 * Source-level guard for dedicated-server safety: only code under the client package may import client-only
 * Minecraft/NeoForge/LWJGL types, and the single bridge from common code is HackingTabletItem -> TabletClient.
 */
class ClientSeparationTest {
    private static final Path ROOT = Path.of("src/main/java/com/example/dashtablet");
    private static final List<String> CLIENT_ONLY_IMPORTS = List.of(
        "import net.minecraft.client.", "import com.mojang.blaze3d.", "import org.lwjgl.",
        "import net.neoforged.neoforge.client.", "import com.mojang.math.");

    private static List<Path> sources() throws IOException {
        try (Stream<Path> s = Files.walk(ROOT)) {
            return s.filter(p -> p.toString().endsWith(".java")).toList();
        }
    }

    /** Client-only code: the client package (except the pure client/ui logic) and asset/ModTextures. */
    private static boolean isClientPackage(Path p) {
        Path rel = ROOT.relativize(p);
        if (rel.equals(Path.of("asset/ModTextures.java"))) return true;
        return rel.startsWith("client") && !rel.startsWith("client/ui");
    }

    @Test
    void commonCodeNeverImportsClientOnlyTypes() throws IOException {
        List<String> bad = new ArrayList<>();
        for (Path p : sources()) {
            if (isClientPackage(p)) continue;
            for (String line : Files.readAllLines(p)) {
                for (String imp : CLIENT_ONLY_IMPORTS) if (line.startsWith(imp)) bad.add(p + ": " + line);
            }
        }
        assertEquals(List.of(), bad);
    }

    @Test
    void nothingOutsideTheClientPackageReferencesModTextures() throws IOException {
        List<String> bad = new ArrayList<>();
        for (Path p : sources()) {
            if (isClientPackage(p)) continue;
            if (Files.readString(p).contains("ModTextures")) bad.add(p.toString());
        }
        // asset/package-info.java documents the class in prose; it is not code.
        bad.removeIf(x -> x.endsWith("package-info.java"));
        assertEquals(List.of(), bad);
    }

    @Test
    void onlyTheTabletItemBridgesToTheClientPackage() throws IOException {
        List<String> bridges = new ArrayList<>();
        for (Path p : sources()) {
            if (ROOT.relativize(p).startsWith("client")) continue;
            for (String line : Files.readAllLines(p)) {
                if (line.startsWith("import com.example.dashtablet.client.") && !line.startsWith("import com.example.dashtablet.client.ui.")) {
                    bridges.add(p.getFileName() + " -> " + line);
                }
            }
        }
        assertEquals(List.of("HackingTabletItem.java -> import com.example.dashtablet.client.TabletClient;"), bridges);
    }

    @Test
    void theItemGuardsTheBridgeWithThePhysicalDist() throws IOException {
        String src = Files.readString(ROOT.resolve("item/HackingTabletItem.java"));
        assertTrue(src.contains("FMLEnvironment.dist.isClient()"));
    }

    @Test
    void clientEventSubscribersAreRestrictedToTheClientDist() throws IOException {
        for (Path p : sources()) {
            String src = Files.readString(p);
            if (src.contains("@EventBusSubscriber")) {
                assertTrue(src.contains("Dist.CLIENT") || p.toString().contains("/common/"), p + " must target Dist.CLIENT");
            }
        }
    }

    @Test
    void pureLogicPackagesHaveNoMinecraftImports() throws IOException {
        for (Path p : sources()) {
            Path rel = ROOT.relativize(p);
            boolean pure = rel.startsWith("client/ui") || rel.startsWith("feature") || rel.getFileName().toString().equals("TexturePaths.java");
            if (!pure) continue;
            for (String line : Files.readAllLines(p)) {
                assertTrue(!line.startsWith("import net.minecraft.") && !line.startsWith("import net.neoforged."), p + ": " + line);
            }
        }
    }
}

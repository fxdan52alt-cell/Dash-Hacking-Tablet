# CHANGELOG.md

## 2026-12-11 — Stage 2 implementation (branch `feature/stage-2-tablet-gui`; not merged)

### Added (source only; not yet built by Gradle/CI)
- Registered tablet item, creative tab, shaped recipe (iron/glass pane/amethyst/redstone: my design, see KI-018), lang and model wiring.
- Right-click -> client-only `TabletClient.openTablet()`; guarded by `level.isClientSide()` and `FMLEnvironment.dist.isClient()`.
- `TabletScreen`: custom Screen, header with search, 10-page sidebar, dashboard (typed boot lines, selected-player placeholder, category cards),
  six category pages listing Planned features with their stage, read-only online-player list, Settings/Logs text pages, status footer
  (net mode, player count, consent engine "stage 4"), scrollbar, animation (border pulse, scanline sweep, cursor blink, dot pulse), keyboard + mouse.
  No control triggers any game action.
- `asset.TexturePaths` (Minecraft-free, mirrors ASSET_MANIFEST.md) and client-only `asset.ModTextures` (PNG presence check, procedural fallbacks, cache cleared on resource reload).
- `feature` package: `TabletPage`, `FeatureInfo`, `FeatureCatalog` (34 features, ids = FEATURE_MATRIX ids).
- `build.gradle`: `mavenCentral()`, JUnit 5 BOM 5.10.2, test logging (first change to the verified build config; see KI-019).
- 39 JUnit tests in `src/test`.

### Verification actually performed
- The 39 tests were compiled and run in the authoring sandbox with a hand-written minimal JUnit stand-in, covering only the Minecraft-free classes: 39 passed.
  This is **not** a Gradle or CI result.
- Minecraft-dependent sources were syntax-checked only (no compile: NeoForge/Gradle/Maven unreachable from the sandbox).
- NOT performed: `gradle compileJava`, `gradle test`, `gradle build`, GitHub Actions, `runClient`, `runServer`, any in-game check.
- The sandbox had no GitHub write access, so branch push and PR creation were not performed by Claude.

### Notes
- Branch is based on `docs/verified-stage1-stage2-handoff` (PR #1 content) so the documentation is not overwritten; it should merge after PR #1.

## 2026-12-10 — Stage 1 CI/build verification

Repository: danielreytalan635-tech/dash-hacking-tablet  
Verified main commit: b41279b83979bfa3c769f10ac0869c906cf413f5

### Verified
- GitHub Actions CI run 48499662909 completed successfully.
- CI compile task (gradle compileJava) succeeded.
- GitHub Actions Build run 48499662730 completed successfully.
- Gradle build task succeeded and produced the mod JAR.
- Artifact dash-hacking-tablet-jar uploaded successfully: 5,509 bytes, artifact ID 16380816069.
- Java 21 setup and resolution of NeoForge/Minecraft artifacts succeeded in the Actions environment.

### Limits of this verification
- Gradle reported compileTestJava NO-SOURCE and test NO-SOURCE. No automated test classes are present.
- The test-report upload step found no report files because there were no tests to execute.
- No local runClient or runServer result was provided or verified.
- No in-game tablet item, GUI, multiplayer flow, or feature behavior is implemented/verified.
- The uploaded JAR proves the current scaffold packages successfully; it is not a playable release.

### Stage 1 inventory
- Project documentation and architecture/specification files.
- Gradle/NeoForge project configuration and mods.toml template.
- DashTabletMod bootstrap class and package placeholders.
- CI, Build, and Pull Request workflow definitions.
- Placeholder graphics and generator.
- Item model and language resource placeholders (item not yet registered).

### Next
Stage 2: implement the registered tablet item, creative tab, crafting recipe, right-click interaction, client-only custom Minecraft Screen, dashboard layout, navigation foundation, texture references, and fallbacks. See HANDOFF_TO_CLAUDE.md and CLAUDE_BUILD_PROMPT.md.

## Initial scaffold history

The original Stage 1 scaffold was authored before CI access/build evidence was available. Its initial documentation therefore described the project as unbuilt. That historical limitation has now been superseded by the 2026-12-10 Actions results above. The earlier authoring note remains relevant only to local/in-game verification, which is still outstanding.

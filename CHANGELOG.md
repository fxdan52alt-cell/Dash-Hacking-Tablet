# CHANGELOG.md

## 2026-12-11 — Stage 3: category pages, player list/search, status, settings, activity log (branch `feature/stage-3-tablet-interfaces`; PR pending, not merged)
Base: `fix/stage-2-review-findings` (`be00b48`, PR #1). `main` is still `c16cc48`; Stage 3 depends on PR #1 being merged first.

### Added
- Category pages: category icon strip with selected highlight; all six categories reachable from sidebar, dashboard cards and the strip.
- Players page: live read-only list from the client's player list, "(you)" marker, not-connected / no-players / no-match messages. Search box filters it (case-insensitive, per keystroke).
- Status UI: `StatusModel` separates measured rows from planned rows; planned rows (consent, effects, world) are always NOT IMPLEMENTED/offline.
- Settings: animations, scanline, click sound, activity recording, sidebar layout (AUTO/COMPACT/FULL), reset. Stored in `config/dashtablet-client.toml` through a CLIENT `ModConfigSpec` (`config.ClientConfig`, registered in `DashTabletMod`).
- Activity log: in-memory ring buffer (200), session-only, timestamps, clear; events = tablet opened/closed, page viewed, setting changed, connection and player-count changes. Counts only; no player names, no search text, nothing saved or sent.
- New pure classes (no Minecraft imports): `SidebarMode`, `SettingId`, `UiSettings`, `PlayerFilter`, `ActivityLog`, `PlayerListTracker`, `StatusModel`; `TabletLayout.compute(w, h, SidebarMode)`.
- Tests: 33 new (`PlayerFilterTest`, `ActivityLogTest`, `PlayerListTrackerTest`, `StatusModelTest`, `UiSettingsTest`, `LangKeyUsageTest`, layout-mode tests). Total 74.

### Changed
- `TabletScreen` dispatches Players/Settings/Logs to dedicated renderers; boot lines now show only measured facts; footer reads the shared connection state.
- Language file: new keys; unused Stage 2 status keys removed.

### Not changed
Stage 2 item, recipe, textures, feature catalog (34 features, all Planned), client/server separation rules. No networking, consent, effects or world tools were added (Stage 4+).

### Verification actually performed
- 74 JUnit tests compiled and run with a hand-written JUnit stand-in covering only the Minecraft-free classes: 74 passed. Not a Gradle result.
- Minecraft-dependent sources syntax-checked only.
- NOT performed: `gradle clean build`, `gradle test`, CI, `runClient`, `runServer`. (No Gradle/Maven access in the authoring sandbox, no repository write access.) No in-game claim is made.

## 2026-12-11 — Stage 2 review remediation (branch `fix/stage-2-review-findings`; PR into `main` pending)
Fixes from the independent review of `c16cc48`:
- `TabletPage` no longer hard-codes sprite ids; it uses the `TexturePaths.SPRITE_TABLET_ICON_*` constants.
- Every feature row on a category page now shows an explicit localized status plus stage: `PLANNED - STAGE n` (lang key `category.badge.planned`; the old bare `category.badge.stage` key was removed).
- Two new unit tests guard both fixes (41 tests in total). No features, ids or display names changed; all 34 features are preserved.
- README rewritten (it still described the Stage 1 scaffold); other status documents updated to the verified Stage 2 evidence.
Verification of this remediation: the 41 tests were run only under a hand-written JUnit stand-in on the Minecraft-free classes (41 passed); the Minecraft-dependent files were syntax-checked only. Gradle compile/test/build for this branch are **not yet run**: they will run in CI when the PR is opened. No Minecraft client or dedicated-server launch has been performed.

## 2026-12-11 — Stage 2 implementation (landed directly on `main`: `805ef71` docs/build.gradle, `c16cc48` code)
Note on history: the work was developed as `feature/stage-2-tablet-gui` locally, but the owner uploaded it through the GitHub web page and it was committed
straight to `main`. That branch and a Stage 2 PR do **not** exist on GitHub. PR #1 (`docs/verified-stage1-stage2-handoff`, head `834fd49`) is a separate, unmerged docs branch and now likely conflicts with `main`.

### Verified (independent review by ChatGPT, reported to Claude; Claude did not see the logs itself)
- CI run 48672986103 and Build run 48672986031 (both success) on `c16cc48`.
- 39 JUnit tests actually executed and passed in both workflows.
- Artifact `dash-hacking-tablet-jar` uploaded; it contains `dashtablet-0.1.0.jar` (57,842 bytes). GitHub downloads artifacts as a `.zip`; the jar is inside.

### Added
- Registered tablet item `dashtablet:hacking_tablet`, creative tab `dashtablet:main`, shaped recipe (iron/glass pane/amethyst/redstone: Claude's design, KI-018), lang and model wiring.
- Right-click -> client-only `TabletClient.openTablet()`, guarded by `level.isClientSide()` and `FMLEnvironment.dist.isClient()`.
- `TabletScreen`: custom Screen with header and search, 10-page sidebar, dashboard (typed boot lines, selected-player placeholder, category cards), six category pages listing Planned features, read-only online-player list, Settings/Logs text pages, status footer, scrollbar, animation, keyboard + mouse. No control triggers a game action.
- `asset.TexturePaths` (Minecraft-free) and client-only `asset.ModTextures` (PNG presence check, procedural fallbacks, cache cleared on resource reload).
- `feature` package: `TabletPage`, `FeatureInfo`, `FeatureCatalog` (34 features, ids = FEATURE_MATRIX ids).
- `build.gradle`: `mavenCentral()`, JUnit 5 BOM 5.10.2, test logging (CI confirmed it works: tests execute instead of NO-SOURCE).
- 39 JUnit tests including `ClientSeparationTest` (source-level dedicated-server safety guard).

### Not verified
`runClient`, Creative-tab item, crafting, right-click screen, GUI scales, missing-texture fallback and `runServer` startup have **not** been executed by anyone. CI success proves compile, packaging and unit tests only.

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

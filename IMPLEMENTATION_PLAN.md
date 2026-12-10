# IMPLEMENTATION_PLAN.md

Development follows the user's nine-stage order. A stage is marked complete only when its exit criteria are supported by actual build, test, or in-game evidence. CI build success must not be confused with a playable mod.

## Current verified baseline — 2026-12-10

- Repository: danielreytalan635-tech/dash-hacking-tablet
- Main HEAD: b41279b83979bfa3c769f10ac0869c906cf413f5
- Only branch at the last check: main; no pull requests were open.
- Java 21, Minecraft 1.21.1, NeoForge 21.1.172, ModDevGradle 2.0.78, Gradle 8.10.2.
- CI run 48499662909: successful compileJava; Gradle reported compileTestJava NO-SOURCE and test NO-SOURCE.
- Build run 48499662730: successful gradle build; uploaded dash-hacking-tablet-jar (5,509 bytes; artifact ID 16380816069).
- No client/server launch or in-game test has been verified.
- No tablet item registration or custom tablet Screen exists yet.

## Stage plan

| Stage | Scope | Exit criteria | Status |
|---|---|---|---|
| 1 | Project docs, NeoForge/Gradle scaffold, entry point, resources, workflows | Current main CI compile and Build workflow succeed; the mod JAR is uploaded. Client/server launch is tracked separately and must be verified before gameplay is called playable. | **CI/build milestone verified; game launch unverified** |
| 2 | Registered tablet item, creative tab, recipe, right-click activation, custom tablet Screen, dashboard shell, texture references/fallbacks | Item appears in creative and is craftable; right-click opens the custom Screen; navigation/status/player-panel shell renders; disabled future features are clearly nonfunctional; runClient and build evidence recorded. | **Next — not started** |
| 3 | Six feature-category interfaces, player list/search, status UI, settings, logs | Each category is navigable; search and controls behave accurately; no action is represented as working unless connected to an implemented feature. | Not started |
| 4 | Multiplayer networking, server permissions, consent, player selection, logs, error handling, disconnect cleanup | Two-client test proves request -> accept -> action authorization -> revoke; unauthorized and malformed requests rejected server-side. | Not started |
| 5 | Player effects | Every approved effect is server-validated, consent-gated, bounded, synchronized, reversible, expires, and cleans up after revoke/disconnect. | Not started |
| 6 | Inventory/visual effects, fake events/chat, simulated PC pranks | Inventory changes require explicit consent/confirmation; visual pranks are reversible and local; fake chat never impersonates; fake lag does not affect real networking; no OS access. | Not started |
| 7 | World/server controls, backups, verification, restore/recovery | Administrator permission + confirmation + verified backup + audit + recovery; safe restore workflow; never delete a loaded world directory. | Not started |
| 8 | Automated tests, manual tests, hardening, bug fixing | Meaningful unit/game tests exist and pass; multi-client and dedicated-server checks are recorded; no skipped or deleted failing tests. | Not started |
| 9 | Final Actions validation and release readiness | CI, Build, and PR workflows green on the release commit; artifact inspected; documentation and feature matrix match actual behavior. | Not started |

## Stage 1 deliverables

- [x] Project documentation and feature/architecture plans.
- [x] Gradle and NeoForge metadata configuration.
- [x] DashTabletMod bootstrap entry point.
- [x] Package skeleton.
- [x] Three GitHub Actions workflows.
- [x] Placeholder texture assets and generator.
- [x] CI compile success on main HEAD.
- [x] Gradle build success and JAR artifact upload on main HEAD.
- [ ] Local runClient launch and mod-list verification.
- [ ] Dedicated server launch verification.
- [ ] Automated test classes (current Gradle test task is NO-SOURCE).

Stage 1's CI/build milestone is complete; the remaining runtime checks are not evidence of a failed compile and must remain separate.

## Stage 2 implementation checklist

1. Inspect the latest main and current branch before editing. Preserve current code, assets, package, mod ID, and Gradle pins unless a migration is explicitly approved.
2. Register the Hacking Tablet item using the NeoForge 1.21.1 API and existing dashtablet namespace.
3. Add the item to the Creative Mode tab.
4. Add a crafting recipe and matching language/model references.
5. Implement right-click interaction. Open the screen only on the client through a client-only helper; avoid loading client-only classes on a dedicated server.
6. Implement a custom Minecraft Screen (not a chest/container screen) with dark terminal surfaces and purple/neon accents.
7. Add dashboard header/status region, navigation sidebar, category navigation foundation, and selected-player panel foundation.
8. Reuse available placeholder art. Create a centralized asset/ModTextures class and procedural/vanilla fallbacks so missing art does not crash the screen.
9. Keep future functionality visibly disabled or marked Planned. No fake-working buttons and no client-side permission authority.
10. Add meaningful tests that are practical at this stage, update all relevant docs, run gradle build, and run gradle runClient when the environment permits. Record exact results.
11. Work on a feature branch and open a PR; do not push implementation directly to main.

## Stage 2 status (branch `feature/stage-2-tablet-gui`, based on `docs/verified-stage1-stage2-handoff`)

Items 1-9 and the test part of 10 are implemented in source; **nothing below has been run in Gradle, CI or Minecraft yet.**
- [x] Item `dashtablet:hacking_tablet`, creative tab `dashtablet:main`, shaped recipe, lang/model wiring (written)
- [x] Right-click opens `TabletScreen` through the client-only `TabletClient`, guarded by logical side and `FMLEnvironment.dist`
- [x] Custom `Screen` dashboard, 10-page sidebar, six category pages, header, search, status footer, selected-player placeholder (written)
- [x] `asset.TexturePaths` (pure) and client-only `asset.ModTextures` with procedural fallbacks (written)
- [x] Feature catalog = all 34 FEATURE_MATRIX features as Planned metadata, no controls or actions (written)
- [x] 39 JUnit tests (layout, navigation, catalog, asset/manifest/lang/recipe integrity, client/server source separation) - passed only under a hand-rolled JUnit stand-in on the Minecraft-free classes
- [ ] `gradle clean build` and `gradle test` in CI (must show tests executed, not NO-SOURCE)
- [ ] `runClient` and a creative-world check of the tablet
- [ ] `runServer` startup with the mod present
- [ ] PR reviewed and accepted

## Evidence policy

For every stage, record:
- Commit SHA and branch.
- Exact Actions run URLs and final status.
- Exact Gradle tasks executed and whether tests were present.
- Local client/server launch results, if performed.
- Changed files/classes and remaining limitations.
- Updated feature matrix and next stage.

A successful build proves that the current source compiles/packages under that CI workflow. It does not prove runtime behavior, multiplayer behavior, GUI behavior, or feature completeness.

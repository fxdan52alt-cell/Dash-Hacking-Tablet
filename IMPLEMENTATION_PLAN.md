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
| 2 | Registered tablet item, creative tab, recipe, right-click activation, custom tablet Screen, dashboard shell, texture references/fallbacks | Item appears in creative and is craftable; right-click opens the custom Screen; navigation/status/player-panel shell renders; disabled future features are clearly nonfunctional; runClient and build evidence recorded. | **CI/build/unit-test verified on main (c16cc48); runtime validation pending** |
| 3 | Six feature-category interfaces, player list/search, status UI, settings, logs | Each category is navigable; search and controls behave accurately; no action is represented as working unless connected to an implemented feature. | **Implemented on `feature/stage-3-tablet-interfaces`; CI and in-game verification pending** |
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

## Stage 2 status (implemented on `main` @ `c16cc48`; review fixes on `fix/stage-2-review-findings`)

Stage 2 was uploaded directly to `main` (see CHANGELOG.md). The feature branch named in the assignment never existed on GitHub.

CI-verified (reported by independent review): CI run 48672986103 and Build run 48672986031 (both success); 39 JUnit tests passed; artifact `dashtablet-0.1.0.jar` (57,842 bytes).
- [x] Item `dashtablet:hacking_tablet`, creative tab `dashtablet:main`, shaped recipe, lang/model wiring: compiles, packages
- [x] Right-click opens `TabletScreen` through client-only `TabletClient`, guarded by logical side and `FMLEnvironment.dist`: compiles
- [x] Custom `Screen` dashboard, 10-page sidebar, six category pages, header, search, status footer, selected-player placeholder: compiles
- [x] `asset.TexturePaths` (pure) and client-only `asset.ModTextures` with procedural fallbacks: compiles
- [x] 34-feature catalog from FEATURE_MATRIX, all Planned, no controls or actions
- [x] 39 JUnit tests executed by Gradle in CI (not NO-SOURCE)
- [x] Review fixes written (icon constants, explicit PLANNED status): 41 tests under a stand-in runner; **their Gradle/CI result is pending the remediation PR**

Runtime validation still required before Stage 2 can be called playable (no evidence exists for any of these):
- [ ] `runClient` starts and reaches the main menu with the mod loaded
- [ ] Creative Mode: tablet present in the Dash Hacking Tablet tab with name and icon
- [ ] Crafting: recipe `IGI / ARA / III` works in survival
- [ ] Right-click opens the screen; Esc closes it; no crash
- [ ] GUI-scale inspection (1-4 and Auto) at several window sizes
- [ ] Missing-texture fallback: delete or rename a PNG, confirm the interface still renders
- [ ] `runServer` starts with the mod and a client can join; using the tablet on a server does not crash
- [ ] Remediation PR reviewed and merged

## Stage 3 status (branch `feature/stage-3-tablet-interfaces`, based on `fix/stage-2-review-findings` / PR #1; not merged)

Implemented in source; **no Gradle, CI or in-game result exists for this branch yet.**
- [x] Six category pages + category strip with selected highlight; sidebar navigation (written)
- [x] Players page: real, read-only, live list of players the client can see; empty/not-connected states (written)
- [x] Player search: case-insensitive, per-keystroke, empty-results message (written)
- [x] Status UI: measured rows vs NOT IMPLEMENTED rows (written; planned rows are structurally unable to show online)
- [x] Settings page: 5 functional local settings + reset, persisted via a CLIENT `ModConfigSpec` (written)
- [x] Activity log page: real session events, timestamps, clear (written)
- [x] 74 JUnit tests in total (33 new) passed under a hand-written JUnit stand-in on Minecraft-free classes. Gradle result pending.
- [ ] `gradle clean build` green in CI on the Stage 3 PR (tests must execute)
- [ ] `runClient` pass of the Stage 3 checklist below
- [ ] `runServer` startup with the mod (ClientConfig registered as CLIENT config; no client classes on server)

Stage 3 in-game checklist (nobody has run it):
- [ ] All six categories open from the sidebar, the dashboard cards and the category strip; selected one is highlighted
- [ ] Players page shows the real tab list in singleplayer and on a server; "(you)" marker; join/leave updates live
- [ ] Typing in the search box on Players filters instantly; no-match message; Esc clears; global search still works on other pages
- [ ] Dashboard status shows the correct SINGLEPLAYER or MULTIPLAYER state while in a world; planned rows (consent, effects, world) say NOT IMPLEMENTED
- [ ] Each setting changes behavior immediately; values survive closing the tablet and restarting the game; `config/dashtablet-client.toml` appears
- [ ] Activity log shows opened/page/setting/connection events with times; Clear works; recording off stops new entries
- [ ] GUI scales 1-4 and Auto: text readable, no overlap, sidebar compact/full as configured
- [ ] Stage 2 behavior preserved: creative tab item, recipe, right-click opens, Esc closes

Stage 2 runtime note: the project owner reports that the Stage 2 jar launched in Minecraft with NeoForge 1.21.1 and shows the dashboard,
sidebar, search, selected-target panel and planned-stage labels. That is a user report; the itemized Stage 2 checklist above is still not ticked.

## Evidence policy

For every stage, record:
- Commit SHA and branch.
- Exact Actions run URLs and final status.
- Exact Gradle tasks executed and whether tests were present.
- Local client/server launch results, if performed.
- Changed files/classes and remaining limitations.
- Updated feature matrix and next stage.

A successful build proves that the current source compiles/packages under that CI workflow. It does not prove runtime behavior, multiplayer behavior, GUI behavior, or feature completeness.

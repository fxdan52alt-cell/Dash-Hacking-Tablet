# TESTING_PLAN.md

## Current verified test/build status — 2026-12-10

Current inspected main commit: b41279b83979bfa3c769f10ac0869c906cf413f5.

- CI run 48499662909 succeeded. The gradle compileJava task succeeded.
- Gradle reported compileTestJava NO-SOURCE and test NO-SOURCE.
- Build run 48499662730 succeeded. The gradle build task produced and uploaded dash-hacking-tablet-jar (5,509 bytes).
- No automated test classes exist yet.
- No local runClient, runServer, dedicated-server, multiplayer, or in-game GUI result has been verified.

Record new test results in CHANGELOG.md with the commit, environment, exact task/command, and outcome. Never imply that a NO-SOURCE test task executed test cases.

## Stage 2 manual checks

1. Tablet is registered and appears in the intended Creative Mode tab.
2. Crafting recipe loads and produces the tablet.
3. Right-click opens the custom Minecraft Screen; it is not a chest/container interface.
4. ESC closes the screen, and GUI scaling/resizing does not break the layout.
5. Sidebar, dashboard header, status indicators, and selected-player foundation render correctly.
6. Future features are visibly disabled or labelled Planned and cannot trigger pretend actions.
7. Existing textures render; missing texture references fall back safely.
8. Client-only screen classes do not cause dedicated-server classloading errors.
9. Build completes using the CI toolchain (Java 21 / Gradle 8.10.2 / configured NeoForge 1.21.1).
10. Record screenshots only when actually captured from a running game.

## Automated testing targets

| Level | Tool | Targets |
|---|---|---|
| Unit | JUnit 5 / gradle test | Pure registration helpers where practical, UI model/state helpers, and later consent/expiry/backup logic |
| Game test | NeoForge GameTests / gradle runGameTestServer | Item registration, server permission rejection, effect cleanup, safe world operation logic |
| CI | GitHub Actions | Compile, test, build, artifact upload on pushes and pull requests |

Add test dependencies when the first meaningful tests are introduced. Do not add empty tests solely to make a task appear non-NO-SOURCE.

## Later manual checks (multiplayer and world systems)

1. Two clients connect to a dedicated test server.
2. A non-consented target rejects/does not receive a targeted effect.
3. Consent request -> accept -> scoped feature -> revoke works.
4. Effects expire and clean up on revoke, logout, and shutdown.
5. A non-operator cannot access World controls, including by sending crafted requests.
6. World backup, tamper detection, verification failure, restore, and recovery are tested on a disposable test world.
7. Fake terminal/error/USB/chat events are dismissible and clearly simulated; no OS process or external device is touched.
8. No fake-lag feature delays or floods real network traffic.
9. Dedicated server starts without loading client-only classes.
10. Performance remains acceptable with multiple active effects.

## Regression rule

Fix failures in code. Never skip, suppress, or delete a failing test merely to obtain a green workflow.

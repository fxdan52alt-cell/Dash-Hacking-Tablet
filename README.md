# Dash Hacking Tablet

A **Minecraft Java Edition 1.21.1 / NeoForge 21.1.172 / Java 21 / Gradle** mod. It adds a dark, hacker-themed tablet item that is meant to let
a player run **consent-based, in-game prank effects** on other players (purple corruption, camera effects, fake terminals, fake error screens,
fake USB notifications) plus admin-only world backup tools. Reference video: https://www.youtube.com/watch?v=x3ppRMpY-mk

> **Nothing in this mod touches the real computer.** All "hacking" is rendered inside the Minecraft client. No files, processes, network
> access or OS windows outside the game are read, changed or opened. Every effect requires target consent and server-side validation (Stage 4+).

## Status (2026-12-11)
| Item | State |
|---|---|
| Stage 1 scaffold (Gradle, NeoForge, workflows, docs, placeholder art) | CI/build verified |
| Stage 2 tablet item, creative tab, recipe, custom screen shell, texture system | On `main` @ `c16cc48`; **CI run 48672986103 and Build run 48672986031 succeeded**; **39 JUnit tests passed** in both; jar `dashtablet-0.1.0.jar` (57,842 bytes) uploaded |
| Stage 2 review fixes (icon constants, explicit `PLANNED - STAGE n` rows) | On branch `fix/stage-2-review-findings`; PR into `main` pending |
| Minecraft client launch, creative item, crafting, right-click screen, GUI scales, texture fallback | **Not verified** |
| Dedicated server startup | **Not verified** |
| Feature actions (effects, packets, consent, world tools) | **Not implemented**: the tablet lists all 34 features as Planned only |

CI proves the code compiles, the tests pass and a jar is produced. It does **not** prove the mod runs in game. Do not treat the mod as playable
until the runtime checklist in IMPLEMENTATION_PLAN.md has evidence.

History note: Stage 2 was uploaded directly to `main`. The branch `feature/stage-2-tablet-gui` and a Stage 2 PR never existed on GitHub;
PR #1 (`docs/verified-stage1-stage2-handoff`) is an unmerged docs branch. See CHANGELOG.md and KNOWN_ISSUES.md KI-023/KI-024.

Stage 3 (category pages, player list and search, status UI, settings, activity log) is written on branch
`feature/stage-3-tablet-interfaces`: **no CI, build or in-game result yet**, and it builds on PR #1 (`fix/stage-2-review-findings`), which is not merged.
The owner reports the Stage 2 jar launches in Minecraft NeoForge 1.21.1 (user report).

## What the tablet does today
Right-click the tablet (client side only) to open a custom screen: header with search, a 10-page sidebar, a dashboard with a
"NO TARGET SELECTED" panel and six category cards, category pages listing every planned feature with `PLANNED - STAGE n`, a read-only online-player
list, Settings/Logs text pages and a status footer. Keys: Up/Down browse, 1-9 and 0 jump, `/` or Ctrl+F search, PgUp/PgDn/Home/End and mouse
wheel scroll, Esc closes. Nothing on screen performs a game action.

Stage 3 additions (unverified in game): a category strip on each category page; a read-only Players page whose list the search box filters live;
a status panel that marks measured values separately from NOT IMPLEMENTED features; a Settings page (animations, scanline, click sound, activity
recording, sidebar layout, reset; saved to `config/dashtablet-client.toml`; use Tab/Shift+Tab and Enter/Space or click); and an Activity Logs page
(session-only, in memory, counts only, no player names or search text; Delete or the CLEAR LOG button clears it).

## Build
Requirements: JDK 21 and access to `maven.neoforged.net`. CI uses Gradle 8.10.2 (no wrapper is committed).
- `gradle clean build` -> mod jar in `build/libs/`, test report in `build/reports/tests/`
- `gradle runClient` / `gradle runServer` to launch Minecraft (not yet exercised by anyone)

Getting the CI jar: open the **Build** workflow run, scroll to **Artifacts**, download `dash-hacking-tablet-jar`. GitHub delivers it as a `.zip`;
extract it to get `dashtablet-0.1.0.jar`.

## Recipe
`IGI / ARA / III` with I = iron ingot, G = glass pane, A = amethyst shard, R = redstone (Claude's design, pending approval: KI-018).

## Custom art
Optional. Placeholder PNGs ship in the jar. Overwrite files listed in ASSET_MANIFEST.md at the same path; no Java changes are needed
(press F3+T in game to reload). Missing PNGs fall back to procedurally drawn graphics.

## Documentation map
| File | Purpose |
|---|---|
| PRODUCT_SPEC.md | What the mod is, consent and safety rules |
| FEATURE_MATRIX.md | Authoritative feature inventory and status (34 category features) |
| ARCHITECTURE.md | Packages, networking, effect lifecycle, assets |
| IMPLEMENTATION_PLAN.md | Stages with acceptance criteria and the runtime checklist |
| TESTING_PLAN.md | Unit, game-test and manual checks |
| AGENTS.md / HANDOFF_TO_CLAUDE.md / CHATGPT_ORCHESTRATOR_PROMPT.md / CLAUDE_BUILD_PROMPT.md | Roles, rules and continuation notes |
| CHANGELOG.md / KNOWN_ISSUES.md | History and open problems |
| ASSET_MANIFEST.md / TEXTURE_GUIDE.md / MISSING_ASSETS.md | Artwork specs and checklist |

## Stage 1 history (preserved)
The Stage 1 scaffold was authored without NeoForge/Gradle access, then verified by CI on `b41279b`: Java 21 compile and Gradle build passed, the jar was
uploaded, and `gradle test` reported NO-SOURCE (no tests existed yet). Stage 2 added the first tests.

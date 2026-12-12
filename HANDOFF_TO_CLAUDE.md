# HANDOFF_TO_CLAUDE.md

Read in this order before implementation: AGENTS.md -> PRODUCT_SPEC.md -> FEATURE_MATRIX.md -> ARCHITECTURE.md -> IMPLEMENTATION_PLAN.md -> TESTING_PLAN.md -> ASSET_MANIFEST.md -> TEXTURE_GUIDE.md -> MISSING_ASSETS.md -> KNOWN_ISSUES.md.

## Current verified repository state — 2026-12-10

Repository: https://github.com/danielreytalan635-tech/dash-hacking-tablet

- Default branch: main.
- Last inspected main HEAD: b41279b83979bfa3c769f10ac0869c906cf413f5.
- At the time of inspection, main was the only existing branch and there were no pull requests.
- Source package: com.example.dashtablet.
- Mod ID and resource namespace: dashtablet.
- Minecraft: 1.21.1.
- NeoForge: 21.1.172.
- ModDevGradle: 2.0.78.
- Gradle in Actions: 8.10.2.
- Java: 21.
- Workflow files: .github/workflows/ci.yml, build.yml, pull-request.yml.
- Repository tree: 122 entries at the inspected HEAD.
- Main Java class: src/main/java/com/example/dashtablet/DashTabletMod.java.
- Other Java package paths are currently package-info.java placeholders.
- No registered functional tablet item or custom tablet Screen exists.
- The item model, language entry, placeholder assets, and asset documentation exist, but do not imply functionality.
- No Gradle wrapper files exist; Actions installs Gradle 8.10.2 directly.

## Build evidence

Both latest main workflows on the inspected HEAD succeeded on 2026-12-10:

- CI: https://github.com/danielreytalan635-tech/dash-hacking-tablet/actions/runs/48499662909
  - compileJava succeeded.
  - compileTestJava reported NO-SOURCE.
  - test reported NO-SOURCE.
- Build: https://github.com/danielreytalan635-tech/dash-hacking-tablet/actions/runs/48499662730
  - gradle build succeeded.
  - JAR artifact dash-hacking-tablet-jar uploaded (5,509 bytes; artifact ID 16380816069).

Do not call the mod playable based on this result. No client/server launch, GUI check, multiplayer test, or gameplay test has been verified.

## Stage 2 delivery status (updated 2026-12-11)

Stage 2 is on `main` @ `c16cc48` (committed directly; no Stage 2 branch or PR exists). CI run 48672986103 and Build run 48672986031 (both success) succeeded, 39 JUnit tests passed in both,
artifact `dashtablet-0.1.0.jar` (57,842 bytes). Those results come from the independent review; Claude could not read Actions itself.
Review fixes (icon constants, explicit `PLANNED - STAGE n` rows, README rewrite, doc corrections) are on `fix/stage-2-review-findings`.
**Never launched:** no `runClient` or `runServer` evidence exists. Do not call the mod playable. Next action: merge the remediation PR after CI,
then perform and record the runtime checklist in IMPLEMENTATION_PLAN.md before starting Stage 3.
Open items: KI-014 to KI-025 in KNOWN_ISSUES.md (recipe approval, PR #1 conflict, runtime validation).

## Stage 3 delivery status (2026-12-11)

Branch `feature/stage-3-tablet-interfaces` (based on `fix/stage-2-review-findings` @ `be00b48`) implements the Stage 3 scope: category pages,
player list/search, status UI, settings (CLIENT config), activity log. Pure logic lives in `client.ui`; `config.ClientConfig` bridges to
`ModConfigSpec`; `TabletScreen` renders. **No Gradle/CI/in-game evidence yet.** Merge PR #1 first (KI-030). Review focus: KI-026/027 API and
config behavior, privacy of the log (no names/search text), and that planned features can never show as online (`StatusModelTest`).

## Team responsibilities

- Claude is the principal Java/NeoForge implementation developer.
- ChatGPT maintains architecture, documentation, task assignments, and independent reviews.
- GitHub is the shared source of truth.
- Do not create a competing Java implementation or replace the scaffold wholesale.

## Immediate assignment — Stage 2

Implement the real tablet item and the first custom GUI shell in the existing repository. Stage 2 is limited to the foundation and dashboard/navigation shell; the actual feature effects and multiplayer execution belong to later stages.

### Required implementation

1. Inspect latest main, current branches, and any active PRs before editing. Check whether main has advanced beyond the baseline above.
2. Create a feature branch from the latest main. Do not implement directly on main.
3. Preserve the existing package com.example.dashtablet, mod ID dashtablet, resource namespace assets/dashtablet, Gradle versions, workflows, and all existing artwork unless an approved migration is recorded.
4. Register a real Hacking Tablet item using the NeoForge 1.21.1 API.
5. Add it to an appropriate Creative Mode tab.
6. Add a crafting recipe and complete the relevant language/model references.
7. Implement right-click interaction to open the tablet UI on the client. Keep client-only references isolated so a dedicated server does not load client classes.
8. Implement a real custom Minecraft Screen. Do not use a vanilla chest or inventory/container screen as the final interface.
9. Build the dark hacker-themed dashboard using the existing purple/neon direction. Include:
   - Dashboard header and status indicators.
   - Navigation sidebar with the six required feature categories.
   - Selected-player panel foundation (it may clearly show an unselected/placeholder state; do not pretend player selection/networking is working).
   - Dashboard content area with clear planned/disabled states for future features.
   - Basic animated UI element(s) where supported, such as the scanline treatment.
10. Add a centralized asset/texture reference class (planned package: asset, class name ModTextures) for the current manifest paths.
11. Add safe procedural/vanilla fallbacks so a missing custom texture does not crash the screen.
12. Ensure screen sizing/scaling works at common GUI scales and the screen closes normally.
13. Do not add functional-looking controls for unimplemented effects. Disabled controls must be visually disabled and must not send fake requests.
14. Do not implement external OS commands, external device access, private screen capture, actual network lag, player impersonation, moderation bypass, or destructive world operations in Stage 2.

### Stage 2 acceptance criteria

- The tablet item appears in-game and is obtainable from the Creative Mode tab.
- The crafting recipe loads and produces the tablet.
- Right-clicking the item opens the custom Screen on the client.
- The screen is not a vanilla inventory/chest GUI.
- Dashboard/sidebar/header/status/selected-player foundation render using documented resource paths or fallbacks.
- Unimplemented features are clearly marked Planned/Unavailable and cannot be triggered.
- The item and screen do not introduce dedicated-server classloading errors.
- gradle build succeeds in CI.
- A real runClient launch is performed and its result is recorded when an environment is available.
- Any tests added are meaningful; do not report a passing test suite when Gradle says NO-SOURCE.
- FEATURE_MATRIX.md, IMPLEMENTATION_PLAN.md, CHANGELOG.md, KNOWN_ISSUES.md, and this handoff are updated to match the actual changes and evidence.

### Required PR delivery

- Use a feature branch based on the latest main.
- Make logical commits with clear messages.
- Open a pull request into main.
- Include a concise summary, changed-file/class list, build/test evidence, in-game launch evidence, known limitations, and screenshots if actually captured.
- Do not merge the PR or claim Stage 2 complete before review and acceptance.

## Safety and architecture rules

- All functionality stays inside Minecraft.
- Client UI is never authoritative. The logical server validates every future action.
- Targeted effects require scoped, explicit, revocable target consent.
- Bound effect durations, intensity, cooldowns, and request rates.
- Effects must be reversible and cleaned up on expiry, revoke, disconnect, and shutdown.
- Never impersonate another player or bypass bans/kicks/moderation.
- Simulated lag must not delay, flood, or throttle real network traffic.
- Fake crash/death/blue-screen/terminal interfaces must be Minecraft-rendered and dismissible; never crash or control the operating system.
- Inventory mutation requires appropriate consent and confirmation.
- Destructive world operations require administrator authorization, explicit confirmation, verified backup, audit logging, and recovery. Never delete a loaded world directory; whole-world reset is an offline maintenance workflow.
- Artwork is optional and must not block programming. Preserve existing PNGs and resource paths.

## Continuing workflow

ChatGPT plans and documents -> Claude implements on a branch -> GitHub Actions runs -> ChatGPT reviews code and evidence -> Claude fixes issues -> reviewed PR merges -> documentation is synchronized.

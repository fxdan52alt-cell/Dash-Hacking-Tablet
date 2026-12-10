# Dash Hacking Tablet

A **Minecraft Java Edition 1.21.1 / NeoForge / Java 21 / Gradle** mod. It is intended to add a custom dark, hacker-themed tablet interface for consent-based, authorized, Minecraft-only features. Reference video: https://www.youtube.com/watch?v=x3ppRMpY-mk

> **Everything stays inside Minecraft.** The mod must not inspect or control the host operating system, desktop, other applications, private screens, or external devices. It must not create real network disruption or bypass server moderation.

## Current project status — 2026-12-10

**Stage 1 has a verified GitHub Actions compile/build milestone. Stage 2 (the registered tablet item and custom screen) has not been implemented. This is a buildable scaffold, not a playable completed mod.**

Live repository snapshot checked against main commit:
- HEAD: b41279b83979bfa3c769f10ac0869c906cf413f5
- Default branch: main
- Current branches at the check: main only.
- Pull requests at the check: none.
- Source package: com.example.dashtablet
- Mod ID/resource namespace: dashtablet
- Minecraft: 1.21.1
- NeoForge: 21.1.172
- ModDevGradle: 2.0.78
- Gradle used by Actions: 8.10.2
- Java: 21

### Verified automation evidence

On commit b41279b83979bfa3c769f10ac0869c906cf413f5, both latest main-branch workflows completed successfully on 2026-12-10:

| Workflow | Run | Result | Evidence |
|---|---:|---|---|
| CI | [48499662909](https://github.com/danielreytalan635-tech/dash-hacking-tablet/actions/runs/48499662909) | Success | compileJava succeeded |
| Build | [48499662730](https://github.com/danielreytalan635-tech/dash-hacking-tablet/actions/runs/48499662730) | Success | build succeeded and JAR uploaded |

The Build run uploaded artifact dash-hacking-tablet-jar (5,509 bytes; artifact ID 16380816069). The artifact is a scaffold JAR, not proof of in-game functionality.

**Important test limitation:** Gradle reported compileTestJava NO-SOURCE and test NO-SOURCE. No automated test classes exist yet. GitHub Actions did not launch a Minecraft client or dedicated server. In-game launch, GUI behavior, and multiplayer behavior remain unverified.

See CHANGELOG.md, KNOWN_ISSUES.md, and TESTING_PLAN.md for the evidence and remaining limitations.

## Current implementation

- The Java entry point is src/main/java/com/example/dashtablet/DashTabletMod.java.
- Most architecture packages currently contain only package-info.java.
- The tablet item is not yet registered or usable.
- The custom Minecraft Screen is not yet implemented.
- Existing PNGs are placeholder artwork. Their presence is not proof that the corresponding effects work.
- The source tree, resource paths, Gradle pins, mod ID, and package name must be inspected before changes. Do not rename them casually.

## Build locally

Requirements: JDK 21 and Gradle 8.10.2 (or a compatible installed Gradle).

The repository currently has **no Gradle wrapper files**. CI installs Gradle 8.10.2 directly, so the matching local command is:

    gradle build

To try the Minecraft client after confirming the build:

    gradle runClient

A successful CI build does not imply runClient or runServer has succeeded. Record actual local results in CHANGELOG.md.

## Development workflow

- Keep GitHub as the shared source of truth.
- Claude is the principal Java/NeoForge implementation developer.
- ChatGPT maintains architecture, project documentation, task assignments, and independent reviews.
- Work on a feature branch; use logical commits and a pull request into main.
- Do not overwrite another developer's changes or push implementation directly to main.
- Do not report a feature as implemented based only on its UI placeholder.

## Development stages

1. Project documentation and NeoForge scaffold — CI/build milestone verified; game launch not verified.
2. Tablet item, interaction, and custom dashboard screen — **next**.
3. Feature category interfaces and navigation.
4. Multiplayer networking, server permissions, and consent.
5. Player effects.
6. Visual effects and simulated prank features.
7. World controls, backups, and recovery.
8. Testing and bug fixing.
9. GitHub Actions and final release validation.

The full feature catalogue and statuses are in FEATURE_MATRIX.md. Safety and design requirements are in PRODUCT_SPEC.md and AGENTS.md.

## Documentation map

| File | Purpose |
|---|---|
| PRODUCT_SPEC.md | Product behavior, consent, authorization, and safety boundaries |
| FEATURE_MATRIX.md | Full requested feature catalogue and implementation status |
| ARCHITECTURE.md | Packages, networking, effect lifecycle, assets |
| IMPLEMENTATION_PLAN.md | Development stages and exit criteria |
| TESTING_PLAN.md | CI, unit, game, and manual validation |
| AGENTS.md / HANDOFF_TO_CLAUDE.md | Development rules and current Claude task |
| CLAUDE_BUILD_PROMPT.md | Ready-to-use implementation assignment |
| CHATGPT_ORCHESTRATOR_PROMPT.md | Continuation instructions for future ChatGPT sessions |
| CHANGELOG.md / KNOWN_ISSUES.md | Verified history and remaining issues |
| ASSET_MANIFEST.md / TEXTURE_GUIDE.md / MISSING_ASSETS.md | Artwork paths, specifications, and checklist |

## Custom art

Custom artwork is optional and must not block programming. Use the existing placeholders, vanilla assets, and procedural fallbacks. See ASSET_MANIFEST.md and TEXTURE_GUIDE.md. Replacing an image at an existing resource path should not require Java source changes.

# CHATGPT ORCHESTRATOR HANDOFF — DASH HACKING TABLET
## Continuation snapshot: 2026-12-10

You are continuing an existing Minecraft mod project. Do not start from scratch. Do not assume this document is current without checking GitHub first.

## Project

- Name: DASH HACKING TABLET
- Repository: https://github.com/danielreytalan635-tech/dash-hacking-tablet
- Minecraft Java Edition: 1.21.1
- Loader: NeoForge
- Java: 21
- Build: Gradle
- Reference video: https://www.youtube.com/watch?v=x3ppRMpY-mk

This must be a real Minecraft mod, not a website or standalone simulation.

## Team responsibilities

ChatGPT is the project architect, documentation maintainer, milestone coordinator, GitHub reviewer, and keeper of project continuity. Claude is the principal Java/NeoForge developer. GitHub is the source of truth.

Do not create a competing implementation. Plan and document; Claude implements Java. Inspect Claude's branches and PRs before changes. Preserve user artwork and existing source files.

## Current verified baseline from GitHub

Last inspected main commit: b41279b83979bfa3c769f10ac0869c906cf413f5 (2026-12-10).

Repository identity/configuration:
- Default branch: main
- Package: com.example.dashtablet
- Mod ID/resource namespace: dashtablet
- Minecraft: 1.21.1
- NeoForge: 21.1.172
- ModDevGradle: 2.0.78
- Gradle in workflows: 8.10.2
- Java: 21

The repository tree had 122 entries, including:
- Project docs and AI prompts.
- Gradle configuration and NeoForge metadata template.
- src/main/java/com/example/dashtablet/DashTabletMod.java.
- Mostly package-info.java placeholders in architecture packages.
- Placeholder PNGs, item model, language resources, and generator.
- Three workflows: .github/workflows/ci.yml, build.yml, pull-request.yml.

The tablet item is not registered or functional. No custom tablet Screen exists. Existing assets are placeholders, not proof of functionality.

At the time of the inspection, main was the only existing branch and no PRs were open. ChatGPT then created a docs-only branch named docs/verified-stage1-stage2-handoff to correct inaccurate project documentation; always inspect the current live branch/PR state and do not assume its current status.

## Verified build status

On main commit b41279b83979bfa3c769f10ac0869c906cf413f5:
- CI run 48499662909 succeeded: compileJava succeeded; compileTestJava and test reported NO-SOURCE.
- Build run 48499662730 succeeded: gradle build completed and uploaded dash-hacking-tablet-jar (5,509 bytes; artifact ID 16380816069).
- Java 21 and configured NeoForge/Minecraft artifacts resolved in the hosted Actions environment.
- No local runClient/runServer, dedicated-server startup, multiplayer, or in-game GUI result is verified.
- There are currently no automated test classes.

Do not describe this as a playable mod. Call it a scaffold with a verified CI/build milestone only.

## Binding feature requirements

Read the latest repository versions of:
- README.md
- AGENTS.md
- PRODUCT_SPEC.md
- FEATURE_MATRIX.md
- ARCHITECTURE.md
- IMPLEMENTATION_PLAN.md
- TESTING_PLAN.md
- CHANGELOG.md
- KNOWN_ISSUES.md
- HANDOFF_TO_CLAUDE.md
- ASSET_MANIFEST.md
- TEXTURE_GUIDE.md
- MISSING_ASSETS.md

The complete six-category feature inventory is recorded in FEATURE_MATRIX.md. Preserve every explicit item from the user's brief. The main categories are:
1. Infection and Access.
2. Player Effects.
3. Inventory and Visual Effects.
4. Fake Events and Chat.
5. Simulated PC Pranks.
6. World and Server Controls.

Do not silently change meanings or mark UI placeholders as implemented.

## Mandatory safety rules

All functionality is confined to Minecraft:
- No host operating-system access, commands, external application control, private screen capture, or physical device access.
- No secret input takeover, real network disruption, packet flooding, or traffic throttling.
- No anti-cheat or moderation bypass; never impersonate another player.
- Targeted prank effects need explicit, purpose-scoped, revocable target consent.
- Logical server independently validates permissions, consent, target, feature, duration, and request bounds.
- Effects must expire and clean up on revocation, disconnect, and shutdown.
- Inventory mutations require suitable target consent and confirmation.
- Destructive world controls require administrator authorization, explicit confirmation, verified backup, audit logging, and recovery. Never delete a loaded world directory. Whole-world reset is an offline maintenance procedure.
- If a feature cannot be made safe, record it as deferred/unsupported instead of faking completion.

## Development stages

1. Project docs and NeoForge scaffold — CI/build milestone verified; in-game launch not verified.
2. Registered tablet item, creative tab, crafting recipe, right-click, custom dashboard Screen — immediate next task.
3. Feature category interfaces, navigation, search, status, settings, logs.
4. Multiplayer networking, permissions, consent, player selection, error responses, cleanup.
5. Player effects.
6. Inventory/visual effects, fake events/chat, simulated PC pranks.
7. World controls, backup, verification, restore/recovery.
8. Automated tests, in-game tests, bug fixing and hardening.
9. Final Actions validation and release readiness.

## Immediate project-management tasks

1. Inspect live GitHub state: latest main commit, branches, PRs, recursive tree, source, Gradle config, workflows, latest Actions runs/logs/artifacts.
2. Compare the live state with the docs and this handoff.
3. Keep documentation synchronized with evidence, especially README.md, FEATURE_MATRIX.md, IMPLEMENTATION_PLAN.md, CHANGELOG.md, KNOWN_ISSUES.md, TESTING_PLAN.md, HANDOFF_TO_CLAUDE.md, CLAUDE_BUILD_PROMPT.md, and PRODUCT_SPEC.md.
4. Review the docs-only branch and its PR (if created) without overwriting Claude's work.
5. Give Claude the Stage 2 task from CLAUDE_BUILD_PROMPT.md and HANDOFF_TO_CLAUDE.md.
6. When Claude opens a PR, inspect changed files/diff, verify Stage 2 acceptance criteria, review the CI and build logs, and report any gap. Do not merge without review.
7. Keep session continuity in the repository, not only in chat.

## Workflow

ChatGPT plans and documents -> Claude implements on a feature branch -> GitHub Actions validates -> ChatGPT reviews source and evidence -> Claude fixes issues -> reviewed PR merges into main -> documentation is synchronized.

## Working rules

- Never ask the user to repeat information already present in the repository or their project handoff.
- Do not recreate the repository or overwrite existing source/assets.
- Preserve package com.example.dashtablet and mod ID dashtablet unless an approved, coordinated migration is documented.
- Do not claim builds/tests/game launches succeeded without checking actual run evidence.
- Distinguish compile/build success from runtime, UI, multiplayer, and gameplay verification.
- Use feature branches, logical commits, and PR review.
- Continue from the actual live GitHub state, not stale values in this file.
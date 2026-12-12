# FEATURE_MATRIX.md

This is the full requested feature inventory from the project brief. Do not silently remove, rename, or redefine requested features. Items that are not yet implemented remain **Not started** even when a placeholder texture or package exists.

Status meanings:
- **Scaffold only** — project structure/configuration exists; gameplay is not implemented.
- **CI verified** — a GitHub Actions task demonstrated the stated build/compile result.
- **Not started** — no implementation is present.
- **In progress** — implementation exists but acceptance criteria are incomplete.
- **Implemented** — source implementation is present.
- **Verified** — the feature has passed the relevant build, automated, and/or in-game tests. Record evidence in CHANGELOG.md.

Current snapshot: main HEAD c16cc4807444dfef59863b89079a851868d43b94 (2026-12-11). Stage 1 and Stage 2 CI/build passed (CI run 48672986103 and Build run 48672986031 (both success)); 39 JUnit tests passed in both workflows; artifact `dashtablet-0.1.0.jar` (57,842 bytes). Stage 2 was committed directly to main; no Stage 2 branch or PR exists. A review-fix branch `fix/stage-2-review-findings` is pending a PR. **No Minecraft client or dedicated-server launch has been verified, so nothing here is "playable" yet.**

## Platform and foundation

| ID | Feature | Source | Stage | Status |
|---|---|---|---:|---|
| PLT-01 | Minecraft Java 1.21.1 / NeoForge / Java 21 / Gradle foundation | Brief | 1 | CI verified; in-game launch unverified |
| PLT-02 | Mod entry point and metadata | Brief | 1 | Scaffold only; CI compile passed |
| PLT-03 | GitHub Actions CI, build, and pull-request workflows | Brief | 1 | CI verified on current main HEAD |
| PLT-04 | Source package com.example.dashtablet and mod ID dashtablet retained consistently | Current repository | 1 | Present; do not rename without approved migration |
| PLT-05 | Automated unit/game tests | Brief | 8 | In progress: 39 JUnit tests added on branch (pure logic + source-scan classloading guards); CI result pending |

## Tablet item and graphical interface

| ID | Feature | Source | Stage | Status |
|---|---|---|---:|---|
| TAB-01 | Registered Hacking Tablet item | Brief | 2 | CI-built on main (c16cc48); in-game unverified |
| TAB-02 | Creative Mode tab entry | Brief | 2 | CI-built on main (c16cc48); in-game unverified |
| TAB-03 | Crafting recipe | Brief | 2 | CI-built on main (c16cc48); in-game unverified |
| TAB-04 | Item model and texture binding | Brief | 2 | CI-built on main (c16cc48) (model + recipe + lang wired to existing placeholder PNG); in-game unverified |
| TAB-05 | Right-click interaction | Brief | 2 | CI-built on main (c16cc48); in-game unverified |
| TAB-06 | Client-side opening of a custom Minecraft Screen | Brief | 2 | CI-built on main (c16cc48); in-game unverified |
| TAB-07 | Dark hacker-themed dashboard with purple/neon styling | Brief | 2 | CI-built on main (c16cc48); in-game unverified |
| TAB-08 | Navigation sidebar and category navigation foundation | Brief | 2 | CI-built on main (c16cc48); in-game unverified |
| TAB-09 | Dashboard header and status indicators | Brief | 2 | CI-built on main (c16cc48); in-game unverified |
| TAB-10 | Selected-player panel foundation | Brief | 2 | Foundation CI-built on main (c16cc48): shows 'NO TARGET SELECTED'; real selection is Stage 4; in-game unverified |
| TAB-11 | Animated interface elements / scanline treatment | Brief | 2 | CI-built on main (c16cc48) (procedural scanline sweep + optional scanline.png, pulsing border/dots, typed boot text); in-game unverified |
| TAB-12 | Centralized texture/resource references | Brief | 2 | CI-built on main (c16cc48); in-game unverified |
| TAB-13 | Procedural/placeholder texture fallbacks | Brief | 2 | CI-built on main (c16cc48); in-game unverified |
| TAB-14 | Feature category pages and navigation states | Brief | 3 | Implemented on branch `feature/stage-3-tablet-interfaces` (not merged); CI and in-game unverified: six category pages with a category strip that highlights the selected category, sidebar highlight, keyboard and mouse navigation; feature rows stay Planned, no actions |
| TAB-15 | Search, settings, and activity-log interface | Brief | 3 | Implemented on branch `feature/stage-3-tablet-interfaces` (not merged); CI and in-game unverified: search (pages/features, and live player filtering on the Players page), Settings page, Activity Logs page |
| TAB-16 | Player list (read-only) | Stage 3 | 3 | Implemented on branch `feature/stage-3-tablet-interfaces` (not merged); CI and in-game unverified: lists players the client can actually see, "(you)" marker, empty and not-connected states, live updates; no selection or actions |
| TAB-17 | Player search | Stage 3 | 3 | Implemented on branch `feature/stage-3-tablet-interfaces` (not merged); CI and in-game unverified: case-insensitive, updates per keystroke, empty-results message; read-only |
| TAB-18 | Status UI | Stage 3 | 3 | Implemented on branch `feature/stage-3-tablet-interfaces` (not merged); CI and in-game unverified: measured rows (interface, connection, visible players, animations, logging) are separated from NOT IMPLEMENTED rows (consent, effects, world), which can never show online |
| TAB-19 | Settings (animations, scanline, click sound, activity recording, sidebar layout, reset) | Stage 3 | 3 | Implemented on branch `feature/stage-3-tablet-interfaces` (not merged); CI and in-game unverified: every control has a real effect; persisted in `config/dashtablet-client.toml` (persistence not verified) |
| TAB-20 | Activity log | Stage 3 | 3 | Implemented on branch `feature/stage-3-tablet-interfaces` (not merged); CI and in-game unverified: in-memory, session-only, timestamps, clear button; records tablet open/close, page views, setting changes, connection/player-count changes (counts only, no names or search text) |

## A. Infection and Access

| ID | Feature | Required behavior / boundary | Stage | Status |
|---|---|---|---:|---|
| INF-01 | Trojan Ability | Special in-game prank token; activation is voluntary, explicitly consented to, and registered server-side | 4–5 | Not started |
| INF-02 | Host Access | Administrator-authorized host interface for permitted server/world information and controls; Minecraft-only | 4, 7 | Not started |
| INF-03 | Ban/Kick Protection | Display moderation status only; never bypass legitimate server moderation, bans, or kicks | 4 | Not started |
| INF-04 | Live Screen | Permitted player-status panel for health, dimension, and latency; never capture private screens or another application | 3–4 | Not started |

## B. Player Effects

All targeted effects require target-side, purpose-scoped, revocable consent and server-side validation. The UI must not imply that an effect works before its implementation is connected.

| ID | Feature | Required behavior / boundary | Stage | Status |
|---|---|---|---:|---|
| PFX-01 | Remote Control challenge | Voluntary in-game challenge; no real input-device takeover | 5 | Not started |
| PFX-02 | Spin | Reversible, time-limited in-game camera effect | 5 | Not started |
| PFX-03 | Invert | Reversible, time-limited in-game visual/camera effect | 5 | Not started |
| PFX-04 | Upside Down | Reversible, time-limited in-game camera effect | 5 | Not started |
| PFX-05 | Auto Walk | Consent-gated in-game movement behavior with safe stop and expiry | 5 | Not started |
| PFX-06 | Freeze | Consent-gated, temporary in-game movement restriction with immediate revoke | 5 | Not started |
| PFX-07 | Position Editing | Authorized, validated in-game position change; never alter external coordinates or files | 5 | Not started |
| PFX-08 | Flight | Permission-controlled in-game flight; obey server rules | 5 | Not started |
| PFX-09 | Speed | Permission-controlled, bounded in-game speed effect | 5 | Not started |
| PFX-10 | X-Ray | Authorized testing-only visibility aid; no anti-cheat or server-rule bypass | 5 | Not started |

## C. Inventory and Visual Effects

Actual inventory changes require appropriate consent, a preview/confirmation step, and server-side validation. Cosmetic visual effects must remain reversible and must not corrupt actual items.

| ID | Feature | Required behavior / boundary | Stage | Status |
|---|---|---|---:|---|
| IVX-01 | Open Inventory | Voluntary, in-game inventory viewing/action flow with explicit target consent | 6 | Not started |
| IVX-02 | Drop Items | Show a preview and obtain target confirmation before any actual item drop; preserve server authority | 6 | Not started |
| IVX-03 | GPU Glitch | Simulated client-rendered visual effect only; no GPU/device manipulation | 6 | Not started |
| IVX-04 | Missing Textures | Reversible client-side texture substitution only | 6 | Placeholder texture exists; effect not implemented |
| IVX-05 | Inventory Animations | Cosmetic, reversible interface animation; no hidden inventory mutation | 6 | Not started |

## D. Fake Events and Chat

All events are fictional and clearly presented as in-game simulations. Fake chat must never impersonate another player. Lag effects must not flood, throttle, or disrupt real network traffic.

| ID | Feature | Required behavior / boundary | Stage | Status |
|---|---|---|---:|---|
| FEC-01 | Target Lag simulation | Local visual simulation only; no actual network delay or packet manipulation | 6 | Not started |
| FEC-02 | Fake Server Lag | Clearly labelled simulated warning/overlay; no real server slowdown | 6 | Not started |
| FEC-03 | Chat Inject | Clearly labelled prank text; never impersonate another player or forge real player identity | 6 | Not started |
| FEC-04 | Server Messages | Authorized, attributable server-generated messages; no impersonation | 6 | Not started |
| FEC-05 | Fake Crash | Dismissible in-game overlay only; must not crash Minecraft, Java, or the operating system | 6 | Not started |
| FEC-06 | Fake Death | Dismissible cosmetic overlay only; must not cause actual death or loss of items | 6 | Not started |

## E. Simulated PC Pranks

Every simulation is rendered entirely inside Minecraft. No OS commands, desktop access, files outside the game, processes, external applications, USB devices, or operating-system crash behavior may be used.

| ID | Feature | Required behavior / boundary | Stage | Status |
|---|---|---|---:|---|
| PCP-01 | Command Prompt | Fictional in-game terminal screen only; never execute Windows/Linux commands | 6 | Placeholder graphic exists; feature not implemented |
| PCP-02 | Ghost USB | Fictional in-game USB notification/animation only; no device access | 6 | Placeholder graphic exists; feature not implemented |
| PCP-03 | Blue Screen | Fake Minecraft-rendered blue-screen prank only; must not crash the host OS or game process | 6 | Not started |

## F. World and Server Controls

Every destructive operation requires appropriate administrator authorization, explicit confirmation, a verified backup, audit logging, and a recovery plan. Never delete a currently loaded world directory. A whole-world reset must use a controlled offline maintenance workflow.

| ID | Feature | Required behavior / boundary | Stage | Status |
|---|---|---|---:|---|
| WSC-01 | Delete Chunk | Authorized, bounded chunk operation with verified backup and recovery | 7 | Not started |
| WSC-02 | Mob Waves | Operator-authorized, bounded spawn event with caps and cleanup | 7 | Not started |
| WSC-03 | Corruption | Reversible visual/world presentation effect; must not corrupt save data | 7 | Not started |
| WSC-04 | World Backup | Server-side backup with manifest and integrity verification | 7 | Not started |
| WSC-05 | Delete World | Protected offline maintenance workflow only; never delete a loaded world | 7 | Not started; destructive workflow requires design review |
| WSC-06 | Restore and Recovery | Verify backup, stage restore safely, audit action, and provide rollback/recovery | 7 | Not started |

## Multiplayer, permissions, and lifecycle

| ID | Feature | Required behavior | Stage | Status |
|---|---|---|---:|---|
| NET-01 | Client-side custom GUI | UI requests server actions; client is never authoritative | 2–4 | Client GUI shell implemented on branch with no server actions; request/response flow is Stage 4 |
| NET-02 | NeoForge custom payload registration | Register client/server payloads using 1.21.1 APIs | 4 | Not started |
| NET-03 | Client-server communication | Validated request and response flow | 4 | Not started |
| NET-04 | Server-side permission validation | Independently validate every action on the logical server | 4 | Not started |
| NET-05 | Player consent | Target-side, purpose-scoped, revocable consent | 4 | Not started |
| NET-06 | Effect synchronization | Server-authoritative state synchronization | 4–5 | Not started |
| NET-07 | Duration limits and effect expiration | Bounded duration, cooldowns, automatic expiration | 4–5 | Not started |
| NET-08 | Disconnect/shutdown cleanup | Clear sessions and effects on revoke, disconnect, and shutdown | 4–5 | Not started |
| NET-09 | Error responses | Explicit responses for denied, expired, invalid, or failed requests | 4 | Not started |
| NET-10 | Persistent configuration | Configurable permissions, limits, and feature flags | 3–4 | Not started |
| NET-11 | Activity logs | Audit requests, consent, actions, expiry, revocation, and world controls | 3–4 | Not started |

## Artwork and asset system

| ID | Feature | Source | Stage | Status |
|---|---|---|---:|---|
| AST-01 | Asset manifest, texture guide, and missing-assets checklist | User addendum | 1 | Documents exist |
| AST-02 | Placeholder PNGs and generator | User addendum | 1 | Files exist; in-game rendering unverified |
| AST-03 | Centralized ModTextures references | User addendum | 2 | CI-built on main (c16cc48); in-game unverified |
| AST-04 | Procedural/vanilla fallbacks for missing textures | User addendum | 2 | CI-built on main (c16cc48); in-game unverified |
| AST-05 | Replace artwork without Java changes | User addendum | 2+ | CI-built on main (c16cc48) (every PNG referenced via TexturePaths/ModTextures; 'replace without Java' verified only by unit tests, not in game) |

## Current Stage 2 acceptance scope

Stage 2 delivers the registered tablet item and a real custom Minecraft Screen shell. It does **not** implement or claim the later gameplay effects, networking, consent engine, or destructive world controls. Unimplemented category actions must be disabled or clearly marked as planned; do not add fake-working buttons.

The acceptance criteria are recorded in HANDOFF_TO_CLAUDE.md and CLAUDE_BUILD_PROMPT.md.

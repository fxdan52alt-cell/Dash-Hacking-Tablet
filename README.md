# Dash Hacking Tablet — NeoForge 1.21.1

A Java 21 / NeoForge 1.21.1 Minecraft mod project for a polished, tablet-style in-game terminal inspired by Dash's Minecraft hacker-prank presentation.

> **Project status:** Stage 1 scaffold and documentation. The feature catalogue is a specification, not a claim that those features are already implemented. See [IMPLEMENTATION_PLAN.md](IMPLEMENTATION_PLAN.md), [FEATURE_MATRIX.md](FEATURE_MATRIX.md), and [HANDOFF_TO_CLAUDE.md](HANDOFF_TO_CLAUDE.md).

## Technical baseline

- Minecraft Java Edition 1.21.1
- NeoForge 21.1.x (initial scaffold pins 21.1.268)
- Java 21
- Gradle with NeoForge ModDevGradle
- Mod id: `dashhackingtablet`
- Base package: `dev.dashhackingtablet`

## Project roles

- **Claude:** primary implementation developer; works from the handoff and acceptance criteria.
- **ChatGPT:** architecture, specifications, documentation, and independent code review.
- **GitHub:** shared source of truth. Record decisions and status changes in the repository.

## Safety and multiplayer contract

All “hacking” is fictional Minecraft gameplay. No operating-system commands, external client access, screen capture, software installation, hidden input takeover, network flooding, anti-cheat bypass, or moderation bypass. Player-targeted pranks require clear opt-in from the target; privileged server operations require server-side permission checks, confirmation, audit logs, and backups where applicable.

## Start here

1. Read [AGENTS.md](AGENTS.md) for repository-wide development rules.
2. Read [PRODUCT_SPEC.md](PRODUCT_SPEC.md) and [FEATURE_MATRIX.md](FEATURE_MATRIX.md).
3. Follow [ARCHITECTURE.md](ARCHITECTURE.md) and [IMPLEMENTATION_PLAN.md](IMPLEMENTATION_PLAN.md).
4. Give Claude [HANDOFF_TO_CLAUDE.md](HANDOFF_TO_CLAUDE.md).
5. Use [ASSET_MANIFEST.md](ASSET_MANIFEST.md) and [TEXTURE_GUIDE.md](TEXTURE_GUIDE.md) when preparing user-supplied art.

## Build

The repository is scaffolded around the official NeoForge 1.21.1 ModDevGradle template. Install a Java 21 JDK and Gradle 9.2.1, then run:

```bash
gradle build
```

For a local client run:

```bash
gradle runClient
```

A Gradle wrapper should be generated and committed with the first local Stage 1 validation (`gradle wrapper`). CI currently uses the pinned Gradle distribution through the Gradle setup action. Do not call a build successful unless CI or a local build has actually completed successfully.

## Current scope

The initial source tree contains only the mod entry point, tablet item registration, translation, and a vanilla placeholder item model. The full GUI, networking, effects, persistence, backup tools, and world controls are planned work and remain incomplete.

## Documentation index

| File | Purpose |
|---|---|
| [PRODUCT_SPEC.md](PRODUCT_SPEC.md) | Product scope, user experience, and safety boundaries |
| [FEATURE_MATRIX.md](FEATURE_MATRIX.md) | Every requested feature and its implementation status |
| [ARCHITECTURE.md](ARCHITECTURE.md) | Packages, client/server split, networking, permissions, persistence |
| [IMPLEMENTATION_PLAN.md](IMPLEMENTATION_PLAN.md) | Nine-stage development sequence and exit criteria |
| [TESTING_PLAN.md](TESTING_PLAN.md) | Unit, GameTest, multiplayer, and release validation |
| [HANDOFF_TO_CLAUDE.md](HANDOFF_TO_CLAUDE.md) | Detailed implementation brief and acceptance checklist |
| [ASSET_MANIFEST.md](ASSET_MANIFEST.md) | Exact asset file list, paths, and dimensions |
| [TEXTURE_GUIDE.md](TEXTURE_GUIDE.md) | Art-production and replacement instructions |
| [KNOWN_ISSUES.md](KNOWN_ISSUES.md) | Verified limitations and outstanding decisions |
| [CHANGELOG.md](CHANGELOG.md) | Project change history |

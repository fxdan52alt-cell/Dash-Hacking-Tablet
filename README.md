# Dash Hacking Tablet

A **Minecraft Java Edition 1.21.1 / NeoForge / Java 21 / Gradle** mod. It adds a dark, hacker-themed
tablet item that lets a player run **consent-based, in-game prank effects** on other players
(purple corruption, camera effects, fake terminals, fake error screens, fake USB notifications) plus
admin-only world backup tools. Reference video: https://www.youtube.com/watch?v=x3ppRMpY-mk

> **Nothing in this mod touches the real computer.** All "hacking" is rendered inside the Minecraft
> client. No files, processes, network access or OS windows are read, changed or opened.

## Status
Stage 1 (Phase 1) scaffold. **Not yet compiled or tested by the author** (see KNOWN_ISSUES.md KI-001/KI-002).
Nothing in this repo should be read as "builds" or "CI passes" until you have run it.

## Build it yourself
Requirements: JDK 21, Git, internet access to `maven.neoforged.net`.

1. Unzip this project into a new folder, `cd` into it.
2. Generate the Gradle wrapper once (needs Gradle 8.10+ installed), then commit it:
   `gradle wrapper --gradle-version 8.10.2`
   (Alternative: copy `gradlew`, `gradlew.bat` and `gradle/wrapper/` from the official NeoForge 1.21.1 MDK.)
3. Build: `./gradlew build` -> jar in `build/libs/`.
4. Run: `./gradlew runClient` / `./gradlew runServer`.
5. If versions in `gradle.properties` or `build.gradle` are rejected, fix them per KNOWN_ISSUES KI-001.

## Upload to GitHub
```
git init && git add . && git commit -m "chore: stage 1 project scaffold and documentation"
git branch -M main
git remote add origin https://github.com/<you>/<repo>.git
git push -u origin main
git checkout -b feature/phase-2-tablet
```
Then open the Actions tab; `CI`, `Build` and `Pull Request` workflows can all be run manually.

## Documentation map
| File | Purpose |
|---|---|
| PRODUCT_SPEC.md | What the mod is, consent and safety rules |
| FEATURE_MATRIX.md | Every feature, its source and status |
| ARCHITECTURE.md | Packages, networking, effect lifecycle, assets |
| IMPLEMENTATION_PLAN.md | Phases 1-9 with exit criteria |
| TESTING_PLAN.md | Unit, game-test and manual checks |
| AGENTS.md / HANDOFF_TO_CLAUDE.md | Rules and continuation notes for AI developers |
| CHANGELOG.md / KNOWN_ISSUES.md | History and open problems |
| ASSET_MANIFEST.md / TEXTURE_GUIDE.md / MISSING_ASSETS.md | Artwork specs and checklist |

## Custom art
Optional. Placeholders ship in the jar. Drop your PNGs over the files listed in ASSET_MANIFEST.md;
no Java changes needed.

## Authoring note
Docs and scaffold were generated in a Claude chat session; no Gradle/NeoForge/GitHub access was available there. See KNOWN_ISSUES.md.

# CLAUDE IMPLEMENTATION TASK — STAGE 2
## DASH HACKING TABLET — NEOFORGE 1.21.1

You are the principal Java/NeoForge implementation developer. Continue in the existing repository:

https://github.com/danielreytalan635-tech/dash-hacking-tablet

This is **not a new project**. Do not recreate, replace, or overwrite the existing scaffold.

## Team and source of truth

- Claude: Java/NeoForge implementation, builds, tests, feature branches, commits, and pull requests.
- ChatGPT: architecture, documentation, task planning, independent code review, GitHub status review.
- GitHub: shared source of truth.

Before implementation, read README.md, AGENTS.md, PRODUCT_SPEC.md, FEATURE_MATRIX.md, ARCHITECTURE.md, IMPLEMENTATION_PLAN.md, TESTING_PLAN.md, HANDOFF_TO_CLAUDE.md, ASSET_MANIFEST.md, TEXTURE_GUIDE.md, MISSING_ASSETS.md, and KNOWN_ISSUES.md.

Inspect the live latest main HEAD, branches, pull requests, and Actions. The following baseline is from 2026-12-10; recheck it before relying on it:
- Main HEAD: b41279b83979bfa3c769f10ac0869c906cf413f5
- Source package: com.example.dashtablet
- Mod ID/resource namespace: dashtablet
- Minecraft 1.21.1
- NeoForge 21.1.172
- ModDevGradle 2.0.78
- Java 21
- Gradle 8.10.2 in Actions
- Workflow files: .github/workflows/ci.yml, build.yml, pull-request.yml
- Stage 1 CI run 48499662909 succeeded; compileJava passed, but compileTestJava and test were NO-SOURCE.
- Stage 1 Build run 48499662730 succeeded and uploaded dash-hacking-tablet-jar (5,509 bytes; artifact ID 16380816069).
- No client/server launch or in-game behavior was verified.
- At the baseline there was only main and no pull request. A separate documentation branch may now exist; inspect rather than assume.

The package, mod ID, namespace, and Gradle pins are the current repository identity. Do not silently rename them. The existing source/resources/tools/.github files must be preserved.

## Assignment: Stage 2 only

Implement the actual registered tablet item and the first working custom Minecraft GUI shell. Do not attempt to implement all later feature effects during this task.

### Required deliverables

1. Real registered Hacking Tablet item.
2. Creative Mode tab entry.
3. Crafting recipe.
4. Correct item model, texture, and language references.
5. Right-click interaction on the item.
6. Client-side opening of a custom Minecraft Screen.
7. Dark hacker-themed dashboard with purple/neon visual styling.
8. Navigation sidebar with all six category destinations:
   - Infection and Access
   - Player Effects
   - Inventory and Visual Effects
   - Fake Events and Chat
   - Simulated PC Pranks
   - World and Server Controls
9. Dashboard header and status indicator region.
10. Selected-player panel foundation. It may show no player selected; do not fake a working multiplayer player selector.
11. Animated interface elements where supported by available placeholder art.
12. Centralized texture references, preferably asset/ModTextures.
13. Procedural/vanilla fallback rendering for missing assets.
14. Screen layout that responds to GUI scale and closes normally.

Use the existing source package and resource namespace. Reuse existing assets from src/main/resources/assets/dashtablet/ and the manifest. Do not pause implementation for new user artwork.

### UI behavior rules

- This must be a real custom Minecraft Screen, not a vanilla chest or inventory/container screen.
- The six category destinations may navigate to clearly labelled planned/disabled pages or panels at this stage.
- Unimplemented feature actions must be disabled or marked Planned/Unavailable.
- Do not add fake-working buttons, fake network requests, dummy successful responses, or controls that imply an effect has executed.
- Do not represent client-side UI visibility as server permission enforcement.
- The Stage 2 screen is a reusable foundation for later stages; do not tightly couple it to not-yet-existing networking/effect logic.

### Technical constraints

- Use NeoForge APIs for Minecraft 1.21.1 only.
- Preserve Java 21, current NeoForge/ModDevGradle pins, build structure, workflows, package identity, and namespace unless an approved change is documented.
- Register items using the supported 1.21.1 DeferredRegister/event approach.
- Ensure client-only classes are not loaded by a dedicated server. Use a client-only helper/guard or appropriate client event subscriber.
- Avoid unnecessary third-party dependencies.
- Keep resource paths centralized and stable.
- Do not overwrite existing user artwork or regenerate assets destructively.
- Do not edit unrelated workflows or delete existing files.

### Mandatory safety boundaries

All features remain fictional Minecraft functionality:
- No OS commands, software installation, desktop access, private screen capture, external application interference, or physical USB access.
- No hidden keyboard/mouse/controller takeover.
- No real lag, packet flooding, traffic throttling, process crashes, operating-system crashes, anti-cheat bypass, ban/kick bypass, or player impersonation.
- Future targeted actions must require explicit, purpose-scoped, revocable target consent and independent server-side validation.
- Future destructive world controls require administrator permission, explicit confirmation, verified backup, audit logging, and recovery. Never delete a currently loaded world directory; whole-world reset is an offline maintenance workflow.
- Stage 2 must not implement any of those future destructive or prank actions.

### Acceptance criteria

- Item is registered and appears in the intended Creative Mode tab.
- Crafting recipe loads and produces the tablet.
- Right-click opens the custom Screen on the client.
- The final screen is not a chest/inventory container.
- Dashboard, header/status area, sidebar, six category destinations, and selected-player foundation render.
- Planned/unimplemented functions are visibly disabled and cannot execute.
- Texture lookups use centralized references and missing textures use safe fallbacks.
- Common GUI scales/resizing do not break the basic layout.
- Client-only code does not cause dedicated-server classloading errors.
- CI compile and Build workflows pass on the implementation commit.
- Run gradle runClient when the development environment permits and record the actual launch result. Do not claim this was tested if it was not.
- Add meaningful tests where practical; never claim a test suite passed when Gradle reports NO-SOURCE.
- Update FEATURE_MATRIX.md, IMPLEMENTATION_PLAN.md, CHANGELOG.md, KNOWN_ISSUES.md, and HANDOFF_TO_CLAUDE.md to exactly match the completed work and remaining limitations.

### Git workflow and delivery

1. Recheck latest main and branches.
2. Create a feature branch from latest main (for example feature/stage-2-tablet-gui).
3. Make small, logical commits.
4. Run the applicable Gradle build/test tasks.
5. Open a pull request into main.
6. Include changed files/classes, build evidence, test source/evidence, runClient result, limitations, and screenshots only if actually captured.
7. Do not merge the PR. ChatGPT will independently review it.
8. Do not claim Stage 2 complete until acceptance criteria have evidence and the PR is reviewed.

Begin by inspecting the live repo. If main has advanced, base work on the new HEAD and preserve the newer changes.
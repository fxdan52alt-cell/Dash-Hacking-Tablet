# HANDOFF_TO_CLAUDE.md

Read in this order: AGENTS.md -> PRODUCT_SPEC.md -> FEATURE_MATRIX.md -> ARCHITECTURE.md -> IMPLEMENTATION_PLAN.md -> KNOWN_ISSUES.md.

## Current state
Phase 1 scaffold written, **unbuilt**. Only `DashTabletMod` exists as real Java. All other packages are empty.

## Next task (Phase 2)
1. Confirm the project builds (user reports result). Fix KI-001 versions if needed.
2. Add `registry/ModItems`, `ModCreativeTabs` with `DeferredRegister`, wired from `DashTabletMod`.
3. `item/HackingTabletItem#use` -> on client opens `TabletScreen` (via client-only helper; server returns success only).
4. `asset/ModTextures` with constants for every row of ASSET_MANIFEST.md plus `drawFallback` helpers.
5. `TabletScreen` using GUI sprites; animated scanline; no buttons that do nothing.
6. Recipe JSON, lang entries, update FEATURE_MATRIX/CHANGELOG.

## Rules to remember
Server authority, consent, in-game only, no fake completion, assets never block, update memory docs after each phase.

## Environment limits seen so far
The authoring sandbox had no NeoForge Maven or GitHub access; any code written there is unverified until the user builds it.

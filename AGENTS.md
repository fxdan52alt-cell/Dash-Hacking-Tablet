# AGENTS.md - rules for any AI or human developer

Source of truth: the user's original project brief ("CLAUDE - BUILD THE DASH HACKING TABLET MINECRAFT MOD")
plus the user's asset/texture addendum. These docs were authored from that brief in a Claude chat session
(the brief itself refers to earlier "ChatGPT" documents; none exist in this repo). If you change an
architectural document, add a dated note to CHANGELOG.md explaining why.

## Fixed technology
Minecraft Java 1.21.1, NeoForge (21.1.x), Java 21, Gradle (ModDevGradle plugin), GitHub Actions.
Use NeoForge 1.21.1 APIs only: `DeferredRegister`, `RegisterPayloadHandlersEvent`, `CustomPacketPayload` +
`StreamCodec`, data components, GUI sprite atlas. Do not use Forge or older-version APIs.

## Non-negotiable rules
1. **Server-side validation is mandatory.** Never trust client permission checks.
2. **Consent first.** No effect may start on a player who has not accepted an active access session.
3. **Everything is in-game.** No OS access, no real file operations outside the world/backup folders,
   no real network calls, no real USB access.
4. **Every effect is reversible**, time-limited, and cleaned up on expiry, revoke, death-screen change if relevant,
   and disconnect.
5. **World controls**: op permission + explicit confirmation + verified backup before any destructive operation.
6. **No placeholder buttons, no fake completion.** A control that does nothing must not exist. If a feature is not
   done, FEATURE_MATRIX.md says so.
7. **Never claim a build/test/CI result you did not run.** Record what was actually run in CHANGELOG.md.
8. **Never make artwork a blocker.** All texture references go through `asset/ModTextures` and ASSET_MANIFEST.md.
9. Do not invent requirements. Record uncertainty in KNOWN_ISSUES.md.
10. Keep dependencies to NeoForge + Minecraft only (JUnit for tests).

## After every phase update
AGENTS.md (if rules changed), FEATURE_MATRIX.md, IMPLEMENTATION_PLAN.md, CHANGELOG.md, KNOWN_ISSUES.md
(what was done, files changed, what remains, what failed, how to continue).

## Git
Work on `feature/*` branches, logical commits (`feat:`, `fix:`, `docs:`, `ci:`), PR into `main`.
Fix real failures; never delete or skip failing tests to get CI green.

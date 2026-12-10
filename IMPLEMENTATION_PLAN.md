# IMPLEMENTATION_PLAN.md

Phases follow the brief. "Exit criteria" must be demonstrated by an actually executed build/run before a phase is marked done.

| Phase | Scope | Exit criteria | Status |
|---|---|---|---|
| 1 | Project setup, build config, mod registration, docs, workflows, placeholder assets | `./gradlew build` succeeds locally; `runClient` reaches main menu with mod listed; CI green | **Files written; not yet built** |
| 2 | Tablet item, `ModTextures`, TabletScreen shell, recipe, creative tab, animation | Tablet obtainable, opens screen, placeholder art visible | Not started |
| 3 | Navigation (6 categories), search, status indicators, settings/config | Every nav control works; config saved | Not started |
| 4 | Networking, permissions, consent, player selection, logs, error responses, disconnect cleanup | Two-client test: request -> accept -> revoke; unauthorised attempts rejected server-side | Not started |
| 5 | Player + visual effects with sync and expiry | Each of PFX/IVX effects start, expire, stop on revoke/disconnect | Not started |
| 6 | Fake chat/events, fake terminal, error screens, USB toasts | All dismissible, consent-gated, OS untouched | Not started |
| 7 | World controls: backup, verify, confirm, restore, failure handling | Backup -> verify -> restore round trip on a test world | Not started (design decision KI-005) |
| 8 | Tests, optimisation, bug fixing | TESTING_PLAN passes; no tick-time regressions | Not started |
| 9 | Final build, Actions validation, docs, PR | All three workflows green; docs updated | Not started |

## Stage 1 deliverables (this commit)
- [x] 13 documents
- [x] gradle.properties, build.gradle, settings.gradle, mods.toml template
- [x] `DashTabletMod` entrypoint, package skeleton
- [x] 3 workflows
- [x] 29 placeholder textures + generator
- [ ] Gradle wrapper (user must generate; no network in authoring environment)
- [ ] First successful local build (user)

## How to continue
1. Build locally; paste any errors back into the chat; fix versions per KI-001.
2. Resolve KI-003 (confirm derived features), KI-004 (who may use the tablet), KI-005 (destructive operations).
3. Start Phase 2 on branch `feature/phase-2-tablet`.

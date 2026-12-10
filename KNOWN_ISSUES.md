# KNOWN_ISSUES.md

This list distinguishes current, verified limitations from decisions that still need product-owner input. A green build does not mean every runtime feature is working.

| ID | Severity | Current issue / status | Next step |
|---|---|---|---|
| KI-001 | Resolved for current baseline | Version pins (Minecraft 1.21.1, NeoForge 21.1.172, ModDevGradle 2.0.78, Java 21, Gradle 8.10.2) resolved successfully in the current GitHub Actions compile/build runs. This verifies the present CI environment, not all local environments. | Keep the pins unchanged unless a reproducible failure or approved compatibility update requires a change. |
| KI-002 | High | CI compile/build passed, but no Minecraft client or dedicated-server launch has been verified. The mod is not yet playable; the tablet item and custom screen are not implemented. | Stage 2 must include an actual runClient check when possible. Record any environment limitation and exact result. |
| KI-003 | Medium | The full user-requested feature inventory is now recorded in FEATURE_MATRIX.md. Additional design choices (for example exact access-session UX, duration defaults, and some implementation details) still require confirmation where they go beyond the brief. | Preserve all explicit brief items. Flag any extra assumptions before finalizing them. |
| KI-004 | Medium | The brief does not fully specify who may use the tablet item itself (everyone vs. operator-only). Targeted prank effects still require explicit target consent; world/server controls require administrator authorization. | Keep general tablet-use policy configurable or record a decision before implementing enforcement. |
| KI-005 | High | Destructive world operations need a safe, testable workflow. Never delete a loaded world directory. Whole-world reset must be an offline maintenance operation. | Before Stage 7, define the exact offline restore/reset workflow, backup verification, confirmation, audit, failure handling, and recovery. |
| KI-006 | Medium | Fake chat/server messages can be mistaken for genuine player statements. | Clearly label simulated content; never impersonate another player or forge player identity. Use authorized, attributable server messaging for real server messages. |
| KI-007 | Low | Current source identity is com.example.dashtablet, mod ID/namespace dashtablet. These values may look generic, but they are the actual repository identifiers. | Do not rename package, mod ID, or resource namespace without an explicit migration plan covering Java, metadata, resources, and docs. |
| KI-008 | Low | Advanced screen distortion may require a post-processing shader. | First implementation should use a bounded overlay/jitter approach. Revisit only if the approved visual requirement cannot be met. |
| KI-009 | Low | reduceMotion accessibility configuration is an additional design choice, not explicitly stated in the brief. | Keep as optional accessibility support unless the product owner asks to remove it. |
| KI-010 | Medium | Permission checks currently have no implementation. NeoForge 1.21.1 permission integration must be verified against the selected API and server environment. | In Stage 4, use server-authoritative validation and test an unauthorized request from a client. |
| KI-011 | Low | Gradle wrapper files are not present in the repository. Current Actions workflows install Gradle 8.10.2 directly. | Local development currently requires an installed compatible Gradle; add wrapper files only through a deliberate, tested change. |
| KI-012 | Low | The reference video URL is recorded, but the repository does not contain a verified feature-by-feature analysis of the video. | Treat the written user brief and repository specification as the binding feature source unless additional observations are documented. |
| KI-013 | Medium | The 29 generated placeholder PNGs exist, but their rendering, sprite metadata, and visual quality have not been checked in a running game. | Validate paths and fallbacks during Stage 2; do not treat placeholder presence as a completed feature. |
| KI-014 | High | Current CI reports compileTestJava NO-SOURCE and test NO-SOURCE. There are no automated test classes yet. | Add focused tests as implementation creates testable logic; complete broader unit/GameTest coverage in Stage 8. |
| KI-015 | Medium | Dedicated-server classloading and client-only screen separation are not yet proven by an actual server launch. | Stage 2 must isolate client-only screen references; verify server startup before claiming dedicated-server compatibility. |
| KI-016 | Low | Current Actions logs include a Node.js 20 deprecation warning for the v4 actions, which are being run under Node.js 24 on the hosted runner. This did not fail either workflow. | Monitor upstream action support and update action versions in a separate CI-maintenance change when needed. |

## Latest verified build evidence

- Repository HEAD checked: b41279b83979bfa3c769f10ac0869c906cf413f5.
- CI run: https://github.com/danielreytalan635-tech/dash-hacking-tablet/actions/runs/48499662909 — success; compileJava succeeded; test task was NO-SOURCE.
- Build run: https://github.com/danielreytalan635-tech/dash-hacking-tablet/actions/runs/48499662730 — success; Gradle build succeeded; JAR artifact uploaded.
- Artifact: dash-hacking-tablet-jar, 5,509 bytes, ID 16380816069.
- Not verified: local build, runClient, runServer, dedicated-server startup, in-game GUI, multiplayer, or gameplay features.

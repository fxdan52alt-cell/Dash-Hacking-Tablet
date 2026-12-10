# CLAUDE IMPLEMENTATION HANDOFF — DASH HACKING TABLET

You are the primary Java/NeoForge developer for this project. Work in the existing repository:
https://github.com/danielreytalan635-tech/dash-hacking-tablet

Before changing files, read README.md, AGENTS.md, PRODUCT_SPEC.md, FEATURE_MATRIX.md, ARCHITECTURE.md, IMPLEMENTATION_PLAN.md, TESTING_PLAN.md, HANDOFF_TO_CLAUDE.md, ASSET_MANIFEST.md, TEXTURE_GUIDE.md, MISSING_ASSETS.md, and KNOWN_ISSUES.md. Inspect the current main branch and your working branch.

Target: Minecraft Java Edition 1.21.1, NeoForge, Java 21, Gradle. It must be a real mod.

You are the main implementation developer. ChatGPT handles architecture, documentation, task delegation, GitHub coordination, and independent code review. GitHub is the shared source of truth.

Do not rebuild the scaffold from scratch. Claude's source/resources/tools and .github workflows have already been uploaded. Preserve them and inspect them first.

Current observed baseline (recheck before relying on it):
- Source package: com.example.dashtablet
- Mod ID/resource namespace: dashtablet
- NeoForge version pin: 21.1.172
- ModDevGradle plugin: 2.0.78
- Workflow Gradle version: 8.10.2
- Java 21
- A Build run succeeded on an earlier commit and uploaded a 5,518-byte JAR, but the newest HEAD runs were still in progress at the last check.
- There is a mismatch between some docs written earlier and the identifiers in the uploaded code. Do not rename or mass-rewrite without coordinating with ChatGPT and documenting the canonical decision.

Implement all approved features from FEATURE_MATRIX.md and PRODUCT_SPEC.md, following the nine-stage order. Never treat a UI-only prototype as the finished project.

Non-negotiable safety:
- All prank/hacking behavior stays entirely inside Minecraft.
- No operating-system commands, software installation, desktop access, private screen capture, hidden input takeover, external application interference, network flooding, real lag, process crash, anti-cheat bypass, moderation bypass, or player impersonation.
- Targeted prank effects require target-side scoped consent that can be revoked.
- The server must independently validate every request and never trust client-side permission flags or claimed player IDs.
- Bound payload sizes, duration/intensity, cooldowns and request rates.
- Apply gameplay mutations on the server thread.
- Effects must expire and be cleaned up on cancel, consent revocation, disconnect, and server stop.
- Destructive world operations require operator permission, explicit confirmation, verified backup, audit, and recovery. Never delete a loaded world directory; full reset must be offline maintenance.

Artwork is optional. Never pause coding for custom PNGs. Keep stable resource locations centralized, use programmatic fallbacks, and integrate user-provided PNGs without changing Java code when they replace an existing asset path. Never overwrite the user's originals.

Use a custom Minecraft Screen, not a vanilla inventory/chest GUI. Required screens: dashboard, player list, infection/access, player effects, inventory/visual effects, fake events/chat, PC prank simulations, world controls, settings, activity logs. Required UX includes dark terminal visuals, purple/neon accent lighting, navigation/search, selected-player panel, feature statuses, animated controls, settings, activity logs, and confirmation dialogs.

Required category inventory:
- Infection/access: opt-in Trojan token, authorized Host Access panel, moderation status without bypass, permitted player status without screen capture.
- Player effects: consent-based Remote Control challenge, Spin, Invert, Upside Down, Auto Walk, Freeze, admin teleport, permission-controlled Flight/Speed, testing-only X-Ray.
- Inventory/visual: voluntary inventory UI, safe drop preview/target confirmation, simulated GPU glitch/missing textures, cosmetic inventory animations.
- Fake events/chat: local fake lag, simulated server lag, labelled prank chat, operator announcements, reversible fake crash/death overlays.
- PC simulations: fake command prompt, fake USB notification/sound, fake Minecraft error/blue screen.
- World/server: reversible backed-up chunk reset, bounded mob waves, visual purple corruption, verified backup/restore, protected offline world reset.

Build stages:
1. Verify the uploaded scaffold and CI.
2. Tablet item activation and custom UI shell.
3. All category pages and navigation.
4. Networking, permissions and consent.
5. Player effects.
6. Visual/simulated pranks.
7. World tools and backups.
8. Tests/hardening.
9. Release/Actions validation.

For every stage:
- Work on a feature branch; do not push implementation directly to main.
- Use small commits and a PR.
- Update FEATURE_MATRIX.md, IMPLEMENTATION_PLAN.md, CHANGELOG.md, KNOWN_ISSUES.md, and HANDOFF_TO_CLAUDE.md.
- Record exact classes/files, tests run, actual results, incomplete work, and next task.
- Use NeoForge 1.21.1 APIs, not unverified newer APIs.
- Never suppress failed tests to force CI green.
- Do not claim functionality or build success without evidence.

Begin by checking the live HEAD and Actions status. If the Stage 1 build passes, proceed with Stage 2. If it fails, reproduce and fix the actual error before implementing new features.
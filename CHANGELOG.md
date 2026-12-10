# CHANGELOG.md

## [Unreleased]

### Stage 1 - Phase 1 (scaffold) - authored in chat, not built
Added:
- All 13 project documents.
- `gradle.properties`, `build.gradle` (ModDevGradle), `settings.gradle`, `src/main/templates/META-INF/neoforge.mods.toml`.
- `DashTabletMod` entrypoint and empty package skeleton with `package-info.java` files.
- Workflows: `ci.yml`, `build.yml`, `pull-request.yml` (Java 21, setup-gradle, manual dispatch).
- `tools/generate_placeholders.py` and 29 generated placeholder textures with nine-slice metadata.
- `en_us.json`, item model JSON (item not yet registered).

Verification actually performed: placeholder generator ran successfully (29 files written).
**Not performed**: Gradle build, NeoForge dependency resolution, game launch, CI run. Authoring environment cannot reach NeoForge Maven or GitHub.

Files changed: everything (initial commit).
Still to do: see IMPLEMENTATION_PLAN.md Phase 2 onward.

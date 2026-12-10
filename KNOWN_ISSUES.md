# KNOWN_ISSUES.md

| ID | Severity | Issue | Next step |
|---|---|---|---|
| KI-001 | High | **Unverified versions**: `neo_version=21.1.172`, ModDevGradle `2.0.78`, Gradle `8.10.2`, foojay `0.8.0` are from memory and were not resolved against Maven. Wrong values will fail the build. | Check https://projects.neoforged.net/neoforged/neoforge (pick a 21.1.x release) and the official 1.21.1 MDK `build.gradle`; update and tell me the exact error if it still fails. |
| KI-002 | High | **Nothing has been compiled or tested.** Authoring sandbox cannot reach NeoForge Maven or GitHub. | Build locally per README; report errors. |
| KI-003 | Medium | Brief names six categories but not their contents. Items marked "Derived" in FEATURE_MATRIX.md are my interpretation. | You confirm, add, or strike items. |
| KI-004 | Medium | Brief does not say who may use the tablet (everyone vs. ops). | Default config proposed: everyone may use consent-based features; ops only for World. Confirm. |
| KI-005 | High | "Destructive operations" for world controls are unspecified, and restoring a backup into a running world is unsafe. Proposed: staged restore applied at next server start; destructive ops limited to restore/delete-backup unless you list others. | Decide scope before Phase 7. |
| KI-006 | Medium | Fake chat could look like real player messages. Proposed: always tagged, client-rendered, consenting target only. | Confirm tag behaviour. |
| KI-007 | Low | Java package `com.example.dashtablet`, mod id `dashtablet`, author, license are placeholders. | Provide real group id, author, license. |
| KI-008 | Low | Real "screen distortion" may need a post-processing shader; first version uses overlay/jitter. | Revisit in Phase 5. |
| KI-009 | Low | `reduceMotion` accessibility option is my addition, not in brief. | Confirm or remove. |
| KI-010 | Medium | Permission checks use vanilla op level; NeoForge 1.21.1 may lack a stable permission API. | Verify in Phase 4. |
| KI-011 | Low | Gradle wrapper files not included (need network to generate). CI falls back to `gradle-version: 8.10.2`. | Run `gradle wrapper` locally and commit. |
| KI-012 | Low | Reference video content was not viewed; features beyond the written brief are not taken from it. | Tell me specific effects you want from it. |
| KI-013 | Low | Placeholder PNGs untested in-game; nine-slice `.mcmeta` format is from memory of 1.21.1. | Verify in Phase 2. |

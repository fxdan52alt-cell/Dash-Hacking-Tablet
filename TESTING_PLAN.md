# TESTING_PLAN.md

Nothing here has been executed yet. Record results in CHANGELOG.md with date and environment.

## Automated
| Level | Tool | Targets |
|---|---|---|
| Unit | JUnit 5 (`gradle test`) | consent session expiry, effect expiry maths, cooldown logic, backup manifest/hash verification, confirmation-token validity |
| Game test | NeoForge GameTests (`gradle runGameTestServer`) | server-side permission rejection, effect cleanup on logout, backup+restore of a small structure |
| CI | GitHub Actions | compile, test, build, artifact upload on push, PR and manual run |

JUnit dependencies get added in Phase 8 (or earlier with the first tests); until then `gradle test` has nothing to run.

## Manual (two clients + dedicated server)
1. Tablet obtainable (recipe/creative tab) and opens; ESC closes.
2. Non-consented target: every activation is rejected with an error message.
3. Consent: request -> accept -> effect works -> `/dashtablet stop` ends instantly.
4. Each effect: starts, visibly ends at expiry, ends on revoke, ends on holder or target disconnect.
5. Non-op cannot reach World controls even by sending crafted packets (use a test client or debug command).
6. World: backup, tamper with a backup file, verification fails and blocks destructive op; restore round trip.
7. Fake terminal/error/USB: dismissible; no OS window opened; no files created outside game dir.
8. Assets: delete a PNG, mod still renders fallback; replace PNG, new art appears with no rebuild of Java.
9. Dedicated server starts without client classes loading.
10. Performance: no noticeable tick/frame time impact with 10 active effects.

## Regression rule
Failing tests are fixed in code; never skipped or deleted to pass CI.

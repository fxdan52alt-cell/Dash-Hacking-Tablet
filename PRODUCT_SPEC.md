# PRODUCT_SPEC.md

## 1. Summary

**Dash Hacking Tablet** is a NeoForge mod for Minecraft Java 1.21.1. A craftable/obtainable tablet opens a dark hacker-themed custom screen. It is intended to expose the six feature categories recorded in FEATURE_MATRIX.md, with targeted prank effects requiring consent and world/server controls restricted to authorized administrators.

Reference video: https://www.youtube.com/watch?v=x3ppRMpY-mk

## 2. Users and roles

| Role | Intended access |
|---|---|
| Tablet holder | Open the tablet; view authorized status; request consent before targeted effects |
| Target player | Accept/decline access requests, see a clear active indicator, revoke access at any time |
| Operator/administrator | Access authorized host/world controls, subject to server permission checks |
| Server owner | Configure limits, permissions, feature enablement, and backup policy |

Who may use the tablet item at all (everyone vs. operator-only) is not fully specified in the brief; see KNOWN_ISSUES.md KI-004. This does not weaken the explicit requirement that targeted effects require target consent and world/server controls require administrator authorization.

## 3. Consent and safety model (mandatory)

1. Targeted prank features require explicit, purpose-scoped target consent.
2. The target can decline and can revoke consent at any time.
3. The logical server independently validates requester identity, permissions, target consent, feature availability, and bounded parameters on every action.
4. No client-side permission flag is trusted by the server.
5. Effects are time-limited, reversible, and cleaned up on expiry, revocation, disconnect, and shutdown.
6. The target receives a visible indicator while a targeted session/effect is active.
7. Self-targeting may be used for testing.
8. All screens and effects remain inside Minecraft. No host OS, desktop, private screen capture, process, external app, or physical device access.
9. Fake chat must be clearly identified as simulated and must never impersonate another player.
10. Lag and crash pranks are visual simulations only; they must not disrupt real network traffic, crash the game, or crash the operating system.
11. Inventory mutations require the target's appropriate consent and confirmation; visual-only inventory effects must not alter actual items.
12. Destructive world operations require administrator permission, explicit confirmation, verified backup, audit logging, and a recovery path. Never delete a currently loaded world directory; whole-world reset is an offline maintenance workflow.
13. Every access request, acceptance, activation, expiry, revocation, and world action is logged server-side.

## 4. Tablet system

The planned tablet system includes a registered custom item, Creative Mode tab entry, crafting recipe, right-click interaction, custom Minecraft Screen, dashboard, six-category navigation, selected-player foundation, status indicators, search, settings, activity logs, and animated interface elements.

The Stage 2 dashboard shell does not claim that later gameplay functions are implemented.

## 5. Six feature categories

The complete itemized catalogue and per-feature status are maintained in FEATURE_MATRIX.md:
1. Infection and Access.
2. Player Effects.
3. Inventory and Visual Effects.
4. Fake Events and Chat.
5. Simulated PC Pranks.
6. World and Server Controls.

Preserve all explicit features from the written project brief. Do not silently narrow the catalogue.

## 6. Visual and simulated effects

Purple corruption, screen distortion, inverted/upside-down/spinning camera, missing-texture simulation, fake terminal/error/USB screens, fake lag warnings, and fake death/crash overlays must be bounded and reversible. These are Minecraft-only effects, not host-computer operations.

## 7. World and server controls

Administrator permission, explicit confirmation, verified backup, audit logging, safe failure handling, and recovery are required before destructive operations. Backups must be verifiable. Restore/reset must not overwrite a currently loaded world directory; whole-world reset follows an offline maintenance workflow.

## 8. Multiplayer

Server-side validation, client-server payloads, permissions, target consent, effect synchronization, effect expiration, disconnect cleanup, and explicit error responses are mandatory.

## 9. Assets

Custom art is optional and user-supplied. Placeholders must ship; code-drawn or vanilla fallbacks must be available. Texture locations are centralized and documented in ASSET_MANIFEST.md and TEXTURE_GUIDE.md. Replacing an asset at an existing path should not require Java source edits.

## 10. Definition of complete

The mod loads on Minecraft 1.21.1/NeoForge; tablet is obtainable and opens the custom Screen; all six categories work within their permission/consent boundaries; multiplayer behavior is tested; settings and logs work; world backups can be restored safely; the project compiles; GitHub Actions passes; and documentation matches the implementation.

**Current status (2026-12-10):** Stage 1 CI compile/build milestone is verified on the recorded main commit. The tablet item, custom Screen, feature categories, networking, effects, and world controls are not implemented or verified. CI test tasks are NO-SOURCE and no in-game launch has been verified.

## 11. Out of scope

Anything that accesses or controls the host operating system, other applications, private screens, external devices, or real network traffic; anti-cheat/moderation bypass; actual game/OS crashes; other Minecraft versions; other loaders; unnecessary external dependencies.

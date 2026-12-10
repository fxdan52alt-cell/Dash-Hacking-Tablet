# PRODUCT_SPEC.md

## 1. Summary
**Dash Hacking Tablet** is a NeoForge mod for Minecraft Java 1.21.1. A craftable/obtainable tablet opens a dark
hacker-themed screen from which the holder picks a consenting player and triggers simulated "hacking" effects,
or (if an operator) uses world backup tools. Inspired by the reference video in the brief.

## 2. Users and roles
| Role | Can do |
|---|---|
| Tablet holder (any player) | Open tablet, send access requests, run effects on players who accepted, view own logs |
| Target player | Accept/decline requests, see a persistent "tablet access active" indicator, stop everything instantly |
| Operator (permission level >= 2, configurable) | All of the above plus World and Server Controls |
| Server owner | Configures limits (max duration, cooldowns, enabled categories) |

Who may *use* the tablet at all (everyone vs. op-only) is **not specified in the brief**: default is a config
option, see KNOWN_ISSUES KI-004.

## 3. Consent and safety model (mandatory)
1. **Access request**: holder -> server -> target receives an accept/decline prompt naming the requester.
2. **Access session**: created only on explicit acceptance; has an expiry (config default) and can be extended only by a new acceptance.
3. **Revocation**: the target can end the session at any time (keybind/command `/dashtablet stop`); effects stop immediately.
4. **Visible indicator**: while a session or effect is active the target sees an unmistakable on-screen indicator.
5. **Server authority**: server checks requester permission, session validity, effect duration/cooldown limits
   and feature enablement on *every* activation. The client only renders what the server tells it.
6. **Cleanup**: effects end on expiry, revoke, dimension/respawn edge cases that break rendering, and disconnect.
7. **Self-target** is allowed for testing.
8. **No OS impact**: fake terminal / error screens / USB toasts are Minecraft GUI elements only.
9. **Fake chat** is rendered client-side only for consenting targets and visibly tagged by default (config); it is never
   broadcast to non-consenting players. Details: KNOWN_ISSUES KI-006.
10. **Logs**: every request, acceptance, activation, expiry, revoke and world action is logged server-side and viewable in the tablet.

## 4. Tablet system (from brief section 2)
Custom registered item; custom screen; dark hacker design; feature navigation; player selection; search;
status indicators; feature activation controls; settings; activity logs; animated tablet interface.

## 5. Feature categories (from brief)
1. Infection and Access  2. Player Effects  3. Inventory and Visual Effects
4. Fake Events and Chat  5. Simulated PC Pranks  6. World and Server Controls
The brief names categories and visual effects but not an itemised list per category. FEATURE_MATRIX.md therefore marks
each item as **Brief** (explicitly stated) or **Derived** (my interpretation, needs your confirmation).

## 6. Visual effects (brief)
Purple corruption; screen distortion; upside-down camera; spinning camera; simulated missing textures; fake terminal;
fake error screens; fake USB notifications; animated tablet interface. All reversible, client-rendered, server-timed.

## 7. World controls (brief)
Administrator permission; clear confirmation; backup verification before destructive operations; safe failure
handling; recovery options; "world backups can be restored" (Definition of Complete).

## 8. Multiplayer (brief)
Server-side validation; client-server packets; permission checks; player consent; effect synchronisation;
effect expiration; disconnect cleanup; error responses.

## 9. Assets (addendum)
Custom art is optional and user-supplied. Placeholders ship working. Textures replaceable without Java changes.
See ASSET_MANIFEST.md and TEXTURE_GUIDE.md.

## 10. Definition of complete
Mod loads on 1.21.1/NeoForge; tablet obtainable and openable; all categories work; multiplayer works; permissions
enforced; visual effects work; settings work; backups restorable; project compiles; GitHub Actions passes; docs updated.
**Currently: none of these are verified.**

## 11. Out of scope
Anything touching the host OS; other Minecraft versions; other loaders; extra dependencies.

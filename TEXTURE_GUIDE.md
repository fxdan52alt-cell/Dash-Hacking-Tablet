# TEXTURE_GUIDE.md - how to make and install your own art

## Quick start
1. Open ASSET_MANIFEST.md; pick a row.
2. Create a PNG with exactly the listed size (RGBA, transparent background where it makes sense).
3. Save it over the placeholder at `src/main/resources/assets/dashtablet/textures/<file>` with the **same name**.
4. Rebuild (`./gradlew build`) or, for a faster loop, run the client and press F3+T to reload resources.
5. Tick the row in MISSING_ASSETS.md.

Alternative without rebuilding the jar: put the same folder structure inside a resource pack:
`assets/dashtablet/textures/...`.

## Style direction (suggestion, not required)
Near-black violet backgrounds (#0E0A18), neon purple edges (#A03CFF), green terminal text, thin 1px borders, slight CRT scanlines.
Keep icons readable at 16x16: 1px outline, 2-3 colours.

## Technical rules
- Sizes in the manifest are exact for items, icons, status dots, overlays. Pixel art: use nearest-neighbour, no anti-aliasing blur.
- **Nine-slice** images (panel, buttons, tabs, search field, toast, error window, terminal): the border pixels never stretch, the middle does.
  Keep the border width equal to the `border` value in the matching `.png.mcmeta`. Do not delete the `.mcmeta`.
- **Overlays** (`corruption_purple`, `distortion_noise`) must tile seamlessly and carry their own alpha; the mod fades them in and out.
- **Animation** (optional): make the PNG taller (frames stacked) and add `<name>.png.mcmeta`:
  `{"animation": {"frametime": 2}}`.
- Do not put text in textures; all text comes from `lang/en_us.json`.
- Do not use copyrighted artwork you do not have rights to.

## What happens if something is missing or wrong
Missing file: the mod uses a programmatic fallback (from Phase 2). Wrong size: nine-slice sprites may look odd; fix the `.mcmeta` size.
Nothing about artwork requires code changes.

## Asset checklist
See MISSING_ASSETS.md (29 items).

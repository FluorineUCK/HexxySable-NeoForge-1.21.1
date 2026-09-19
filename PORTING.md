# NeoForge / Hex Casting pre53 port

Minecraft **1.21.1**, NeoForge **21.1.234**, Java **21**, Hex Casting **0.12.0-devel-pre-53** exactly.

Upstream: https://github.com/TechTastic/HexxySkies.git

Accepted upstream commit: `aa0a3be11ceabe795010403626d1919db22fe584`. Previous published branch is retained as `pre39`; this branch starts at `e8d7f3ce00a2c6f0d6f66e0b9eabc99d2c0b7d31`.

## Release artifacts

| Mod ID | File | SHA-256 |
|---|---|---|
| `hexxysable` | `hexxysable-neoforge-2.0.2+1.21.1-neoforge-pre53.jar` | `1f674fb2b9acdbaaa64eb102f771643b50c2e5b8e1bde5e6edac71aea2d8a893` |

## Building

This source tree mirrors the validated development project. Third-party JARs and local Gradle caches are intentionally not committed. Existing `libs/` references and sibling-workspace build inputs must be supplied as declared by the Gradle scripts; an empty standalone clone is not claimed to be a complete offline build environment. The Release contains the validated ordinary runtime JAR(s), not API/source/test JARs.

Upstream CI workflows targeting other loaders are omitted from this publication branch rather than allowed to publish unrelated artifacts.

## Verification

Per-mod core tests were completed in the development workspace. The frozen cohort additionally passed dedicated-server/real-client loading, registered dynamic-registry spell execution, TCP interaction, and native save/new-JVM restore. This is not an assertion that every possible gameplay permutation was tested.

## Documentation and attribution

Original root licenses and attributed `upstream-docs/` are retained. That directory preserves the historical documentation snapshot from the prior publication; the accepted current source commit is stated above. Inherited upstream build/loader instructions may describe a different platform.


## Runtime dependency declarations

These rows are extracted from the released JAR metadata; the tested cohort uses NeoForge 21.1.234 even when a declaration allows an earlier minimum.

| Mod | Dependency | Type | Version range | Side |
|---|---|---|---|---|
| `hexxysable` | `neoforge` | required | `[21.1.228,)` | BOTH |
| `hexxysable` | `minecraft` | required | `[1.21.1]` | BOTH |
| `hexxysable` | `hexcasting` | required | `[0.12.0-devel-pre-53]` | BOTH |
| `hexxysable` | `sable` | required | `[2.0.3,)` | BOTH |
| `hexxysable` | `sablecompanion` | required | `[1.6.0,1.6.1)` | BOTH |
| `hexxysable` | `patchouli` | optional | `[1.21.1-93-NEOFORGE,)` | BOTH |
| `hexxysable` | `moreiotas` | optional | `[0.1.1,)` | BOTH |
| `hexxysable` | `hexical` | optional | `[2.0.0,)` | BOTH |
| `hexxysable` | `hexal` | optional | `[0.3.1,)` | BOTH |
| `hexxysable` | `kotlinforforge` | required | `[5.12,)` | BOTH |

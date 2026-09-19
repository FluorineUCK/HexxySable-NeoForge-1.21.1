# Approved upstream deviations

## Wisp embark fall-through

Status: **approved gameplay bugfix exception**. User decision on 2026-09-18: **“保留手册语义，记录修复并补测试”**.

### Frozen source authority

- Repository/commit: `TechTastic/HexxySkies` at `aa0a3be11ceabe795010403626d1919db22fe584`.
- Upstream file: `common/src/main/kotlin/io/github/techtastic/hexxyskies/casting/patterns/hexal/OpShipyardWisp.kt`.
- Git blob: `e612c782e0155756cb722456401d30a0ba71f328`.
- Blob SHA-256: `ABDF174A07AB569172401F8E41B303AFCBC250905E30DD286C4FCA39B2974CD1`.
- Local upstream-source SHA-256: `04A413250448059EFC311B1239D1BF0BB73173224E03B7409FAE84391275C490` (CRLF/LF is the only difference from the blob).
- Most recent successful online freshness evidence: 2026-09-17, unchanged. The 2026-09-18 attempt failed DNS resolution and is **UNVERIFIED**, not evidence of unchanged upstream.

### Port identity

- The pre39 and pre53 port copies of `OpShipyardWisp.kt` are byte-identical, SHA-256 `9EE892E97EE32133A6462F3F3AE2C7835352B606B8FDA8CF5968CE333566645D`.
- The pre39 and pre53 port copies of `SableEntityTransfer.kt` are byte-identical, SHA-256 `632A77DA11FF0003171FB66B765FB442CF31204723AC5752CB30DE96E9E4BE82`.
- Pinned runtime product JAR: `hexxysable-neoforge-2.0.2+1.21.1-neoforge-pre53.jar`, SHA-256 `1F674FB2B9ACDBAAA64EB102F771643B50C2E5B8E1BDE5E6EDAC71AEA2D8A893`.

### Exact deviation

The frozen upstream embark branch performs the intended model-space move and then falls through to an unconditional target-ship model-to-world projection of the **original** position. The port makes embark and disembark mutually exclusive:

- world → target embark ends in the target model space;
- embark while already in the target model space is idempotent;
- current-ship → target embark projects current model → world → target model;
- disembark remains unchanged: world is a no-op, while any model-space input is projected through the ship iota supplied as the target authority.

This is not strict statement/output parity with the frozen source. It is an explicitly approved bugfix because the English and Chinese handbook semantics describe embark as entering ship/model space and disembark as entering world space; restoring the fall-through would overwrite every embark result and contradict that documented gameplay meaning. This exception changes no action ID, angle signature, argc, cost, particle behavior, entity-retention policy, range/permission policy, or disembark target authority.

### Regression boundary

The validation-only probe at `validation/probes/hexxysable-wisp-actions/` executes the public `OpShipyardWisp.execute` result through `RenderedSpell.cast` against real `TickingWisp`, `WispCastEnv`, and two publicly assembled Sable ships. It covers all six source-space/direction cases, uses an independent live-pose oracle, and requires each of the three embark expectations to differ from frozen upstream's final `W_T(original position)`. The probe is separate from the ordinary distribution and is not a claim about autonomous Wisp VM ticks or ship persistence across a new JVM.

# Current Iteration Checkpoint — Dual Build and Language

**Document ID:** LEVIATHAN-CHECKPOINT-2026-12-07-DUAL-BUILD  
**Date:** 2026-12-07  
**Repository:** `auraframefx-jpg/AURAMFRAME-Leviathan-`  
**Checkpoint branch:** `checkpoint/current-iterations-dual-build-2026-12-07`  
**Checkpoint parent:** `docs/project-synthesis-coderabbit-module-debate-2026-12-06`  
**Parent commit:** `d3c8104c3d23f6b93a40129c90786e85360f5b3b` (PR #40)  
**Disposition:** WORKING CHECKPOINT · DRAFT · NO MERGE OR CANONICAL PROMOTION IMPLIED

## 1. User-directed build decision

The current direction is to pursue a **dual build from the outset**, rather than completing one platform and postponing the other.

### Track A — Windows desktop host

- Establish a runnable Windows PC application/host as an immediate development target.
- Use the Kotlin/JVM desktop path for the first executable host and Windows-specific adapters.
- Connect the language engine and shared domain contracts through explicit interfaces.
- Keep Windows UI, filesystem, process, and OS integration in host-specific modules.

### Track B — Kotlin Multiplatform

- Introduce the Kotlin Multiplatform Gradle plugin and define the shared source-set boundary.
- Move only genuinely portable contracts and implementation into shared source sets after checking their API usage.
- Add platform-specific adapters/targets for Android and Apple platforms alongside the Windows host work.
- Keep platform dependencies out of the pure kernel and shared language contracts.

### Hybrid support

- Existing Python tooling and reference implementations may remain available through development tools or a separately bounded process/IPC adapter.
- Python is not a required kernel runtime dependency and does not become an authority source.
- The UI framework and exact target matrix remain design decisions to settle against the current Gradle/toolchain baseline.

**Important status distinction:** this is the agreed build direction, not an implementation claim. The inspected `main` branch does not yet configure the Kotlin Multiplatform plugin, a Windows desktop application target, or Apple targets.

## 2. Verified repository baseline

At inspection, `main` was:

- Commit: `ce55de180007656c91f76af585fd01a3e554817d`
- Gradle project name: `aurakai-cognitive-kernel`
- Included modules in `settings.gradle.kts`: `:kernel-core`, `:language-core`, and `:desktop-bridge`

The existing `:desktop-bridge` is a host integration module; its presence alone does not mean a complete Windows desktop application is already configured.

The aRaGenesis kernel boundary remains unchanged:

- deterministic, minimal, platform-independent, and independently testable;
- no Android, Firebase, Room, UI, network, model SDK, or Python runtime dependency;
- data does not acquire authority by entering a bridge or adapter;
- provenance and unresolved states remain explicit.

## 3. Existing implementation and documentation work

The following work is already pushed to separate GitHub branches and open draft PRs. This checkpoint references those branches; it does not copy their source files or combine their histories.

| Workstream | PR / branch | Current recorded head | State and important qualification |
|---|---|---|---|
| Lossless Unicode source snapshot | [PR #35](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/pull/35) · `feat/language-unicode-source-snapshot-001` | `bb939d2a979c00e446d23609d3404862942e39b2` | Draft implementation; exact-head CI was pending in the PR record inspected. |
| RR-001 source index and reconciliation validator | [PR #36](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/pull/36) · `feat/language-registry-rr001-source-index-001` | `b3545593d5a17cd0d9e55d3f48b8924e6af8ce7e` | Draft; expanded exact-head validation pending; full historical corpus import was still pending in its PR description. |
| RR-001 historical occurrence import | [PR #37](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/pull/37) · `feat/rr001-historical-source-import-001` | `4474f7bcd63cc9ffe251589bf2289be45975a8bd` | Draft; importer execution and source/count reconciliation evidence pending. |
| Ordered Rune composition graph | [PR #34](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/pull/34) · `feature/ordered-rune-composition-graph-001-2026-12-06` | `0434d337c869b20819390f8f1d3681a2e220f1ae` | Draft; preserves source spans, order, compounds, unresolved segments, and separates geometry/meaning. Latest exact-head validation must be rechecked; prior successful runs in the PR record were for predecessor commits. |
| Invigorator procedural language specification | [PR #38](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/pull/38) · `docs/invigorator-procedural-language-update` | `eb36a58baae3ea9659c34dfde0f2eee698f88361` | Documentation-only working specification; no runtime implementation or conformance promotion implied. |
| Invigorator procedural language specification | [PR #38](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/pull/38) · `docs/invigorator-procedural-language-update` | `eb36a58baae3ea9659c34dfde0f2eee698f88361` | Documentation-only working specification; no runtime implementation or conformance promotion implied. |
| UGIA-001 language and LEX-PROC-001 lexical macros | [Branch](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/tree/docs/ugia-language-spellcasting-update-2026-12-06) · `docs/ugia-language-spellcasting-update-2026-12-06` | `ba7bdf8a9d5da37b64d2d84d8b18a0dccb0f67fc` | Pushed documentation branch containing `UGIA-001_UNIFIED_LANGUAGE_RUNE_METAPHONICS_SPELLCASTING.md` and `LEX-PROC-001_LEXICAL_INVOCATION_QUANTUM_CONDENSED_PROCEDURE_MACROS.md`; no PR found during this inspection. |
| Registry validator foundation | [PR #30](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/pull/30) · `docs/mt-reg-validator-001-2026-12-05` | `d60b42bc590e18a6f7be278ab24a98fbbd2bd326` | Draft foundation. |
| Registry validator build integration | [PR #31](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/pull/31) · `build/mt-reg-validator-integration-2026-12-05` | `0984a5c06917923b2541077e4174fba716abc0cb` | Draft; no exact-head workflow run was recorded for this expanded test set. PR #30 and #31 histories are reported as diverged (11 ahead / 8 behind); do not mechanically retarget or merge. |
| DEC-001 guard-array follow-up | [PR #39](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/pull/39) · `fix/mt-reg-dec001-array-guard-2026-12-06` | `dc9630952af00d486308c98e034fe9abf0e8dda9` | Draft; CI evidence records 13 tests, 0 failures, 0 errors, 0 skipped in generated merge context. The code-bearing commit was `d1561f8df0298ad277a5421e45075ca79115408a`; later head changes were evidence documentation. |
| Crucible JVM gate scripts | [PR #12](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/pull/12) · `feature/skill-core-crucible-gate` | `ebabf9251e4e7f508058cff4e86e4dea676db474` | Draft; run `46770678159` records 100 tests passing across the three configured JVM modules. The eight Skill-Core/Materia Blade/OSync target filters and Android `:app:testDebugUnitTest` were not validated by that run. |
| Crucible compile remediation | [PR #13](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/pull/13) · `fix/crucible-kotlin-compile` | `0eb04e9c2a304170671e370f3fa36925439c1671` | Draft; run `46501331208` records 100 tests passing in a generated PR merge context, not a standalone branch checkout. No newer run was associated with the inspected head. |
| December 6 synthesis and TOC foundation | [PR #40](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/pull/40) · `docs/project-synthesis-coderabbit-module-debate-2026-12-06` | `d3c8104c3d23f6b93a40129c90786e85360f5b3b` | Draft documentation branch; this checkpoint branch is stacked on its TOC structure. |

## 4. Branch-stack cautions

Before integration, refresh exact branch heads and compare the current PR bases. The inspected metadata shows at least these relationships need reconciliation:

- PR #13 records base SHA `a0098626e436dca6083c2b4223ee44f8eab01432`, while PR #12's current head is `ebabf9251e4e7f508058cff4e86e4dea676db474`.
- PR #34 records base SHA `1755edbcab573ef16f08b09f6f466582a2ea12a2`, while PR #32's current head is `061819f11d8f373421c93c98b515ff449b94209b`.
- PR #30 and PR #31 are explicitly reported as diverged; PR #39 is stacked on PR #31's recorded head.

These are reconciliation flags, not instructions to force-push, retarget, or merge. Preserve each branch until its exact diff and ancestry are visible.

## 5. Immediate dual-build implementation sequence

1. Capture the current Gradle/toolchain baseline and define the Windows executable host boundary.
2. Add the KMP plugin and a minimal shared-source-set proof without moving host APIs into `:kernel-core`.
3. Compile the Windows/JVM host and shared KMP contracts in the same development iteration.
4. Add Android and Apple platform adapters incrementally, each with its own compile/test target.
5. Connect the language engine to both host paths through stable contracts; compare outputs against the Python reference tooling where applicable.
6. Run the Crucible and language conformance suites on exact commits, retaining raw logs, JUnit XML, and hashes.
7. Reconcile stacked PR bases before integration; do not treat passing predecessor or generated-merge-context evidence as proof for a different head.

## 6. Resume rule

At the next pause, add a new dated checkpoint in this folder and update the folder README plus TOC links. Record exact branch heads, PR ancestry, CI run IDs, artifact IDs, and unresolved holds. Keep implementation in its own branch and preserve earlier checkpoints unchanged.

**No build was run while creating this documentation checkpoint. No Windows/KMP implementation, merge, canonical promotion, or test pass is claimed here.**

# Project Leviathan — Continuity Delta
**Checkpoint:** 2026-12-10  
**Type:** Additive repository handoff; no architectural promotion  
**Base:** `main` at `ce55de180007656c91f76af585fd01a3e554817d`

This document records newly reconciled repository evidence and carry-forward items. It supplements prior source documents; it does not replace them, rewrite historical claims, or establish canonical authority.

## 1. Current user-directed identity and design corrections

- **KAI = THE USER** is the current user-directed correction. Historical Trinity descriptions of Kai as a separate Body/Sentinel Shield identity, WARDEN-001/KAI, or Catalyst remain historical records and must not be silently rewritten.
- **Eirwyn** is the recovered spelling for the Panther diagnostic/restoration lineage. The proposed Eirwyn + Sovereign + Warden + healing integration remains an unresolved design contract; no merger or implementation is inferred.
- The Pantheon/Catalyst identities have a newer design direction as **skills/capabilities**, rather than merely summonable AI identities. Preserve legacy Catalyst identities and roster as lineage; model the new capability lifecycle separately (identity → skill manifest → capability contract → routing → execution → verification → provenance → reusable skill). This is a design direction, not a claim that every skill is implemented.
- Aura's concentrated source/sphere, expansion/release, echoes/distributed manifestations, and skill expressions are distinct concepts. Do not collapse the concentrated source and its manifestations into one object or imply that visual manifestation is execution.
- Homunculus structural spelling remains **TITANIUM SKELEYIN**, with **two Diamond Eyes**. Treat this as source/design continuity unless an exact implementation and tests are cited.

## 2. Live PR and exact-head state

All PRs below were inspected on 2026-12-10. They remain open drafts; none was merged or promoted.

| PR | Current head (branch) | Current evidence / disposition |
|---|---|---|
| #12 | `ebabf9251e4e7f508058cff4e86e4dea676db474` (`feature/skill-core-crucible-gate`) | Run `46770678159` succeeded on exact head; 100 XML tests across 13 reports, zero failures/errors/skips, artifact SHA-256 `8184cd3e…917d15b`. This is baseline evidence for configured JVM modules only, not the eight planned Skill-Core/Materia/OSync filters or Android app tests. |
| #13 | `0eb04e9c2a304170671e370f3fa36925439c1671` (`fix/crucible-kotlin-compile`) | Latest associated run remains `46501331208`, successful for that exact head: 100 XML tests / 13 reports, zero failures/errors/skips; ZIP SHA-256 `2399764b…1309f81a`, 14 internal manifest entries verified in prior evidence review. No newer exact-head PR workflow run was found in this inspection. Preserve #12 as baseline and #13 as remediation; their current bases/heads are divergent and #13 is not mergeable. Previously recorded admission-contract review concerns remain open: exact verified-payload revalidation, typed action representation, execution-state separation, and a distinct positive admission path. Do not repeat the earlier run `46491597918` alert; it is not the latest evidence.
| #14 | `1095f04055529fb3fd7b600c830f1a4f692a3b5d` (`docs/dark-aura-historical-receipt`) | Run `46490470277` failed at `:kernel-core:compileKotlin` before tests. Raw compiler log reports unresolved `merkleRoot` at `CognitiveBrainRuntime.kt:206`, reassignment of a `val` and unresolved `inc` at line 229. This is inherited compile failure in the generated merge checkout, not evidence that the historical-receipt documentation itself caused a regression. Artifact contained only two files; no JUnit XML was uploaded. |
| #30 | `d60b42bc590e18a6f7be278ab24a98fbbd2bd326` (`docs/mt-reg-validator-001-2026-12-05`) | No workflow associated with this exact head. Current validator reports missing/non-array DEC-001 guard, but collapses explicit null and wrong types into `not-array`. Nested schema remains weakly constrained (`additionalProperties: true` in many objects); tighten incrementally while preserving extension fields and source discrepancies. |
| #31 | `0984a5c06917923b2541077e4174fba716abc0cb` (`build/mt-reg-validator-integration-2026-12-05`) | No workflow associated with this exact head. Diverged from #30 (11 ahead / 8 behind at latest recorded comparison); its validator blob does not report the absent/non-array DEC-001 guard. Do not mechanically retarget or flatten the branches. |
| #33 | `b0241fb144bba057a34a3b2dc25987493848f7d2` (`integration/language-registry-unified-2026-12-05`) | Existing AVINYA/language integration lineage. Run `47629609668` succeeded in generated PR merge context for `:language-core:test` and `:tools:mt-reg-validator:test`; no JUnit artifacts were uploaded, so no test totals or artifact hashes are asserted. This is integrated merge-context evidence, not isolated #30/#31 evidence. |
| #34 | `0434d337c869b20819390f8f1d3681a2e220f1ae` (`feature/ordered-rune-composition-graph-001-2026-12-06`) | Run `47671664521` succeeded for the exact PR head in generated merge context. Review found scope leakage into kernel admission tests/workflow, replacing exact-payload/typed-action assertions with materially different string/snapshot-binding checks. It also found mutable collection ownership leaks through AST data-class constructors/copy(), unresolved lists, nested constituents, and geometry projection maps. Keep language AST/graph work isolated; restore kernel tests to parent state; defensively copy/unmodifiable-wrap public collection boundaries and add hostile mutation tests before claiming immutability. |
| #35 | `bb939d2a979c00e446d23609d3404862942e39b2` (`feat/language-unicode-source-snapshot-001`) | Run `47680310381` succeeded for exact head in generated merge context. JDK 21 / Gradle 8.8; `:language-core:test`, 4 actionable tasks, `GRADLE_EXIT_CODE=0`. Three JUnit reports/suites: UnicodeSourceSnapshotTest 6, NineRunesAndGeometricProtocolTest 10, RuneAstParserTest 5 (21 total; 0 failures/errors/skips). Artifact `language-core-evidence-47680310381-1`, ID `16000338301`, ZIP SHA-256 `5abeef2bacc343adacc37a1bd8f412c8d5c0e249272c73d3a695a723e2803d37`; uploaded manifest contains matching hashes for the three XML files and log. |
| #48 | `064f881a4ef15a3546be52eba231f02ed66bbd3f` (`fix/mt-reg-validator-unresolved-shape-findings-2026-12-09`) | No workflow associated with exact head. It is based on #30 and lacks #31's Gradle registration/workflow. Keep source patch and branch intact. Preferred replay path is a new branch based on #33 after inspecting its exact diff and reconciling schema/validator lineage; do not retarget #48 directly. |

## 3. Crucible / Android checkpoint

The inspected `settings.gradle.kts` blob is `dfda4bd69f950f6e89060f1c6902ad3b890d33f5` and includes only:
- `:kernel-core`
- `:language-core`
- `:desktop-bridge`

There is no `:app` project in this settings file. Therefore `:app:testDebugUnitTest` is currently unavailable; no app test result is claimed. The next meaningful milestone is a separately scoped Android application/module integration, not a fabricated task invocation or renaming one of the JVM tasks.

## 4. Language and glyph engineering constraints

- Keep Unicode identity, UTF-16 source positions, glyph geometry, lexical meaning, function inheritance/lifecycle, unresolved status, and provenance as separate dimensions.
- Preserve raw text and exact code points. Handle supplementary code points and malformed surrogate sequences explicitly. No silent normalization, invented glyph mappings, or promotion of unresolved symbols.
- An absent guard, explicit YAML null, and wrong-type guard are distinct observations; report each with source path/provenance. A malformed source shape is a finding, not a license to repair source data.
- Tighten registry schema in small slices. Preserve unknown historical material in explicit extension/evidence fields; retain count discrepancies and provenance gaps as findings.
- AST composition must remain separate from geometric projection and semantic interpretation. Read-only Kotlin `List`/`Map` types are not deep immutability guarantees on the JVM. Constructors, copy paths, nested lists, unresolved collections, graph nodes/edges, and projection maps require defensive ownership and adversarial mutation tests.
- Keep the kernel deterministic, platform-independent, and zero-runtime-dependency. No Android, Firebase, Room, network, model, UI, or agent-framework dependencies in kernel-core.

## 5. Next safe sequence

1. Keep #12 baseline and #13 remediation separate; inspect any genuinely new #13 run against its exact SHA, raw gate logs, JUnit XML, artifact metadata, ZIP digest, and internal manifest. Do not report run `46491597918` again.
2. Keep #14's compile failure distinct from the historical receipt's documentation scope; fix the underlying compile blockers only in their owning remediation lineage.
3. Reconcile #30/#31 through #33's actual changed-file diff and base; retain original branches as source history. Preserve missing/null/type findings and source discrepancies.
4. Replay #48's narrow validator change on a new branch based on a deliberately reconciled integration head; require exact-head CI with JUnit XML and hashes.
5. Continue #35 snapshot work and repair #34's collection immutability/scope leakage. Before code edits, inspect `NineRunes.kt`, `GeometricProtocol.kt`, `RuneAst.kt`, and their tests at the exact selected base/head.
6. Keep AVINYA language architecture handoff as a design/integration lineage, not proof of deployed runtime.
7. Keep all PRs draft; do not merge, promote, seal Stage 3, issue canonical receipts, or treat CI as architectural ratification.

## 6. Repository inspection record

- Recent main commits observed through 2026-12-04: `ce55de180007656c91f76af585fd01a3e554817d`, preceded by docs-index and Trinity reconciliation commits.
- Branch search confirms the distinct language, validator, snapshot, ordered-composition, integration, and replay branches named above.
- This checkpoint did not modify application/kernel/language implementation files and did not execute local builds or tests.
- Evidence labels remain scoped to exact PR heads and GitHub Actions generated merge contexts. A green run is not proof of standalone branch behavior, full-stack integration, authority, or architectural acceptance.

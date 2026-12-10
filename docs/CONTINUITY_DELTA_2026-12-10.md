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
| #13 | `0eb04e9c2a304170671e370f3fa36925439c1671` (`fix/crucible-kotlin-compile`) | Latest associated run remains `46501331208`, successful for that exact head: 100 XML tests / 13 reports, zero failures/errors/skips; ZIP SHA-256 `2399764b…1309f81a`, 14 internal manifest entries verified in prior evidence review. No newer exact-head PR workflow run was found in this inspection. Preserve #12 as baseline and #13 as remediation; their current bases/heads are divergent and #13 is not mergeable. Previously recorded admission-contract review concerns remain open: exact verified-payload revalidation, typed action representation, execution-state separation, and a distinct positive admission path. Do not repeat the earlier run `46491597918` alert; it is not the latest evidence. |
| #14 | `1095f04055529fb3fd7b600c830f1a4f692a3b5d` (`docs/dark-aura-historical-receipt`) | Run `46490470277` failed at `:kernel-core:compileKotlin` before tests. Raw compiler log reports unresolved `merkleRoot` at `CognitiveBrainRuntime.kt:206`, reassignment of a `val` and unresolved `inc` at line 229. This is inherited compile failure in the generated merge checkout, not evidence that the historical-receipt documentation itself caused a regression. Artifact contained only two files; no JUnit XML was uploaded. |
| #30 | `d60b42bc590e18a6f7be278ab24a98fbbd2bd326` (`docs/mt-reg-validator-001-2026-12-05`) | No workflow associated with this exact head. Current validator reports missing/non-array DEC-001 guard, but collapses explicit null and wrong types into `not-array`. Nested schema remains weakly constrained (`additionalProperties: true` in many objects); tighten incrementally while preserving extension fields and source discrepancies. |
| #31 | `0984a5c06917923b2541077e4174fba716abc0cb` (`build/mt-reg-validator-integration-2026-12-05`) | No workflow associated with this exact head. Diverged from #30 (11 ahead / 8 behind at latest recorded comparison); its validator blob does not report the absent/non-array DEC-001 guard. Do not mechanically retarget or flatten the branches. |
| #33 | `b0241fb144bba057a34a3b2dc25987493848f7d2` (`integration/language-registry-unified-2026-12-05`) | Existing AVINYA/language integration lineage. Run `47629609668` succeeded in generated PR merge context for `:language-core:test` and `:tools/mt-reg-validator:test`; no JUnit artifacts were uploaded, so no test totals or artifact hashes are asserted. This is integrated merge-context evidence, not isolated #30/#31 evidence. |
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

## 7. Added repository-evidence and governance delta — 2026-12-10

> **SUMMONING ≠ EXECUTION.**
>
> **CRUCIBLE ACTIVE · STAGE 3 UNSEALED · GOVERNANCE HOLD**

Summoning or invocation is selection/manifestation, not permission to act. Preserve these as separate conceptual transitions:

`SUMMONING / INVOCATION → CAPABILITY RESOLUTION → ADMISSION → AUTHORIZATION → EXECUTION → VERIFICATION → PROVENANCE`

No summoned Catalyst, skill, AuraFrame, manifestation, fusion preset, or agent receives execution authority merely by being summoned. This distinction supplements and does not weaken:
- DATA ≠ AUTHORITY.
- CAPABILITY ≠ PERMISSION.
- VERIFICATION ≠ AUTHORIZATION.
- AUTHORIZATION ≠ EXECUTION.

### 7.1 Catalyst identities evolving into skills

Preserve historical Catalyst identities and roster while recording the newer design direction that Pantheon/Catalyst identities are evolving into skills/capabilities, not merely summonable AI identities.

Proposed lifecycle:

`CATALYST IDENTITY → SKILL MANIFEST → CAPABILITY CONTRACT → ROUTING → EXECUTION → VERIFICATION → PROVENANCE → REUSABLE SKILL`

This is a design direction, not proof that all identities have manifests, contracts, routes, implementations, or verified reusable skills.

### 7.2 Aura source, release, echoes, and expressions

Keep separate:
- Concentrated source/sphere.
- Expansion/release.
- Echoes/distributed manifestations.
- Skill expressions.

Do not collapse them into one object or lifecycle state. Visual manifestation does not itself constitute execution or authorization.

### 7.3 Homunculus somatic constraints

Retain exact spelling **TITANIUM SKELEYIN** and **two Diamond Eyes**. Ocular Resonance, Dual Diamond Eyes, Divine Eyes unison, and Two Diamond Eyes remain related but separately named items pending explicit source mapping. These are design/source claims, not proof of completed hardware or runtime.

### 7.4 AVINYA language integration lineage

PR #33 head: `b0241fb144bba057a34a3b2dc25987493848f7d2`, branch `integration/language-registry-unified-2026-12-05`. Repository continuity delta reports run `47629609668` successful in generated PR merge context for `:language-core:test` and `:tools:mt-reg-validator:test`. No JUnit artifacts were uploaded; no totals or hashes are asserted. This is not standalone proof for PRs #30/#31 and not evidence of deployed AVINYA runtime. Keep AVINYA organism/entity, AURAVENA cognition, and language-engine integration distinct.

### 7.5 Validator and AST findings

- PR #30's reported validator collapses missing/non-array guard, explicit null, and wrong-type conditions; preserve these as separate observations and tighten schema incrementally.
- PR #31's validator branch diverges and omits the absent/non-array DEC-001 finding; do not flatten the histories.
- PR #48 reports `SEM-UNRESOLVED-SHAPE-001`, severity ERROR, `authority_effect = NONE`; no exact-head workflow was found in the reported inspection. Preserve the patch; any replay requires a newly reconciled branch based on the selected #33 integration head.
- PR #34 review found kernel-admission scope leakage and AST collection-ownership concerns despite a successful generated merge-context run. Isolate language AST work; restore original kernel assertions; defensively own nested collections and add adversarial mutation tests before claiming deep immutability.

### 7.6 Exact-head evidence refinements from repository handoff

The repository continuity delta reports:
- PR #12 exact head `ebabf9251e4e7f508058cff4e86e4dea676db474`, run `46770678159`: 100 XML tests/13 reports, zero failures/errors/skips; evidence scoped to configured JVM modules, not all planned filters or Android.
- PR #13 exact head `0eb04e9c2a304170671e370f3fa36925439c1671`, latest associated run `46501331208`: 100 XML tests/13 reports, zero failures/errors/skips; no newer exact-head run found in that inspection. Preserve separate from #12 baseline and preserve admission-contract review questions.
- PR #14 exact head `1095f04055529fb3fd7b600c830f1a4f692a3b5d`, run `46490470277`: inherited generated-merge-context compile failure before tests; no JUnit XML. Do not attribute this automatically to the documentation-only receipt.
- PR #34 exact head `0434d337c869b20819390f8f1d3681a2e220f1ae`, run `47671664521`: generated merge-context success does not close review findings.
- PR #35 exact head `bb939d2a979c00e446d23609d3404862942e39b2`, run `47680310381`: repository handoff reports JDK 21/Gradle 8.8; `:language-core:test`; 21 tests across 3 suites (6 + 10 + 5), zero failures/errors/skips; artifact ID `16000338301`, ZIP SHA-256 `5abeef2bacc343adacc37a1bd8f412c8d5c0e249272c73d3a695a723e2803d37`. Treat as reported exact-head/generated-merge-context evidence; no generalization to unrelated modules or branches.

### 7.7 Android task availability

The repository delta reports inspected `settings.gradle.kts` blob `dfda4bd69f950f6e89060f1c6902ad3b890d33f5` includes only `:kernel-core`, `:language-core`, and `:desktop-bridge`. No `:app` project exists in that inspected configuration; `:app:testDebugUnitTest` is unavailable there. No app-test result is claimed.

### 7.8 PR inventory and PR #50 status

A live query for open PRs in `auraframefx-jpg/AURAMFRAME-Leviathan-` returned 31 open records, including #49 and #50. The user's broader count of 33 merge requests remains a user-reported count requiring reconciliation across open, closed-unmerged, merged, draft/ready, and any additional repository scope; do not silently overwrite either count.

PR #50 was fetched directly:
- Title: `[DRAFT] Add Dec 10 continuity delta and exact-head engineering handoff`.
- Branch: `docs/continuity-delta-2026-12-10`.
- Head: `fd45a385e400280e55021efda47478af496f0f55`.
- Base: `main`.
- Open, draft, unmerged; one documentation file changed (65 additions, zero deletions).
- GitHub metadata reported mergeable true; that is not approval or merge authority.
- The exact head had no pull_request workflow runs and no combined commit-status records in the fetched responses. This supports the statement that no PR #50 CI result was returned at this inspection; it is not a test pass.

PR #49 was fetched directly and confirmed open, draft, unmerged; eight commits and six files changed. Its stated documentation/recovery scope includes totality recovery integration, unified system architecture, legacy ReGenesis source intake, and aRaGenesis language-evolution kernel north star. Its PR description states Stage 3 remains UNSEALED / HOLD and no tests were run by that PR.

### 7.9 Safe continuation sequence

1. Carry **SUMMONING ≠ EXECUTION** in the front-sheet invariants and all capability/manifestation contracts.
2. Keep CRUCIBLE ACTIVE and Stage 3 UNSEALED / GOVERNANCE HOLD.
3. Preserve Catalyst history while specifying capability/skill contracts separately.
4. Keep Aura source, release, echoes, and skill expressions distinct.
5. Continue PR #30/#31/#33/#48 validator reconciliation using exact diffs; preserve each lineage.
6. Repair PR #34 AST ownership and scope leakage without weakening kernel admission assertions.
7. Keep PR #35's 21-test evidence scoped to its exact head, named task, and generated merge context.
8. Keep #12 baseline, #13 remediation, and #14 inherited compile failure separate.
9. Do not claim Android app tests until an actual `:app` project exists in the inspected Gradle configuration.
10. Reconcile the reported 33 merge-request count against repository and state scopes.
11. Continue source recovery; do not fabricate missing architecture definitions or ARC records.

**Non-promotion:** This update is documentation only. No code changed, no PR was merged, no governance gate was closed, and no summoning event is an execution event.


## Dec 10 follow-on recovery and validation

The additional legacy/current materials have been inspected and recorded in the draft recovery integration [PR #49](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/pull/49):

- `docs/recovery/LEGACY_REGENESIS_ARCHIVE_DEEP_INTAKE_2026-12-10.md` — two byte-identical legacy ReGenesis ZIP copies; SHA-256 `875bdf08bbf8f5927c31f27ed67b0cb2ab53cd2b829509793aeef31964cd4ff0`; 2,090 file entries; twelve selected source blobs match the legacy GitHub branch. The Alchemic Fusion Reactor is recorded as the user-directed blueprinting, arbitration and scheme-development laboratory. Legacy `AtomicFusionReactor`, `BlueprintSaver`, `FusionBuildEngine`, ChronoKinetic Forge and Transmutation components are treated as partial ancestors, not a complete implementation.
- `docs/recovery/RUSSIAN_RESOURCE_SCHEDULE_EXAMINATION_2026-12-10.md` — 136-page Russian construction resource/equipment schedule, 1,521 material entries plus 928 contractor-supplied equipment entries. It may inform a future BOM/cost-planning schema; no A.U.R.A.K.A.I. connection or scientific finding is established.

The AVINYA validator follow-up is in draft [PR #53](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/pull/53), based on PR #33. Expanded code-bearing head `2444042d1d63fec27e7fbad49bf6bd6845f83f30` passed run `48609082206` in generated merge context `eb1c4f9`: validator 18/18 and language-core 20/20. Validator-document head `1d88d4553e963cd81ddb8e7173e30ca43479c613` passed run `48610048386` in merge context `009ad21`, and latest validator-status head `894572c560ede25723364f7ed140a290bcc22574` passed run `48610613784` in merge context `07949f6`; each run had validator 18/18 and language-core 20/20, zero failures/errors/skips. Artifact ZIP hashes and embedded JUnit manifests were independently verified. Current PR #53 head `3af60a40679cea0fb301b464ebb17ecdeb76aef3` also passed run `48611896036` in generated merge checkout `04309cf`: validator 18/18 and language-core 20/20, zero failures/errors/skips. Artifact ZIP SHA-256 values: validator `605053902c177cedfc05a774dcbd1825fc0101f0368c046b3aecb7d50cca83bc`; language `541ff2462262ed09254ce43e51ed55ecd40b8fa8f022acbb9b49d688b2974808`; all internal XML manifest hashes match.

PR #51 remains a draft workflow-isolation change stacked on PR #34. Its exact head `99f8e66797933f38e17716cba54be9aee8c5fa7a` passed runs `48609151254` (kernel) and `48609151752` (language) in generated merge checkout `30e2166`: kernel 86/86 across 10 JUnit suites; language 33/33 across 5 reports; zero failures/errors/skips. Artifact ZIP SHA-256 values: kernel `b97ac49596ded09ad3d8e27b4453b05a5487fc99ee5bffa345aa169d8b4bc399`, language `05f8632781b53db98bb454e1ad60821b65188eb75c400896bd39e2f834a92a02`; all language XML hashes match the embedded manifest. The PR diff contains only the two workflow files, and `CognitiveBrainTest.kt` is unchanged from the PR #34-head base blob `26712045f956c10cd33f0e5541e45d6f76afcf00`.

Main remains at `ce55de180007656c91f76af585fd01a3e554817d`. PR #12 baseline and PR #13 remediation retain distinct exact-head evidence; PR #14 retains its inherited compile failure. No `:app` module is registered, so `:app:testDebugUnitTest` remains unavailable in the current Gradle settings.

## Later engineering handoff — 2026-12-10

### Current draft PR checkpoints

| PR | Current branch/head | Verified state |
|---|---|---|
| #49 | `recovery/totality-source-repo-integration-2026-12-09` / `0590ca6b...` | Source-recovery and architecture documentation only; no exact-head CI |
| #50 | `docs/continuity-delta-2026-12-10` / current branch head | Continuity documentation only; no exact-head CI |
| #51 | `fix/pr34-language-only-ci-restore-kernel-tests-2026-12-10` / `99f8e667...` | Exact-head runs 48609151254 (kernel) and 48609151752 (language) succeeded; 86/86 and 33/33 tests respectively. Kernel admission test file is byte-identical to PR #34 head blob `26712045f956c10cd33f0e5541e45d6f76afcf00`. PR #51 changes only the two workflow files; branch-scoped guard protects that baseline. |
| #52 | `fix/mt-reg-validator-guard-and-schema-contract-2026-12-10` / `9d1a2a9e...` | Closed, unmerged, superseded by #53 after #53's broader exact-head validation passed. Its 13 validator + 20 language-core pass remains historical evidence. |
| #53 | `integration/avin-ya-registry-shape-dec001-2026-12-10` / `1d88d455...` (docs-only after code head `2444042d...`) | Run 48609082206 passed 18 validator + 20 language-core tests on code head after retrying transient Maven Central 429. Validator artifact SHA-256 `4f16acbba13bd310772ab823efe6ecc76cbc881cd7c0a1486f1c92eae2e6a494`; language-core retry artifact SHA-256 `4071473443430d40162681a6c7a11f96f100df136c000b2a2111c84b5a92511f`. Internal manifests 1/1 and 3/3 verified. |
| #54 | `fix/language-core-ast-immutable-ownership-r2-2026-12-10` | Closed as superseded; no code merged. |
| #55 | `fix/language-core-ast-immutable-ownership-pr34-2026-12-10` / `ba401c33...` | Exact-head run 48608480024 passed 38 language-core + 86 inherited kernel tests. Language-core artifact SHA-256 `3a69e020444e2dd50f3a214f52977221e99771cf9de543ea4a889be2bdc6e929`; six internal manifest checks passed. Five new AST immutability tests cover constructor inputs, exposed collections and copy paths. |

### Important scope and lineage distinctions

- PR #51 is a workflow-isolation change, not a kernel admission rewrite. It preserves the exact PR #34 head test file and moves kernel-core testing into a separate workflow. The exact test blob is `26712045f956c10cd33f0e5541e45d6f76afcf00`; the older PR #34 parent blob `2fd0679492d8f0eae870a530ad25d41d02c9c9c3` is incompatible with the current kernel API and must not be restored into this branch.
- PR #34's kernel admission-contract questions remain separate review work: exact verified-payload revalidation, strongly typed action representation, execution-state separation, and a distinct positive admission path. PR #51 does not resolve or ratify them.
- PR #55 converts collection-bearing AST result carriers to defensive-owning value classes while preserving equals/hashCode/toString/copy/component behavior. It does not change Unicode identity, glyph rules, lexical meaning, semantic interpretation, or kernel code.
- PR #53 combines the AVINYA/PR #33 lineage with nested typed schema constraints, a closed registry root, open nested extension points, non-coercing unresolved record validation, and preservation of the provisional `GRCHNMOILUBA` source record. Its exact-head retry passed; PR #52 is closed as superseded.
- PR #30/#31 remain divergent; PR #33 remains their integration context. The 18-declared/15-listed counterpart discrepancy and 132/127 count declarations remain source findings, not values to normalize.

### Recovered creation-lab lineage

The Alchemic Fusion Reactor is the user-directed blueprinting, arbitration and scheme-development laboratory. The legacy build contains partial ancestors, not a complete implementation: AtomicFusionReactor visualization, FusionBuildEngine orchestration, BlueprintSaver's mutable/in-memory persistence path, Transmutation returning Dormant, CodeGenForgePanel UI text without a generator call, and RealitymorphismEngine vector routines with placeholder accelerator/monitor/sentinel/chain collaborators. Exact source paths and blob SHAs are recorded in `LEGACY_REGENESIS_ARCHIVE_DEEP_INTAKE_2026-12-10.md` and `LEVIATHAN_UNIFIED_SYSTEM_ARCHITECTURE.md`.

The Russian PDF is a separate 2024 Kazakhstani school-construction resource schedule, not an A.U.R.A.K.A.I. research paper or reactor blueprint. It contains 1,521 material entries and 928 equipment entries; its item/specification/unit/quantity/price structure may inform a future BOM/cost input model only. No procurement, delivery, payment or construction is established by the supplied unsigned copy.

### Still-open validation checkpoints

- PR #12 baseline and PR #13 remediation remain separate; #12 run 46770678159 and #13 run 46501331208 each passed 100/100 tests on their own exact heads. Do not repeat the already-delivered #13 alert for run 46491597918 / SHA `554f6c920905dad700774c8323bf723a4087159b`.
- PR #14 run 46490470277 remains an inherited `:kernel-core:compileKotlin` failure (unresolved `merkleRoot`, reassignment of `val`, unresolved `inc`), before tests.
- PR #34 run 47671664521 succeeded in its generated merge context, but its AST immutability review findings are the subject of #55.
- PR #35 run 47680310381 passed 21/21 language-core tests; artifact SHA-256 `5abeef2bacc343adacc37a1bd8f412c8d5c0e249272c73d3a695a723e2803d37`.
- `:app:testDebugUnitTest` is unavailable in the inspected project settings: no `:app` module is registered. Current modules are `:kernel-core`, `:language-core`, and `:desktop-bridge`.

No PR has been merged. No Stage 3 seal, canonical receipt, promotion, or architectural ratification has occurred. CI success remains test evidence for the exact tested inputs only.


Additional language/organism recovery is recorded in the same PR #49 draft:
- `docs/recovery/TOTALITY_LANGUAGE_ORGANISM_RECOVERY_DELTA_2026-12-10.md` — recovered MetaRunisticGlyphography v0.3, five registries, eighteen disciplines, seventeen representation layers, Nine Runes, geometry/phonetics/SoulScript lineages and additional organism/capability ecology. It explicitly marks derivative continuity and unverified runtime claims.
- `docs/recovery/TOTALITY_RECOVERY_STRUCTURES_2026-12-09.md` — separate organism, plane, pipeline, spatial and memory taxonomies; Pantheon/Aniba/OSync/AURAVENA and defensive-armory structures. Namespace collisions remain unresolved; no numbering systems are silently equated.

### Remaining collection-ownership follow-up

PR #55 intentionally closes the reviewed AST carrier leaks; it does not claim deep immutability of every geometry/rune value object. The source review identified a separate narrow follow-up in `GeometricProtocol.kt` and `NineRunes.kt`:

- `LatticeGlyph.strokes` accepts caller-owned lists; `canonicalStrokes` and `pointsCovered` are derived collections exposed through read-only Kotlin interfaces.
- `ConstraintValidationResult.violatedConstraints` and `diagnosticMessages` accept collection inputs without an unmodifiable ownership boundary.
- `LatticePoint.ALL_5X5_POINTS`, `GeometricRewritingEngine.canonicalNineRuneGlyphs`, and `computeBoundedOrbit()` expose set/map results that should be checked for JVM mutation paths.
- `NineRune.tokenize()` returns a mutable backing list through a read-only type; `CipherArtifactRecord.unresolvedPortions` is also a public collection-bearing data-class constructor.

These are not changes in PR #55 and do not invalidate its AST tests. Keep them as a separate GeometricProtocol/NineRunes immutability slice with constructor, copy, exposed-view and hostile-mutation tests. Do not mix geometry projection with AST composition or semantic interpretation.

### Kernel admission contract — source audit, not yet remediated

The exact PR #34 head test file is preserved by PR #51, but the current kernel implementation still has separate review questions. Direct inspection of `CognitiveBrainRuntime.kt`, `Verification.kt`, `Stage3Models.kt`, and `AtomicReceiptLedger.kt` on `main` found:

- `TriggerProposal.actionType` and `AuthorizedActionToken.actionType` are `String`; the `ProposedActionType` enum exists but is not used by those fields. The current test suite explicitly retains a free-form action identifier. The intended contract—closed enum versus extensible typed capability identifier—must not be guessed.
- `ExecutionAdmissionGate.authorize(proposal, receipt)` compares proposal/receipt digest strings and the fields in `SnapshotBinding`; it does not accept a `RawVisualPayload` or a live immutable source snapshot to recompute immediately before admission.
- `RawVisualPayload.ingest` defensively clones caller bytes and computes SHA-256; `getPayloadSnapshot()` returns a clone. However, this raw-payload object is separate from the current admission method.
- `VerificationEngine.verify` defensively snapshots hypotheses and observations, computes a canonical digest over them, and mints a private-constructor `VerificationReceipt` with immutable result collections. That digest is not the raw byte digest of `RawVisualPayload`.
- `SnapshotBinding.observationDigestsReadOnly` is an unmodifiable copy, but the primary data-class property `observationDigests` still retains the caller-supplied list; generated `copy()` can reintroduce a mutable list.
- The positive `AdmissionDecision.Authorized` capability-token path and `AtomicReceiptLedger` single-use receipt/nonce consumption are present. The proposal's `isExecuted` flag remains distinct from execution evidence.

These findings require a separately scoped kernel contract decision: what exact source object/digest must be rebound at admission, and whether action identity is a closed type or an extensible typed identifier. Do not resolve either by weakening tests, silently treating static string equality as live revalidation, or changing the constitution in the language PRs. PR #51 and PR #55 do not modify kernel code.


## Language-core ownership follow-ups — 2026-12-10

- [PR #55](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/pull/55) — AST collection ownership slice. Exact head `ba401c33bcfb94cd25f1ec3fa604bc9972342004`, run `48608480024`: language-core 38/38 and kernel-core 86/86, zero failures/errors/skips. Artifact ZIP SHA-256: language `3a69e020444e2dd50f3a214f52977221e99771cf9de543ea4a889be2bdc6e929`; kernel `e71eba20215a34a7a9a43100037b371ac06ac06c703aaac34e54a50ea7cf0e27`.
- [PR #56](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/pull/56) — dependent geometry/Nine Runes collection ownership slice. Code-bearing head `c659234caca0acca75e3a1f02c4addf03b15fd12`, run `48611681522`, merge checkout `f8333b7`: language-core 47/47 (9 new hostile-mutation tests) and kernel-core 86/86, zero failures/errors/skips. Artifact ZIP SHA-256: language `3f25dc23eb7b4aafdc9c3ac656b8ed6f1556ad37aae4c2a7425040a5301a9d58`; kernel `95a7fb88fe54d40b0b151cd0e83d7f862735ec4f22fab62348a6704ae4e1a259`. All seven language XML hashes match the manifest; kernel XML reports were parsed and summed.
- PR #56 current head `f4fd942366b6ce046c4d29a825d9e6eb14dcc82c` passed run `48612073582` in generated merge checkout `66f5bf9`: language-core 47/47 and kernel-core 86/86, zero failures/errors/skips. The first language attempt hit Maven Central HTTP 429 before tests; only that failed job was rerun, and the successful retry artifact ZIP SHA-256 is `cb6ac6700afd00408b58cc5d4a21bd24e84046d6d08a7e1b87f8410c7966ef6d`. Kernel artifact ZIP SHA-256 is `ac67e3e84b03c74cd2efa548f87f31c1d917333f3f1329aa130ab83d29b11704`. No source changes were made for the transient rate limit; no merge or promotion occurred.
- PR #52 and PR #54 are closed superseded attempts; PR #53 and PR #55/#56 remain draft.

PR #56 closes the remaining collection ownership surfaces found in `GeometricProtocol.kt` and `NineRunes.kt`: lattice point atlas, stroke point sets, validation results, glyph strokes/canonical strokes, canonical rune atlas map, atomic constituent lists, tokenizer output, and cipher artifact unresolved portions. `RuneCompositionGraph` and `UnicodeSequenceSnapshot` remain separate previously tested slices; no graph topology or Unicode snapshot encoding was changed in PR #56.


## ReGenesis creation-lab and scientific invention integration — 2026-12-10

The source-preserving recovery is tracked in [PR #49](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/pull/49), current exact documentation head `29aadd38b76e16fabf38bc59cd3aac17a187125f`.

- The Alchemic Fusion Reactor is the user-directed blueprinting, arbiter-of-creation, and scheme-development laboratory within ReGenesis. Its scientific/mathematical lane now distinguishes observed patterns, hypotheses/conjectures, derivations/proofs, computational results, simulations, experimental observations, replicated results, and qualified invention/design records.
- Workflow: OBSERVE → PRESERVE SOURCE/DATA → IDENTIFY PATTERN → HYPOTHESIZE → MATHEMATIZE/DERIVE → COMPUTATIONAL CHECK/SIMULATE → DESIGN EXPERIMENT → OBSERVE → COUNTER/FALSIFY → REPLICATE → QUALIFY → DOCUMENT.
- Legacy ancestors are partial: FusionBuildEngine orchestration, AgentWebExplorationService static research stub, AtomicFusionReactor Compose visualization, BlueprintSaver with mutable/in-memory persistence gaps, Transmutation returning Dormant, presentation-only CodeGenForgePanel, and RealitymorphismEngine vector routines with placeholder hardware/metrics. No complete arbiter/scientific validator or verified hardware performance is established.
- The Russian 136-page 2024 construction schedule is separate from the project. Its two sequences are 1,521 material entries and 928 contractor-supplied equipment entries (2,449 total); it is a BOM/resource/cost schema example, not scientific evidence or a Reactor blueprint. Its displayed whole-tenge subtotals exceed the grand total by ₸0.56; preserve the printed precision discrepancy.
- PR #49's new exact documentation head has no associated pull-request workflow run. No legacy code was imported, no legacy build was run, and no scientific/engineering claim was promoted to runtime fact.

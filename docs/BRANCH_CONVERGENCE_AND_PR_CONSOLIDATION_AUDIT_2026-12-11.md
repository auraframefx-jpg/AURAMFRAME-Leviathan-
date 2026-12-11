# Branch Convergence and PR Consolidation Audit — 2026-12-11

## Executive finding

This repository should not be integrated by merging every open PR independently. The current GitHub snapshot contains **59 branches** and **56 PR records** (37 open, 15 merged, 4 closed unmerged). The open PR count is not the number of independent units of work: many PRs are stacked, multiple branches carry overlapping snapshots of the same files, and several PRs are duplicate or superseded iterations.

The appropriate unit of integration is a small number of **coherent integration tracks**, each with one reviewed head, not one PR per branch.

This audit is a metadata/commit-comparison reconstruction. It does not claim a clean local checkout, a successful combined build, or that every unique patch has been semantically reviewed. No branch was force-pushed, retargeted, closed, or merged as part of this audit.

## Snapshot and method

- Repository: `auraframefx-jpg/AURAMFRAME-Leviathan-`
- Default branch head at audit start: `45eed227613450a2c12d7aa7316fa10f34a7df58`
- Branches returned by GitHub: 59 (including `main`)
- PR records returned: 56
  - Open: 37
  - Merged: 15
  - Closed without merge: 4
- Compared branch heads to the current `main` using GitHub commit comparison.
- Compared file-path sets and PR base/head relationships to identify shared implementation surfaces and stacked lineages.

Important interpretation: compare results show many branches as **diverged** because they have unique commits and main has advanced since their recorded base. “Ahead” is not equivalent to unique feature commits: stacked branches include their ancestors' commits. Likewise, changed-file lists are cumulative relative to main and can overstate what the top PR itself adds.

## The real consolidation structure

### Track A — Language Core / Unicode / Rune AST / Geometry

**Primary lineage**
- #35 — immutable Unicode source snapshot (branch `feat/language-unicode-source-snapshot-001`)
- #36 — RR-001 source index (stacked on #35)
- #37 — RR-001 historical import (stacked on #36)
- #32 — lossless Unicode source snapshot contract (branch `build/unicode-source-snapshot-001-2026-12-05`)
- #34 — ordered Rune composition graph (stacked on the Unicode snapshot branch)
- #55 — defensive AST collection ownership (stacked on #34)
- #56 — geometry and Nine Runes ownership (stacked on #55)
- #58 — canonical Unicode source scanner (based on `dependency/pr32-unicode-snapshot-1755edb`)

**Observed overlap**
- The #32 branch compared to main carries 16 changed paths, including the Unicode snapshot implementation/test and shared architecture docs.
- #34 carries 24 paths and adds Rune AST/composition graph code and tests.
- #55 carries 25 paths; its base is #34.
- #56 carries 28 paths; its base is #55.
- #58 is a separate, narrower five-file scanner/snapshot implementation with its own workflow and Maven descriptor changes.
- #35/#36/#37 form a second source-capture and historical-reconciliation lineage. #36 includes the snapshot files again; #37 includes both snapshot and RR-001 code/data.

**Recommendation**
Create one Language Core integration candidate. Reconcile #35/#32/#58 first: they overlap on the Unicode source snapshot but are not identical implementation surfaces. Select one canonical capture contract and one scanner implementation after code review; retain non-duplicate RR-001 source-index and historical-import functionality from #36/#37. Then layer #34 → #55 → #56 in order. Do not merge #32, #35, #36, #37, #34, #55, #56 and #58 as independent PRs without rebasing/reconciliation.

#51 (workflow isolation) is a CI support change associated with the #34 language line. It should be reviewed as part of the integration track, not as an unrelated product feature.

### Track B — MT-REG-VALIDATOR / Registry schema / AVINYA integration

**Foundation and follow-ups**
- #30 — validator foundation (`docs/mt-reg-validator-001-2026-12-05`)
- #31 — build integration (`build/mt-reg-validator-integration-2026-12-05`), stacked on #30
- #39 — DEC-001 array guard, stacked on #31
- #43 — registry root schema closure, stacked on #39
- #48 — unresolved-shape findings, based on #30
- #57 — unresolved-shape contract, based on #30
- #33 — unified AVINYA language/registry integration, based on main
- #52 — guard/schema contract iteration, based on #33 (closed unmerged)
- #53 — integrated DEC-001, unresolved-shape and registry-root validation, stacked on #33

**Observed overlap**
- #30 changes the validator source, schema, registry fixture, tests, and docs.
- #31 adds settings inclusion and a validator workflow to the same validator implementation.
- #39 and #43 continue to touch the same validator source/schema/test/fixture set.
- #48 and #57 both address unresolved-token collection shapes; #57 is a later contract-oriented follow-up.
- #33 and #53 carry the unified AVINYA/language integration surface; #53 adds an AVINYA replay document and validator integration.
- #52 is closed unmerged and should be treated as an iteration/history source, not a merge target.

**Recommendation**
Use #53 as the leading integration candidate only after verifying its exact head includes the intended #30/#31/#39/#43 validator behavior and the final #57 unresolved-shape contract. If it does not, transplant only the missing verified patch. Preserve the PR lineage in the audit notes. Avoid merging #30/#31/#39/#43/#48/#57 and #33/#53 independently into main; this would repeatedly rewrite the same validator and settings/workflow paths.

### Track C — Architecture and product documentation

**Core architecture**
- #26 — unified organism/kernel boundary proposal
- #27 — Avinya/AURAVENA lexical identity
- #28 — integrated organism/language handoff
- #47 — affective lexicon integration, stacked on #28
- #20, #23 — earlier architecture and Trinity documentation already merged
- #15, #16, #21, #22, #24, #25 — earlier Aura, continuity, PHS, arcade, and index work already merged

**Other documentation branches**
- #38 — Inrivergator procedural language architecture
- #40 — project synthesis and module debate
- #41 and #42 — persona/loadout lineage variants writing the same `docs/lineage/PERSONA_AND_LOADOUT_LINEAGE.md`
- #44 — current-iterations dual-build checkpoint, stacked on #40
- #50 — continuity delta
- #14 — Dark Aura historical receipt, currently based on Crucible branch #12 rather than main

**Observed overlap**
- #28 compares to main with 12 changed paths, principally the same integrated architecture/language documents.
- #47 compares with 14 paths, adding the affective lexicon and source-coverage recovery document while repeating the #28 architecture documents.
- #27 touches a subset of those same architecture/index files.
- #41 and #42 target the exact same lineage document and are duplicate iterations; #42 is a later IHA-labelled variant, but content-level reconciliation is still required.
- #40 and #44 share the TOC, synthesis, architecture decision, and reconciliation register surface; #44 is a checkpoint extension rather than a separate product line.

**Recommendation**
Consolidate #26–29, #38, #40–42, #44, #47 and #50 into one documentation/reconciliation stream with separate canonical documents by domain. Do not discard distinct historical source documents. Select one canonical persona/loadout lineage revision from #41/#42 after content comparison. Keep the architecture proposal's unresolved decisions marked as proposals; do not promote them to implemented runtime facts.

### Track D — Recovery and continuity corpus

- #19 — Dec 2–3 recovery archive (already merged)
- #29 — Dec 5 development corpus recovery delta
- #49 — Dec 9–10 totality recovery integration
- #50 — Dec 10 continuity delta
- #16 — earlier continuity reconciliation (already merged)
- #9 — build/recovery refinement branch
- #7 — Apocalypse protocol/preservation (already merged)

**Observed overlap**
- #29 contains 12 recovery documents, including ECES/EVES, MEM lineage, plane language/armory, registry, organism, and OSync recovery deltas.
- #49 contains eight recovery/architecture files and 3,022 changed lines, including language evolution, unified Leviathan architecture, legacy ReGenesis intake, and totality recovery structures.
- #50 is a one-file continuity delta and should be incorporated into the recovery handoff/index, not treated as an independent system implementation.
- #29 and #49 are complementary source packages, not necessarily duplicates. Their terminology and source conflicts must remain visible.

**Recommendation**
One recovery integration PR or branch, with an explicit source manifest and conflict register. Preserve raw-source lineage and unresolved disagreements. Do not merge recovery assertions as runtime facts or alter Stage 3 UNSEALED/HOLD authority posture.

### Track E — Crucible / Skill-Core / Homunculus contracts

- #12 — Skill-Core + Armory + OSync Crucible JVM gate
- #13 — compile-blocker follow-up, stacked on #12
- #14 — Dark Aura historical receipt, also based on #12
- #11 — Homunculus pure JVM capability admission/egress contracts
- `reconcile/pr12-pr13-crucible` — separate reconciliation branch with Stage 3, verification and hostile-harness changes

**Recommendation**
Keep Crucible as its own runtime/test integration track. Reconcile #12/#13 with the separate `reconcile/pr12-pr13-crucible` branch by comparing exact file-level semantics, especially proposal-versus-execution separation, verification receipt authenticity, admission gates, and positive-path contracts. #14 is historical documentation and should not be used as a runtime dependency. Keep #11 separate until its admission, privacy, and egress guarantees are proven by tests and explicit caller-trust boundaries.

### Track F — Windows / KMP / dual-build

- #45 — Windows host + KMP dual-build foundation
- #46 — inherited kernel compile follow-up, stacked on #45
- #10 — legacy Gradle/toolchain baseline
- #9 — older build continuity/refinement
- #44 — documentation/checkpoint handoff

**Observed overlap**
- #45 adds shared-core, Windows host, desktop bridge, settings/build changes, and a dual-build workflow.
- #46 adds a kernel compile workflow and modifies the same Windows/KMP/build files, plus a kernel runtime file.
- #10 carries a Dependabot configuration and version catalog/wrapper changes but is 12 commits behind current main in the comparison snapshot.
- #9 contains an older workflow and build-state documentation.

**Recommendation**
Treat #45/#46 as one platform milestone, not two independent merges. Resolve inherited kernel compile failures before promotion. Evaluate #10's Gradle/Kotlin/wrapper changes against current main and the registered modules; do not restore a “bleeding edge” baseline simply because the branch exists. Port Dependabot configuration only after the CI baseline is stable, with a fresh compatibility review.

### Track G — Homunculus boundary

#11 is a discrete module proposal adding `homunculus-boundary` and settings inclusion. It has 9 changed paths and is not just documentation. Keep it isolated from the pure kernel and from the Windows/KMP milestone until module boundaries, trust assumptions, and tests are reviewed.

## Duplicate, stale, or non-independent PR handling

| PR / branch | Classification | Recommended disposition |
|---|---|---|
| #41 and #42 | Same target file; lineage iterations | Compare content; choose one canonical revision and retain the other as history |
| #48 and #57 | Same unresolved-shape concern; later contract follow-up | Prefer #57's final contract if its exact-head tests and behavior subsume #48 |
| #52 | Closed without merge; validator iteration | Mine for unique fixes only; do not reopen/merge wholesale |
| #54 | Closed without merge; AST ownership iteration | Compare unique patch against #55/#56; do not merge as separate PR |
| #55 → #56 | Explicitly stacked AST/geometry sequence | Preserve order and integrate as one language track |
| #32 and #58 | Unicode snapshot/canonical capture overlap | Choose one canonical source capture and scanner implementation after semantic diff |
| #35 → #36 → #37 | Snapshot → source index → historical import | Keep unique RR-001 functionality; reconcile shared snapshot files with #32/#58 |
| #33 → #53 | Unified integration → validator integration | Treat #53 as candidate integration head after confirming inherited changes |
| #30 → #31 → #39 → #43 | Validator foundation → build → guard → root closure | One cumulative validator line; don't merge each layer independently if later head contains all |
| #12 → #13 | Crucible foundation → compile fix | One cumulative Crucible line after test repair |
| #45 → #46 | Windows/KMP foundation → inherited compile repair | One cumulative platform line after compile repair |
| #40 → #44 | Project synthesis → checkpoint extension | One docs/checkpoint stream |
| #28 → #47 | Integrated organism/language → affective lexicon | One architecture stream with unique lexicon material retained |

## Suggested condensed integration portfolio

The 37 open PRs should be reduced to approximately **7 integration tracks**, not mechanically reduced to exactly seven PRs before the content checks:

1. **Language Core** — #32/#34/#35/#36/#37/#51/#55/#56/#58, with branch-level reconciliation.
2. **Registry / AVINYA validation** — #30/#31/#33/#39/#43/#48/#53/#57, mining #52 for any unique fix.
3. **Architecture and documentation** — #26/#27/#28/#38/#40/#41/#42/#44/#47/#50.
4. **Recovery corpus** — #29/#49, with #50 and older continuity material reconciled.
5. **Crucible and verification** — #12/#13 plus `reconcile/pr12-pr13-crucible`; #14 remains historical evidence.
6. **Windows/KMP and build baseline** — #45/#46, with #9/#10 reviewed for relevant build/dependency material.
7. **Homunculus boundary** — #11, kept separate pending contract proof.

These are integration targets, not blanket merge approvals. Some PRs may be closed after their unique changes are transplanted; others may become the final integration head.

## Recommended execution order

1. Freeze a read-only snapshot of all 59 branch heads and PR base/head SHAs.
2. Inspect exact patches for the overlapping families before changing branch refs.
3. Select canonical Unicode snapshot/scanner design; integrate Language Core and run its tests.
4. Integrate validator foundation and follow-ups; replay validator tests against the final AVINYA head.
5. Establish main CI for the modules actually included in root settings; validate all modules on the combined integration candidate.
6. Reconcile documentation and recovery streams without changing epistemic/authority labels.
7. Reconcile Crucible and Homunculus contracts as separate testable milestones.
8. Reconcile Windows/KMP only after kernel baseline is stable.
9. Configure Dependabot after CI and toolchain decisions are final.
10. Close superseded PRs only after their unique changes are demonstrably preserved and the user approves the cleanup.

## Safety and evidence boundaries

- No force-push or destructive ref update is authorized by this audit.
- No PR is approved for merge solely because a branch's isolated CI was green.
- A green workflow on a parent branch does not validate a child branch's exact head.
- A comparison's cumulative changed-file list does not prove each file is a new contribution from the top PR.
- Preserve provenance, source conflicts, proposal status, and the distinction between recovered design claims and implemented/verified runtime behavior.
- Full combined build status remains **unverified** until CI runs on the actual integration heads.

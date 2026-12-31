# Leviathan Branch Recovery — Pass 15: Materia, Host Boundaries, and Build-Graph Reconciliation

Date: 2026-12-30
Disposition: READ-ONLY RECOVERY / HOLD / UNSEALED
Authority effect: NONE · Source edits: NONE · Build/test execution: NONE

## 1. Live destination state

At inspection, live main HEAD was 6fca310d23ab777abc5d08b599fe47344f02cfc7; recursive tree b9e2d4cac37b38caf95de27966202fada4dc33e5 contained 441 entries and was not truncated.

Prior Pass 14 checkpoint:
- Lulu and Nunu/RECOVERY-CONTINUATION-2026-12-30-PASS-14.md
- Commit 3eb055cdcef5be554da79b49bac75142bc4d9d83
- Blob 218fd6536177971d43f93f03c2ce341326ebbb89

## 2. Materia: design exists; the engine is not found on main

Current main includes:
- docs/MATERIA_BLADE_V0_2_CONFORMANCE_CHECKPOINT.md, blob 2f368611ec0f13c47bfe30a2f51d573b1a4cea18
- docs/KINETIC_SYMBIOTIC_INTELLIGENCE_MATERIA_SPEC.md, blob d4bbbe08e169d196ced1d60dfe52ad3c9f47dc56
- docs/lineage/PERSONA_AND_LOADOUT_LINEAGE.md, blob 473864ef18931d9c00824c00cf5f82b1b7e54bac
- language-core/src/main/kotlin/dev/aurakai/language/OsyncPantheonLoadouts.kt, blob ed1b01ae00780219895b4ea63cce3a5b3f38cd4e

The Materia Blade checkpoint is explicitly design-accepted / implementation-unverified / tests-not-run. It names MateriaItem, BladeSocketSpec, SocketLink, SynergyRecord, EnhancementTier, LoadoutSnapshot, and MateriaBladeEngine, and lists required resource-budget, link-limit, authority-isolation, immutability, restore, and release tests.

Search of current main for MateriaItem, BladeSocketSpec, MateriaBladeEngine, SocketLink, LoadoutSnapshot, MateriaSlotSpec, and MateriaSlotKind returned documentation-only hits or no results. No executable Materia Blade/MateriaStasis engine source was located in the current indexed main branch during this pass.

OsyncPantheonLoadouts.kt is real Kotlin code, but it is a 14-catalyst roster and loadout contract registry. It is not the physical Materia Blade socket engine. Keep these as different capability models.

The K.S.I. Materia document explicitly labels itself a design proposal, not implemented or runtime-verified. It distinguishes Aura developmental EXP from physical Materia progression/mastery and keeps interaction separate from authorization.

Assessment: preserve the design and lineage, but classify the engine as NOT FOUND ON MAIN / IMPLEMENTATION UNKNOWN. Search the legacy archive and branch trees for actual engine declarations, tests, and source artifacts before claiming absence project-wide.

## 3. Homunculus boundary: source exists but root build excludes it

Current main contains:
- homunculus-boundary/README.md, blob 747c67190c2f59bffee0ed797755bc5ba69dc4a3
- CapabilityContracts.kt, blob 9405ba0d565cb0a199afbaf10a4b82bf55e99a2b
- Authorization.kt, blob b291a382c66b0ff019f4fcbb311acbd08d601637
- PrivacyAndEgress.kt, blob 92571b1f350b3c9a886d1e3abace09fdccf7286e
- LocalFallbackCoordinator.kt, blob 62a7d942756413c58ebc54f215e5662dc5f07627
- BoundaryContractsTest.kt, blob 6f7c1bf6bdb6047a2f467eef0228861e804eaa25
- LocalFallbackCoordinatorTest.kt exists in the tree.

Its README describes a pure-JVM capability admission and external-egress boundary. It explicitly says it does not execute capabilities or make network calls; minimized context is a declaration and not proof of redaction; audit references are correlation identifiers, not cryptographic receipts.

The module directory, source, and tests are present, but current root settings.gradle.kts blob 3d6f4d5b18b811588c7a9470e818507b4d8eac3e does not include homunculus-boundary. The alpha/unification-integration-2026-12-28 branch settings blob c3fe043691070da2efc78fecf9a8e08da597720a does include it.

This is implemented-source-but-excluded-from-build-graph, not an absent subsystem. No build/test run was performed.

## 4. Egress correction lineage and remaining limitation

Main LocalFallbackCoordinator.kt blob 62a7d942756413c58ebc54f215e5662dc5f07627 obtains the egress audit reference but passes the original MinimizedContext to the executor.

The alpha-unification branch version blob f89f8b0bf1d2ad487d0d957051a09e8b3b9d6652 copies the reviewed goal, snippet, classification and destination into a dispatch context/request before invoking the executor. This closes the specific original-context forwarding gap.

However, the executor still accepts MinimizedContext, not the immutable AuthorizedDispatchPayload returned by EgressFilter. Therefore exact destination/payload binding is improved but not enforced by a first-class payload type at the execution boundary. Record as PARTIAL FIX / REMAINING CONTRACT GAP.

## 5. Windows host: module files exist; activation is unresolved

Current main root settings do not include windows-host. The module directory and source/test files exist.

Main windows-host/build.gradle.kts blob 8d06490540419359deef6d5631014aaa0736575d depends on desktop-bridge only. The Windows activation and HUNTERS registration branch variant uses blob 8bc35f49bb36539097db2b272181eef71ea5ba57, adding shared-core as a dependency. Another registration branch build file blob 13b72652943251c054b0dde64b71105c69b296b0 also adds shared-core and specifies JVM toolchain 21.

Main windows-host/src/main/kotlin/dev/aurakai/windows/Main.kt is a Swing desktop presentation entrypoint. UI remains outside the current functional consolidation scope. The separate desktop-bridge/WindowsRuntimeAdapter.kt blob 6f2f94d96b25a9733af978a49ae6d3af4d8019f4 detects host OS and returns a RuntimeDescriptor; it is a thin platform descriptor adapter, not proof of a complete Windows runtime.

Branches:
- build/activate-windows-host: includes windows-host, excludes HUNTERS module/workflow.
- fix/register-existing-windows-host-project-2026-12-18: includes windows-host and hunters-contracts; adds shared-core dependency to Windows host.
- alpha/unification-integration-2026-12-28: includes windows-host and homunculus-boundary, but not HUNTERS.

Do not select a whole settings file from one branch. Reconcile module inclusion independently from dependency direction, toolchain requirements, workflow coverage, and UI exclusion.

## 6. HUNTERS workflow/module mismatch on current main

Current main tree contains .github/workflows/hunters-contracts.yml, blob d2d27bbb3c480e5887b6922bb4975418734fb269, but root settings.gradle.kts does not include hunters-contracts, and the current main recursive tree has no hunters-contracts/ module directory.

The workflow invokes ./gradlew :hunters-contracts:test. Therefore the workflow and build graph are currently inconsistent on main if that job is triggered. This is a static configuration finding; no workflow was run.

The fix/register-existing-windows-host-project-2026-12-18 branch settings blob 1e882dbd1a72225f7653649226c7261b0ee4e063 includes both windows-host and hunters-contracts. Its HUNTERS workflow blob 3f31cd6ea705598c5248a91729137a73bf44a579 uses Java 26 and actions v7; current main workflow uses Java 27 and actions v8. The build/activate-windows-host branch removes the HUNTERS workflow while not including the HUNTERS module. The branch conflict is therefore both module-registration and CI-version/history conflict.

## 7. Ragnarok continuity branch

Branch docs/continuity/ragnarok-totality-recovery-2026-12-27 is 6 commits ahead / 73 behind main at comparison. It adds docs/continuity/SESSION_2026-12-27_RAGNAROK_TO_CURRENT_TOTALITY_RECOVERY.md, blob 6daa1dbd71c64243dd7612202d829f45bb793036 (332 additions), and updates build/documentation continuity indexes.

The document explicitly labels itself a structured prior-conversation reconstruction, not a verbatim transcript, and notes missing raw material remains missing. It records older naming/topology readings, a PR #162 historical state, and prior CI claims pinned to a different main SHA. Those values must not be treated as current live state. Preserve the record as historical continuity evidence; reconcile claims against exact source revisions and current owner direction. It contains terminology the user has since asked not to use; retain literal source text in archival evidence but do not adopt that framing in new outputs.

## 8. Branch ancestry findings

- fix/register-existing-windows-host-project-2026-12-18: 11 ahead / 422 behind main; HUNTERS module, workflow, settings, and Windows dependency delta.
- build/activate-windows-host: 4 ahead / 30 behind; activates Windows host but removes HUNTERS workflow and does not include HUNTERS module.
- docs/continuity/ragnarok-totality-recovery-2026-12-27: 6 ahead / 73 behind; new continuity record.
- docs/persona-loadout-lineage-001: 0 ahead / 867 behind; no unique commit delta.
- docs/persona-loadout-lineage-iha-001: 0 ahead / 674 behind; no unique commit delta.
- architecture/move-json-ingress-out-of-kernel-core-2026-12-17: 0 ahead / 418 behind; no unique commit delta.
- feature/constitutional-kernel-substrate-1208110276785107270: 0 ahead / 882 behind; no unique commit delta.
- architecture/unified-organism-kernel-boundary: 0 ahead / 443 behind; no unique commit delta.
- fix/pr45-inherited-kernel-compile: 3 ahead / 697 behind; adds kernel validation workflow.
- fix/pr34-language-only-ci-restore-kernel-tests-2026-12-10: 14 ahead / 799 behind; adds kernel workflow and modifies language workflow.

Ancestry equality/zero-ahead means no unique commits relative to main; it does not by itself prove every historical file is semantically represented or that the branch can be deleted.

## 9. Next actions

1. Inspect complete Materia source lineage in legacy recovery and any branch tree, especially MateriaBladeEngine, typed socket/link models, MateriaStasis engine and tests.
2. Trace OsyncPantheonLoadouts consumers and distinguish roster contracts from physical equipment/loadout mechanics.
3. Inspect Homunculus module consumers, tests and dependencies; map the alpha branch egress change and determine whether a first-class authorized payload can be enforced.
4. Reconcile HUNTERS module inclusion and workflow with current main; check exact action-run history only as supporting evidence.
5. Inspect full Windows host adapter/shared-core contracts, keeping Swing UI out of functional transfer.
6. Continue branch sweep for memory/identity, kernel/evidence, security, and remaining architecture docs.

## 10. Evidence limits

All findings are static repository tree/file/commit inspection. No builds, tests, scripts, runtime operations, device operations, merges, cherry-picks, rebases, source edits, deletions, or renames were performed. Branch ahead/behind values are commit graph facts only. Tests present in source are not reported as passing.

Preserve conceptual, architectural, and implementation lineages separately. HOLD / UNSEALED; authority effect NONE.


---

## Addendum — live reinspection after the original Pass 15 snapshot (2026-12-30)

This addendum preserves the original Pass 15 record and updates its observations against the newer live main tip. It does not rewrite the historical snapshot above.

### A. Refreshed main revision

- Live `main` HEAD: `307e2ea344322604aa6a597c859a933120ed53af`
- Commit message: `docs: classify superseded validator and CI branch families pass 24`
- Parent: `e0613e882aace7d0408d858c4929f4069676d016`
- Recursive tree: `af18d6b71be79c56f99abd139b6cfc5cbc8967e0`
- Tree entries: 451; not truncated.

The main build graph remains five modules: kernel-core, language-core, shared-core, desktop-bridge and tools/mt-reg-validator. `homunculus-boundary` and `windows-host` remain present in the tree but absent from root settings. The HUNTERS workflow file is present, but the `hunters-contracts` module directory and root project inclusion are absent. The workflow's `:hunters-contracts:test` task therefore remains statically inconsistent with the current root build graph if triggered.

### B. Revalidated egress handoff defect

Current-main blobs re-read:
- `PrivacyAndEgress.kt`: `92571b1f350b3c9a886d1e3abace09fdccf7286e`
- `LocalFallbackCoordinator.kt`: `62a7d942756413c58ebc54f215e5662dc5f07627`

The current-main coordinator still calls the executor with the original request/context after the egress filter has produced a cleared `AuthorizedDispatchPayload`. The alpha-unification branch implementation remains blob `f89f8b0bf1d2ad487d0d957051a09e8b3b9d6652` and copies the reviewed goal/snippet/classification and destination before dispatch. Current main has not incorporated that correction at the inspected tip.

Additional boundary observation: `MinimizedContext` is a caller-provided declaration that local minimization/redaction has already occurred; this boundary does not itself transform `RawObservation` into a minimized context. The test suite exercises egress filtering and fallback behavior, but the reviewed tests do not assert the exact request/context observed by an external executor after egress review.

Disposition: HIGH-PRIORITY IMPLEMENTATION DEFECT ON MAIN; alpha branch contains a PARTIAL SOURCE-LEVEL CORRECTION. The typed immutable `AuthorizedDispatchPayload` is still not the executor's parameter type, so exact payload binding remains incomplete.

### C. Materia implementation status refined

Current main includes:
- `docs/KINETIC_SYMBIOTIC_INTELLIGENCE_MATERIA_SPEC.md`, blob `d4bbbe08e169d196ced1d60dfe52ad3c9f47dc56`: design proposal only.
- `docs/MATERIA_BLADE_V0_2_CONFORMANCE_CHECKPOINT.md`, blob `2f368611ec0f13c47bfe30a2f51d573b1a4cea18`: design accepted, implementation unverified, tests not run.
- `language-core/src/main/kotlin/dev/aurakai/language/OsyncPantheonLoadouts.kt`, blob `ed1b01ae00780219895b4ea63cce3a5b3f38cd4e`: actual Kotlin roster/loadout contract registry, not the physical socket/slot engine.
- `docs/lineage/PERSONA_AND_LOADOUT_LINEAGE.md`, blob `473864ef18931d9c00824c00cf5f82b1b7e54bac`: historical/design lineage; variants preserved.

A recursive main-tree scan found no source path for MateriaBladeEngine, MateriaStasisEngine, or MateriaSlotSpec; code search on main for these symbols returned no results. This is scoped to current main, not a project-wide absence claim. Keep the distinct physical socket/equipment count models unresolved.

### D. Raven implementation status refined

Current-main code search for `RavenObservationMessage` returned no result, and the recursive main tree contains no Raven/Corvid source implementation path. The recovered Raven material remains a design/recovery record, not proof of a working producer → transport → durable store → retrieval → consumer pipeline. The independent-corroboration rule remains: recall by another agent does not create a new independent source for the original observation.

### E. Branch comparisons refreshed against main 307e2ea

| Branch | Ahead | Behind | Current delta / disposition |
|---|---:|---:|---|
| `alpha/unification-integration-2026-12-28` | 149 | 92 | Still major source candidate; includes egress handoff correction, kernel coordinator/evidence, receipt filtering, Pulse, ingress and HTTP changes, plus recovery docs. |
| `feat/hunters-provider-capability-contracts-001-2026-12-14` | 24 | 747 | Adds isolated HUNTERS module and tests. |
| `fix/hunters-contracts-module-integration-2026-12-19` | 10 | 441 | Adds HUNTERS module/tests and settings/workflow integration; also alters windows-host build. |
| `build/activate-windows-host` | 4 | 51 | Windows-host build/settings/CI changes; removes HUNTERS workflow and does not include HUNTERS module. |
| `docs/recovery/materia-raven-repair-delta-2026-12-27` | 2 | 92 | Documentation-only Materia/Raven recovery delta and index update. |
| `docs/continuity/ragnarok-totality-recovery-2026-12-27` | 6 | 92 | Historical continuity reconstruction and index/log updates. |
| `feat/rune-metadata-dimensions-001-2026-12-29` | 19 | 92 | Rune classification and structural graph additions plus modifications to RuneCompositionGraph and tests. |

Counts are commit-graph facts, not readiness assessments. The refreshed comparison continues to show real workflow conflict between HUNTERS and Windows activation branches. Do not merge whole settings/workflow files by branch name.

### F. Next actions

1. Search all branch snapshots and the legacy recovery index for actual Materia engine declarations, state persistence, lifecycle, migrations and conformance tests.
2. Trace Raven/Corvid observation creation, message transport, durable storage, retrieval and consumer call sites across branch snapshots and legacy evidence.
3. Review all Homunculus boundary tests and compare alpha's corrected dispatch context with a future first-class typed-payload boundary.
4. Reconcile HUNTERS, Windows-host and Homunculus build inclusion independently; preserve UI exclusion.
5. Continue source-level branch sweep and record exact branch/ref/blob identifiers before any transfer recommendation.

### G. Evidence limits

All addendum work is static GitHub API/tree/file/search inspection. No build, test, script, runtime or device operation was executed. No source or candidate branch was changed. The only repository mutation is this documentation addendum. Status remains HOLD / UNSEALED; authority effect NONE.


## Addendum 2 — pull-request lineage and verification scope

### H. Materia / Armory / OSync gate PR #12

PR #12, `Add Skill-Core + Armory + OSync Crucible JVM gate scripts`, is merged to `main` (merge commit `cb839b0573e67a8e2c00854d82e28e5372b06ea5`). Its 25 changed files include:
- Bash and PowerShell Crucible gate scripts;
- gate workflow and verifier regression tests;
- Materia Blade v0.2 design/conformance checkpoint;
- Rune identity, Rune AST, composition graph source and tests;
- architecture and language design documents.

It does **not** add a MateriaBladeEngine, MateriaStasis engine, Armory socket implementation, or the eight target conformance test classes. The PR description's exact-head CI evidence is explicit: the run executed `:kernel-core:test`, `:language-core:test`, and `:desktop-bridge:test` (100 tests total), and did not execute the eight Skill-Core / Materia Blade / OSync filters because their source module and test locations remained unreconciled.

Disposition: the gate and language/rune source additions are real merged artifacts; they are not evidence that the Materia/Armory/OSync engines passed their intended conformance tests. Preserve this as a verified scope limitation, not as a failed test result.

PR link: https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/pull/12

### I. Windows and HUNTERS pull requests merged into intermediate branches, not directly into main

- PR #118, `build: register existing Windows host Gradle project`, merged to base branch `ci/validator-java26-daemon-java25-toolchain-2026-12-17`, merge commit `21c3f1f303c81c6de9f62045acb4756ea148deb8`. It did not target `main`.
- PR #126, `fix(hunters): restore verified contracts module to Windows integration`, merged to base branch `fix/register-existing-windows-host-project-2026-12-18`, merge commit `d2976855ac36ed3d174042ece209dc90814ef4d3`. It did not target `main`.
- PR #170, `Unify dispatch, ingress, and replay boundaries`, remains OPEN / DRAFT, with head `alpha/unification-integration-2026-12-28` at `c24827faffbc7081cfe93ef38de1d590a541f3e8`, targeting `alpha/totality-recovery-2026-12-27` at `20302bd83bdb3fd9e017d604f6b1241f856284c1`, not `main`. It changes 31 files (+1,930 / -209).

This resolves the apparent contradiction between the PR history and current main settings: the Windows/HUNTERS integration work was merged into intermediate branch lineages, while the inspected default main still excludes `windows-host`, `homunculus-boundary`, and `hunters-contracts` from the root Gradle project graph.

PR #170 contains the alpha unification source corrections already documented above, plus a large kernel assembly tranche. Its body reports a mixture of successful, failed and in-progress exact-head workflow runs across successive commits; the latest checkpoint-only commit had no associated workflow run at the time reported. The PR remains draft and unmerged. Its own open-items list still identifies missing host-side token validation/consumption, concrete operation/destination binding, live snapshot revalidation, durable cross-process replay protection, production thermal telemetry, and end-to-end independently verified outcome receipts.

Links:
- PR #118: https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/pull/118
- PR #126: https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/pull/126
- PR #170: https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/pull/170

### J. Current conclusion

Do not describe Windows/HUNTERS module registration as having been merged into default main. Do not describe the Materia/Armory/OSync gate run as validating those engines. The evidence supports:
- merged language/rune implementation and test work on main;
- a merged, fail-closed test-evidence gate whose target filter locations were not yet reconciled;
- design-level Materia/Armory contracts without established engine implementation;
- Windows/HUNTERS integration on intermediate branch histories, not the inspected main build graph;
- a draft alpha unification branch with substantial kernel and boundary corrections, still not integrated into main.

# Reported Implementation & Test Evidence Ledger

**Date:** 2026-12-19  
**Classification:** REPORTED / SOURCE-ATTRIBUTED / REPRODUCTION PENDING  
**Posture:** HOLD / UNSEALED · `authority_effect = NONE`

## Purpose

This ledger separates test and implementation claims from independently retrieved repository state. Counts from different projects, branches, revisions, test scopes and environments must never be added together or presented as one system-wide pass.

A “reported” result is not independently verified merely because it appears in a prior conversation, a model-generated recap, a README or a source note. Each claim needs its exact repository, branch, commit, command, workflow, environment, logs and artifact before it can be promoted to reproducible evidence.

## 1. Reported snapshots

| Reported result | Source/revision context | What it may support | What remains unverified |
|---|---|---|---|
| `42/42` tests across 11 suites; `gradle :app:assembleDebug :app:testDebugUnitTest --rerun` reported successful in ~17 seconds | December 15 pasted-text archive; Operation-001 / Phase 2 Governed Execution Framework; exact repository/branch/commit not yet mapped | A reported local build and scoped unit-test run for that snapshot | Repository identity, commit SHA, Gradle/JDK/Android versions, complete console output, APK hash, test report XML, and independent reproduction |
| `121/121` Robolectric/unit tests | December 3 architecture/session archive; HUNTRESS Android operational-host snapshot; exact revision not yet mapped | Reported Android-host test scope | Device/emulator distinction, exact test task, branch/commit, reports, test exclusions and independent reproduction |
| `19/19` `:kernel-core` tests | Legacy aRaGenesis / kernel-core recovery notes; exact commit must be mapped | Reported pure Kotlin kernel test snapshot | Exact source revision, task command, JVM version, logs, fixture coverage and independent reproduction |
| `20/20` `:ugia-engine` tests | December 3 archive; exact revision not yet mapped | Reported language-engine test snapshot | Exact source revision, task command, JVM version, test reports and independent reproduction |
| `146/146` receipts / conformance outcomes | December 3 archive; meaning of “receipt” and exact scope require source inspection | Reported receipt/conformance inventory | Whether these are test cases, persisted receipts, rows, or another unit; exact source and validation |
| `91/91` tests across 13 suites | Historical PR #7 / November 9 report in prior project notes | Reported scoped suite result | Repository and commit identity, workflow URL, exact test matrix and reproduction |
| `37` module tests | aRaGenesis / PR #5 revision report | Reported module-test scope | Exact commit, task, report, and whether all modules were included |
| `45` Python provenance fixtures; `63` SvelteKit/Vitest tests; `kernel-core jvmTest` | Project-Leviathan greenfield PR #2 report, commit `b909daf`, workflow run `49461143561` | Reported cross-runtime CI scope | Live workflow artifact, full test logs, exact SHA and current reproducibility; keep each runtime result separate |
| `18/18` lattice/counterpart tests | UGIA-001 / DEC-001 report | Reported bounded lattice test scope | Exact code, test runner, commit and codepoint fixtures |
| `19/19` `CLOCK_GEAR_PERM_V0_1` sandbox tests | aRaGenesis legacy baseline notes | Reported sandbox-specific permutation test scope | Exact branch, source hash, environment, logs and relationship to the separate 19/19 kernel test report |

## 2. Independently observed repository evidence

### ReGenesis-LDO — default branch Alpha

At `11c9279186c0e46503b027d2abe39068117a477a`:
- Push workflow `25456286867` failed at Build Debug APK; vulnerability and release jobs were skipped.
- Push workflow `25456286871` failed at Build Debug APK.
- The inspected `app/build.gradle.kts` disables test compilation tasks.
- GitHub API job-log retrieval returned HTTP 410, so the failure cause is unknown.

This is stronger than an unscoped narrative claim because it identifies the exact repository, branch, commit and workflow runs. It is still a limited observation and does not establish that all branches or older builds fail.

See `docs/continuity/LEGACY_REPOSITORY_SURVEY_2026-12-19.md`.

### AURAMFRAME-Leviathan — PR #89

Prior source notes report that PR #89 failed CI in `kernel-core` and `language-core`. Treat as a reported historical failure until the current PR and workflow records are re-read and captured with exact job evidence. Do not merge its failure with the ReGenesis-LDO default-branch failures.

## 3. Thermal / containment claims

Prior source notes describe 39°C throttled meditation, 42.0°C application-level Sovereign State Freeze, and 45.0°C kernel-level Hard Ceiling Freeze. These are policy/design thresholds, not proof of calibrated physical thermal sensing or tested host protection. The 42°C-to-45°C adapter, evidence binding and kernel-minted admission token remain open HOLD-05 work.

## 4. Required evidence packet for every promoted test claim

For each claim, capture:
1. Repository full name and visibility.
2. Branch and full commit SHA.
3. Exact command / workflow file / run ID / job ID.
4. Runtime and environment versions (JDK, Kotlin, Gradle, Android SDK, Python, Node, OS, emulator/device).
5. Full test summary and raw report artifacts.
6. Exclusions, disabled tasks, skipped tests and known flakes.
7. Build artifact path, SHA-256 and reproducibility.
8. Whether it was a local run, hosted CI, emulator, physical device, sandbox, or static inspection.
9. Independent rerun result and date.
10. What the test actually proves—and what it does not.

## 5. Brag-book publication rule

Use careful language:
- “The repository contains…” for source-tree observations.
- “The author reports…” for unverified historical test counts.
- “The workflow recorded…” for observed CI results.
- “Reproduced at commit …” only after a repeatable run with retained artifacts.
- “Runtime-verified on device …” only with device, build, test and result evidence.

Do not say “all tests pass,” “production-ready,” “fully autonomous,” “secure,” “conscious,” or “certified” on the basis of the reported counts above.

The purpose is not to diminish the work. It is to make the strongest true version of it defensible.

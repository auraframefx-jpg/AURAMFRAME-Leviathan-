# MT-REG-VALIDATOR-001 — DEC-001 Array Guard Follow-up

**Date:** 2026-12-06  
**Status:** DRAFT / CI IN PROGRESS / HOLD  
**Related:** PR #30, PR #31, PR #39

## Exact branch state

- PR #30 head: `d60b42bc590e18a6f7be278ab24a98fbbd2bd326`
- PR #31 head: `0984a5c06917923b2541077e4174fba716abc0cb`
- PR #39 base is exactly PR #31 head above.
- PR #39 head after focused fix: `9809121db09f5606adc7e3cc9e3356a3048ad79e`
- PR #39 generated merge context: `dd60560eb522110d7db5f0090f5e7a7536411981` at initial run creation; re-fetch PR metadata before binding later evidence.
- PR #39 workflow run: `47703301953`, MetaRunisticGlyphography Validator, pending/in progress at handoff.

## Reconciliation finding

PR #31's current `RegistryValidator.kt` silently skipped DEC-001 validation when `unicode_case_guards_dec_001` was missing, null, or a non-array. The same validator blob was present in PR #30 and PR #31. PR #31 did not contain tests for the missing-array case.

PR #30 and PR #31 histories are diverged: 11 commits ahead / 8 behind from merge base `2e58bb76b61658c846c65e035ef832e0dd55a3f4`. Do not mechanically retarget or merge the stack.

## Focused repair in PR #39

- Emits deterministic ERROR `UNICODE-GUARD-ARRAY-001` for missing, null, or wrong-type DEC-001 collection.
- Reports the exact JSON-pointer-like source path and observed state.
- Adds tests for all three states.
- Leaves source YAML untouched.
- Keeps every finding's authority effect at `NONE`.

The PR is deliberately stacked on #31 rather than rewriting #30/#31 history.

## CI / evidence status

Run `47703301953` was observed for PR #39's head `9809121db09f5606adc7e3cc9e3356a3048ad79e`. At last inspection, job `146252119534` was still executing the Gradle validator tests; JUnit artifact generation/upload had not begun. No pass/fail or test total is claimed until the run completes and its logs/JUnit artifact are reconciled.

## Existing language-core slices

- PR #35 immutable Unicode source snapshot: successful Language Core Conformance run `47680310381` for head `bb939d2a979c00e446d23609d3404862942e39b2`.
- PR #36 RR-001 source index/reconciliation: successful run `47681064691` for head `b3545593d5a17cd0d9e55d3f48b8924e6af8ce7e`.
- PR #37 historical source import: successful run `47687473571` for head `4474f7bcd63cc9ffe251589bf2289be45975a8bd`; its source accounting and provenance remain non-authoritative. The recorded 39-test / zero-failure reconciliation and artifact digest were posted on PR #37; the workflow ran in generated PR merge context, not detached head context.
- PR #34 ordered composition graph: successful Language Core Conformance run `47671664521` for head `0434d337c869b20819390f8f1d3681a2e220f1ae`. Review source and tests separately; graph edges encode order only and do not supply semantic interpretation or geometry.

## Crucible baseline / remediation separation

- PR #12 head `ebabf9251e4e7f508058cff4e86e4dea676db474`, run `46770678159`: successful historical baseline, 100 tests / zero failures, artifact ZIP SHA-256 `8184cd3ec535ff22b1e65661d59ae0f486a619dd5502e7cf40681c248917d15b`.
- PR #13 head `0eb04e9c2a304170671e370f3fa36925439c1671`, run `46501331208`: successful exact-head association, 100 tests / zero failures, artifact ZIP SHA-256 `2399764b5d243e48e4648962ec95cad670b9f2d2c89c250532e452ff1309f81a`. This evidence was already delivered; do not repeat it as a new alert. Existing contract review concerns remain open.
- PR #14 documentation-only head `1095f04055529fb3fd7b600c830f1a4f692a3b5d`, run `46490470277`: inherited merge-context compile failure in `CognitiveBrainRuntime.kt` (`merkleRoot`, reassignment of val, unresolved `inc`); Gradle exit 1, zero tests. Do not attribute the compile failure to PR #14's docs.

`:app:testDebugUnitTest` is not configured in the inspected main Gradle project. Current settings register `:kernel-core`, `:language-core`, `:desktop-bridge`, and `:tools:mt-reg-validator` on the PR #31 branch. No app test result is claimed.

## Governance

All PRs remain drafts. No merges, canonical receipts, stage promotions, seals, or architectural ratification. Preserve source discrepancies, exact Unicode identity, malformed input, unresolved states and provenance. DATA ≠ AUTHORITY; EVIDENCE ≠ INTERPRETATION; VERIFICATION ≠ EXECUTION.

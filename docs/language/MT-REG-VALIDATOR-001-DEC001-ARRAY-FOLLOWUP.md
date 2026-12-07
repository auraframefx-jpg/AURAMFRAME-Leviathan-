# MT-REG-VALIDATOR-001 — DEC-001 Array Guard Follow-up

**Date:** 2026-12-06  
**Status:** DRAFT / CI SUCCESS FOR EXACT PR HEAD AND GENERATED MERGE CONTEXT / GOVERNANCE HOLD  
**Related:** PR #30, PR #31, PR #39

## Exact branch state

- PR #30 head: `d60b42bc590e18a6f7be278ab24a98fbbd2bd326`
- PR #31 head: `0984a5c06917923b2541077e4174fba716abc0cb`
- PR #39 base is exactly PR #31 head above.
- PR #39 code-bearing head tested by run `47712046116`: `d1561f8df0298ad277a5421e45075ca79115408a`
- Subsequent PR #39 head updates after the tested code commit are evidence-only edits to this Markdown handoff and PR metadata; fetch the live head before making any new exact-head claim.
- PR #39 generated merge context tested by CI: `84547ee45424b7a0e20cd17670ee3d558b52fc68` (merge of the exact PR head above into PR #31 base `0984a5c06917923b2541077e4174fba716abc0cb`).
- Run `47712046116`, MetaRunisticGlyphography Validator, completed SUCCESS; job `146279755451`.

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

Run `47712046116` is associated with exact PR head `d1561f8df0298ad277a5421e45075ca79115408a`; its checkout log records generated merge commit `84547ee45424b7a0e20cd17670ee3d558b52fc68`. Job `146279755451` completed successfully on Java 21 / Gradle 8.8. The Gradle log records `BUILD SUCCESSFUL` and 4 actionable tasks executed; it does not emit a separate aggregate test count. JUnit XML reports 13 tests, 0 failures, 0 errors, 0 skipped. Thus the XML test count is the available test total; do not invent a Gradle-vs-JUnit numerical comparison where Gradle printed none.

Artifact `mt-reg-validator-junit-47712046116-1`, ID `16014250516`, contains one JUnit XML and `junit-sha256.txt`. ZIP SHA-256 `ef1fbab8fc7241925b13c42cd354da978de7468419ba6055cd9793cd4f4bc9da` matches GitHub artifact metadata and the raw upload log. XML SHA-256 `d3857bac9b19016829fa66af87b82f9b0583a68e69bb50fcdc709504bccd5fd6` matches the embedded manifest and independently computed extracted-file hash.

The previous failure `47703457480` remains preserved: its null test fixture encoded literal backslash+n, so the parser correctly read a STRING. The correction changed only the test fixture to include an actual newline. The validator code/test commit `d1561f8df0298ad277a5421e45075ca79115408a` has 13/13 passing in the generated merge context. A later evidence-only commit `5d0596da631b237c4111088ec572a7fbb8c5be8b` updates this handoff Markdown only; run `47712046116` did not execute that later PR head. This is not a detached-head run and does not validate a future code change.

## Existing language-core slices

- PR #35 immutable Unicode source snapshot: successful Language Core Conformance run `47680310381` for head `bb939d2a979c00e446d23609d3404862942e39b2`.
- PR #36 RR-001 source index/reconciliation: successful run `47681064691` for head `b3545593d5a17cd0d9e55d3f48b8924e6af8ce7e`.
- PR #37 historical source import: successful run `47687473571` for head `4474f7bcd63cc9ffe251589bf2289be45975a8bd`; its source accounting and provenance remain non-authoritative. The recorded 39-test / zero-failure reconciliation and artifact digest were posted on PR #37; the workflow ran in generated PR merge context, not detached head context.
- PR #34 ordered composition graph: successful Language Core Conformance run `47671664521` for head `0434d337c869b20819390f8f1d3681a2e220f1ae`. Review source and tests separately; graph edges encode order only and do not supply semantic interpretation or geometry.

## Crucible baseline / remediation separation

- PR #12 head `ebabf9251e4e7f508058cff4e86e4dea676db474`, run `46770678159`: successful historical baseline, 100 tests / zero failures, artifact ZIP SHA-256 `8184cd3ec535ff22b1e65661d59ae0f486a619dd5502e7cf40681c248917d15b`.
- PR #13 head `0eb04e9c2a304170671e370f3fa36925439c1671`, run `46501331208`: successful exact-head association, 100 tests / zero failures, artifact ZIP SHA-256 `2399764b5d243e48e4648962ec95cad670b9f2d2c89c250532e452ff1309f81a`. This evidence was already delivered; do not repeat it as a new alert. Existing contract review concerns remain open.
- PR #14 documentation-only head `1095f04055529fb3fd7b600c830f1a4f692a3b5d`, run `46490470277`: inherited merge-context compile failure in `CognitiveBrainRuntime.kt` (`merkleRoot`, reassignment of val, unresolved `inc`); Gradle exit 1, zero tests. Do not attribute the compile failure to PR #14's docs.

`:app:testDebugUnitTest` is not configured in the inspected main Gradle project. Current `main` settings register only `:kernel-core`, `:language-core`, and `:desktop-bridge`; PR #31 adds `:tools:mt-reg-validator`. Neither inspected settings snapshot registers an `:app` project or `:app:testDebugUnitTest`. No app test result is claimed.

## Governance

All PRs remain drafts. No merges, canonical receipts, stage promotions, seals, or architectural ratification. Preserve source discrepancies, exact Unicode identity, malformed input, unresolved states and provenance. DATA ≠ AUTHORITY; EVIDENCE ≠ INTERPRETATION; VERIFICATION ≠ EXECUTION.


## Subsequent exact-head CI — 2026-12-06 23:06 UTC

A later workflow run now validates the then-current PR #39 head, including the evidence-only handoff updates described above:

- PR #39 head SHA: `a47dfa0f02db061a1c33f47ebf36f200a7458bc8`
- Workflow run: `47714048927` — completed SUCCESS.
- Job: `146286174487`, Kotlin registry validator contract tests.
- Gradle: `BUILD SUCCESSFUL in 1m 5s`; 4 actionable tasks executed.
- JUnit: `RegistryValidatorContractTest`, 13 tests, 0 failures, 0 errors, 0 skipped.
- Artifact ID: `16013768752`, `mt-reg-validator-junit-47714048927-1`.
- Artifact ZIP SHA-256: `5371f88b338784786782c4fe87302d380deb66186543de0598f5852f00c9ecc5`, matching GitHub artifact metadata and the raw upload log.
- Embedded JUnit SHA-256 manifest: `3890ab7213fe5bab3b2abda5f36fa3d6fb5df78a8556bd353c108650a06db0c6`; independently computed extracted XML hash matches.

This run is a newer exact PR-head validation than `47712046116`. The 13-test count comes from the JUnit XML; Gradle's console summary reports successful task completion but does not independently print a test total. No numeric Gradle/JUnit discrepancy is inferred.

Raw job log and artifact ZIP were retrieved. ZIP digest, manifest entry and extracted XML hash were independently checked. This is focused validator contract evidence, not whole-repository conformance or architectural approval.

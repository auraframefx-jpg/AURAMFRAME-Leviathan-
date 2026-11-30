# Crucible Run 001 — Failure Receipt & Compile Remediation

**Run:** GitHub Actions `Crucible JVM Gate`, run 46454290886, attempt 1  
**Commit tested:** `a0098626e436dca6083c2b4223ee44f8eab01432`  
**Outcome:** FAIL / HOLD — compilation stopped before test discovery  
**Evidence artifact:** `crucible-evidence-46454290886-1` (contains raw gate log and SHA-256 manifest)

## Observed failure

The gate executed:

```
./gradlew :kernel-core:test :language-core:test :desktop-bridge:test --rerun-tasks --console=plain
```

Gradle failed during `:kernel-core:compileKotlin` with:

1. `CognitiveBrainRuntime.kt:206:55` — unresolved reference `merkleRoot` on `RawVisualPayload`.
2. `CognitiveBrainRuntime.kt:229:13` — reassignment of `val`.
3. `CognitiveBrainRuntime.kt:229:33` — unresolved `inc` operator for increment.

No JUnit XML was produced for any module. Total discovered tests: 0. This is a build failure, not a test failure and not a pass.

## Source correction

On branch `fix/crucible-kotlin-compile`:

- Quarantine now references the existing `payload.payloadDigest.value` property.
- Atomic counter mutation now uses `AtomicLong.incrementAndGet()`.
- `recordVerifiedInsight` shares the `processedReceiptIds` idempotency guard, preventing duplicate receipt counting through the direct-record path.

These are code changes awaiting CI re-execution. No validation result is claimed yet.

## Follow-up

Re-run the fail-closed gate. If compilation advances, reconcile per-module JUnit XML with Gradle exit status, then address the next failure in order. Do not generate/promote a PRACTICED evidence receipt until a clean run and retained evidence are reviewed.


## Repeat observation — Run 46490470277

**Trigger/head:** Workflow run 3 was associated with branch `docs/dark-aura-historical-receipt`, head `1095f04055529fb3fd7b600c830f1a4f692a3b5d`. It did **not** test the remediation branch `fix/crucible-kotlin-compile` (head `de0ee0f03a5f96e296f559396f0aabbfbffa709d`).

The run repeated the same three `CognitiveBrainRuntime.kt` compile diagnostics at lines 206 and 229, failed `:kernel-core:compileKotlin`, and returned Gradle exit code 1. The verifier reported missing JUnit XML for all three modules and totals `tests=0 failures=0 errors=0 skipped=0`; disposition remains **FAIL / HOLD**, not a test failure and not a pass.

Artifact: `crucible-evidence-46490470277-1` (raw gate log and SHA-256 manifest; no XML reports). This is repeat evidence against the unremediated base/merge context, **not evidence that PR #13's corrections failed**. PR #13 still has no observed CI run/status. Workflow trigger coverage was amended in PR #12 to include stacked PRs targeting `feature/skill-core-crucible-gate` and documentation changes, so a future run can validate the remediation branch when the workflow change is available in its base.

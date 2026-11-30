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

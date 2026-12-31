# Functional Integration Changes — 2026-12-28

**Working branch:** `alpha/unification-integration-2026-12-28`  
**Base branch:** `alpha/totality-recovery-2026-12-27`  
**Scope:** source-level integration and hardening; backend and host boundary only.  
**Status:** KERNEL EVALUATION/ADMISSION COORDINATION PASSED BOTH CONFIGURED TOOLCHAINS; AURA-PULSE TASK-STEP JOIN AND TOKEN-BINDING VALIDATOR ADDED; LATEST PULSE CI PENDING.

## Change summary

This pass makes targeted changes where the inspected code had a concrete broken handoff or unsafe normalization. It does not claim the entire architecture is unified.

### 1. External dispatch now receives the egress-reviewed payload

**File:** `homunculus-boundary/src/main/kotlin/dev/aurakai/homunculus/router/LocalFallbackCoordinator.kt`

Previously, external dispatch called the executor with the original `MinimizedContext` after the egress filter had returned an `AuthorizedDispatchPayload`. The egress review therefore did not control the actual executor input.

The dispatch path now:
- copies the cleared goal, cleared snippet, and approved classification into the executor context;
- uses the contract-approved destination in the executor request;
- retains the egress audit reference in result provenance;
- keeps local execution on the local context path.

A regression test was added to verify that a PUBLIC_GENERIC egress decision removes the snippet before the executor sees the context.

**Important remaining boundary:** the executor callback still accepts a `MinimizedContext`, not a first-class immutable `AuthorizedDispatchPayload`. The transformation prevents the previously observed raw-context handoff, but a future contract-level redesign should make the cleared payload type explicit and bind the executor's actual destination and payload digest into the execution receipt.

### 2. Desktop ingress rejects malformed values instead of silently downgrading them

**File:** `desktop-bridge/src/main/kotlin/dev/aurakai/desktop/bridge/KernelIngressDispatcher.kt`

Changes:
- unknown JSON fields are rejected;
- lenient JSON parsing is disabled;
- invalid epistemic levels, source types, and relationship hints now fail instead of falling back to permissive defaults;
- blank claim identifiers, claim text, and required evidence fields are rejected;
- response JSON is serialized through the configured serializer instead of string interpolation.

Regression tests cover unknown enum values, unknown fields, and blank claims.

### 3. Desktop HTTP ingress is bounded and returns non-sensitive errors

**File:** `desktop-bridge/src/main/kotlin/dev/aurakai/desktop/bridge/DesktopHttpServerBridge.kt`

Changes:
- request body is capped at 1 MiB, including chunked bodies;
- oversized bodies receive HTTP 413;
- non-JSON content receives HTTP 415;
- non-POST methods receive HTTP 405;
- exceptions are not reflected to callers;
- repeated start is rejected;
- the request executor is shut down when the bridge stops.

A regression test covers the oversized request path.

**Remaining security work:** loopback binding is not client authentication. Any local process that can reach the port may still attempt requests. Add an authenticated local IPC/session boundary before treating this transport as trusted.

### 4. Nonce generation and consumption were hardened

**Files:**
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/verification/Stage3Models.kt`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/verification/AtomicReceiptLedger.kt`

Changes:
- epoch nonce values now use 256 bits from `SecureRandom`, rather than hashing wall-clock time and `System.nanoTime()`;
- the ledger now checks the Boolean result of the shared nonce registry's atomic consume operation and refuses if another ledger instance already consumed it.

**Remaining limitation:** the receipt and nonce ledgers remain process-local. This change strengthens nonce quality and in-process cross-ledger collision/replay handling; it does not provide durable replay protection across process restarts or machines. A persistent atomic ledger provider and crash-consistent transaction boundary remain required.

### 5. Independent evidence now counts supporting groups only

**File:** `kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/CognitiveKernel.kt`

The independent-evidence flag previously counted every grouped representative, including contradictions and irrelevant items. It now counts distinct independence groups containing at least one `SUPPORTS` item. Contradiction remains separately represented by `hasIndependentContradiction`. The grouping logic also checks every item inside a group for contradiction, so choosing a highest-weight representative cannot erase a lower-weight conflicting observation.

Regression tests prove that one independent support plus one independent contradiction does not satisfy the independent-support requirement, and that a contradiction inside the same independence group is retained even when another item in that group has equal or greater weight.

### 6. Missing thermal telemetry now fails closed

**File:** `kernel-core/src/main/kotlin/dev/aurakai/kernel/brain/CognitiveBrainRuntime.kt`

The authoritative thermal monitor previously initialized and reset to a synthetic 35°C nominal reading. It now initializes to an explicit `SENSOR_UNAVAILABLE` state and refuses execution admission until an authoritative thermal update is received. Test fixtures that require nominal conditions now set 35°C explicitly after reset. A regression test verifies that unavailable telemetry denies admission.

This closes the synthetic-healthy-default defect. It does not yet establish a production hardware sensor adapter, telemetry freshness/expiry, or a trustworthy sensor attestation path. Those remain open.

### 7. Epoch advancement and nonce consumption share one synchronization boundary

**File:** `kernel-core/src/main/kotlin/dev/aurakai/kernel/brain/CognitiveBrainRuntime.kt`

The admission path previously checked whether a nonce belonged to the active epoch and consumed it later through a separate ledger call. An epoch transition could occur between those operations. The manager now serializes epoch advancement and the `consumeIfActive` check-and-consume operation on the same monitor. If the epoch has advanced before consumption, the receipt/nonce pair is not consumed and admission is denied as stale.

A regression test verifies that an epoch-1 nonce cannot be consumed after advancing to epoch 2. This closes the identified in-process validation/consumption race; durable cross-process epoch coordination remains unimplemented.

### 8. Only individually validated runtime receipts are persisted

**File:** `kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/VerificationGate.kt`

Previously, if any runtime receipt validated, the gate persisted every supplied runtime receipt, including invalid ones. The gate now filters the candidate receipt list through the validator and persists only the exact validated receipts. A mixed-validity regression test checks that the valid receipt is stored and the invalid receipt is not.

### 9. Task admission now respects pause and pending-step state

**File:** `kernel-core/src/main/kotlin/dev/aurakai/kernel/pulse/AuraPulseContracts.kt`

`AuraPulseGate.evaluateStepAdmission` previously ignored `PulseTaskContext.isPaused` and could admit a step that was not in the task's pending-step snapshot. It now refuses paused tasks and rejects step names absent from `pendingStepsReadOnly`, which is the defensive immutable snapshot rather than the caller-owned list.

The previous `executeAdmittedProposal(proposal, receipt)` method also allowed callers to obtain a kernel token without presenting task/step context. It has been replaced by `authorizeTaskStep(taskId, stepName, requiredLevel, proposal, receipt)`, which synchronizes task registration and admission, evaluates task pause/revocation/failure/pending-step/permission constraints, and only then invokes kernel admission. Successful results return a `PulseAuthorizedAction` carrying task ID, step, permission level, checkpoint digest, and the kernel token. Refused and confirmation-required outcomes remain distinct. Regression tests cover task-bound issuance, replay refusal, and a paused-task attempt that must not consume the nonce.

This is a task-bound kernel authorization result, not a host execution receipt or durable task-state implementation. The host adapter still needs to validate the returned wrapper/token and independently record the actual side effect.

### 10. Pre-runtime evidence promotion remains non-authoritative

**File:** `kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/VerificationGate.kt`

The gate previously returned `PersistenceDisposition.COMMIT` for any promotable L1-L3 candidate, despite the disposition definition reserving `COMMIT` for authorized live runtime authority at L4+. It now returns `HOLD_AS_L1` for promotable L1-L3 evidence and reserves `COMMIT` for L4+ candidates that satisfy their runtime/causal verification requirements. The epistemic decision and the persistence/authority disposition remain separate outputs.

Regression coverage checks both L1 evidence and an L3 executable candidate: each may receive an epistemic `PROMOTE` decision while remaining non-authoritative.

### 11. The boundary module is included in the root build

**File:** `settings.gradle.kts`

The existing `homunculus-boundary` module is now included in the root Gradle project so its contracts and regression tests can participate in normal root build/test tasks.

The Gradle CI workflow now includes the module in both toolchain passes, JUnit reconciliation, and report collection. Its branch filters now include the recovery/alpha workstream for subsequent CI runs.

The first integration head completed configured module tests and builds on both Temurin 27 and Temurin 25, including JUnit reconciliation and report hashing. All later source corrections described in this checkpoint require CI verification against the corresponding later source head.

## Architecture state after these changes

The current functional path is still split:

- evidence intake and evaluation through `DesktopKernelDispatcher` / `CognitiveKernel`;
- proposal verification and token issuance through `ExecutionAdmissionGate`;
- task permission evaluation through `AuraPulseGate`;
- capability authorization and egress review through the Homunculus boundary;
- host transport through the desktop HTTP adapter.

The code changes above close selected local gaps but do not yet establish one end-to-end path that carries a single immutable action envelope from observation through verification, admission, host dispatch, and independently verified outcome receipt.

The current desktop ingress dispatcher calls the evidence-oriented `CognitiveKernel`/`VerificationGate` pipeline and returns a `GateResult`; it does not invoke `ExecutionAdmissionGate` or carry an `AuthorizedActionToken` to a host executor. AURA-PULSE calls `ExecutionAdmissionGate.authorize` and returns a token, but the inspected path ends at token return rather than a host-side invocation/verification boundary. These are distinct observed pathways, not a unified end-to-end implementation.

## Remaining high-priority integration gates

1. Bind the kernel-issued `AuthorizedActionToken` to the actual host capability invocation; require token validation and one-time consumption at the host adapter.
2. Bind the admitted payload digest, destination, capability identity, snapshot identity, and task step into a single immutable dispatch record.
3. Add live snapshot revalidation immediately before host side effects; the current admission method still accepts proposal and receipt without a live source snapshot.
4. Replace process-local replay ledgers with a durable atomic store and define restart/crash semantics.
5. Add local IPC authentication and request rate/concurrency limits.
6. Separate evidence evaluation results from permission/admission and execution outcomes in the transport schema.
7. Add integration tests spanning evaluation → proposal → admission → dispatch → outcome receipt, including denial, revocation, replay, interruption, and restart cases.

## Verification record

- Source files were inspected from the working branch before each change.
- CI run `52384156098` completed successfully on commit `94bdf44dc6a27ae948dc0dc9ceccdb442b20b519`: configured module tests and builds passed on Temurin 27 and Temurin 25; JUnit reconciliation and report hashing also passed. This run predates all follow-on fixes in sections 5–10.
- CI run `52384781203` includes the independent-evidence and thermal fail-closed changes. All steps completed successfully on Temurin 27 and Temurin 25, including module tests, configured-module builds, JUnit reconciliation, report hashing, and artifact upload.
- CI run `52385086521` was queued for the epoch-transition and receipt-persistence source changes.
- CI run `52385253624` was queued for the AURA-PULSE task-state changes. The subsequent non-authoritative persistence correction was committed after that run was created and still requires a CI run against its source head.
- No local Gradle build or test execution was performed.
- No pull request has been merged and no default-branch source has been changed.

**Conclusion:** selected dispatch, ingress, evidence, thermal, epoch, receipt-persistence, task-state, and authority-separation defects have source corrections and regression tests in the working branch. The initial tranche is verified on both configured toolchains; the follow-on source changes remain pending their matching CI results. Host token binding, live snapshot revalidation, durable replay protection, authenticated IPC, and independently verified execution receipts remain open.


## Kernel assembly tranche — 2026-12-28

### 12. Evidence resolution is shared by the cognitive kernel

**Files:** `kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/EvidencePipeline.kt`, `CognitiveKernel.kt`.

`CognitiveKernel` now delegates relationship classification, independence resolution, source weighting, and provenance hashing to `EvidencePipeline`. The duplicate resolution logic was removed from `CognitiveKernel`. Both paths now compute the provenance hash from raw evidence content using SHA-256; a source identifier is no longer mislabeled as a content digest. A regression test checks content sensitivity and independence from caller-supplied IDs.

### 13. The two kernel evaluation paths now share one coordinator

**File:** `kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/KernelEvaluationCoordinator.kt`.

The coordinator receives the cognitive claim/evidence stream and the ASH/Hypothesis verification stream together. Before either evaluator runs, it requires an explicit one-to-one mapping from each raw evidence ID to an ASH observation and checks exact payload, original raw value, source identity, and timestamp agreement. The selected target hypothesis must exist exactly once and its statement must match the cognitive claim text.

The coordinator runs `CognitiveKernel`/`VerificationGate` and `VerificationEngine` against the same validated request, then returns both outcomes without merging their distinct receipt types. A target is eligible to reach the admission gate only when the claim gate returns `PROMOTE` with `COMMIT` at L4+, the target hypothesis is `VERIFIED`, and the verification receipt has no veto. L1-L3 promotion remains non-authoritative.

### 14. Kernel admission now follows the combined evaluation

`KernelEvaluationCoordinator.authorize(...)` builds a snapshot binding from the verified receipt, observation digests, and falsification trace digest, then calls `ExecutionAdmissionGate`. It returns a typed `Authorized`, `Denied`, or `Held` result. A replay test verifies that the same receipt cannot obtain a second authorization with a fresh proposal nonce. `SnapshotBinding` was changed from a data class with a caller-owned list property to a value object that defensively copies its observation digest collection; compatibility `copy` and destructuring methods are retained.

**Boundary still open:** this produces a kernel admission token, not a host invocation receipt. The token is not yet bound to a concrete host adapter, capability identity, destination, operation scope, or actual side-effect outcome. Live snapshot revalidation and durable replay protection also remain open.

### Verification update

- Commit `5d365e027ad66e2d3b45164ba0128fc17c30eba7`: Kotlin Gradle CI run `52390416192` completed successfully. It covers the shared evidence-resolution refactor and its content-digest regression test.
- Commit `4e52527c5ec193fc90fa38306dd2d922319ce845`: Kotlin Gradle CI run `52390782499` was in progress at the latest status check.
- Commit `1ea4f86193424a3aea17975b4687c1a19b4fc75c`: Kotlin Gradle CI run `52391039184` was in progress at the latest status check. It includes the combined coordinator, admission join, and immutable snapshot binding changes.
- No local Gradle build or test execution was performed. Do not treat authored tests or queued/in-progress CI as passing evidence.


## CI-discovered integration corrections — 2026-12-28

### 15. Explicit counter assessments now survive hypothesis snapshots

**File:** `kernel-core/src/main/kotlin/dev/aurakai/kernel/epistemic/Hypothesis.kt`.

The coordinator's defensive snapshot called `Hypothesis.copy()`. That exposed an existing merge-order defect: `Hypothesis.create()` combined ID-only counter references (materialized as `UNRESOLVED`) before explicit `CounterEvidence`, then deduplicated by ASH ID. A copied hypothesis could therefore lose a stronger explicit `CONTRADICTORY` assessment and degrade to `UNRESOLVED`. The merge order now gives explicit counter assessments precedence over ID-only placeholders. The coordinator regression test asserts the assessment survives a copy and that the combined verification path returns `VETOED`.

### 16. Windows host declares its shared runtime model dependency

**File:** `windows-host/build.gradle.kts`.

CI exposed that `windows-host` directly consumes `RuntimeDescriptor` through `WindowsRuntimeAdapter.describeHost()` but did not declare `shared-core` as a direct dependency. `implementation(project(":shared-core"))` is now declared alongside `desktop-bridge`. This is a module dependency correction; no desktop presentation code was changed.

### CI failure analysis and current verification state

- CI run `52390782499` failed. `kernel-core` compiled, but `KernelEvaluationCoordinatorTest` expected `VETOED` and received `UNRESOLVED`; the run also reported the missing `RuntimeDescriptor` class in `windows-host`.
- CI run `52391039184` failed on the same counter-assessment test and the `windows-host` missing dependency.
- CI run `52391205699` failed on the same pre-fix source state.
- Commit `040f67f39f4e50202a27e7c0f035155c950825fd` adds the direct `shared-core` dependency; CI run `52391379040` was in progress at the latest check.
- Commit `af1cec94d9be53b252789ba65d1564a8ace83ed4` corrects counter-assessment merge precedence and adds a copy-preservation assertion; CI run `52391772163` was in progress at the latest check.
- The failures are not being represented as passing verification. No local Gradle build or test execution was performed.


### Verification follow-up — 2026-12-28

- CI run `52391379040` failed on the pre-counter-fix test state. Its logs no longer contained the prior `windows-host` `RuntimeDescriptor` classpath failure, indicating the direct `shared-core` dependency corrected that compile path; the run still failed because the counter-assessment fix was not yet present in its source commit.
- CI run `52391772163`, for commit `af1cec94d9be53b252789ba65d1564a8ace83ed4`, completed the Temurin 27 module tests and configured-module build successfully. The Temurin 25 fallback test/build and report reconciliation were still in progress at the latest check.
- CI run `52391874550`, for the subsequent checkpoint/test update, also completed the Temurin 27 module tests successfully; its configured-module build was still in progress at the latest check.


## AURA-PULSE attachment to the unified kernel — 2026-12-28

### 17. Task-step authorization now consumes the combined kernel evaluation

**Files:** `kernel-core/src/main/kotlin/dev/aurakai/kernel/pulse/AuraPulseContracts.kt`, `kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/KernelEvaluationCoordinator.kt`.

`AuraPulseGate.authorizeTaskStep(...)` now receives a `KernelEvaluation` and delegates admission to `KernelEvaluationCoordinator`. It no longer accepts a separately assembled `TriggerProposal` and `VerificationReceipt`, so the AURA-PULSE task path cannot independently bypass the combined claim/evidence and ASH/Hypothesis evaluation coordinator. Paused, revoked, non-pending, failed-procedure, and confirmation-required task steps still refuse before kernel admission.

The coordinator can attach an optional SHA-256 operation-binding digest to the proposal and resulting `AuthorizedActionToken`. AURA-PULSE computes that digest from task identity/objective, step name, action type, required and maximum permission levels, pause/revocation state, checkpoint digest, and ordered completed/pending step snapshots. `PulseAuthorizedAction` carries the same digest.

### 18. Kernel token validation added for host adapters

**File:** `kernel-core/src/main/kotlin/dev/aurakai/kernel/brain/CognitiveBrainRuntime.kt`.

`ExecutionAdmissionGate.validateToken(...)` checks the expected action type, verified receipt payload digest, operation-binding digest, active epoch, and exact matching process-local receipt/nonce consumption record. It is a validation check, not an invocation or side-effect receipt. Durable replay protection across restarts and cryptographic cross-process authentication remain open. A host adapter must recompute the operation-binding digest from its prepared operation and validate immediately before invocation.

Regression coverage now checks successful task-bound authorization, wrong operation-binding rejection, wrong action-type rejection, receipt replay rejection, and paused-task refusal without nonce/receipt consumption.

### Current verification

- The kernel evaluation/admission coordinator and counter-assessment snapshot fix passed Temurin 27 and Temurin 25 in CI run `52391772163`.
- AURA-PULSE coordinator attachment and operation-bound token validation are committed in `0dd0cecb5d99d8018422618e73f3b2df552e4c0f`; CI run `52392688490` was in progress at the latest check. Do not promote this tranche to verified until the run completes.
- The next host boundary is `homunculus-boundary` `LocalFallbackCoordinator`: it must prepare/minimize/egress-review the exact operation, request a token bound to that prepared operation, validate it, and only then call the executor. Its actual side-effect outcome still needs an independent receipt.

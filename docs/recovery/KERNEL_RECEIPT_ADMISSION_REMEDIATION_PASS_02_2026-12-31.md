# Kernel Receipt & Admission Remediation — Pass 02

**Date:** 2026-12-31  
**Branch:** `recovery/unified-kernel-master-2026-12-31`  
**Baseline:** PR #185 branch snapshot after Pass 01  
**Posture:** HOLD / UNSEALED  
**Authority effect:** NONE  
**Execution permission:** NONE  
**UI:** EXCLUDED

## 1. Scope

Pass 02 examines the boundary between verification receipts, receipt/nonce consumption, epistemic state, admission decisions, and any later host effect. It does not merge these stages.

The governing separation remains:

1. Evidence verification
2. Receipt validation
3. Epistemic transition
4. Execution admission
5. Host-side revalidation and execution
6. Observed outcome and memory reconciliation

A kernel admission token is not a host execution receipt. Verification is not authorization; authorization is not execution.

## 2. Source baseline examined

The following branch files were inspected:

- `kernel-core/src/main/kotlin/dev/aurakai/kernel/verification/AtomicReceiptLedger.kt`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/verification/Stage3Models.kt`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/verification/Verification.kt`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/verification/AshLedger.kt`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/brain/CognitiveBrainRuntime.kt`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/VerificationGate.kt`
- `kernel-core/src/test/kotlin/dev/aurakai/kernel/stage3/Stage3ConformanceTest.kt`
- `kernel-core/src/test/kotlin/dev/aurakai/kernel/verification/CrucibleRemediationTest.kt`
- `docs/architecture/PANTHEON_CATALOG_EXECUTION_ADMISSION_RECONCILIATION_2026-12-18.md`

The JVM branch tree contains no `KernelEvaluationCoordinator` and no separately named pure `ReceiptValidityChecker`. The private KMP contract lineage was cross-checked at `auraframefx-jpg/Project-Leviathan-`, branch `audit/legacy-regensis-coderabbit-2026-12-19`:

- `kernel-core/src/commonMain/kotlin/org/leviathan/kernel/contracts/BoundaryContracts.kt` defines versioned structural `ReceiptEnvelope`, `SnapshotBinding`, and `ExecutionProposal` values plus `validateProposalShape`.
- `kernel-core/src/commonMain/kotlin/org/leviathan/kernel/contracts/OperationEnvelope.kt` defines operation/requester/execution-owner identity, capability ID, scope, provenance reference, snapshot digest, dependency IDs, and bounded operation budget.
- Both validators explicitly return structural acceptance for further evaluation only. They do not issue receipts/nonces, validate timestamp syntax/order/freshness, authenticate digest or issuer, authorize, or execute.
- The KMP `ReceiptEnvelope` includes issued/expiry strings, verifier ID, evidence IDs, subject ID, snapshot digest, and epoch nonce. Its validator checks presence and internal digest consistency, not authenticity or freshness.
- `CONTRACT-TEST-MATRIX.md` explicitly assigns nonce consumption, replay, epoch freshness, trusted time/expiry, receipt signatures/issuer trust, digest authenticity, capability availability, authorization, and execution-time revalidation to later trusted boundaries.

These KMP DTOs are a valuable cross-lineage contract candidate, not an implementation to copy wholesale into the JVM kernel. Their types, versioning, and explicit structural-only boundary differ from the JVM `VerificationReceipt`, `TriggerProposal`, and `AuthorizedActionToken`; a versioned mapping is required before integration. `WindowsHostAdapterTest` in the JVM repository checks descriptive runtime identity only; it does not establish host-side admission enforcement.

## 3. Source-observed defects and boundaries

### 3.1 Nonce registry result was ignored

Before Pass 02, `AtomicReceiptLedger.consume` checked its own receipt and nonce maps, then called `EpochNonce.consume(nonceValue)` without checking the returned Boolean. This allowed a nonce already consumed through the companion registry or another isolated ledger to be recorded as a successful consumption by this ledger.

**Implemented:** the Boolean result is now checked. A false result fails closed with `NONCE REPLAY DETECTED`; no receipt record is written in that branch.

### 3.2 Epoch validation and consumption were separated

Before Pass 02, `ExecutionAdmissionGate.authorize` checked that a nonce belonged to the active epoch, then performed receipt/nonce consumption later. `KernelEpochManager.advanceEpoch` could run between those operations.

**Implemented:** epoch advancement is synchronized on `KernelEpochManager`. The final active-epoch check and `AtomicReceiptLedger.consume` now execute under the same monitor. The earlier check remains a fast refusal; the synchronized check is the admission boundary. A stale-epoch exception retains the `StaleEpoch` refusal classification.

This is an in-process synchronization guarantee only. It does not coordinate multiple processes or provide durable epoch state.

### 3.3 SnapshotBinding retained a mutable caller-owned list

Before Pass 02, `SnapshotBinding.observationDigests` directly exposed the constructor-supplied list. A separate read-only copy existed, but admission read the mutable primary property.

**Implemented:** `SnapshotBinding` now copies the input list and exposes an unmodifiable list. Equality, hashing, destructuring, and `copy` behavior are retained explicitly. The regression test mutates the caller-owned list and attempts mutation through the exposed list.

### 3.4 Admission token was overstated

Before Pass 02, the `AuthorizedActionToken` comment described the token as cryptographic. The inspected token has no signature, MAC, key custody, audience binding, operation scope, expiry, or host-verifiable proof.

**Implemented:** the source comment now describes it as an in-process admission capability token and explicitly states that it is not cryptographically signed, is not host-side validation, and is not an observed execution receipt.

### 3.5 Nonce generation was predictable

Before Pass 02, `EpochNonce.generate` hashed epoch, wall-clock time, and `System.nanoTime()`. Hashing predictable inputs does not create a cryptographically secure random nonce.

**Implemented:** nonce generation now uses `java.security.SecureRandom` to produce 32 random bytes (256 bits), encoded as 64 lowercase hexadecimal characters. A regression test checks the shape, epoch binding, and distinct outputs for two generated values. This test is a regression check, not a statistical certification of the platform random provider.

## 4. Pass 02 implementation commits

| Commit | Change | Status |
|---|---|---|
| `3a324316b6dbb4f452d3add072609c648a352439` | Check the companion nonce-consumption result and fail closed | IMPLEMENTED |
| `ad108f95a27c0c7d643e3044f5d4bdd4e164767f` | Defensively copy and freeze SnapshotBinding observation digests | IMPLEMENTED |
| `48f81e13f38cae70f63c0caf1c0ac36fcd6086b8` | Synchronize epoch advancement with final admission validation/consumption | IMPLEMENTED |
| `33767a53903c4f9fe2564b702fce74d5b8b31e37` | Add replay, snapshot-alias, and stale-epoch regression tests | IMPLEMENTED |
| `8de2cf59f4d6c4577d9ccd91ddc84f9015063872` | Preserve StaleEpoch refusal classification | IMPLEMENTED |
| `a05b5377dbb6afcbdfc958fe4af1ab99ac5b344d` | Correct the admission-token trust-boundary comment | IMPLEMENTED |
| `326b774a8c68c47ac540187e69cc850bb08ed97c` | Generate 256-bit epoch nonces with `SecureRandom` | IMPLEMENTED |
| `180c51f8afc01648dca450e95057af6e12c71238` | Add nonce-format/uniqueness regression test | IMPLEMENTED |

The exact latest CI head may advance beyond this table as documentation and continuity records are added.

## 5. Regression tests added

In `CrucibleRemediationTest.kt`:

- `test_atomic_receipt_ledger_rejects_nonce_consumed_outside_this_ledger`
- `test_snapshot_binding_defensively_copies_and_exposes_unmodifiable_observation_digests`
- `test_execution_admission_rechecks_epoch_at_consumption_boundary`

Existing concurrency and receipt-reuse tests remain intact.

**Test status at document creation:** CI pending for the Pass 02 commits. Do not mark TESTED or VERIFIED until exact-head results are complete.

## 6. Remaining gaps — not silently closed

| ID | Remaining condition | Required next work |
|---|---|---|
| P2-01 | The JVM implementation now uses `SecureRandom` for 256-bit nonce generation. Target-specific provider behavior and cross-runtime parity remain unverified. | Validate the selected secure-random provider on every supported runtime; preserve fail-closed behavior if secure randomness is unavailable. |
| P2-02 | `AtomicReceiptLedger` and `EpochNonce` retain two in-memory replay registries. | Decide on one authoritative consumption store or formally specify and test cross-registration semantics. |
| P2-03 | Receipt/nonce consumption is process-local and non-durable. | Specify restart/crash behavior; implement durable transactional storage only if required by the kernel runtime contract. |
| P2-04 | SnapshotBinding digests are compared as stored strings; the gate does not receive a live authoritative snapshot and recompute it at admission. | Define a kernel-owned immutable snapshot provider and live recomputation/TOCTOU contract. |
| P2-05 | `TriggerProposal.actionType` and `AuthorizedActionToken.actionType` remain free-form strings; `ProposedActionType` is not wired into them. | Resolve a closed enum versus namespaced typed capability identifier; reject unknown/unregistered operations. |
| P2-06 | `proposal.isExecuted` is caller-carried state. A true value is conservatively refused, but false is not proof of non-execution. | Remove it from authority reasoning; rely on adapter-produced execution evidence and replay-safe host receipts. |
| P2-07 | The admission token lacks host audience, exact operation scope, target binding, expiry, and a host-side verifier contract. | Define scoped capability semantics and independent host validation immediately before effects. |
| P2-08 | No host mutation adapter was found in the bounded kernel tree scan that demonstrates enforcement of this token. | Inventory every host effect path and test that no effect occurs without a valid, exact-scope capability. |
| P2-09 | `AshLedger` is in-memory; append ordering uses separate concurrent collections and is not durable across restart. | Specify durability/transaction requirements before claiming permanent or crash-safe lineage. |
| P2-10 | The JVM branch contains no `KernelEvaluationCoordinator` or separately named pure `ReceiptValidityChecker`. The private KMP lineage supplies structural DTOs/validators only. | Define a versioned mapping between JVM verification/admission types and KMP `ReceiptEnvelope`/`ExecutionProposal`/`OperationEnvelope`; do not treat structural acceptance as receipt validation or authorization. |

## 7. Stage boundaries preserved

- `VerificationEngine` mints a `VerificationReceipt` from hypothesis/observation verification.
- `ExecutionAdmissionGate` checks that receipt, proposal, epoch, quarantine, and snapshot-binding fields, then consumes receipt/nonce and returns an in-process admission token.
- `VerificationGate` is a separate level/promotion path over runtime and causal receipts; it is not the same admission gate.
- `AshLedger` records observations, quarantine scars, and epistemic transitions; it is not an external execution ledger.
- Host execution and observed execution receipts remain outside the demonstrated kernel implementation.

No stage is treated as proof of a later stage.

## 8. Next sequence

1. Complete exact-head CI for the Pass 02 changes.
2. Review any test/build failure without weakening the regression assertions.
3. Inspect the private KMP contract lineage and candidate integration branch for receipt, nonce, snapshot, and host contracts; preserve source/ref/path evidence and do not assume imports are compatible.
4. Resolve nonce generation and the single-source-of-truth question.
5. Define live snapshot validation and typed operation scope.
6. Define the host adapter verifier and observed execution receipt separately from admission.
7. Only then consider further implementation changes.

**Governing rule:** A successful admission decision is not an execution event. A recorded execution event is not proof of the claimed outcome. Every boundary must retain its own evidence and provenance.

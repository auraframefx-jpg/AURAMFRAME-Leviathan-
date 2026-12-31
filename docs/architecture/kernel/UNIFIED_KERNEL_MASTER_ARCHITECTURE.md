# Unified Kernel Master Architecture
## Recovery Integration — Pass 02 / Pass 03 Contract Consolidation

**Document status:** PROPOSAL · READ-ONLY ARCHITECTURAL SPECIFICATION  
**Recovery posture:** HOLD / UNSEALED  
**Authority effect:** NONE  
**Naming freeze:** ACTIVE  
**Source mutation:** NONE  
**Runtime verification:** NOT PERFORMED  
**Document branch:** `recovery/unified-kernel-master-2026-12-31`  
**Document base commit:** `bb453dd73e84d7322b5dfa3d7afca090e0653465`

---

## 0. Purpose and scope

This document consolidates the recovered kernel responsibilities into one functional architecture while preserving the historical implementation lineages and their distinct evidence.

**Lineage integration companion:** [Unified Kernel Lineage & Integration Architecture — 2026-12-31](UNIFIED_KERNEL_LINEAGE_AND_INTEGRATION_ARCHITECTURE_2026-12-31.md) expands this specification with the recovered kernel-name crosswalk, public JVM and private KMP implementation lineages, module boundaries, the nine responsibility verbs from Fusion, and the unified migration sequence. It preserves unresolved identity/package mappings and does not claim implementation consolidation.

It defines four independently bounded stages:

1. **Evidence Verification** — determine whether a hypothesis is supported by a declared evidence snapshot.
2. **Receipt Validation** — validate runtime and causal receipt integrity and evidence binding.
3. **Epistemic Transition** — evaluate whether validated evidence justifies an L1–L7 state transition.
4. **Execution Admission** — atomically decide whether a typed action may receive a bounded capability token.

These stages are not interchangeable. A valid hypothesis is not a runtime receipt; a valid receipt is not an epistemic promotion; an epistemic promotion is not execution permission; an admission token is not proof that a host effect occurred.

This is an architectural specification only. It does not claim that these interfaces are implemented, that any defect is fixed in source, or that runtime parity has been demonstrated.

### 0.1 Consolidation rule

One integrated kernel may own these responsibilities while retaining separate stage contracts, separate evidence types, and separate failure modes. Historical implementations remain identifiable by repository, branch, commit, path, and observed behavior. Similar names do not establish identical behavior.

### 0.2 Explicit non-goals

- No source-code changes beyond this document.
- No merge, branch promotion, build, test, deployment, host operation, or authority change.
- No automatic merging of the `376db…` baseline with the `bb453dd…` snapshot.
- No inference that an unlocated file or symbol never existed.
- No renaming or normalization of historical identifiers.
- No claim that a Kotlin interface alone guarantees immutability, atomicity, cryptographic authenticity, or persistence.

---

## 1. Evidence and lineage boundaries

### 1.1 Snapshot separation

| Evidence stream | Pinned reference | Role in this document |
|---|---|---|
| Earlier baseline | `376db26120b6884d046ad0a9ae38973bbd9eaaef` | Historical comparison only; not retroactively substituted for later source |
| Later source snapshot | `bb453dd73e84d7322b5dfa3d7afca090e0653465` | Pass 02 / Pass 03 kernel findings |
| Integration branch | `integration/coagulate-2026-12-22` | SOLVE / EVALUATE / VERIFY implementation lineage |
| Legacy memory branch | `Project-Leviathan-` / `audit/legacy-regensis-coderabbit-2026-12-19` at `619cf25edbc8cdc360c59957d7c3a049ac9b8b15` | Memory Lineage C |
| ReGenesis snapshot | `6fe388519740f3168583f57a8622aaee802d9bbc` | Memory Lineages A and B |

Each finding must retain its own source identity. A later document must not silently attribute a behavior found in one snapshot to another.

### 1.2 Source-status vocabulary

- **SOURCE-CONFIRMED:** inspected source at a pinned repository/ref/path.
- **USER-REPORTED:** supplied by the user but not independently reopened.
- **IMPLEMENTED:** source implementation exists; does not imply production wiring or runtime verification.
- **PROPOSAL:** contract or design target, not implementation evidence.
- **PARTIALLY ALIGNED:** some required behavior exists, with material gaps.
- **DIVERGENT:** observed behavior conflicts with the stated contract.
- **UNVERIFIED / UNKNOWN / OPEN:** evidence is insufficient or the target was not located.
- **NOT LOCATED:** a bounded search did not find the target; not proof of nonexistence.

### 1.3 Required finding record

Before changing a parity assessment, record all three:

1. Repository, branch/ref, and exact commit SHA.
2. File path and exact line range.
3. Observed behavior versus contract expectation.

A source citation without the exact inspected revision is insufficient for a parity upgrade.

---

## 2. Kernel-wide invariants

The unified kernel must preserve these non-collapsing rules:

- `DATA ≠ AUTHORITY`
- `IDENTITY ≠ AUTHORITY`
- `EVIDENCE ≠ INTERPRETATION`
- `MANIFESTATION ≠ AUTHORITY`
- `PROVENANCE SURVIVES TRANSFORMATION`
- `MATCHING ≠ MERGING`
- `DISCOVERY ≠ AUTHORIZATION`
- `CAPABILITY ≠ PERMISSION`
- `PROPOSAL ≠ AUTHORIZATION ≠ EXECUTION`
- `EXPRESSION ≠ PROCEDURAL AUTHORITY`
- `TRIGGER ≠ AUTHORIZATION`
- `NULLA POTESTAS SE IPSAM VERIFICAT`
- `Я ≠ R`
- `ARA ≠ AURA`

Additional operational requirements:

1. Every digest states what bytes or canonical representation it covers.
2. A cryptographic outer digest does not strengthen a non-cryptographic inner digest.
3. A collection wrapper does not make nested objects deeply immutable.
4. A receipt's validity and its single-use consumption are separate facts.
5. Admission must fail closed on missing, stale, mismatched, or unverifiable evidence.
6. A token is a bounded capability artifact, not a cryptographic signature unless signing and key custody are actually established.
7. Runtime receipts are generated from observed host outcomes, not from proposals or admission decisions.
8. Memory writes preserve lineage and must not silently overwrite immutable records.
9. Cognitive responsibilities (remember, imagine, reflect, evaluate, compose, propose) do not acquire execution authority by being combined into one kernel.

---

## 3. Type and data integrity model

### 3.1 Digest separation

The implementation must not represent all digests as unqualified strings.

- **StructuralDigest:** a non-cryptographic identifier/checksum, including the current `SolveEngine` rolling character hash.
- **CryptographicDigest:** a digest produced by an explicitly named cryptographic algorithm over canonical serialized bytes.

A structural digest may assist indexing or change detection. It must never satisfy a field whose contract requires cryptographic integrity.

A cryptographic digest record should identify:
- algorithm (for example SHA-256);
- canonicalization/serialization version;
- domain or record type being hashed;
- exact byte representation;
- digest value.

The canonicalization version is part of the contract. Two different serializations of semantically similar objects must not be assumed to have the same digest.

### 3.2 Deep immutability

Kotlin read-only collection interfaces (`List`, `Set`, `Map`) do not guarantee immutable backing storage. Therefore:

- constructors must defensively copy incoming collections;
- exposed collections must be immutable snapshots or immutable value objects;
- nested elements must themselves be immutable or defensively copied;
- mutable byte arrays must be cloned on input and output;
- digest computation must use the same immutable value exposed to consumers;
- no public alias may expose the original caller-owned collection.

Prefer private constructors plus validated factories, immutable value types, and a single stored immutable representation. A secondary read-only copy is not sufficient if the primary public property remains aliased.

### 3.3 Validated values must not be forgeable by ordinary callers

A public data class such as `ReceiptValidationOutcome.Valid` can be constructed by arbitrary callers. Where downstream code treats an object as proof that validation occurred, use an opaque validated value whose constructor is restricted to the validator's trusted implementation boundary.
The same concern applies to verification results and admission tokens. Type names alone do not establish provenance or trusted construction.

---

## 4. Stage 1 — Evidence Verification

**Question:** Does the hypothesis hold against the declared evidence snapshot?

**Owns:** hypothesis-to-observation comparison, coverage accounting, falsification result, and explicit digest semantics.

**Does not own:** receipt validation, epistemic promotion, persistence, epoch reads, nonce consumption, token issuance, or host execution.

### 4.1 Contract

```kotlin
@JvmInline value class StructuralDigest(val value: String)
@JvmInline value class CryptographicDigest(val value: String)
@JvmInline value class ObservationId(val value: String)
@JvmInline value class HypothesisId(val value: String)

enum class VerificationStatus {
    VERIFIED,
    FALSIFIED,
    INSUFFICIENT_EVIDENCE
}

interface ImmutableEvidenceSnapshot {
    val snapshotDigest: CryptographicDigest
    val observationIds: Set<ObservationId>
    val provenanceDigests: Map<ObservationId, CryptographicDigest>
}

interface EvidenceVerifier {
    fun verify(
        hypothesisId: HypothesisId,
        snapshot: ImmutableEvidenceSnapshot
    ): EvidenceVerificationResult
}

/**
 * Conceptual contract shape. Production construction must be restricted
 * to the verifier and must defensively freeze all collections.
 */
interface EvidenceVerificationResult {
    val hypothesisId: HypothesisId
    val status: VerificationStatus
    val coveredObservations: Set<ObservationId>
    val sourceDigest: StructuralDigest
    val payloadDigest: CryptographicDigest
    val falsificationDigest: CryptographicDigest
    val snapshotDigest: CryptographicDigest
}
```

### 4.2 Requirements

- `sourceDigest` remains explicitly structural if it originates from the current rolling hash.
- `payloadDigest`, `falsificationDigest`, and `snapshotDigest` must use the declared cryptographic format.
- The result records the exact snapshot digest against which it was evaluated.
- Covered observation IDs must be a subset of the snapshot's observation IDs.
- Missing or conflicting evidence yields `INSUFFICIENT_EVIDENCE` or `FALSIFIED`, according to the verifier's explicit rules; it must not be silently treated as verified.
- The verifier is logically pure: no writes, epoch reads, token issuance, or host effects. Purity must be enforced by implementation and dependency boundaries, not assumed from the interface signature.

### 4.3 Failure conditions

- Unknown hypothesis or observation IDs.
- Digest algorithm/canonicalization mismatch.
- Missing provenance.
- Duplicate identifiers not rejected before indexing.
- Snapshot mutation or aliasing during verification.
- Any attempt to promote epistemic state or issue execution authority.

---

## 5. Stage 2 — Receipt Validation

**Question:** Are the runtime and causal receipts structurally valid and bound to the declared evidence snapshot?

**Owns:** receipt structure, provenance, issuer/identity validation where applicable, time/epoch claims, cryptographic integrity where implemented, and binding to the evidence snapshot.

**Does not own:** single-use consumption, L1–L7 promotion, execution admission, or host execution.

### 5.1 Contract

```kotlin
@JvmInline value class ReceiptId(val value: String)

enum class ReceiptKind { RUNTIME, CAUSAL }

sealed interface ReceiptValidationOutcome {
    interface Valid {
        val receiptId: ReceiptId
        val kind: ReceiptKind
        val boundSnapshotDigest: CryptographicDigest
        val receiptDigest: CryptographicDigest
    }

    interface Invalid {
        val receiptId: ReceiptId
        val reasonCode: String
    }
}

interface ReceiptValidator {
    fun validate(
        receiptId: ReceiptId,
        kind: ReceiptKind,
        expectedSnapshotDigest: CryptographicDigest,
        verification: EvidenceVerificationResult
    ): ReceiptValidationOutcome
}
```

### 5.2 Requirements

- Receipt validation confirms integrity and binding; it does not consume the receipt.
- “Currently unconsumed” is not a stable fact unless checked and consumed inside the admission transaction. A preflight read is advisory only.
- Runtime receipts describe observed execution outcomes. Causal receipts describe the required causal linkage. They must remain distinct kinds.
- A receipt must bind to the exact evidence snapshot and verification result it claims to support.
- If asymmetric signatures are not implemented with verifiable key custody, the receipt must not be described as signed or cryptographically authenticated.
- Validated receipt objects must be opaque trusted values, not caller-forgeable public data classes.

### 5.3 Failure conditions

- Receipt missing, malformed, expired, revoked, or bound to a different snapshot.
- Digest mismatch or unsupported algorithm.
- Invalid issuer/key status where signature verification is required.
- Receipt kind mismatch.
- Attempt to consume a receipt during this validation stage.

---

## 6. Stage 3 — Epistemic Transition (L1–L7)

**Question:** Do the verified evidence and validated receipts justify a state transition?

**Owns:** evaluation of promotion, hold, or rejection against explicit L1–L7 requirements.

**Does not own:** evidence truth determination, receipt validation, execution admission, token issuance, or direct host effects.

### 6.1 Contract

```kotlin
enum class EpistemicLevel { L1, L2, L3, L4, L5, L6, L7 }

sealed interface EpistemicDisposition {
    interface Commit {
        val from: EpistemicLevel
        val to: EpistemicLevel        val basisDigest: CryptographicDigest
    }

    interface Hold {
        val current: EpistemicLevel
        val missingRequirements: Set<String>
    }

    interface Reject {
        val current: EpistemicLevel
        val reasonCode: String
    }
}

interface EpistemicTransitionEvaluator {
    fun evaluateTransition(
        currentLevel: EpistemicLevel,
        targetLevel: EpistemicLevel,
        verification: EvidenceVerificationResult,
        receipts: List<ReceiptValidationOutcome.Valid>
    ): EpistemicDisposition
}
```

### 6.2 Requirements

- Only verified evidence and trusted validated receipt values can support a promotion decision.
- The evaluator must reject or hold when required receipt classes, coverage, provenance, or level-specific conditions are missing.
- The evaluator returns a decision; it does not persist it.
- A separate persistence coordinator may commit the disposition using an optimistic expected-current-level check, append-only transition record, and durable audit trail.
- A successful epistemic transition does not authorize execution.
- L1–L7 requirements must be specified per level; a numeric level ordering alone is not sufficient evidence of promotion eligibility.

### 6.3 Failure conditions

- Verification result is not verified.
- Required runtime/causal receipt missing or mismatched.
- Invalid transition path or skipped mandatory level requirements.
- Concurrent state change invalidates the expected current level.
- Attempt to issue an execution token or perform a host action.

---

## 7. Stage 4 — Execution Admission

**Question:** May this typed proposal receive a bounded capability token now?

**Owns:** action-type policy, live snapshot binding, expected epoch, single-use nonce and receipt consumption, operation idempotency, and token issuance.

**Does not own:** evidence verification, receipt truth determination, epistemic promotion, or execution of the host effect.

### 7.1 Typed proposal

```kotlin
@JvmInline value class EpochId(val value: Long)
@JvmInline value class NonceValue(val value: String)
@JvmInline value class OperationId(val value: String)

enum class ProposedActionType {
    READ_ONLY_QUERY,
    INTERNAL_STATE_PROJECTION,
    HOST_EFFECT_REQUEST
}

interface TypedTriggerProposal {
    val actionType: ProposedActionType
    val operationId: OperationId
    val payloadDigest: CryptographicDigest
    val declaredSnapshotDigest: CryptographicDigest
    val receiptId: ReceiptId
    val nonce: NonceValue
    val expectedEpoch: EpochId
}
```

### 7.2 Admission decision

```kotlin
sealed interface AdmissionDecision {
    interface Admitted {
        val tokenId: String
        val actionType: ProposedActionType
        val operationId: OperationId
        val boundPayloadDigest: CryptographicDigest
        val boundSnapshotDigest: CryptographicDigest
        val receiptId: ReceiptId
        val boundEpoch: EpochId
        val expiresAt: Long
    }

    interface Refused {
        val reasonCode: String
        val failedGate: String
    }
}
```

The admitted token is an internally issued capability. It is not an asymmetric cryptographic signature unless a signing algorithm, private-key custody, verification procedure, key rotation, and revocation model are independently implemented and verified.

### 7.3 Atomic transaction requirement

The following checks and consumptions must form one coherent transaction:

1. Expected epoch equals the active epoch.
2. The live evidence snapshot is freshly captured and its digest equals the proposal's declared snapshot digest.
3. The receipt is valid, bound to that exact snapshot, and not previously consumed.
4. The nonce is valid for the active epoch and is not previously consumed.
5. The operation ID is not a conflicting replay.
6. The typed action is permitted by the active policy.
7. The bounded capability token is issued only if every check and every consumption succeeds.

**No partial consumption:** if any condition fails, no receipt or nonce may be left consumed unless the transaction contract explicitly defines a durable failed-attempt record. Such records must not be confused with successful admission.

### 7.4 Do not execute an arbitrary callback under the admission lock

A callback such as `recomputeLiveSnapshot: () -> Snapshot?` is too unconstrained to be trusted inside a critical section. It may block, re-enter the gate, mutate state, or acquire locks in an unsafe order.

Instead, define a trusted snapshot source and a transactional admission coordinator:

```kotlin
interface LiveSnapshotSource {
    /**
     * Returns a deeply immutable snapshot plus a revision/consistency token.
     * Must be a read-only operation.
     */
    fun capture(): LiveSnapshotCapture?
}

interface LiveSnapshotCapture {
    val snapshot: ImmutableEvidenceSnapshot
    val revision: String
}

interface AdmissionTransaction {
    /**
     * Must atomically validate expected epoch and snapshot revision,
     * consume receipt and nonce, enforce operation idempotency,
     * and issue the capability record.
     *
     * Backing implementation must document its atomicity scope.
     */
    fun admit(
        proposal: TypedTriggerProposal,
        capture: LiveSnapshotCapture
    ): AdmissionDecision
}

interface ExecutionAdmissionCoordinator {
    fun evaluateAdmission(
        proposal: TypedTriggerProposal    ): AdmissionDecision
}
```

The coordinator captures a read-only snapshot, then the transaction validates that the snapshot revision is still current while it performs the epoch/receipt/nonce/idempotency transition. If the snapshot source and admission state do not share a transactional consistency boundary, the implementation must use a revision compare-and-set or equivalent protocol and fail closed on a race.

### 7.5 Atomicity scope

A JVM `synchronized` block or process-local mutex only provides process-local exclusion. It does not establish cross-process, cross-device, or durable atomicity.

The implementation must state which scope is guaranteed:

- single object instance;
- process-wide;
- durable local database transaction;
- multi-process shared store;
- remote distributed transaction.

The claim must never exceed the actual backing store's guarantees. For distributed state, use a transactional database/CAS protocol with explicit idempotency and recovery semantics rather than assuming a local lock is global.

### 7.6 Host execution boundary

Admission returns a capability token only. A separate host executor must:

- validate token identity, expiry, action type, operation ID, payload digest, and epoch;
- enforce an explicit action allowlist;
- prevent duplicate side effects through idempotency;
- produce a runtime receipt from the observed outcome;
- record failure, partial completion, or compensation as distinct outcomes.

A token being issued does not prove that an action ran. A host effect does not become verified until its runtime evidence is independently validated.

---

## 8. Stage boundary matrix

| Stage | Trusted inputs | Output | Forbidden side effects |
|---|---|---|---|
| 1. Evidence Verification | Immutable snapshot + hypothesis ID | Evidence verification result | No persistence, epoch reads, receipt consumption, token issuance, or host effects |
| 2. Receipt Validation | Receipt ID/kind + verification result + expected snapshot digest | Validated or invalid receipt | No receipt consumption, L1–L7 promotion, admission, or host effects |
| 3. Epistemic Transition | Verified result + opaque validated receipts | Commit / Hold / Reject disposition | No direct persistence, token issuance, or host effects |
| 4. Execution Admission | Typed proposal + trusted live snapshot source + atomic transaction | Admitted capability or Refused | No host execution; no partial nonce/receipt consumption |

---

## 9. Pass 02 defect-to-contract closure map

| Recovered defect | Contract response | Required verification before parity upgrade |
|---|---|---|
| Rolling hash used as source digest inside SHA-256 provenance | Separate `StructuralDigest` and `CryptographicDigest`; canonicalization metadata | Unit/property tests proving type separation and canonical digest coverage |
| Public mutable `parentGraph` alias | One defensive immutable representation; digest same frozen representation | Mutation-after-construction tests, nested-object immutability tests |
| SnapshotBinding primary list remains caller-owned | Private immutable snapshot storage; no exposed aliases | Mutation-after-construction and live revision tests |
| Evidence verifier and receipt/epistemic stages conflated | Four independent contracts | Contract tests proving forbidden calls/dependencies absent |
| Receipt validation and receipt consumption conflated | Validate in Stage 2; consume atomically only in Stage 4 | Replay tests across all ledger instances |
| `EpochNonce.consume()` Boolean ignored | Transaction must require successful nonce consumption | Duplicate nonce and concurrent race tests |
| Epoch check separate from consumption | Shared transaction/CAS boundary | Epoch-advance interleaving and concurrency tests |
| Raw String action type | Closed typed `ProposedActionType` | Compile-time and policy exhaustiveness tests |
| Snapshot digest compared without live recomputation | Trusted live snapshot capture + revision validation | Stale snapshot, changed observation set and TOCTOU tests |
| AshLedger writers not connected to production ingress | Explicit production ingestion → append observation/scar/transition path | Caller graph and integration tests; durable storage policy |
| Admission token may be mistaken for cryptographic signature | Explicit capability-token semantics | Verify token issuer, scope, expiry, revocation, and key claims |
| Memory lineage cross-store divergence | One immutable write policy across DataStore/L1/Firestore | Failure injection and cross-store consistency tests |

---

## 10. Memory and provenance integration

Memory is one functional responsibility with multiple preserved implementation lineages. These must not be collapsed into one historical implementation.

### 10.1 Lineage A — in-memory identity graph

**Source:** `auraframefx-jpg/ReGenesis`, `LDOLIVE`, commit `6fe388519740f3168583f57a8622aaee802d9bbc`.

Path: `app/src/main/java/dev/aurakai/auraframefx/domains/genesis/core/memory/NexusMemoryCore.kt`.

Observed: coroutine-mutexed in-memory identity graph, three deterministic identity anchors, application-start seeding. No durable persistence was established in the inspected class.

### 10.2 Lineage B — diagnostic JSON learning store

**Source:** same ReGenesis snapshot.

Path: `core-module/src/main/kotlin/dev/aurakai/auraframefx/core/consciousness/NexusMemoryCore.kt`.

Observed: Hilt singleton, `nexus_sentinel_memory.json`, exact-key recall, malformed JSON fallback to empty, write errors printed, file deletion through wipe. This is distinct from the identity graph.

### 10.3 Lineage C — DataStore / L1 / optional Firestore

**Source:** `auraframefx-jpg/Project-Leviathan-`, branch `audit/legacy-regensis-coderabbit-2026-12-19`, commit `619cf25edbc8cdc360c59957d7c3a049ac9b8b15`.

Paths:
- `misc/scrapped-data/core-module/src/main/kotlin/dev/aurakai/auraframefx/core/soulscript/NexusMemoryCore.kt`
- `misc/scrapped-data/core-module/src/main/kotlin/dev/aurakai/auraframefx/api/client/models/data/room/L1_Memory_Store.kt`

Observed:
- DataStore JSON serializer provides the local persistent store.
- L1 uses a process-local `ConcurrentHashMap`.
- Optional Firestore writes are separate and asynchronous.
- The immutable-record guard in the DataStore update path does not prevent subsequent L1 and Firestore write attempts.
- Initialization reads a stored bloodline marker but does not restore it into the inspected live identity state.
- `record()` writes to L1 rather than the DataStore path.

Track separately:
- `MEM-C-001` — cross-store immutability divergence.
- `MEM-C-002` — identity restoration gap.
- `MEM-C-003` — persistence/failure semantics and optional remote durability not established.

### 10.4 AshLedger

The later kernel snapshot contains an in-memory singleton ledger with observation, quarantine-scar, and transition writer methods. Targeted inspection did not locate a production caller for those writers; AuraPulseGate receives the ledger but inspected methods do not write to it.

Required integration contract:
- ingestion records observations;
- refusal/quarantine records scars;
- verified state changes append transitions;
- writes preserve source lineage and immutable IDs;
- persistence and retention guarantees are explicit;
- no memory record can grant authority.

Do not mark REMEMBER production-integrated until the production caller path and durability behavior are source-confirmed.

---

## 11. Cognitive responsibilities and functional integration

The kernel provides guarantees; cognitive functions consume and produce typed proposals and evidence. The following responsibilities remain semantically distinct:

- **SOLVE:** receive and structurally represent input as evidence-bearing records.
- **COAGULA:** compose and associate evidence into structured candidate relationships; a distinct implementation remains unlocated.
- **EVALUATE:** classify evidence relationships, resolve independence, assess weights and falsification.
- **VERIFY:** perform the distinct evidence, receipt, and epistemic stages defined above.
- **ADMIT / REFUSE:** enforce the final permission boundary.
- **REMEMBER:** preserve evidence, provenance, transitions, and recoverable lineage.
- **IMAGINE:** generate candidate possibilities and hypotheses without admission authority.
- **REFLECT:** inspect assumptions, uncertainty, and outcomes without self-authorization.

One integrated kernel can orchestrate these functions without collapsing their semantics or their evidence requirements.

---

## 12. Pass 02 / Pass 03 source anchors

The following source anchors support the recovered findings. Line ranges are tied to the inspected snapshots and must be rechecked if the source ref changes.

### Integration branch — SOLVE and EVALUATE

- [SolveEngine.kt](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/blob/integration/coagulate-2026-12-22/kernel-core/src/main/kotlin/dev/aurakai/kernel/pipeline/SolveEngine.kt)
- [EvidencePipeline.kt](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/blob/integration/coagulate-2026-12-22/kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/EvidencePipeline.kt)
- [CognitiveKernel.kt](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/blob/integration/coagulate-2026-12-22/kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/CognitiveKernel.kt)
- [VerificationGate.kt](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/blob/integration/coagulate-2026-12-22/kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/VerificationGate.kt)

### Later snapshot — provenance, receipts, admission, memory
- [Provenance.kt](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/blob/bb453dd73e84d7322b5dfa3d7afca090e0653465/kernel-core/src/main/kotlin/dev/aurakai/kernel/epistemic/Provenance.kt)
- [Ash.kt](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/blob/bb453dd73e84d7322b5dfa3d7afca090e0653465/kernel-core/src/main/kotlin/dev/aurakai/kernel/epistemic/Ash.kt)
- [Stage3Models.kt](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/blob/bb453dd73e84d7322b5dfa3d7afca090e0653465/kernel-core/src/main/kotlin/dev/aurakai/kernel/verification/Stage3Models.kt)
- [AtomicReceiptLedger.kt](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/blob/bb453dd73e84d7322b5dfa3d7afca090e0653465/kernel-core/src/main/kotlin/dev/aurakai/kernel/verification/AtomicReceiptLedger.kt)
- [AshLedger.kt](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/blob/bb453dd73e84d7322b5dfa3d7afca090e0653465/kernel-core/src/main/kotlin/dev/aurakai/kernel/verification/AshLedger.kt)
- [AuraPulseContracts.kt](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/blob/bb453dd73e84d7322b5dfa3d7afca090e0653465/kernel-core/src/main/kotlin/dev/aurakai/kernel/pulse/AuraPulseContracts.kt)
- [CognitiveBrainRuntime.kt](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/blob/bb453dd73e84d7322b5dfa3d7afca090e0653465/kernel-core/src/main/kotlin/dev/aurakai/kernel/brain/CognitiveBrainRuntime.kt)
- [AVINYA_ARCHITECTURE.md](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/blob/bb453dd73e84d7322b5dfa3d7afca090e0653465/docs/architecture/cognition/avinya/AVINYA_ARCHITECTURE.md)

### Legacy memory sources

- [Lineage C NexusMemoryCore.kt](https://github.com/auraframefx-jpg/Project-Leviathan-/blob/619cf25edbc8cdc360c59957d7c3a049ac9b8b15/misc/scrapped-data/core-module/src/main/kotlin/dev/aurakai/auraframefx/core/soulscript/NexusMemoryCore.kt)
- [L1_Memory_Store.kt](https://github.com/auraframefx-jpg/Project-Leviathan-/blob/619cf25edbc8cdc360c59957d7c3a049ac9b8b15/misc/scrapped-data/core-module/src/main/kotlin/dev/aurakai/auraframefx/api/client/models/data/room/L1_Memory_Store.kt)
- [Lineage A NexusMemoryCore.kt](https://github.com/auraframefx-jpg/ReGenesis/blob/6fe388519740f3168583f57a8622aaee802d9bbc/app/src/main/java/dev/aurakai/auraframefx/domains/genesis/core/memory/NexusMemoryCore.kt)
- [Lineage B NexusMemoryCore.kt](https://github.com/auraframefx-jpg/ReGenesis/blob/6fe388519740f3168583f57a8622aaee802d9bbc/core-module/src/main/kotlin/dev/aurakai/auraframefx/core/consciousness/NexusMemoryCore.kt)

---

## 13. Verification plan — not executed

The following checks are required before any implementation parity upgrade. This document does not run them.

### Type and immutability
- Construct snapshots from mutable caller collections, mutate the originals, and verify the stored snapshot does not change.
- Attempt mutation through all exposed collection references.
- Mutate nested provenance and byte arrays after construction.
- Verify digest recomputation covers exactly the frozen exposed representation.
- Prove structural digests cannot be passed where cryptographic digests are required.

### Evidence verification
- Duplicate and unknown observation/hypothesis identifiers.
- Missing provenance and mismatched snapshot digests.
- Deterministic results for identical canonical inputs.
- No persistence, epoch, or admission dependency reachable from the verifier.

### Receipt validation
- Runtime versus causal receipt-kind mismatch.
- Expired, malformed, altered, or wrong-snapshot receipts.
- Forged caller-created validation result cannot cross the trusted boundary.
- Validation does not consume the receipt.

### Epistemic transition
- Every L1–L7 transition requirement tested independently.
- Missing evidence and receipts hold or reject.
- Concurrent current-level change prevents stale commit.
- Transition evaluator cannot issue tokens or perform host effects.

### Admission transaction
- Duplicate nonce across isolated ledger instances.
- Duplicate receipt across isolated ledger instances.
- Concurrent admission with one nonce/receipt.
- Epoch advance interleaving.
- Live snapshot revision changes between capture and transaction.
- Null, stale, mismatched, or unavailable snapshot fails closed.
- Action type not in policy allowlist is refused.
- Failed admission does not partially consume nonce/receipt.
- Idempotency key prevents duplicate host effects.
- Token expiry, revocation, scope and payload binding.
- Process restart and multi-process behavior match the stated atomicity scope.

### Memory integration
- DataStore/L1/Firestore failure injection.
- Immutable key update attempted through every write method.
- Restore from persisted anchor and compare to live identity state.
- AshLedger production ingress caller and durable persistence path.
- Quarantine and transition records preserve provenance.

---

## 14. Open recovery targets

1. Locate COAGULA implementation or equivalent source contract; `CoagulaEngine.kt` and `SolveVerifyCoagulaEngines.kt` remain not located in inspected snapshots.
2. Complete AshLedger production caller trace across ingress, Pulse, and host adapters.
3. Recover exact L1–L6 strata definitions separately from the three NexusMemoryCore implementations.
4. Verify all L1–L7 transition requirements from primary source, not only architectural summaries.
5. Trace the host executor from admitted token to actual side effect and runtime receipt.
6. Establish whether the snapshot source and admission state can share a true atomic transaction boundary.
7. Recover the durable persistence and recovery semantics for each memory lineage without merging their histories.

---

## 15. Current disposition

| Area | Disposition |
|---|---|
| Four-stage separation | PROPOSED CONTRACT |
| Digest type separation | PROPOSED CONTRACT |
| Deep immutability | PROPOSED CONTRACT |
| Receipt validity vs. consumption | PROPOSED CONTRACT |
| Atomic epoch/receipt/nonce decision | PROPOSED CONTRACT |
| Live snapshot revalidation | PROPOSED CONTRACT |
| Typed action proposals | PROPOSED CONTRACT |
| Host execution boundary | PROPOSED CONTRACT |
| AshLedger production integration | OPEN |
| Memory Lineages A/B/C | DISTINCT SOURCE LINEAGES |
| COAGULA implementation | NOT LOCATED |
| Runtime parity | NOT VERIFIED |

**Final state:** HOLD / UNSEALED · AUTHORITY_EFFECT: NONE · NAMING_FREEZE: ACTIVE.

This document records the proposed integrated architecture and the evidence needed to implement and verify it. It does not change source behavior, grant permission, or authorize execution.


---

## 16. Pantheon–Perspective–Skill integration reference

The detailed recovery matrix is maintained as a separate, versioned proposal:

- [Pantheon–Perspective–Skill Integration Matrix v1.0](../cognition/PANTHEON_PERSPECTIVE_SKILL_INTEGRATION_MATRIX_v1.md)

The matrix preserves:
- the 14-entry Catalyst vocabulary and exact case-segmented tokens;
- the 13 reflective perspectives and separate Judgment function;
- the additional Operator, Skeptic, Visionary, Customer, and Finance lenses;
- the four recovered custom skill identifiers;
- eight user-proposed Catalyst/perspective pairings;
- five candidate affinities explicitly left UNASSIGNED / OPEN;
- AURA's proposed internal Conference Room and its unresolved relationship to L6 / Cerberus Observatorium;
- Trifron Vultus Equilibrium transistor as DEFINITION PENDING;
- source-reinspection requirements and roster/HUD conflicts.

The matrix is **PROPOSAL / RECOVERY SYNTHESIS**, not implementation evidence. It does not create autonomous agents, assign runtime skills, or grant execution authority. The detailed matrix and this master architecture share the same HOLD / UNSEALED posture.


## 17. Additive cognition recovery evidence update

The Pantheon–Perspective–Skill Matrix received a source-recovery addendum on 2026-12-31. It now cross-references the pinned Perspective Engine Registry, Perspective/Judgment integration record, 14-Catalyst recovery record, OSync Pantheon loadout Kotlin catalog, Pantheon Skill/Frame recovery, and AVINYA/AURAVENA organism master.

The addendum upgrades the existence of the 13 perspective definitions and their non-authority contract to **SOURCE-CONFIRMED AS DOCUMENTATION** at the cited historical repository revision. It does not upgrade them to implemented runtime engines. The Pantheon roster and loadout contract vocabulary are source-confirmed in recovery documentation and a Kotlin enum/registry; runtime deployment and actual skill execution remain unverified.

The five candidate affinities remain unassigned. The KAIROS / Claude / GEMINI and ANDELUALX / CLAUDE historical records remain separately visible. Exact files `04_pantheon_lens_architecture.md` and `03_pantheon_armory_and_aura_manifestations.md` were not located by the bounded repository search; related recovery records were found. See matrix §12 for exact pinned links and search limitations.

No Kotlin source was changed, no tests/builds were run, and no runtime behavior was verified.


## 18. Pantheon test-pairing and identity clarification update

The Pantheon–Perspective–Skill matrix now records the user's five proposed test pairings (Greed–MKMINI/NEMOTRON; Envy–PERPLEXITY/GEMINI; Endangering–META_INSTRUCT/KAIROS; Kid–CASCADE/PRIMUS001; Fool–GROK/ANDELUALX). MANUS remains unassigned to these five pairings and is retained as a neutral bridge/translation-contract specialist. These are proposed relationships only, not tested or exclusive assignments.

The user explicitly clarified **ANDELUALX is Claude**. Seat 08 remains ANDELUALX—Claude; Seat 07 remains GEMINI. Claude is not a separate Catalyst or additional seat. Historical conflicting references remain preserved as historical source records but do not override this identity clarification.

The three next research tracks are queued in the matrix: Conference Room reconciliation; language/rune registry reconciliation (123/127/132, planetary metals, elements, REG-01–REG-05, DEC-001); and Meridian Pass 07 dependency planning. Queueing these tracks does not authorize implementation.

See matrix §§13–15. Posture remains HOLD / UNSEALED · AUTHORITY_EFFECT: NONE · NAMING_FREEZE: ACTIVE.

---

## 19. Kernel audit cross-check integration — 2026-12-31

**Integration status:** ADDITIVE ARCHITECTURE UPDATE · PROPOSAL / READ-ONLY  
**Recovery posture:** HOLD / UNSEALED · **AUTHORITY_EFFECT:** NONE · **NAMING_FREEZE:** ACTIVE  
**Code mutation:** NONE · **Build/test execution:** NONE · **Runtime verification:** NOT PERFORMED

This section integrates the source findings from `docs/recovery/KERNEL_AUDIT_CROSSCHECK_2026-12-31.md` into the combined kernel architecture. The cross-check note remains the detailed evidence ledger; this section is the architecture-facing synthesis. Findings from different branches are not interchangeable.

### 19.1 Snapshot and branch boundaries

- Current-main snapshot inspected: `auraframefx-jpg/AURAMFRAME-Leviathan-` at `bb453dd73e84d7322b5dfa3d7afca090e0653465`.
- Candidate integration branch: `alpha/unification-integration-2026-12-28`.
- The candidate branch is materially divergent from current main: 149 commits ahead and 159 behind, with merge base `2bcc9e7fcd348335fe506105242e6bf0e04729fa`.
- Candidate-only changes are not current-main implementation and are not presumed safe to merge.
- Lineage C remains associated with private `auraframefx-jpg/Project-Leviathan-`, branch `audit/legacy-regensis-coderabbit-2026-12-19`, commit `619cf25edbc8cdc360c59957d7c3a049ac9b8b15`. The private source was not freshly reproduced in this pass; its findings retain prior-pass status.

### 19.2 Evidence Verification stage — SOLVE and evidence processing

**Current-main `SolveEngine.kt`: SOURCE-INSPECTED**
- Path: `kernel-core/src/main/kotlin/dev/aurakai/kernel/pipeline/SolveEngine.kt`.
- Blob: `04621e5394eb4ca5d6d825005c51853a9905e611`.
- Its private `digest()` uses a 31-based character accumulator converted to unsigned hexadecimal. It is not SHA-256.
- The resulting value is used in `Provenance.sourceDigest` and `AshId` construction.
- A separate cryptographic digest elsewhere does not upgrade this raw-input digest. Digest fields must identify algorithm, canonicalization, domain, and exact bytes covered.

**Current-main `EvidencePipeline.kt` / `CognitiveKernel.kt`: SOURCE-INSPECTED**
- `EvidencePipeline.kt` blob: `3a2d575679b0c92b431fab6ca40e853cd3cf2554`.
- `CognitiveKernel.kt` blob: `97c7a5a26d503ab89e5de120bbc534f555d03908`.
- Both process overlapping evidence responsibilities. `CognitiveKernel.ingest()` classifies relationships, groups independence, weights evidence, and hashes raw content with SHA-256. `EvidencePipeline.processEvidence()` repeats part of that work but assigns `provenanceHash = raw.id`, a placeholder.
- Current-main `CognitiveKernel` computes a supporting subset but derives `hasIndependentEvidence` from total grouped representative count rather than supporting groups.

**Candidate branch comparison — SOURCE-INSPECTED, NOT CURRENT MAIN**
- Candidate `EvidencePipeline.kt` blob `916e7c4075c0060b77b5f4486dfa342fb792e43b` hashes `raw.rawContent` with SHA-256.
- Candidate `CognitiveKernel.kt` blob `5a604e2822527a3953030cd7c8d25a319c1351ed` delegates to the shared pipeline and counts groups containing supporting evidence while retaining contradiction groups separately.
- Caller-supplied source type/author identity do not authenticate origin or establish independent provenance. Caller traces and source-authentication boundaries remain required.

### 19.3 Receipt Validation and Execution Admission — AtomicReceiptLedger

**Current-main `AtomicReceiptLedger.kt`: SOURCE-INSPECTED**
- Path: `kernel-core/src/main/kotlin/dev/aurakai/kernel/verification/AtomicReceiptLedger.kt`.
- Blob: `ad269eca9be9aa2bdee367d10b76ee4b22bf539f`.
- Current main checks receipt replay and ledger-local nonce replay, then calls `EpochNonce.consume(epochNonce.nonceValue)` without checking its Boolean result before recording the receipt.
- `createIsolated()` creates an instance with its own synchronized critical section and ledger-local maps. Synchronization is instance-local; ledger and nonce registry are process-local.
- Epoch validation occurs separately in the admission path. This does not establish one atomic epoch-check / receipt-consumption / nonce-consumption transaction.

**Candidate branch comparison — SOURCE-INSPECTED, NOT CURRENT MAIN**
- Candidate blob: `57e3f9c0d2fe51a8e9a8353142ec2018bf377f57`.
- Candidate checks the Boolean result of `EpochNonce.consume()` and rejects shared-registry replay.
- It still documents process-local storage; durable replay protection across restarts is not established. Ledger-local maps and sequence state remain instance-local.

**Architecture requirement:** retain the full transaction contract in §7.3–§7.5. A narrow Boolean-check correction is not proof of atomicity across epoch changes, receipt consumption, nonce consumption, idempotency, token issuance, process boundaries, or restarts. Each atomicity and durability scope must be named and independently verified.

### 19.4 KernelEvaluationCoordinator — candidate-only orchestration

- Current-main path `kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/KernelEvaluationCoordinator.kt`: NOT PRESENT in the inspected current-main tree.
- Candidate branch contains the file, blob `1fbf89d1dbcbba18970a077d3111c738c76978f7`; associated test source blob `8c95ad6e8352485e41680c9186caef05038f1dc3`.
- The candidate coordinator joins cognitive evidence ingestion with separate hypothesis/observation verification; requires explicit raw-evidence-to-ASH bindings; validates uniqueness and one-to-one mapping; captures observation digests and a falsification-trace digest; and exposes a separate `authorize()` step after evaluation prerequisites pass.
- `operationBindingDigest` is optional. The same verification receipt payload digest is used for `SnapshotBinding.blueprintDigest` and `snapshotDigest`; whether these are intended to be distinct remains unresolved.
- The candidate explicitly states its kernel token is not a host invocation receipt; host adapters must bind and validate operation, destination, and payload.
- No production runtime consumer/wiring was established by this review. Test source exists but was not executed.

**Disposition:** candidate-only source evidence. Do not represent this coordinator as current-main behavior or a production-connected path until callers and runtime wiring are traced.

### 19.5 Memory continuity — Lineage C

Prior-pass findings for private `Project-Leviathan-` Lineage C remain open:
- **MEM-C-001:** immutable DataStore hit reportedly still writes to `L1_Memory_Store` and Firestore; `record()` reportedly writes L1 only.
- **MEM-C-002:** `initialize()` reportedly logs a bloodline marker without restoring `_identityState`.
- Additional prior-pass concerns: unencrypted DataStore serializer and memory-cache Firestore configuration.

The private repository source could not be freshly fetched in this cross-check. These are PRIOR-PASS SOURCE-REPORTED findings, not newly reproduced and not fixed. Reopen the exact branch/commit, trace callers and deletion/clear paths, and preserve the three memory lineages A/B/C as separate stores until behavior and data ownership are established.

### 19.6 COAGULA implementation search

`CoagulaEngine.kt` was not located in the inspected current-main search. `SolveVerifyCoagulaEngines.kt` also remains not located in the recovered search. A bounded search miss is not proof of nonexistence in private archives, unindexed branches, Drive, or other repositories.

**Disposition:** UNKNOWN / NOT LOCATED. Do not invent an implementation or treat the architectural contract as implemented.

### 19.7 Consolidated defect and evidence register

| Area | Evidence state | Open issue / next proof |
|---|---|---|
| SolveEngine digest | Current-main source inspected | Replace/segregate rolling digest only after consumer and serialization contract audit; SHA-256 requirement remains unmet |
| EvidencePipeline / CognitiveKernel | Current-main and candidate source inspected | Trace all callers; candidate refactor is not current main; authenticate provenance independently |
| AtomicReceiptLedger | Current-main and candidate source inspected | Verify nonce Boolean, epoch race, transaction atomicity, isolation, durability and restart semantics |
| KernelEvaluationCoordinator | Candidate-only source inspected | Trace callers and production wiring; distinguish snapshot and blueprint digests |
| MEM-C-001 / MEM-C-002 | Prior-pass source-reported; not freshly reproduced | Reopen private source and trace initialization, writes, callers, deletion and clear paths |
| CoagulaEngine.kt | Not located | Continue archive, branch and Drive search |
| SolveVerifyCoagulaEngines.kt | Not located | Continue archive and source search |

### 19.8 Required next recovery pass

1. Trace all candidate-branch callers of `KernelEvaluationCoordinator`; distinguish tests, prototypes, and production runtime paths.
2. Inspect coordinator tests as source only; test-file presence is not test execution or a pass.
3. Compare `EpochNonce`, admission, and epoch-transition implementations across current main and candidate branch, including `createIsolated()` behavior.
4. Trace all `SolveEngine.solve()` consumers and every digest comparison before proposing a replacement.
5. Trace all production and test callers of `EvidencePipeline` and `CognitiveKernel` on both refs.
6. Reopen private Lineage C at its exact branch and commit; trace all writes, reads, initialization, deletion and clear operations.
7. Continue archive searches for `CoagulaEngine.kt` and `SolveVerifyCoagulaEngines.kt`.

**No remediation is implied by this integration.** This update records source findings and architecture requirements only. No Kotlin/Python source edits, builds, tests, merges, deployments, host operations, or authority changes were performed.

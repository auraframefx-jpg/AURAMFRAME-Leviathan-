# Recovery Continuation — Pass 11
## Live Leviathan kernel, memory, admission, and host-boundary reconciliation

**Inspection baseline:** `auraframefx-jpg/AURAMFRAME-Leviathan-`, branch `main`  
**HEAD:** `9d38a49032c7f613517c32b8e5e33b7e767ad60f`  
**Parent:** `cccb28237161d70b3da85f0ed263a01b6d7a19a3` (Pass 10)  
**Tree:** `d12202cc686782c4f0ecfecc3d930064d3634a04`  
**Tree inventory:** 437 entries = 268 blobs + 169 directories; recursive response not truncated.  
**Status:** SOURCE-DERIVED, selected current-main source inspection. No source edits, builds, tests, scripts, binaries, or runtime operations performed.

---

## 1. Baseline and repository composition

The current `main` tip is a single-parent CI continuity commit with message `ci: append build continuity checkpoint`. Its parent is Pass 10. This confirms repository advancement, not a successful build or test.

Current root Gradle settings include exactly:
1. `:kernel-core`
2. `:language-core`
3. `:shared-core`
4. `:desktop-bridge`
5. `:tools:mt-reg-validator`

The tree also contains `homunculus-boundary`, `LegalPilot`, `kernels`, `windows-host`, and other preserved directories. Their presence in Git does not mean they are included in the active Gradle project graph.

Build boundary observations:
- `kernel-core` is a Kotlin/JVM module targeting JVM 21; it uses JDK APIs including `MessageDigest`, `System.currentTimeMillis`, `System.nanoTime`, and Java concurrent collections.
- `language-core` uses the Kotlin/JVM plugin, despite comments describing it as platform-independent. No KMP common source set is present in this module.
- `shared-core` is Kotlin Multiplatform with JVM and iOS targets; its inspected `RuntimeDescriptor` is descriptive host metadata only.
- `desktop-bridge` is a JVM adapter depending on `:kernel-core` and `:shared-core`.
- No Android target is included in the current root settings.

This is a JVM kernel plus selected host/shared/language modules, not a proof of Android or multi-host runtime integration.

## 2. Memory and persistence: current destination code

A current-main source-tree scan shows no production Room, DataStore, SQLite, file-backed memory repository, vector database, or embedding store in the active kernel modules.

The durable-memory gap remains open:
- `AshLedger` is a process-local singleton using `ConcurrentHashMap` and `CopyOnWriteArrayList`.
- `AtomicReceiptLedger` is a process-local singleton using concurrent maps and an atomic sequence.
- `QuarantineRegistry`, `KernelEpochManager`, and `AuthoritativeThermalMonitor` are in-memory objects.
- `AuraPulseGate` stores active tasks and failed-procedure digests in process-local maps/sets.
- No persistence adapter, startup restoration path, retention/deletion policy, or cross-process recovery mechanism was found in the current destination source tree.

### 2.1 AshLedger: implemented type, incomplete production connection

Current file: `kernel-core/src/main/kotlin/dev/aurakai/kernel/verification/AshLedger.kt`  
Blob: `2e7a0e1ba5f8989168706508089c309d8bc4e884`

Implemented:
- append-only-by-ID observation insertion;
- duplicate-ID mutation rejection;
- quarantine-scar recording;
- epistemic transition recording;
- immutable list wrappers on returned collections;
- singleton and isolated test factory.

Limitations / connection status:
- State is only in memory; comments describing permanent lineage do not establish durability.
- `AuraPulseGate` receives the singleton but its inspected production class does not call `appendObservation`, `recordQuarantineScar`, or `recordTransition`.
- Targeted current-source search found `appendObservation`, `recordQuarantineScar`, and `recordTransition` declarations and test call sites, but no active production writer call sites.
- `AshLedger` stores supplied `AshRecord` references; `Provenance.parentGraph` remains a public constructor property separate from the defensive `parents` copy. Deep immutability of the full stored object graph is therefore not established.

Classification: IMPLEMENTED in-memory ledger; production ingestion connection UNKNOWN / NOT SHOWN; durable persistence MISSING.

### 2.2 AtomicReceiptLedger: connected to admission, process-local

Current file: `kernel-core/src/main/kotlin/dev/aurakai/kernel/verification/AtomicReceiptLedger.kt`  
Blob: `ad269eca9be9aa2bdee367d10b76ee4b22bf539f`

`ExecutionAdmissionGate.authorize()` calls `AtomicReceiptLedger.getInstance().consume(receipt.id, proposal.epochNonce)`. The ledger synchronizes its own `consume` method and checks receipt and nonce reuse in its own maps.

Review points:
- `EpochNonce.consume(epochNonce.nonceValue)` returns a Boolean, but `AtomicReceiptLedger.consume()` does not check that return value.
- The ledger-local synchronized check is not a shared transaction across multiple `AtomicReceiptLedger` instances; `createIsolated()` exposes additional instances.
- The ledger and nonce registry are process-local and cannot establish replay protection across process restart.
- `EpochNonce` generation hashes epoch, wall-clock time, and `System.nanoTime()`; this is not a cryptographically secure random nonce source.
- Epoch validity is checked in `ExecutionAdmissionGate` before consumption; the epoch check and consumption are separate operations.

Classification: IMPLEMENTED in-memory replay ledger, connected to one admission path; cross-instance, epoch-transition, cryptographic nonce quality, and restart guarantees remain unresolved.

## 3. Evidence evaluation: duplicated and weakly coupled stages

Current files:
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/CognitiveKernel.kt` — blob `97c7a5a26d503ab89e5de120bbc534f555d03908`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/EvidencePipeline.kt` — blob `3a2d575679b0c92b431fab6ca40e853cd3cf2554`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/RelationshipClassifier.kt` — blob `f602f497dd2aa0f9d49c99f768ba01a80ea12ee8`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/IndependenceResolver.kt` — blob `092885468b94ce11798ee553486949ba7d5a8c18`

Findings:
- `CognitiveKernel.ingest()` independently performs relationship classification, independence grouping, weighting, and SHA-256 of raw content.
- `EvidencePipeline.processEvidence()` duplicates part of this process but sets `provenanceHash = raw.id`, explicitly a placeholder rather than a content digest.
- The two processing paths therefore have divergent provenance-hash semantics.
- `CognitiveKernel` calculates `supporting` representatives but does not use that collection when setting `hasIndependentEvidence`; it uses `groupedRepresentatives.size >= 2`. Two distinct groups are not necessarily two supporting sources.
- `ContentDrivenRelationshipClassifier` relies on hard-coded text markers and returns UNRESOLVED otherwise. It does not use `RawEvidenceItem.relationshipHint`.
- `LineageIndependenceResolver` collapses CANON and INTERNAL into one group, and groups EXTERNAL_AUDIT / CONFIG by author ID. The independence claim is only as sound as the claimed source type and author identity supplied at ingress.
- `VerificationGate` validates runtime/causal receipts through injected interfaces. No production `ReceiptValidator` or `L4Store` implementation was found in the current source tree; tests use fakes.

High-priority review: supporting-evidence sufficiency must be distinct from total distinct-group count; raw evidence provenance hashing must not differ between alternate processing paths; claimed source identity must not silently become verified independence.

## 4. Provenance and SOLVE

Current files:
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/epistemic/Provenance.kt` — blob `fb0ba16d430c4b5b0d53f29b4ea3c73bb276a886`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/pipeline/SolveEngine.kt` — blob `04621e5394eb4ca5d6d825005c51853a9905e611`

The provenance record retains source ID, timestamp, raw original value, URI, methodology, and parent lineage. However:
- the default `sourceDigest` uses Kotlin `hashCode()`;
- `SolveEngine.digest()` is a simple 31-based character accumulator, not SHA-256;
- `Provenance.computeDigest()` applies SHA-256 to a serialized record containing that weaker source digest; it does not make the source digest itself a cryptographic digest of the raw input.
- `parentGraph` is exposed as a constructor property; `parents` is a sorted defensive copy. The original property and the defensive view are not the same storage object.

Classification: provenance structure IMPLEMENTED; cryptographic source-digest semantics and deep immutability need correction/review before relying on the fields as integrity evidence.

## 5. Execution admission and authority boundary

Current file: `kernel-core/src/main/kotlin/dev/aurakai/kernel/brain/CognitiveBrainRuntime.kt`.

Implemented distinctions:
- TriggerProposal is a proposal object.
- VerificationReceipt is separately minted by VerificationEngine.
- ExecutionAdmissionGate returns a sealed Authorized/Denied decision.
- AuthorizedActionToken is emitted only after checks and receipt/nonce consumption.
- thermal, quarantine, epoch, veto, VERIFIED status, snapshot-binding presence, and proposal reuse checks are performed.

Open gaps:
- `TriggerProposal.actionType` remains a free-form String.
- `TriggerProposal.isExecuted` is caller-supplied data and cannot itself prove execution; replay protection instead depends on the receipt/nonce ledger.
- SnapshotBinding checks compare stored digest strings and require nonblank trace/observation fields; the gate does not receive a live source snapshot to recompute immediately before a host side effect.
- Epoch validation and receipt consumption are separate operations.
- No host-side adapter revalidation of AuthorizedActionToken immediately before a physical side effect was established in this pass.
- No asymmetric signature or external cryptographic key custody is provided by Kotlin internal/private visibility alone.

## 6. Homunculus boundary: source exists, root build excludes it

Current files:
- `homunculus-boundary/README.md` — blob `747c67190c2f59bffee0ed797755bc5ba69dc4a3`
- `authorization/Authorization.kt` — blob `b291a382c66b0ff019f4fcbb311acbd08d601637`
- `contracts/CapabilityContracts.kt` — blob `9405ba0d565cb0a199afbaf10a4b82bf55e99a2b`
- `privacy/PrivacyAndEgress.kt` — blob `92571b1f350b3c9a886d1e3abace09fdccf7286e`
- `router/LocalFallbackCoordinator.kt` — blob `62a7d942756413c58ebc54f215e5662dc5f07627`

Implemented as isolated source contracts:
- capability identity, purpose, locality, maturity, risk, and classification;
- bounded authorization grants with scope, destination, purpose, expiry, and risk ceilings;
- request-bound confirmation for Tier 3 and unconditional Tier 4 denial;
- external egress review;
- local fallback as a second capability request with separate grant/admission.

Limitations:
- `homunculus-boundary` is absent from root `settings.gradle.kts`; it is not part of the active Gradle project graph.
- README explicitly says the module does not execute capabilities, make network calls, implement redaction, or provide persistence.
- `MinimizedContext` is a declaration that upstream minimization occurred; the filter does not prove it.
- `AuthorizationContract.constraints` contains max invocations, timeout, and hardware-verification fields, but the inspected `AdmissionEvaluator` does not enforce those fields.
- ConfirmationVerifier defaults to deny; a real trusted confirmation source is not established.
- Audit references are correlation IDs, not cryptographic receipts.
- Unit test source exists, but no build/test run was performed in this pass.

Classification: PARTIAL / ISOLATED boundary implementation; build inclusion and runtime connection MISSING / NOT SHOWN.

## 7. Desktop ingress and host bridge

Current files:
- `desktop-bridge/src/main/kotlin/dev/aurakai/desktop/bridge/KernelIngressDispatcher.kt` — blob `df056846de38dab8d755a1fadc2aa6810676f158`
- `desktop-bridge/src/main/kotlin/dev/aurakai/desktop/bridge/DesktopHttpServerBridge.kt` — blob `80a3a6b87c080ceadd0b446945178d9650db2947`
- `desktop-bridge/src/main/kotlin/dev/aurakai/desktop/WindowsRuntimeAdapter.kt` — blob `6f2f94d96b25a9733af978a49ae6d3af4d8019f4`

Findings:
- Desktop HTTP server binds to loopback `127.0.0.1`, not all interfaces.
- No request authentication, body-size limit, or rate limit is visible in the bridge.
- JSON parsing is lenient and ignores unknown keys.
- Invalid epistemic level silently defaults to L1_DOCUMENTED; invalid source type silently defaults to INTERNAL; invalid relationship hint silently defaults to NONE.
- The ingress payload has no causal-receipt field.
- The ingress runtime receipt exposes only receipt ID, attestation token, and verifier ID; the DSL fills code/input/environment/trace hashes with fixed placeholder strings.
- The current desktop bridge test uses a fake validator that returns true and a no-op L4Store. It proves the test harness can exercise the HTTP route, not production receipt verification or durable storage.
- RuntimeDescriptor is descriptive metadata and does not confer permission or authority.

High-priority review: malformed source labels must not silently become INTERNAL; bridge payload acceptance must be bounded; receipt placeholders and test fakes must not be confused with production attestations.

## 8. Current memory / kernel / boundary relationship

| Function | Current destination evidence | Status |
|---|---|---|
| Raw observation | ASH records + SOLVE engine | IMPLEMENTED, in-memory object creation |
| Observation ledger | AshLedger | IMPLEMENTED in memory; production writer NOT SHOWN |
| Evidence classification | CognitiveKernel + marker classifier | IMPLEMENTED, heuristic |
| Independence | LineageIndependenceResolver | IMPLEMENTED, claimed-source dependent |
| Verification receipt | VerificationEngine | IMPLEMENTED in memory |
| Runtime receipt validation | ReceiptValidator interface | IMPLEMENTATION NOT FOUND in current tree |
| Durable receipt store | L4Store interface | IMPLEMENTATION NOT FOUND in current tree |
| Replay protection | AtomicReceiptLedger | IMPLEMENTED, process-local |
| Durable memory | Room/DataStore/vector adapter | NOT FOUND in current destination tree |
| Capability authorization | Homunculus contracts | SOURCE EXISTS; root build excludes module |
| Host ingress | Desktop HTTP bridge | IMPLEMENTED adapter; test uses fakes |
| Language | language-core JVM module | IMPLEMENTED source and tests; no runtime integration claim |

## 9. Reconciliation and next inspection sequence

Do not copy legacy storage implementations into the kernel. Preserve their data semantics and lineage while specifying ports/adapters separately.

Next source passes:
1. Trace all call sites and state transitions through `VerificationEngine`, `VerificationReceipt`, `DomState`, `ExecutionAdmissionGate`, and host consumers.
2. Inspect all current-main kernel tests and compare test assertions to production call paths; do not run them unless separately authorized.
3. Trace Aura Pulse task state, revocation, pause/resume, failed procedure handling, and ledger linkage.
4. Inspect language-core AST, Unicode snapshot, Nine Runes, geometric protocol, and loadout contracts as a separate source pass.
5. Reconcile legacy memory stores against the current destination's missing persistence adapters, preserving the difference between conceptual memory lineage and implementation.
6. Continue full legacy recovery inventory review before any inventory transfer.

**Boundary:** This is selected source inspection of current `main`, not a complete review of all 268 blobs, not a generated call graph, not a Hilt/runtime graph, and not a test/build/runtime verification. No source code was modified.
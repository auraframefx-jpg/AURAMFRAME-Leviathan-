# Kernel Cross-Lineage Trace & Implementation Pass 01

**Branch:** `recovery/unified-kernel-master-2026-12-31`  
**Base snapshot:** `bb453dd73e84d7322b5dfa3d7afca090e0653465`  
**Implementation commits:**  
- `45deb578e9c92db15ba78ac4b20ba90f425f770b` — centralize evidence resolution and SHA-256 provenance
- `c282e509f8e6e1baa905e1ec331a81139ead9489` — count only independent supporting evidence
- `877157e2ba5f7e7c31495b8bc9702954aef826c4` — SHA-256 SOLVE source digest
- `b278324d94d0b940d148a394de490f2fb0951964` — evidence independence regression test
- `626eabd98c53be828c712820d43c287323f07e38` — SOLVE digest regression test

**Status:** IMPLEMENTED (code and test source written) · TEST EXECUTION NOT PERFORMED · RUNTIME NOT VERIFIED  
**Scope:** kernel-core only; UI and host presentation excluded.  
**Authority effect:** NONE. This pass changes implementation behavior only within the reviewed evidence-processing and source-digest paths; it does not grant execution authority.

---

## 1. Cross-lineage source basis

The working integration target is one logical kernel with historical implementation lineages preserved. The target is not a claim that every historical codebase is already merged into one executable artifact.

| Lineage | Source identity | Contribution to this pass | Disposition |
|---|---|---|---|
| Public Kotlin/JVM | `auraframefx-jpg/AURAMFRAME-Leviathan-`, package `dev.aurakai.kernel` | `SolveEngine`, `EvidencePipeline`, `CognitiveKernel`, verification contracts | Active implementation target |
| Public integration branch | `integration/coagulate-2026-12-22` | Candidate alternative implementations and tests | Compare before migration; not assumed merged |
| Private KMP contract lineage | `Project-Leviathan-`, package `org.leviathan.kernel` | Typed structural contracts and proposal-shape validation | Contract reference; no runtime authority inferred |
| Legacy ReGenesis | private audit branch `audit/legacy-regensis-coderabbit-2026-12-19` | Historical cognition, orchestration, memory and host behavior | Recover selectively; not imported wholesale into kernel |

The KMP contract lineage explicitly separates structural shape acceptance from evidence receipts, nonce validation, authorization and execution. That separation is retained.

### Source packets cross-referenced

- `01_MASTER_SYNTHESIS.md` — source-preserving architecture and language recovery map. It expressly instructs readers to use the master as a map, not a replacement for underlying source files.
- `AURAKAI_NotebookLM_Master_Handoff.md` — data-feeding/evidence-assimilation proposal; status is specified/experimental, with implementation and conformance unverified. It requires raw-byte hashing before normalization, provenance retention, independence-aware association, falsification and separate admission.
- Public repository files at the base snapshot and their current branch versions, as identified below.
- Prior recovery records: Recovery Continuation Pass 11; Unified Organism and Kernel Boundary; Pantheon Catalog / Execution Admission Reconciliation.

**Newbie-v2 and Return:** neither primary source was positively identified by exact name in the Library retrieval pass used for this implementation. They remain required inputs for the next cross-lineage reconciliation. No contents or decisions are attributed to them in this document. Related handoff and master-synthesis files are not substituted for either source.

## 2. Responsibility trace

| Responsibility | Existing implementation evidence | Current disposition |
|---|---|---|
| `SOLVE` | `pipeline/SolveEngine.kt` creates ASH observations and provenance | Hardened source digest to SHA-256 in this pass |
| `VERIFY` | `verification/Verification.kt`, `engine/VerificationGate.kt` | Separate receipt and gate paths retained; integration remains open |
| `COAGULA` | No implementation located in the bounded current-main scan | UNKNOWN / NOT LOCATED; no stub invented |
| `EVALUATE` | `engine/CognitiveKernel.kt`, `engine/EvidencePipeline.kt` | Consolidated evidence resolution into one shared path |
| `ADMIT` | Admission/token code and prior reconciliation documents | Separate from verification; host revalidation gaps remain open |
| `REFUSE` | Refusal and boundary contracts across kernel lineages | Trace refusal codes and fail-closed behavior in a later pass |
| `REMEMBER` | ASH/provenance, receipt ledger and memory contracts | Persistence and durable lineage remain unresolved |
| `IMAGINE` | Cognitive/planning and legacy orchestration material | Outside deterministic kernel authority |
| `REFLECT` | Falsification, contradiction handling and reconciliation paths | Must preserve dissent and uncertainty; not an authority source |

The nine verbs are coverage responsibilities, not nine independent kernels.

## 3. Changes implemented

### 3.1 One evidence-resolution path

Before this pass, `EvidencePipeline` and `CognitiveKernel.ingest` independently performed overlapping work:
- relationship classification;
- independence-group resolution;
- source weighting;
- provenance digest assignment.

The pipeline previously assigned `raw.id` as `provenanceHash`, while the cognitive path computed SHA-256 over raw content. This made the same evidence receive different provenance-hash semantics depending on the entry path.

**Change:** `CognitiveKernel` now delegates classification, independence grouping, weighting and raw-content SHA-256 digesting to `EvidencePipeline`. The original `RawEvidenceItem` remains attached to each resolved record.

Files:
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/EvidencePipeline.kt`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/CognitiveKernel.kt`

### 3.2 Independent support means supporting groups

Previously, `hasIndependentEvidence` used the total number of grouped representatives. A group whose relationship was contradictory or unresolved could therefore contribute to the independent-support threshold.

**Change:** the threshold now counts only grouped representatives classified as `SUPPORTS`, requiring at least two distinct independence groups. Contradictions remain separately represented and can trigger the existing contradiction path.

A focused regression test constructs one supporting group and one contradictory group that share a lineage group. It asserts that the candidate has no independent support and does retain an independent-contradiction signal.

File:
- `kernel-core/src/test/kotlin/dev/aurakai/kernel/engine/CognitiveKernelEvidenceTest.kt`

### 3.3 SOLVE source digest

Previously, `SolveEngine.digest` used a 31-based character accumulator and emitted an unsigned hexadecimal value. That was not a cryptographic digest.

**Change:** SOLVE now computes SHA-256 over the exact UTF-8 bytes of the input string. The digest is used consistently in `Provenance.sourceDigest` and the ASH identifier construction.

A known-vector test uses input `abc` and expects the standard SHA-256 digest.

Files:
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/pipeline/SolveEngine.kt`
- `kernel-core/src/test/kotlin/dev/aurakai/kernel/pipeline/SolveEngineTest.kt`

**Security limitation:** SHA-256 detects content differences only when compared with a trusted recorded digest. It does not prove source authenticity, trusted acquisition, or truth.

## 4. Test plan added

| Test | Expected property | Source status |
|---|---|---|
| Evidence content `abc` | SHA-256 known vector | Test source created; not executed |
| SOLVE input `abc` | SHA-256 known vector in ASH provenance | Test source created; not executed |
| Supporting vs contradictory lineage group | Contradiction/unresolved groups cannot satisfy independent-support threshold | Test source created; not executed |
| Existing evidence grouping | Internal repetitions remain one independence group | Existing test retained; not executed |
| Existing contradiction classifier | Audit refutation remains classified as contradiction | Existing test retained; not executed |

No build or test result is claimed. The GitHub file writes and subsequent fetches verify that the source files exist on the named branch; they do not verify Kotlin compilation or test behavior.

## 5. Cross-lineage integration order

1. **Contract comparison:** compare the public JVM domain types against the private KMP `OperationEnvelope` and boundary contracts. Record semantic mismatches before adapting either side.
2. **Evidence contract:** define one raw-evidence identity, byte/content representation, provenance digest, timestamp semantics, relationship classification and independence-group contract.
3. **Verification contract:** keep observation verification, receipt validation and falsification outcomes distinct.
4. **Admission contract:** bind an admission decision to the exact proposal, receipt, target, payload, audience, scope and expiry.
5. **Host contract:** require host-side revalidation immediately before side effects and record observed outcomes independently.
6. **Memory contract:** establish append-only, durable lineage and restart-safe replay behavior before claiming durable exactly-once semantics.
7. **Runtime parity:** compare JVM and KMP behavior with shared vectors and adversarial fixtures.
8. **Migration:** move only behaviorally equivalent contracts, preserving source commit and lineage references.
9. **Verification:** run named tests against a named commit, retain logs and independently inspect the result.

## 6. Open blockers retained

- `COAGULA` implementation is still not located in the bounded main scan.
- `VerificationEngine` and `CognitiveKernel/VerificationGate` remain distinct paths; no end-to-end production wiring has been established.
- The receipt ledger remains process-local; restart-safe replay protection is not established.
- The return value of `EpochNonce.consume` is not checked in the inspected main implementation.
- Nonce generation and receipt consumption do not yet establish a durable atomic transaction.
- A stored snapshot digest comparison is not equivalent to recomputing the live snapshot immediately before host execution.
- Caller-supplied `isExecuted`-style state is not observed execution evidence.
- Host adapters must independently validate operation, destination, payload, audience, scope and expiry.
- No cryptographic signature/key-custody claim is made for internal Kotlin visibility or SHA-256 hashes.
- Newbie-v2 and Return primary sources remain unlocated and must be cross-referenced before their unique open items are closed.
- Tests have been added but not run; build, test and runtime status remain unverified.

## 7. Preserved boundaries

- `DATA ≠ AUTHORITY`
- `EVIDENCE ≠ INTERPRETATION`
- `HYPOTHESIS ≠ FACT`
- `REPETITION ≠ INDEPENDENT EVIDENCE`
- `CONSENSUS ≠ VERIFICATION`
- `PROVENANCE SURVIVES TRANSFORMATION`
- `VERIFICATION ≠ AUTHORIZATION`
- `AUTHORIZATION ≠ EXECUTION`
- `DISCOVERY ≠ AUTHORIZATION`
- `CAPABILITY ≠ PERMISSION`
- `HISTORY ≠ CURRENT_STATE`
- `Я ≠ R`

No UI, host, Android, cloud, model-provider or orchestration dependencies were added to `kernel-core` in this pass.

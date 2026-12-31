# Kernel Audit Cross-Check — 2026-12-31

**Disposition:** ADDITIVE DOCUMENTATION UPDATE · HOLD / UNSEALED  
**Authority effect:** NONE · **Implementation effect:** NONE · **Build/test execution:** NONE  
**Inspection repository:** `auraframefx-jpg/AURAMFRAME-Leviathan-`  
**Destination branch:** `recovery/unified-kernel-master-2026-12-31`  
**Current main observed:** `bb453dd73e84d7322b5dfa3d7afca090e0653465` (`ci: append build continuity checkpoint`, 2026-12-31T21:46:26Z)

## 1. Scope and evidence boundary

This note cross-checks the recent kernel recovery notes against the repository's current main and the separate `alpha/unification-integration-2026-12-28` candidate branch. It is a documentation-only update on the existing recovery branch. No source code, tests, build files, branch topology, or authority settings were changed.

Repository metadata confirms:
- `AURAMFRAME-Leviathan-` is public; default branch `main`.
- `Project-Leviathan-` is private; the connected GitHub source search did not return Lineage C files in this pass. Its prior Lineage C inspection remains a prior-pass report, not a fresh reproduction here.
- Current main's latest observed commit is `bb453dd73e84d7322b5dfa3d7afca090e0653465`.
- The candidate branch `alpha/unification-integration-2026-12-28` exists and is materially divergent from current main: compare reports 149 commits ahead and 159 behind, with merge base `2bcc9e7fcd348335fe506105242e6bf0e04729fa`. Treat it as a separate source lineage, not current-main implementation.

## 2. KernelEvaluationCoordinator

**Main:** `kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/KernelEvaluationCoordinator.kt` was not found at current main (`bb453dd...`).  
**Candidate branch:** present on `alpha/unification-integration-2026-12-28`, blob `1fbf89d1dbcbba18970a077d3111c738c76978f7`; associated test blob `8c95ad6e8352485e41680c9186caef05038f1dc3`.

Source-inspected behavior:
- Joins cognitive evidence ingestion with separate hypothesis/observation verification.
- Requires explicit raw-evidence-to-ASH bindings and validates uniqueness / one-to-one mapping.
- Captures observation digests and a falsification-trace digest.
- Exposes a separate `authorize()` step after evaluation prerequisites pass.
- Makes `operationBindingDigest` optional.
- Uses the verification receipt payload digest for both `SnapshotBinding.blueprintDigest` and `snapshotDigest`; intended distinction remains unresolved.
- Explicitly states the returned kernel token is not a host invocation receipt; host adapters must bind and validate operation, destination, and payload.
- No production runtime consumer/wiring was established by this source review. Tests exist but were not executed.

**Status:** SOURCE-INSPECTED on candidate branch; NOT PRESENT in inspected current-main tree; candidate wiring and tests UNKNOWN.

## 3. SolveEngine digest semantics

Current-main source:
- Path: `kernel-core/src/main/kotlin/dev/aurakai/kernel/pipeline/SolveEngine.kt`
- Blob: `04621e5394eb4ca5d6d825005c51853a9905e611`

The source's private `digest()` is a 31-based character accumulator converted to unsigned hexadecimal. It is not SHA-256. The resulting value is used in both `Provenance.sourceDigest` and the `AshId` construction. Therefore the precise defect is not “SHA-256 wrapped around the rolling hash” in this file: this file directly emits the weak rolling value. Other provenance digest construction is a separate layer and must not be described as upgrading the raw-input digest.

**Status:** SOURCE-INSPECTED at current main; SHA-256 specification mismatch remains OPEN. No fix or test performed.

## 4. AtomicReceiptLedger

Current-main source:
- Path: `kernel-core/src/main/kotlin/dev/aurakai/kernel/verification/AtomicReceiptLedger.kt`
- Blob: `ad269eca9be9aa2bdee367d10b76ee4b22bf539f`

Current main checks receipt replay and ledger-local nonce replay, then calls `EpochNonce.consume(epochNonce.nonceValue)` without checking the returned Boolean before recording the receipt. The ledger also exposes `createIsolated()`; its synchronized critical section is instance-local. The ledger and nonce registry are process-local. Epoch validity checking occurs in the admission path separately from consumption.

Candidate branch source:
- Same path on `alpha/unification-integration-2026-12-28`
- Blob: `57e3f9c0d2fe51a8e9a8353142ec2018bf377f57`

Candidate correction checks the Boolean result of `EpochNonce.consume()` and throws on shared-registry replay. It still explicitly documents process-local storage; durable replay protection across restarts is not established. The instance-local ledger maps and sequence remain separate from the shared nonce registry.

**Status:** SOURCE-INSPECTED current-main defect; candidate branch contains a narrow replay-check correction; durable/cross-process guarantees remain OPEN. No test executed.

## 5. EvidencePipeline / CognitiveKernel

Current main:
- `EvidencePipeline.kt` blob `3a2d575679b0c92b431fab6ca40e853cd3cf2554`
- `CognitiveKernel.kt` blob `97c7a5a26d503ab89e5de120bbc534f555d03908`

Current-main source confirms overlapping evidence processing. `CognitiveKernel.ingest()` performs relationship classification, independence grouping, weighting, and SHA-256 of raw content. `EvidencePipeline.processEvidence()` repeats part of that work but sets `provenanceHash = raw.id` (a placeholder), so the paths have divergent digest semantics. Current-main `CognitiveKernel` also computes a `supporting` collection but sets `hasIndependentEvidence` from total grouped representative count, rather than the count of supporting groups.

Candidate branch:
- `EvidencePipeline.kt` blob `916e7c4075c0060b77b5f4486dfa342fb792e43b` computes SHA-256 from `raw.rawContent`.
- `CognitiveKernel.kt` blob `5a604e2822527a3953030cd7c8d25a319c1351ed` delegates to the shared pipeline and derives support sufficiency from groups containing supporting evidence, while retaining contradiction groups separately.

These are source-level candidate corrections only. Caller-claimed source type/author identity still do not authenticate origin or establish independent provenance. The two paths must remain distinct in the ledger until candidate integration and caller behavior are verified.

**Status:** SOURCE-INSPECTED on both refs; candidate correction NOT current-main implementation; source authenticity and production wiring remain OPEN.

## 6. CoagulaEngine and related search

Repository code search for `CoagulaEngine` returned a language-core reference describing expected DOM provenance, but did not locate an implementation file. `CoagulaEngine.kt` remains NOT LOCATED in the inspected current-main search. `SolveVerifyCoagulaEngines.kt` also remains NOT LOCATED in the recovered notes. A search miss is not proof of nonexistence in private archives, unindexed branches, or Drive.

**Status:** UNKNOWN / NOT LOCATED.

## 7. Lineage C — MEM-C-001 / MEM-C-002

Prior recovery notes report Lineage C in private `auraframefx-jpg/Project-Leviathan-`, branch `audit/legacy-regensis-coderabbit-2026-12-19`, commit `619cf25edbc8cdc360c59957d7c3a049ac9b8b15`, involving `NexusMemoryCore.kt` and `L1_Memory_Store.kt`.

Prior findings remain recorded as:
- `MEM-C-001`: immutable DataStore hit still writes to `L1_Memory_Store` and Firestore; `record()` writes L1 only.
- `MEM-C-002`: `initialize()` logs a bloodline marker without restoring `_identityState`.
- Additional reported concerns: unencrypted DataStore serializer and memory-cache Firestore configuration.

**Cross-check limitation:** the private repository's metadata is visible, but this turn's connected source search did not return the Lineage C source files and a direct root-path fetch did not resolve. The exact commit/path findings are therefore retained as PRIOR-PASS SOURCE-REPORTED / previously inspected, not newly reproduced in this cross-check. Do not mark either defect fixed or newly verified.

## 8. Evidence status and next recovery actions

| Area | Current disposition |
|---|---|
| Current-main SolveEngine | SOURCE-INSPECTED; rolling digest mismatch OPEN |
| Current-main AtomicReceiptLedger | SOURCE-INSPECTED; ignored nonce Boolean / local scope OPEN |
| Candidate AtomicReceiptLedger | SOURCE-INSPECTED; Boolean replay check added; persistence gap OPEN |
| Current-main EvidencePipeline / CognitiveKernel | SOURCE-INSPECTED; duplication and support-count issue OPEN |
| Candidate EvidencePipeline / CognitiveKernel | SOURCE-INSPECTED; source-level corrections present; NOT current main |
| KernelEvaluationCoordinator | Candidate-only source located; absent from inspected main; wiring UNKNOWN |
| CoagulaEngine.kt | NOT LOCATED |
| SolveVerifyCoagulaEngines.kt | NOT LOCATED |
| MEM-C-001 / MEM-C-002 | Prior-pass findings retained; fresh private-source reproduction unavailable in this pass |

Next read-only pass:
1. Trace every caller of `KernelEvaluationCoordinator` on the candidate branch and prove whether any production path invokes it.
2. Inspect `KernelEvaluationCoordinatorTest.kt` and related tests as source; do not equate test presence with execution.
3. Compare the full `EpochNonce` implementation and admission call chain on both refs, including epoch transition synchronization and isolated ledger behavior.
4. Trace all `SolveEngine.solve()` consumers and digest comparisons before drafting a replacement contract.
5. Trace all production/test callers of `EvidencePipeline` and `CognitiveKernel` on both refs.
6. Recover exact Lineage C paths from the private branch, including callers and deletion/clear operations.
7. Continue archive search for `CoagulaEngine.kt` and `SolveVerifyCoagulaEngines.kt`.

No source edits, builds, tests, merges, or authority changes were performed by this update.

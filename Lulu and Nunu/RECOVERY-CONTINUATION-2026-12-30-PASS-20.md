# Leviathan Branch Recovery — Pass 20: Entity Continuity and Shared-Core Candidate

Date: 2026-12-30
Disposition: READ-ONLY SOURCE RECOVERY / HOLD / UNSEALED
Authority effect: NONE · Source edits: NONE · Build/test execution: NONE

## 1. Branch and target state

Branch: feat/entity-continuity-legacy-integration-2026-12-18
Head: 9309cd875324c210ec292e0b0671420b480a7a89
Current comparison against main: 14 ahead / 342 behind.

The branch adds a commonMain/commonTest continuity capability under the existing shared-core Kotlin Multiplatform module. Current main shared-core/build.gradle.kts blob 7e2497f657c8abfbdef4f3af7dd73eca16cd9479 already configures JVM and iOS targets. The branch build file blob 67e59e2f69518f0746067527031311d3888b0498 adds jvmToolchain(21). No new Gradle module is required for these source files, but toolchain alignment needs review against current build conventions.

No continuity source paths from this branch were found in current main during this pass.

## 2. Source and scope of the integration proposal

Documentation:
- docs/architecture/ENTITY_CONTINUITY_AND_LEGACY_FUNCTIONALITY_INTEGRATION_2026-12-18.md
- Blob: 7efba50463cd90c084798a33123b30b548e31749

The document identifies two distinct source lineages:
1. OIer/OIerDb: longitudinal participant identities, annual event records, schools/organizations, aliases, correction of mistaken identity merges/splits, streaming data intake and versioned queries.
2. A.U.R.A.K.A.I./ReGenesis legacy: persistent identity anchors, profile history, NexusMemoryCore, SpiritualChain receipts, provenance, Rune/SoulScript event records, Genesis coordination, ethical governance and evolutionary proposals.

The document explicitly states these are complementary sources, not the same project or identity domain. OIer participant identities must not be conflated with AURA, GENESIS, Kai, Pantheon, Catalyst or project identities.

Source/license caution recorded by the document:
- OIerDb-ng/OIerDb successor repository metadata reports AGPL-3.0.
- The inspected ReGenesis source revision did not expose a root LICENSE file or metadata license identifier; code reuse is marked blocked pending rights clarification.
- Copilot remains responsible for the active ReGenesis legacy recovery. This pass does not repeat or replace that workstream.

The document describes the target as a platform-neutral continuity capability, while retaining domain-specific matching policies.

## 3. Added shared-core source inventory

- ContinuityLedger.kt — blob fc769e5257c9491fcba4d3163b1f21c771d5f44e
- ContinuityModels.kt — blob dcdc78dc5d87372307c568b1bc47a19350403130
- ContinuityReadRepository.kt — blob 957e1c777e6455c36a9e0defd1464af9d8f3986f
- DatasetPipeline.kt — blob 933532c21215be15fcbea2bad3f16a208b7a8638
- ResolutionSimulation.kt — blob be3eb99ff3fc0513ea656eeb675dde4a323d12c1
- ContinuityLedgerTest.kt — blob ef70c91974b3e436ac2cdb47c6be40bfff1fdd6a
- ResolutionSimulationTest.kt — blob e77c674b6b2639ea8085fa4ffcf1765470f6c653

Other tests present:
- ContinuityModelsTest.kt
- DatasetPipelineTest.kt

## 4. Implemented foundation and boundaries

### 4.1 Continuity ledger reducer

ContinuityLedgerAppender:
- rejects duplicate receipt IDs;
- requires previousReceiptId to equal the current chain tip;
- returns a new ledger value with the appended receipt;
- does not calculate or verify cryptographic digests.

The source explicitly delegates digest generation/verification to a platform adapter and says the commonMain reducer is not a cryptographic provider.

This is a portable chain-order reducer, not durable storage, a cryptographic ledger, identity adjudication, or admission authority.

### 4.2 Domain models

The models include opaque ContinuityId, entity kinds, aliases, identity records, annual events, participation records, affiliation intervals, source provenance, dataset manifests, profile snapshots, receipt kinds, integrity states and resolution proposals.

Exact raw alias spelling is retained. Search keys are expected to live in a separately versioned index and must not replace rawValue.

SourceProvenance explicitly states that provenance is data, not authority, and that the digest is supplied by a trusted platform adapter. The common module does not select a cryptographic provider.

### 4.3 Resolution proposal and simulation

IdentityResolutionProposal records a possible relationship change and explicitly cannot mutate identities, records, aliases, memory, policy or runtime state. Its authorityEffect is constrained to NONE.

ResolutionSimulator checks a proposed partition against the exact source record ID set and reports missing, duplicate and unknown assignments. It deliberately does not decide factual correctness; that requires domain evidence, independent review and admission outside the simulator.

The test cases cover valid partitioning, missing records, duplicate/unknown assignments and duplicate source IDs. Test source exists; tests were not run.

### 4.4 Dataset line framing and pagination

StreamingLineParser provides incremental newline-delimited framing for already-decoded text. Byte decoding, charset selection and source-specific parsing remain adapter responsibilities.

VersionedPager provides bounded page sizes (1–100), total counts and page metadata. requireSameSnapshot can detect a changed dataset version if the repository calls it.

These are utility contracts, not a complete ingestion pipeline, parser suite, search index, web API, or persistent repository.

## 5. Review findings and limitations

1. **No cryptographic binding:** ContinuityReceipt.payloadDigest and SourceProvenance.rawPayloadDigest are nonblank strings; this module does not verify that they match the referenced content. Adapter/provider work is required.
2. **No durable storage:** ContinuityLedger is an in-memory value/reducer. No database, file store, replication, or recovery provider is implemented in this branch.
3. **Mutable collection aliases:** data classes retain caller-supplied List/Map values for receipts, aliases, provenance IDs, source parents, profile traits, state labels, attributes, proposal evidence and partitions. Read-only Kotlin collection types do not guarantee defensive ownership against mutable JVM aliases. Add immutable snapshots and mutation tests before relying on these models as immutable records.
4. **Caller-constructible status:** IdentityResolutionProposal exposes a public status field with PROPOSED, VERIFIED, REJECTED and ADMITTED values. The data class does not enforce transitions or prove that a reviewer/admission gate produced those statuses. Treat them as caller-supplied data, not actual authority state.
5. **Receipt kinds are descriptive:** values such as CORRECTION_ADMITTED and VERIFICATION_RECORDED can be constructed as ordinary data. They are not proof that a correction was admitted or verification occurred.
6. **Chain scope:** ContinuityLedgerAppender checks receipt ID uniqueness and linear parent order only. It does not validate subject consistency, provenance continuity, receipt kind transitions, digest integrity, signer identity, timestamp monotonicity or branch/fork reconciliation.
7. **Source preservation flag:** ResolutionSimulator sets sourceRecordsPreserved=true for valid and invalid partitions alike. Its tests establish that the source list is not mutated; the flag does not mean every source record was assigned or that a proposed partition is factually correct.
8. **Snapshot helper is opt-in:** VersionedPager.requireSameSnapshot must be called by a repository; the pager does not itself coordinate snapshot locking.
9. **Parser scope:** StreamingLineParser frames on LF. It does not decode bytes or parse domain records. CRLF behavior and delimiter policy should be tested explicitly.
10. **Offset bounds:** PageRequest.offset multiplies page and perPage using Int arithmetic; large page values may overflow. Add a bound or safe arithmetic if this contract is retained.
11. **Toolchain:** branch adds JVM toolchain 21 while current main shared-core does not declare one. Reconcile with root toolchain and CI before adoption.
12. **No active consumer:** read/proposal repository interfaces exist, but no database-backed implementation or active consumer wiring was established in this branch.

## 6. Transfer classification

This branch is a useful complementary continuity capability candidate because it supplies:
- generic identity/provenance data contracts;
- an append-only chain-order reducer;
- non-mutating merge/split proposal and partition simulation;
- versioned read/query interfaces;
- incremental line framing and pagination.

It is not a replacement for:
- NexusMemoryCore or general-purpose memory;
- AshLedger or verification receipts;
- the authoritative admission gate;
- persistent identity storage;
- cryptographic provenance;
- domain-specific identity matching.

Do not merge it based on the word “identity” or because it resembles existing memory/provenance types. Compare behavior and retain separate responsibilities.

## 7. Next review

1. Compare commonMain contracts against current shared-core conventions and target toolchain.
2. Add a defensive-ownership review of every collection-bearing model.
3. Specify cryptographic provider boundaries and receipt digest verification.
4. Define explicit proposal-state transition rules and distinguish caller claims from verified/admitted records.
5. Trace any consumers or storage adapters before considering integration.
6. Preserve OIer/participant and A.U.R.A.K.A.I./organism identity domains separately.
7. Keep the ReGenesis source review with Copilot; do not duplicate that legacy recovery workstream.

## 8. Evidence limits

All findings are static branch/source/test inspection. No builds, tests, scripts, runtime/device operations, source edits, merges, cherry-picks, rebases, deletions or renames were performed. The test files are not reported as passing.

HOLD / UNSEALED; authority effect NONE.


# Leviathan Branch Recovery — Pass 20: Desktop IPC, Nonce Entropy, and Snapshot Ownership

**Date:** 2026-12-30  
**Repository:** auraframefx-jpg/AURAMFRAME-Leviathan-  
**Current main at inspection:** 14df2893d0ef8e29651b632f474a3fb12d8e64e3  
**Branch reviewed:** reconcile/pr12-pr13-crucible  
**Branch head:** da4e4cea22988807b7b2cca31ca0b8f0d08f3287  
**Comparison:** 10 commits ahead / 902 behind main  
**Disposition:** SOURCE REVIEW / HOLD / UNSEALED  
**Authority effect:** NONE · **Source edits:** NONE · **Build/test execution:** NONE

## 1. Executive findings

This older branch preserves useful defensive contract patterns, but it is not a replacement implementation. Its main contribution is a source lineage for:
- verification receipts that retain evaluated observation IDs;
- immutable/validated observation collections in a Python snapshot-binding model;
- a closed action-type enum with strict serialized parsing;
- hostile-harness and Stage 3 conformance cases.

The current main branch has a newer but incomplete desktop boundary. The Python client is a serializer/parser only, not an IPC transport; the Kotlin HTTP server only exposes an evidence-evaluation route; the documented proposal/admission protocol is not implemented end-to-end.

Two current-main integrity gaps were re-confirmed:
1. Epoch nonces are derived by SHA-256 over epoch, wall-clock timestamp and System.nanoTime, not generated from a cryptographic random source.
2. Kotlin SnapshotBinding exposes the caller-provided mutable observationDigests list as its primary property; a separate read-only copy exists but the admission gate reads the mutable property.

The alpha unification branch contains a stronger SecureRandom nonce and defensive SnapshotBinding collection copy. These are source-level candidate corrections, not current-main behavior.

## 2. Desktop orchestration contract versus actual implementation

### 2.1 Design document

Current main includes docs/DESKTOP_ORCHESTRATION_CONTRACT.md (main blob a879425be797d90c1c5f37cc32300b664163cbfb). It describes:
- a Python host orchestrator as caller/observation supplier;
- proposal request PROPOSE_ACTION;
- admission response ADMISSION_DECISION;
- AuthorizedActionToken and consumption record;
- rune parse request/response;
- stdio or loopback IPC.

The document is a protocol specification. It is not proof that the message types or end-to-end transport are implemented.

### 2.2 Actual Kotlin HTTP server

Current main:
- desktop-bridge/src/main/kotlin/dev/aurakai/desktop/bridge/DesktopHttpServerBridge.kt
- Blob: 80a3a6b87c080ceadd0b446945178d9650db2947

It binds to 127.0.0.1:8990 and exposes only POST /kernel/evaluate. The handler decodes the request into NexusIngressPayload and returns a GateResult summary through KernelIngressChannel.

It does not:
- accept a PROPOSE_ACTION request;
- call ExecutionAdmissionGate;
- return an AuthorizedActionToken or ADMISSION_DECISION;
- validate/consume an action token;
- execute a host side effect;
- provide a rune parse route.

The port matches the Python client's default port 8990, but the route/protocol does not match the documented proposal/admission lifecycle.

The current-main server also reads the full request body without a byte limit and returns exception text in its error body. Alpha unification adds a 1 MiB bound (including chunked requests), method/content-type handling, generic errors and executor shutdown; see Pass 12 and Pass 15/16 records.

### 2.3 Actual Python client

Current main:
- tools/desktop_kernel_client.py
- Blob: 1ac6cc6086b99bf9f10fec9391e4ec8e342bc9d4

It defines dataclasses and methods to:
- build a proposal payload dictionary;
- parse an admission-response dictionary;
- build a rune-parse payload dictionary.

It does not open a socket, send HTTP, read stdio, perform a request, or receive a response. The configured host and port are not used by any transport method in the file.

GitHub code search for DesktopKernelClient and build_proposal_payload returned only this file; no caller/wiring was found in the bounded search.

The response parser has a safety issue: when decision == AUTHORIZED, missing token fields are defaulted to empty strings/zero values and the method still returns AdmissionDecision(authorized=True). It does not validate action type, payload digest, receipt ID, nonce, epoch, sequence number, or required field presence before marking the response authorized. This client-side Boolean is not kernel authority, but a downstream consumer could misinterpret malformed response data as a valid admission result.

The current Python SnapshotBinding is a frozen dataclass but stores observation_digests as a mutable List[str] without a defensive copy or validation. Frozen dataclasses do not make nested list objects immutable.

### 2.4 Branch defensive pattern

Branch reconcile/pr12-pr13-crucible:
- tools/desktop_kernel_client.py blob 1121a32f691cd0c50dc20880e43bb97dc7df259c

It changes the Python binding collection to Tuple[str, ...], copies the input in __post_init__, and rejects empty, blank or duplicate observation identifiers. This is a useful ownership pattern. The branch calls them observation_ids, whereas current main calls them observation_digests; preserve that semantic difference and adapt the immutable tuple/validation pattern only if the digest semantics are retained.

The same response parser still accepts an AUTHORIZED response with missing token fields as blank/default values. It does not fix the parser trust boundary.

## 3. Main nonce generation versus alpha candidate

Current main:
- kernel-core/src/main/kotlin/dev/aurakai/kernel/verification/Stage3Models.kt
- Blob: a1349e5b9d82f68626bfeb9eb7cb6a4afc6142ea

Current main EpochNonce.generate computes SHA-256 over a string containing epoch.value, timestamp.epochMillis and System.nanoTime().

Hashing a predictable or observable time tuple does not create cryptographic entropy. System.nanoTime is not a cryptographic random source. This is not equivalent to a SecureRandom-generated nonce.

Alpha unification branch:
- same file path, blob 9e486102e034e481cbaaee27da2027338ddf81fc
- uses SecureRandom to generate 32 random bytes (256 bits), then hex encodes them.

Disposition: HIGH-PRIORITY SECURITY CANDIDATE. Prefer the alpha SecureRandom construction after reviewing provider behavior, test seams, and exact consumers. The process-local consumed-nonce registry still does not provide durable replay protection across process restart or machines; see Pass 16.

## 4. Main SnapshotBinding ownership gap

Current main Stage3Models.kt defines SnapshotBinding as a data class with a primary constructor property:
- observationDigests: List<String>

It additionally creates:
- observationDigestsReadOnly = Collections.unmodifiableList(observationDigests.toList())

However, the original observationDigests property still points to the caller-supplied list. The current-main ExecutionAdmissionGate reads binding.observationDigests.isEmpty(), not observationDigestsReadOnly. A caller retaining a mutable list can therefore mutate the collection observed by the gate after binding construction.

Alpha unification branch Stage3Models.kt blob 9e486102e034e481cbaaee27da2027338ddf81fc replaces this with a class whose public observationDigests property is the unmodifiable copied list. This closes the caller-list alias at construction.

Residual alpha questions:
- it requires nonblank blueprint/snapshot digests but does not validate every observation digest's format or uniqueness in the constructor;
- the coordinator populates blueprintDigest and snapshotDigest with the same receipt payload digest;
- process-local replay protection remains.

Disposition: candidate correction for immutable snapshot ownership. Preserve the separate digest-domain question; do not conflate collection immutability with digest authenticity.

## 5. Verification receipt observation lineage

The reconcile/pr12-pr13-crucible branch:
- kernel-core/src/main/kotlin/dev/aurakai/kernel/verification/Verification.kt
- Blob: b81ee355cbe9c069d095a700bcfacfcb5013ca44

Its VerificationReceipt includes both evaluatedHypothesisIds and evaluatedObservationIds, with defensive unmodifiable copies. Its VerificationEngine mints the observation IDs into the receipt after verifying a snapshot of the observations.

Current main and alpha unification:
- Verification.kt blob 27e390353bbabc89e4c0a95b4fda6aaa1cf041c3
- retain evaluatedHypothesisIds and result map but do not retain evaluatedObservationIds on the receipt.

This is a traceability difference, not automatically a correctness defect. The payload digest commits to the evaluated inputs, but a receipt consumer cannot enumerate the evaluated observations directly from the receipt. The alpha coordinator separately computes and carries observation digests and raw-evidence bindings. Review whether receipt-level observation IDs are required for audit/replay consumers; do not restore the older file wholesale.

## 6. Action type vocabulary

The older reconcile branch uses ProposedActionType enum and a strict fromSerialized parser. Current main and alpha unification use String actionType in TriggerProposal, with alpha adding operationBindingDigest.

The closed vocabulary is a useful input-boundary pattern, but it must be reconciled with operation-binding and future extensibility. A raw String allows unrecognized action labels unless every caller/host adapter validates them. A closed enum alone does not authorize execution.

Candidate design:
- closed, versioned action type vocabulary at serialization boundary;
- explicit unknown-action refusal;
- operation-binding digest for consequential actions;
- host-side token validation against exact operation/destination/payload;
- no caller-controlled isExecuted flag; replay state remains in the kernel-owned ledger.

## 7. Branch code and tests versus current main

The branch includes:
- SOULSCRIPT_BRAIN_RUN_CONTRACTS.md blob 4b88f847ac5967a5866c7b7753e3a3e90d8a855d (design specification);
- docs/DESKTOP_ORCHESTRATION_CONTRACT.md blob 9a7e796c23ad4ac97c170b99ed9c58ba52328bd4 (protocol specification);
- Verification.kt with evaluatedObservationIds;
- Stage3Models.kt with observationIds collection snapshot;
- HostileHarnessTest.kt blob fd70d0245016f93ac7b1ad4233074d05f955e9d0;
- tools/desktop_kernel_client.py with tuple snapshot binding.

Current main already contains the corresponding desktop docs, Python client, HTTP server, HostileHarnessTest and verification implementation, but at newer/different blobs. The branch is 10 commits ahead / 902 behind main and is an old divergent source snapshot. Do not treat it as a clean additive patch.

## 8. Priority findings

| Finding | Current-main status | Candidate evidence | Priority |
|---|---|---|---|
| No real Python IPC transport | Serializer/parser only; no send/receive | Desktop contract + branch client | High |
| Protocol mismatch | Server only POST /kernel/evaluate; no PROPOSE_ACTION / ADMISSION_DECISION | Current Kotlin server + docs | High |
| Malformed AUTHORIZED response accepted | Missing token fields default; authorized remains true | Current Python client | High |
| Non-cryptographic nonce generation | SHA-256 over time tuple | Alpha branch SecureRandom 256-bit nonce | High |
| SnapshotBinding mutable alias | Gate reads caller-owned List property | Alpha branch defensive copy | High |
| Receipt lacks evaluated observation IDs | Digest only; no direct observation enumeration | Older receipt model | Medium |
| Action type free string | Unknown labels not excluded by type | Older ProposedActionType enum | Medium |
| Host execution chain | No token-consuming executor found in bounded search | Pass 15/16 evidence | High |

## 9. Next work

1. Review alpha nonce and SnapshotBinding changes against current main and all token consumers.
2. Define a typed, versioned proposal/admission IPC schema that actually matches server routes and client payloads.
3. Add a real transport adapter only after explicit authorization and host-boundary review; do not expand current scope into UI.
4. Make AUTHORIZED response parsing fail closed on any missing/malformed token field.
5. Decide whether evaluated observation IDs belong in receipts or whether the coordinator's separate binding record is the authoritative trace.
6. Trace all host consumers and establish exact operation/destination/payload validation before any side effect.

## 10. Evidence limits

Static source, branch, tree and code-search inspection only. No builds, tests, scripts, network connections, runtime or device operations were performed. Exact-head CI evidence for PR #167 is documented separately in Pass 18. No source, branch, PR or workflow was modified. This checkpoint is documentation-only. HOLD / UNSEALED; authority effect NONE.

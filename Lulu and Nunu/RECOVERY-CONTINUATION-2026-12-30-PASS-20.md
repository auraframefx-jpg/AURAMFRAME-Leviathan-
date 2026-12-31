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

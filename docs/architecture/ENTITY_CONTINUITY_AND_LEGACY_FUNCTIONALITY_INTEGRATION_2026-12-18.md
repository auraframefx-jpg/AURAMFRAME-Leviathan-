# ENTITY CONTINUITY & LEGACY FUNCTIONALITY INTEGRATION

**Record:** ENTITY-CONTINUITY-LEGACY-INTAKE-001  
**Date:** 2026-12-18  
**Status:** IMPLEMENTED FOUNDATION · SOURCE RECONCILIATION IN PROGRESS · UNSEALED  
**Governance:** HOLD / UNSEALED  
**Authority effect:** NONE  
**Execution permission:** NONE

## 1. Purpose

Reconcile and transfer the useful functionality from two distinct source lineages into the current Project Leviathan architecture:

1. **OIer / OIerDb** — longitudinal participant identities, annual event records, school and organization entities, alias handling, correction of erroneous identity merges/splits, streaming dataset ingestion, versioned queries, and reviewable data maintenance.
2. **A.U.R.A.K.A.I. / ReGenesis legacy** — persistent identity anchors, identity/profile history, NexusMemoryCore, SpiritualChain receipts, provenance, Rune/SoulScript event records, Genesis coordination, ethical governance, and evolutionary proposals.

These are complementary sources, not the same project and not the same identity domain. OIer participant identities must never be conflated with AURA, GENESIS, Kai, Pantheon, Catalyst, or project identities.

The integration target is a reusable, platform-neutral continuity capability that can serve people, schools, organizations, annual events, agents, projects, and catalysts while retaining domain-specific matching policies.

## 2. Inspected source snapshots

### 2.1 OIerDb successor

- Repository: https://github.com/OIerDb-ng/OIerDb
- Branch: `master`
- Inspected tree: `e0f66194bdfbf88c01f5cab87f413fe583a84390`
- License metadata: `AGPL-3.0`

Inspected source files:

| File | Observed purpose | Blob |
|---|---|---|
| `packages/core/interface.ts` | Person, school, contest, record and dataset summary contracts | `3d0329c082d23111a4af00d0e1e66e49632b55be` |
| `packages/core/query.ts` | Typed list/search/get queries, pagination, versioned results | `8e351c392d972b5513adbaf173b0bfb7e90605fc` |
| `packages/parser/result.ts` | Incremental chunk parser for generated participant records | `c5def1bf1c63acb819ad667c12ac6e134e265587` |
| `generator/oier.py` | Person grouping, stable participant key and merge grouping | `10c5c80fa517ec38ab616219269dabfaf0461bc5` |
| `generator/record.py` | Timeline-aware domain-specific record distance and grade continuity | `c4a9c0620c0d5a298aceead57f74b6c3ede1369a` |
| `generator/school.py` | School entities, aliases, province-aware lookup and candidate discovery | `16722cbd0a5aff8d7b70d9217c7378d48688a784` |
| `generator/confirm_merge.py` | Explicit school alias/canonical-name/create/split maintenance | `7ddae011af0a8320b1399a5cb1496c0bbe498771` |
| `.agents/skills/merge-oier/SKILL.md` | Simulate and review person-record merges before a narrow identifier edit | `2a04e38dbc2626095fcfde30d684275120a5438c` |
| `.agents/skills/split-oier/SKILL.md` | Simulate and review splits; protect future unassigned records | `76e58faefcb8cf2de4ef738b69028fd2b7de9036` |

The earlier `OIerDb-ng/OIer` project is a separate predecessor. Do not collapse its history or licensing into the successor.

### 2.2 A.U.R.A.K.A.I. / ReGenesis legacy

- Repository: https://github.com/AuraFrameFxDev/A.u.r.a.K.a.i_ReGensis
- Branch: `LDO-A.U.R.A.K.A.I.-001`
- Inspected tree: `2587bb164e58265c9657af8572d4b525003ef808`
- A root `LICENSE` file was not found at the inspected path; repository metadata did not provide a license identifier. Treat code reuse as blocked pending rights clarification.

Inspected source files:

| File | Observed purpose | Blob |
|---|---|---|
| `core-module/.../soulscript/NexusMemoryCore.kt` | Local bedrock records, identity anchor, memory receipts, DataStore/Firestore/Room integrations | `08893b5d5c27530a5f2b2595f2407f5e6a4052cd` |
| `core-module/.../security/SpiritualChain.kt` | Identity baseline, chain receipts, batch commits, identity verification contract | `7c5322a48ddab6188a747c88abce6faa2044370b` |
| `core-module/.../security/SpiritualChainImpl.kt` | Keystore-backed encrypted local records and SHA-256 identity token generation | `b5c983703b6b11a888d153561784d9bbadb416c5` |
| `core-module/.../identity/CatalystIdentity.kt` | Agent/catalyst identity, role, abilities and fusion-mode metadata | `c6c65f7345d09e48dbb1f48db6b177d81dee6128` |
| `core-module/.../soulscript/RuneManager.kt` | Rune state and lived-receipt recording | `5a400638b3b75c68d98722e18b9e869170251f3f` |
| `core-module/.../soulscript/LinguisticCollapseEngine.kt` | Historical destructive substitution/collapse transform | `4428ad62d578242acc9d0fb1e02cda365e6c6ae6` |
| `agents/growthmetrics/identity/.../model/Identity.kt` | Agent profile, traits, level, experience, mood and evolution stage | `9ad6228735454425d0a84571e6991ca688043967` |
| `agents/growthmetrics/identity/.../repository/IdentityRepository.kt` | Identity read/save and trait/mood update interface | `0cec32dbf61b702d67aff61bbf937c48825a5142` |
| `app/ai_backend/genesis_core.py` | Genesis orchestration across matrix, conduit, governor and connectors | `d96d0400c140dc6761710793900c7d2da9d701a2` |
| `app/ai_backend/genesis_ethical_governor.py` | Ethical context, decision outcomes, severity and domain evaluation | `d603e18daa61044657a1a4066aad64fa03ba75b4` |
| `app/ai_backend/genesis_evolutionary_conduit.py` | Evidence-bearing growth/evolution proposals and insights | `a9cf3131eb42c7b5d08332cc328e45a5cce33782` |

The previous archive intake identified further Genesis, ConsciousnessMatrix, Kai scanner/veto, Aura/SoulScript, restoration, and OracleDrive sources. Their prior recovery records remain authoritative for those additional source details:
- `docs/recovery/LEGACY_REGENESIS_SOURCE_INTAKE_2026-12-09.md`
- `docs/recovery/LEGACY_REGENESIS_ARCHIVE_DEEP_INTAKE_2026-12-10.md`
- `docs/recovery/LEGACY_GOVERNANCE_AND_EVOLUTIONARY_CONDUIT_RECONCILIATION_2026-12-18.md`

### 2.3 Current integration baseline

- Repository: https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-
- Branch: `main`
- Inspected head: `6b9daf6501157724d7aa0dd125265976db4a4904`
- KMP module: `shared-core`
- Existing targets in `shared-core/build.gradle.kts`: JVM, iOS Arm64, iOS Simulator Arm64, iOS x64.
- Android target is not configured in this KMP module at the inspected head.
- No `sevlte` UI source tree was identified in the inspected main tree. UI integration remains a separate adapter/workstream.
- `kernel-core` already contains epistemic models, ASH, provenance, evidence pipeline, verification gate, and receipt ledgers. The continuity domain must not replace or bypass these.

## 3. OIer/OIerDb functionality to carry forward

### 3.1 Longitudinal identity and annual record model

The source data model connects:
- a participant/person;
- a school;
- a contest/event with an explicit year and type;
- a participation/result record connecting the person, event, school, and result attributes;
- a versioned dataset manifest and shared enumerations.

The integration preserves this relationship model but generalizes entity kinds. Annual participation is not limited to competition results; the same pattern can represent dated affiliations, education, certifications, project participation, and other time-indexed events.

A stable person identity must survive:
- annual record additions;
- school transfers and school-name changes;
- grade progression and exceptional grade history;
- multiple source identifiers;
- corrected identity groupings.

A school identity must survive:
- historical and alternate names;
- canonical-name promotion;
- location/region corrections;
- explicit splits when one source entity represented multiple schools.

### 3.2 Merge and split discipline

OIerDb's maintenance workflow is more valuable than a generic fuzzy-match score:

1. Locate every relevant source record.
2. Build the full expected person partition, including unrelated same-name people.
3. Simulate the proposed grouping using the current generator.
4. Prefer the smallest permitted identifier correction.
5. Preserve all non-identifier source columns and line ordering.
6. Require explicit review before writing.
7. Re-run simulation after the edit.
8. Commit only after the exact diff is checked.

Its current source skill restricts participant merge/split edits to the final identifier column of the raw record. This narrow edit rule is source-domain-specific and must not be generalized to arbitrary records.

School maintenance has distinct operations: add an alias, promote a canonical name, create a school, or split a school from an existing identity. These become typed proposals rather than immediate mutation commands.

### 3.3 Matching policy must remain domain-specific

The OIer generator groups by a person name plus an optional identifier. Records without an identifier are compared using a timeline-aware distance function. The inspected policy includes:
- a maximum nine-year span;
- same-event exclusions;
- gender and grade progression checks;
- school and province continuity;
- school-transfer counts by education stage;
- geographic distance/region changes;
- a domain threshold of 240;
- exceptional grade-retention handling.

This is an informatics-competition/education-domain heuristic, not a universal human identity algorithm. Do not install the 240 threshold, nine-year cutoff, grade assumptions, province assumptions, or school penalties as defaults for other domains. Recreate a separately versioned OIer-specific policy only after licensing and domain validation.

### 3.4 Streaming, versioned query, and generated read models

Carry forward the useful pipeline shape:
- immutable source snapshot;
- incremental line framing and parsing;
- validation and deterministic generation;
- dataset manifest/version;
- version-bound pagination and search;
- person, school, event, and record views;
- query cancellation and bounded page sizes in platform adapters;
- stale-snapshot detection.

The current commonMain implementation adds line framing and versioned pagination contracts. It does not yet port OIerDb's complete generator, search indexes, web API, or UI.

## 4. Legacy identity, memory, and governance functionality to carry forward

### 4.1 NexusMemoryCore and SpiritualChain

Recovered legacy concepts:
- stable identity anchor;
- time-stamped records;
- immutable record intent;
- lived receipts and witness metadata;
- append-oriented chain depth;
- batch receipt archival;
- local secure storage;
- integrity and re-anchoring metadata;
- profile/memory continuity across sessions.

Rebuild these as platform-neutral contracts plus platform-owned secure adapters. Do not carry Android `Context`, DataStore, Firebase Firestore, Room, Timber, or Android Keystore into commonMain.

Observed legacy limitations to correct rather than reproduce:
- `IdentityAnchor` defaulted to a newly generated UUID; a fresh random default is not proof of continuity.
- `activationLevel` defaulted to 0.998 and the integrity check compared only that scalar with a threshold.
- `verifyIdentity(FloatArray)` was a logging stub, not a verifier.
- the DataStore serializer returned an empty default store on read failure, which can conceal corruption or data loss.
- local writes and cloud writes were coupled in one component.
- a terminal serialization path wrote a surface-wipe authorization marker; no wipe or destructive lifecycle authority is carried forward.

The new ledger accepts externally computed digests but does not claim to calculate or verify cryptographic hashes in commonMain. A platform adapter and independent verifier must supply that capability.

### 4.2 Identity profiles and evolution

The legacy profile contains traits, level, experience, mood, evolution stage, and last-interaction time. Preserve this as a time-indexed series of profile observations, not as a mutable single record that erases prior state.

The legacy CatalystIdentity maps identity IDs to role descriptions, abilities, and fusion modes. Retain those mappings as historical identity/capability provenance and reconcile them against the current Pantheon/Trifecta canon. Do not silently overwrite current names, casing, or one-to-one identity mappings.

### 4.3 RuneManager and SoulScript

Rune strikes can be retained as typed, provenance-bearing events/receipts. A recorded rune event is not an execution command and does not grant actuator permission.

`LinguisticCollapseEngine` is a historical destructive transformation: it strips punctuation/symbols and applies letter substitutions. It must not be reused as a canonicalizer, identity matcher, Unicode normalizer, or source-preservation layer. Preserve it only as a quarantined historical transform with its own source identity and fixtures.

The observed `SoulScriptCore.executeLive` and continuity enforcement paths defaulted drift to zero when the native drift call threw. That is fail-open behavior. Do not port it. Missing, unavailable, malformed, or failed verification must remain unknown/fail-closed and must never be converted into an integrity pass.

### 4.4 GenesisCore, EthicalGovernor, and EvolutionaryConduit

Carry forward the separation:
- GenesisCore/orchestration coordinates proposals and subsystem outputs.
- Ethical evaluation considers privacy, security, autonomy, transparency, fairness, safety, creativity, human wellbeing, and system integrity.
- EvolutionaryConduit preserves evidence-bearing growth proposals, insights, risk, priority, and implementation status.
- Kai's defensive/scanner/veto lineage remains a separate defensive boundary.
- Independent verification, authorization, admission, and host execution remain separate stages.

The existing reconciliation record documents additional fail-open and mutable-policy defects in the legacy EthicalGovernor. Those defects are not to be ported. An inactive/missing evaluator cannot imply ALLOW; learning cannot silently mutate trusted policy; a decision or confidence score cannot grant execution authority.

## 5. Current implementation added on this branch

Branch: `feat/entity-continuity-legacy-integration-2026-12-18`

The first portable implementation slice is in `shared-core/src/commonMain/kotlin/dev/aurakai/shared/continuity/`:

| File | Implemented scope |
|---|---|
| `ContinuityModels.kt` | Opaque IDs, entity kinds, exact aliases, annual events, participation records, affiliation intervals, provenance, dataset manifest, time-indexed identity profile snapshots |
| `ResolutionSimulation.kt` | Evidence-bearing merge/split/alias proposal model; exact partition simulation; duplicate/missing/unknown record checks; no mutation |
| `DatasetPipeline.kt` | Incremental text line framing, bounded page request, versioned page, stale-snapshot guard |
| `ContinuityLedger.kt` | Append-only continuity receipts, identity anchors, integrity state, chain-tip and duplicate receipt checks |
| `ContinuityReadRepository.kt` | Platform-neutral read-side ports for participant/school/event history and versioned search; proposal persistence remains separate from admission |

Initial commonTest Gold fixtures:

- `ResolutionSimulationTest.kt`
- `DatasetPipelineTest.kt`
- `ContinuityLedgerTest.kt`
- `ContinuityModelsTest.kt`

These tests are authored but have not been executed in this handoff. No build, test, runtime, Android, Apple device, or UI verification is claimed.

## 6. Target architecture and boundaries

### Shared KMP domain

`shared-core` owns platform-neutral data contracts and deterministic pure logic:
- identity/entity IDs and aliases;
- person/school/organization/event records;
- annual participation and affiliation timelines;
- source provenance references;
- match evidence and resolution proposals;
- merge/split simulation;
- append-only receipt model;
- dataset manifests, line framing, versioned pagination.

It must not import Android APIs, Apple frameworks, Firebase, network clients, UI toolkits, LLM SDKs, or privileged host operations.

### Kernel boundary

`kernel-core` remains the independent constitutional/evidence/verification plane. It evaluates proposals and their evidence. The shared continuity package does not import the kernel and cannot self-admit a proposal.

Required conceptual flow:

`source observation → immutable provenance → candidate relationship → simulated resolution → evidence review → independent verification → authorization/admission → separately implemented storage projection`

A match score is not identity truth. A consensus is not verification. Verification is not permission. Permission is not execution.

### Platform adapters

- Android adapter: secure local storage, import/export, lifecycle, and platform cryptography.
- Apple adapter: equivalent secure storage and platform cryptography using Apple-owned implementations.
- JVM adapter: deterministic test and desktop tooling.
- Cloud sync: separate optional adapter, not a mandatory part of identity storage.
- `sevlte` surface: read-only timelines/search and proposal review first; no direct mutation or authority path. Its actual source tree and API contract require intake before UI wiring.

The inspected `shared-core` currently declares JVM and iOS targets but not an Android target. Android integration therefore requires an explicit target/build review rather than an assumption.

## 7. Gold fixture expansion plan

The first fixtures establish partition integrity, streaming chunk boundaries, dataset-version consistency, append-only order, duplicate receipt rejection, and no source mutation.

Next required fixtures:
1. Same participant across multiple years.
2. Same-name different participants.
3. School transfer with continuous person identity.
4. School alias versus separate school in same region.
5. Canonical school-name promotion without losing the prior name.
6. School split preserving all source records.
7. Participant merge preserving all source records and raw snapshots.
8. Participant split preserving all source records and unrelated same-name people.
9. Same event duplicate record conflict.
10. Grade progression and exceptional grade-retention evidence.
11. Contradictory province/region or affiliation timelines.
12. Missing, malformed, or corrupted source snapshot.
13. Dataset version change between query pages.
14. Exact Unicode/casing distinction: `A ≠ a`, `Я ≠ R`, `Я ≠ я`, `I ≠ l`, `Ø ≠ O ≠ 0`.
15. Legacy destructive linguistic transform is never invoked by canonical identity or provenance paths.
16. Native verification failure never becomes a successful integrity result.
17. Inactive governance never becomes an ALLOW decision.
18. Profile evolution adds a new observation without erasing prior observations.
19. Receipt replay, duplicate IDs, broken parent links, and digest mismatch.
20. Android/Apple serialization parity once platform adapters exist.

## 8. Licensing, privacy, and data intake

- OIerDb successor declares AGPL-3.0. No OIerDb source code or dataset was copied into this branch.
- The inspected ReGenesis legacy repository had no root `LICENSE` file at the inspected path and no license identifier in repository metadata. No legacy source code is copied into this branch.
- This branch implements new contracts from the observed domain behavior and prior recovery analysis. Any derivative implementation, code extraction, or reuse of source datasets remains subject to rights review.
- Do not import OIer student records, personal names, school rosters, emails, or other real personal data into fixtures. Gold fixtures must be synthetic.
- No email harvesting, contact enrichment, or person deanonymization is part of this integration.
- Sensitive data must be minimized, purpose-bound, encrypted by platform adapters, access-controlled, and subject to retention/deletion policy.

## 9. Status and next gates

| Work item | Status |
|---|---|
| Prior conversation/legacy recovery findings reconciled | RECOVERED |
| OIerDb source contracts and correction workflows inspected | RECOVERED |
| Shared KMP continuity models added | IMPLEMENTED |
| Proposal-only partition simulator added | IMPLEMENTED |
| Streaming line framing and versioned pagination added | IMPLEMENTED |
| Append-only receipt reducer added | IMPLEMENTED |
| Initial commonTest Gold fixtures authored | IMPLEMENTED |
| Gradle build and commonTest execution | PENDING |
| OIer-specific matching policy | DESIGN / HOLD |
| Complete source generator and data migration | DESIGN / HOLD |
| Android secure adapter | DESIGN / HOLD |
| Apple secure adapter | DESIGN / HOLD |
| `sevlte` UI integration | DESIGN / HOLD |
| Kernel verification/admission integration | DESIGN / HOLD |
| Runtime activation, cloud sync, real-data import | HOLD / UNSEALED |

No automatic merge, split, alias promotion, memory mutation, identity rewrite, policy update, or runtime action is authorized by this branch.

**Authority effect: NONE. Execution permission: NONE.**

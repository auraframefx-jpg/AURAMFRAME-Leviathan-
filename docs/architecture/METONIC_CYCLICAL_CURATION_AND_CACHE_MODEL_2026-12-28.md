# Metonic Cyclical Curation & Cache Model

**Document ID:** METONIC-CURATION-001  
**Date:** 2026-12-28  
**Target repository:** `auraframefx-jpg/AURAMFRAME-Leviathan-`  
**Branch:** `main`  
**Classification:** ADDITIVE ARCHITECTURE PROPOSAL · SOURCE-PRESERVING · HOLD / UNSEALED  
**Implementation status:** NOT ESTABLISHED  
**Authority effect:** NONE

## 1. Purpose

Describe a recurring system process that automatically curates distributed information, accumulates retrievable references and working material in bounded caches, recomposes related pieces into structured records, derives candidate insights, and feeds unresolved questions back into subsequent retrieval cycles.

This is a design proposal. It does not assert that the complete mechanism exists in current code, that any named memory subsystem already implements every stage, or that generated insights are true, verified, approved, or executable.

The working idea emerged in the discussion of `metoniccontemplation`. Preserve that exact lowercase token as a user-emergent, undefined term. The provisional conceptual association is reflective reconciliation of independently evolving cycles while retaining their identities. It is not a recovered dictionary definition or an established subsystem name.

## 2. Core model

```text
SOURCE EVENTS
    ↓
CAPTURE
    ↓
PRESERVE ORIGINAL + PROVENANCE
    ↓
SEGMENT / INDEX / LINK
    ↓
BOUNDED CACHE ACCUMULATION
    ↓
CROSS-CACHE RETRIEVAL
    ↓
STRUCTURED RECOMPOSITION
    ↓
CANDIDATE INSIGHT GENERATION
    ↓
INDEPENDENT VERIFICATION
    ↓
PERSIST RESULT / RETAIN CONFLICTS
    ↓
RETRIEVAL FEEDBACK ───────────────┐
    └─────────────────────────────┘
```

This is a logical responsibility flow, not a required deployment topology, thread model, module hierarchy, or single-process implementation.

The loop may be entered from new source arrival, scheduled maintenance, a user question, a detected gap, a conflict, a freshness threshold, or a failed verification. Trigger policy and thresholds remain to be specified from requirements and evidence.

## 3. Responsibilities and boundaries

### 3.1 Capture

Accept source material from authorized inputs such as conversations, documents, repository records, event streams, and system observations.

Capture must record, where available:
- source identity and source location;
- source revision, timestamp, and sequence/correlation identity;
- original payload or a durable reference to it;
- capture method and custody/provenance;
- access and retention constraints.

Capture does not interpret the source or grant it authority.

### 3.2 Preserve

Preserve the original source representation before segmentation, normalization, summarization, embedding, translation, or other transformation.

Derived representations must point back to their source and record the transformation used. Preserve exact spelling, case, Unicode code points, ordering, and source version when those properties matter.

A digest can detect a byte-level match when recomputed against the same representation. A digest alone does not establish truth, authorship, completeness, or source authority.

### 3.3 Segment and index

Create retrievable units without severing their relationship to the original document, conversation, event, or code revision.

Indexing may use lexical, structural, temporal, semantic, or graph relationships. Similarity is a retrieval signal, not proof of equivalence. Exact duplicates, near-duplicates, paraphrases, contradictions, and independent corroboration must remain distinguishable.

### 3.4 Accumulate in bounded caches

Caches are temporary or policy-governed working stores for retrieval acceleration and active composition. They are not the source archive and must not become the sole surviving copy of important evidence.

A proposed cache-role vocabulary:

| Role | Purpose | Required boundary |
|---|---|---|
| Intake / staging | Newly captured material awaiting processing | No silent promotion into trusted memory |
| Working / hot | Material actively used in the current task or cycle | Bounded by explicit resource policy |
| Context / warm | Recently relevant records and relationship references | Freshness and provenance remain visible |
| Retrieval index | Searchable pointers, features, and relationships | Index entries resolve to source records |
| Composition workspace | Temporary assembled context for synthesis | Derived view; never overwrites source |
| Durable archive | Long-lived source and verified record retention | Governed by retention and access policy; not treated as a cache |

These are proposed functional roles, not recovered names or a claim that six cache implementations exist. Existing memory systems and storage contracts must be mapped before assigning these responsibilities to them.

Cache admission, eviction, refresh, compaction, and expiry rules remain OPEN. They must account for resource limits, source importance, active references, retention requirements, unresolved conflicts, and reproducibility. Evicting a cache entry must not silently delete its source record or audit trail.

### 3.5 Retrieve across caches

Retrieval should assemble a task-specific evidence set from multiple stores using explicit query intent, source identity, time range, relationship, version, and relevance.

Record why an item was retrieved and why it was excluded when that decision materially affects the result. Preserve competing candidates and negative results where useful. Retrieval rank is not evidence grade.

### 3.6 Recompose structured records

Build a structured working whole from linked pieces while preserving the boundaries between:
- raw source records;
- extracted observations;
- normalized or transformed representations;
- inferred relationships;
- hypotheses and candidate insights;
- verified findings;
- decisions and execution receipts.

A composition can expose gaps and contradictions. It must not conceal them to create a smoother narrative.

### 3.7 Derive candidate insights

Insight generation may identify recurring patterns, temporal relationships, semantic associations, anomalies, dependencies, or unanswered questions.

Every candidate insight should carry:
- supporting source references;
- contrary, missing, or ambiguous evidence;
- transformation and reasoning lineage;
- confidence or uncertainty representation, if defined by a separately governed method;
- verification state;
- creation and revision identity.

An insight remains a candidate until independently evaluated. Frequency, cache accumulation, model agreement, and narrative coherence do not independently verify a claim.

### 3.8 Verify and feed back

Verification is a distinct responsibility from capture, retrieval, synthesis, and consensus. A failed or incomplete check should return a bounded question to the retrieval cycle, not rewrite the source to fit the candidate.

Verified results may be retained as new derived records with links to the exact evidence and verification procedure. Verification does not authorize execution.

## 4. Proposed record envelope

The following is a conceptual envelope for cross-stage traceability. It is not a replacement for ASH, existing memory schemas, registries, kernel receipts, or any established wire contract.

| Field | Meaning |
|---|---|
| `record_id` | Stable identity for this captured or derived record |
| `record_kind` | Source, observation, segment, relation, candidate insight, verified finding, or receipt |
| `source_identity` | Originating source identity |
| `source_location` | Locator to the original source |
| `source_revision` | Revision, commit, version, or source timestamp |
| `captured_at` | Capture time, distinct from source event time |
| `event_time` | Time described by the source, if known |
| `sequence_id` | Ordering or correlation context, if available |
| `payload_ref` | Durable reference to original content |
| `payload_digest` | Digest of a specified representation |
| `parent_record_refs` | Source records from which this record derives |
| `relationship_refs` | Explicit links to related records |
| `transformation_history` | Ordered transformations and tool/version metadata |
| `cache_role` | Current cache placement, if any |
| `retention_policy_ref` | Governing retention rule |
| `evidence_status` | Source and verification classification |
| `conflict_refs` | Preserved contradictory or competing records |
| `unresolved_fields` | Unknown, missing, or ambiguous information |
| `insight_candidate_refs` | Candidate conclusions derived from this record |
| `verification_refs` | Independent verification records |
| `authority_status` | Explicit authority state; default has no authority effect |

Optional fields remain absent or explicitly unknown when unsupported. Do not manufacture timestamps, identities, confidence values, or source revisions.

## 5. Cycle control and lifecycle

Proposed lifecycle:

```text
ARRIVED
  → CAPTURED
  → PRESERVED
  → INDEXED
  → CACHED
  → RETRIEVED
  → COMPOSED
  → CANDIDATES_READY
  → VERIFYING
      ├─ VERIFIED → RETAINED
      ├─ REJECTED → RETAINED_WITH_REASON
      └─ UNRESOLVED → RETRIEVAL_FEEDBACK
```

This lifecycle is a proposal for the curation model, not a replacement for the existing KAIROS temporal state list, TR-008, OSync lifecycle machines, or the execution-admission lifecycle. Those contracts remain distinct.

The cycle controller should support:
- idempotent capture where the source and operation permit it;
- bounded work queues and backpressure;
- replay with source and transformation lineage;
- cancellation and failure isolation;
- cache expiry and compaction with durable audit records;
- loop detection and limits on repeated retrieval/synthesis;
- deterministic reproduction where the underlying operations permit it;
- explicit handling of partial, stale, unavailable, and contradictory sources.

Exact limits, policies, and storage technologies are OPEN design questions.

## 6. Metonic analogy and temporal geometry

The numerical relationship discussed with the user is astronomical:

- 19 solar years;
- 235 synodic lunar months;
- approximately 6,940 days.

The arithmetic relation is `235 = (19 × 12) + 7`. The Metonic cycle approximates the alignment of lunar months with solar years; it is not exact.

The lunar nodal cycle is approximately 18.6 years and describes a different orbital relationship. Tarot XIX / The Sun and astrological interpretations are symbolic or cultural traditions, not evidence for the astronomical mechanism.

For this architecture, the Metonic relationship is an analogy for periodic comparison and reconciliation of independent rhythms. It does not prescribe a 19-year software schedule, a 235-item cache, a 6,940-day retention rule, or a numerical system geometry.

Possible future engineering use: compare independent update, retention, refresh, and review cycles; measure phase drift; identify stale or repeatedly resurfacing records; and reconcile compatible state without erasing identity or provenance. Actual periods and thresholds must be derived from operational requirements and measured behavior.

## 7. Relationship to existing architecture

This proposal describes responsibilities that may intersect existing architecture. It does not rename, replace, or claim implementation by any of the following:

- aRaGenesis and the constitutional kernel;
- AVINYA / AURAVENA identity and cognition records, whose historical and current naming direction is preserved in the reconciliation register;
- CASCADE coordination and routing;
- EVEs and specialized memory/cognitive contributions;
- NOVA lineage;
- NexusMemoryCore and the recovered L1 memory endpoint;
- Conference Room and the recovered L6 surface endpoint;
- OSync / Unisync synchronization and dispatch;
- Meridian Sync and continuity records;
- ASH, provenance, evidence, verification, and admission contracts;
- Record Orchestra as the proposed source-aware composition and continuity view.

The known L2–L5 Spiritual Chain responsibilities remain unresolved in the cited recovery record. This proposal does not fill those gaps.

Before assigning ownership, map each responsibility to source-backed interfaces and establish whether existing components already perform it. Similar function names or metaphors are not enough to merge identities.

## 8. Required invariants

```text
SOURCE ≠ SEGMENT
CACHE ≠ ARCHIVE
RETRIEVAL ≠ VERIFICATION
SIMILARITY ≠ EQUIVALENCE
ACCUMULATION ≠ TRUTH
COHERENCE ≠ COMPLETENESS
INSIGHT ≠ EVIDENCE
CONSENSUS ≠ VERIFICATION
RECONSTRUCTION ≠ SOURCE
PROVENANCE SURVIVES TRANSFORMATION
VERIFICATION ≠ EVIDENCE CREATION
DATA ≠ AUTHORITY
PURPOSE ≠ PERMISSION
ALIGNMENT ≠ IDENTITY
RECURRENCE ≠ EXACT REPETITION
```

## 9. Open design and verification work

1. Inventory current source, memory, cache, index, and retrieval implementations on the exact target branch.
2. Recover authoritative schemas and lifecycle contracts before proposing adapters.
3. Map existing components to the proposed responsibilities; identify overlap, complementarity, and genuine gaps.
4. Define retention, cache eviction, compaction, replay, deletion, and source-custody policy.
5. Define provenance propagation across capture, indexing, retrieval, composition, insight generation, and verification.
6. Define conflict handling, stale-source handling, and independent corroboration semantics.
7. Specify resource bounds, backpressure, loop prevention, and failure recovery.
8. Add deterministic tests only after contracts are source-reconciled; record exact commit, commands, environment, and results.
9. Keep admission, authorization, host execution, and independent result verification outside the insight-generation authority boundary.

## 10. Disposition

**Status:** PROPOSED / HOLD / UNSEALED  
**Implementation:** NOT ESTABLISHED  
**Build/test/runtime verification:** NOT PERFORMED FOR THIS MODEL  
**Integration:** NOT AUTHORIZED BY THIS DOCUMENT  
**Authority effect:** NONE

The next valid step is a source-backed interface crosswalk against the current branch, not direct integration into the kernel or memory stores.

**Working principle:** Capture first. Preserve context. Organize afterward. Verify before promoting.


## 11. Metonic Contemplation — 19-stage curation cycle

**Model ID:** METONIC-CURATION-001 / 19-STAGE PROFILE  
**Status:** PROPOSED / HOLD / UNSEALED

The 19 stages below are micro-responsibilities within one curation cycle. They are not nineteen independent agents, nineteen mandatory services, or nineteen new authority gates. A single implementation may combine stages where contracts permit, but it must preserve their logical distinctions and observable outcomes.

The cycle is event-driven or scheduled according to operational need. The number 19 is a conceptual organizing structure inspired by the Metonic cycle; it does not impose a 19-unit timer or claim that software behavior follows lunar astronomy.

| No. | Micro-stage | Realistic system operation | Output / handoff |
|---:|---|---|---|
| 01 | **Receive** | Accept an event, file, message, repository change, observation, or user request through an authorized input. | Received item and intake event |
| 02 | **Identify** | Determine source identity, source type, locator, revision, and available ownership/custody metadata. Preserve unknowns. | Source identity envelope |
| 03 | **Snapshot** | Preserve original bytes or a durable immutable source reference before transformation; compute a digest for the specified representation where feasible. | Source snapshot and digest metadata |
| 04 | **Timestamp** | Record capture time separately from source event time; retain timezone, clock source, and uncertainty where available. | Temporal metadata |
| 05 | **Validate format** | Check readability, encoding, schema, file integrity, and supported media structure without treating syntactic validity as factual truth. | Format assessment; valid, partial, or rejected intake |
| 06 | **Segment** | Divide content into retrievable units while retaining parent document, offsets, sequence, and contextual boundaries. | Source-linked segments |
| 07 | **Extract** | Extract literal text, fields, entities, events, code symbols, and explicit claims without silently converting inference into source content. | Typed observations |
| 08 | **Normalize safely** | Apply declared parsing or normalization for indexing while preserving original literals, Unicode identity, casing, and transformation metadata. | Derived normalized representation |
| 09 | **Resolve references** | Link mentions to candidate records, versions, files, components, and prior events; retain ambiguity and competing matches. | Candidate reference links |
| 10 | **Classify** | Assign provisional record kind, topic, sensitivity/access class, freshness, and evidence status using explicit policies. | Classified record; no authority promotion |
| 11 | **Index** | Update lexical, structural, temporal, semantic, and relationship indexes as supported by available infrastructure. | Searchable index entries resolving to sources |
| 12 | **Cache** | Place source references and permitted working representations into bounded cache roles under capacity, retention, and access rules. | Cache entries and placement metadata |
| 13 | **Retrieve** | Gather relevant records across permitted stores for a defined query, task, time window, or unresolved gap. | Retrieval set with source references |
| 14 | **Correlate** | Compare records by identity, version, time, sequence, content, and explicit relationships; distinguish duplicates, near-duplicates, corroboration, and conflict. | Relationship and conflict candidates |
| 15 | **Recompose** | Assemble source-linked pieces into a structured working record, timeline, graph, or task context without overwriting originals. | Structured composition |
| 16 | **Derive insight candidates** | Generate candidate patterns, explanations, anomalies, dependencies, and questions from the composition; attach supporting and contrary evidence. | Candidate insights with lineage |
| 17 | **Challenge and verify** | Test candidate claims against source records, alternative explanations, missing evidence, reproducible checks, and independent verification procedures. | Verified, rejected, or unresolved findings |
| 18 | **Commit curated record** | Persist the composition and verification outcome as a new versioned derived record; preserve conflicts, rejected candidates, and links to source snapshots. | Curated record and audit trail |
| 19 | **Reconcile and schedule next cycle** | Review unresolved gaps, stale references, cache pressure, retention actions, refresh needs, and follow-up triggers; queue the next bounded cycle. | Reconciliation report and next-cycle work queue |

### 11.1 Stage transitions and feedback

The nominal progression is:

```text
01 RECEIVE
 → 02 IDENTIFY
 → 03 SNAPSHOT
 → 04 TIMESTAMP
 → 05 VALIDATE FORMAT
 → 06 SEGMENT
 → 07 EXTRACT
 → 08 NORMALIZE SAFELY
 → 09 RESOLVE REFERENCES
 → 10 CLASSIFY
 → 11 INDEX
 → 12 CACHE
 → 13 RETRIEVE
 → 14 CORRELATE
 → 15 RECOMPOSE
 → 16 DERIVE INSIGHT CANDIDATES
 → 17 CHALLENGE AND VERIFY
 → 18 COMMIT CURATED RECORD
 → 19 RECONCILE / SCHEDULE
       ↘ bounded feedback to the earliest relevant stage
```

Feedback is not restricted to stage 19. Examples:
- A source identity ambiguity at 09 may return to 02 for better source metadata.
- A parsing failure at 05 may return to intake with a format-specific handling request.
- A missing source discovered at 17 may create a retrieval task for 13, or a new authorized intake at 01.
- A contradiction found at 14 or 17 must remain visible in the composed record at 15 and the persisted record at 18.
- Cache pressure at 19 may request eviction or compaction under policy, but may not silently delete durable source evidence.
- A changed source revision creates a new source snapshot/version; it does not rewrite the historical snapshot.

Each feedback action must be bounded, traceable, and protected against endless reprocessing. The scheduler should record the reason for re-entry, the originating stage, attempt identity, retry budget, and terminal disposition.

### 11.2 Stage contract

Every stage should expose, conceptually:
- **Input:** typed record or event references and required context;
- **Operation:** one declared responsibility;
- **Output:** a versioned result or explicit no-op/rejection/unresolved result;
- **Provenance:** source and transformation lineage;
- **Failure behavior:** retryable, terminal, partial, or unresolved classification;
- **Resource policy:** bounded memory, time, concurrency, and storage use where applicable.

A stage may not claim success merely because it emitted output. Stage completion means its declared operation completed and its result was recorded; factual verification is handled separately at stage 17.

### 11.3 Three independent clocks

The model may observe three kinds of timing without conflating them:

1. **Source/event clock:** when the underlying event or source claims something happened.
2. **Processing clock:** when this system received, transformed, indexed, cached, or recomposed it.
3. **Reconciliation clock:** when the system schedules freshness review, cache maintenance, conflict review, or a new curation pass.

The Metonic analogy concerns comparison and reconciliation among independent cycles. It does not define any of these clocks' actual durations. Their periods, deadlines, freshness thresholds, and drift tolerances must be measured and configured from system requirements.

### 11.4 Explicit non-equivalences

```text
19 STAGES ≠ 19 AGENTS
19 STAGES ≠ 19 AUTHORITY GATES
STAGE COMPLETION ≠ FACTUAL VERIFICATION
CACHE PLACEMENT ≠ TRUST PROMOTION
INDEX MATCH ≠ IDENTITY RESOLUTION
CORRELATION ≠ CAUSATION
INSIGHT CANDIDATE ≠ VERIFIED FINDING
VERIFIED FINDING ≠ EXECUTION AUTHORIZATION
CYCLE RECONCILIATION ≠ SOURCE REWRITE
```

This 19-stage profile is a proposed decomposition of METONIC-CURATION-001. It does not create or modify kernel APIs, ASH contracts, OSync dispatch policy, KAIROS lifecycle states, TR-008, admission controls, or existing memory schemas.

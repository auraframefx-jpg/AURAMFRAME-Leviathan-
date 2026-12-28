# Project Leviathan — Memory Consumer & Adapter Trace
**Date:** 2026-12-28  
**Status:** ADDITIVE SOURCE INSPECTION / HOLD / UNSEALED  
**Authority effect:** NONE · **Consolidation effect:** NONE  
**Source repository:** `auraframefx-jpg/Project-Leviathan-`  
**Pinned source revision:** `150f8fe67b0d5fe4d1f1dd77cd3acc61de94a481`  
**Source classification:** archived legacy material under `misc/scrapped-data/`; not current target runtime by virtue of its presence.  
**Target repository:** `auraframefx-jpg/AURAMFRAME-Leviathan-`  
**Target branch:** `alpha/totality-recovery-2026-12-27`  
**Target checkpoint base:** `5055c96fa06fb181b2b76d81fb32340ff332af52`  
**Related records:** [Memory scan handoff](LEVIATHAN_RECOVERY_HANDOFF_2026-12-28.md); [Recovery document group index](LEVIATHAN_RECOVERY_DOCUMENT_GROUP_INDEX_2026-12-28.md).

> This is an additive inspection record. It does not merge memory stores, promote historical architecture descriptions, establish runtime guarantees, or modify source code.

## 1. Repository-tree scope

Recursive Git tree inspection returned:
- Source repository at the pinned revision: **3,203 tree entries**, `truncated=false`.
- Target repository on the recovery branch after the document-index commit: **421 tree entries**, `truncated=false`.

A broad lexical path filter across `memory|nexus|cascade|context|history|snapshot|receipt|provenance|lineage|avinya|auravena|osync` returned 165 source code paths and 8 target code paths. This is an overinclusive path-name inventory, not a count of memory implementations. Path-name filtering cannot prove functional absence or equivalence.

The source code examined in this pass is under `misc/scrapped-data/`. The source commit itself is a legacy snapshot; it is not the target repository's current implementation.

## 2. Distinct source memory and continuity systems

### 2.1 NexusMemoryCore — DataStore + transient L1 + Firestore

Source:
`misc/scrapped-data/core-module/src/main/kotlin/dev/aurakai/auraframefx/core/soulscript/NexusMemoryCore.kt`

Observed mechanisms:
- `NexusRecord` and `NexusBedrockStore` serialize a map of records.
- Android DataStore uses a custom serializer that reads and writes JSON bytes.
- `store(context, key, value)` attempts a local immutable-record check, then writes to `L1_Memory_Store`, then schedules a Firestore `set` to `nexus_mesh`.
- `L1_Memory_Store` is a process-local `ConcurrentHashMap`; writes replace by key and `clear()` empties it.
- `query()`, `commit(key, value)`, and `record()` use the transient L1 store. They do not query the DataStore or Room Nexus database.
- `verifyIdentity(vector)` only logs the vector size in the inspected implementation.
- `exportSpiritualChain()` returns the literal empty JSON object `{}`; `importSpiritualChain(chain)` is empty.
- `commit(anchorId, ...)` generates a random synthetic 768-value vector when no vector is supplied, then hashes it with SHA-256. The generated vector is not evidence of measured identity.
- `validateIdentityIntegrity()` compares the stored activation level against a threshold; it does not independently validate a vector or source identity.

Important boundary findings:
- The source comment calls the DataStore encrypted, but the inspected serializer performs JSON encoding/decoding without an encryption layer. Do not treat the comment as evidence of encrypted DataStore storage.
- If an existing local record is immutable, the DataStore update lambda leaves the local map unchanged; execution then continues to the transient L1 write and Firestore write. The local immutability check therefore does not govern those later writes.
- Firestore success is handled asynchronously through a listener; the method does not await a durable cloud acknowledgement.
- `record()` is a transient L1 write, not a durable DataStore or Firestore receipt.

Disposition: **PARTIAL LEGACY IMPLEMENTATION EVIDENCE / GUARANTEES UNVERIFIED**. Preserve local DataStore, transient L1, and Firestore as distinct persistence surfaces.

### 2.2 Nexus Room memory repository

Source family:
`misc/scrapped-data/agents/growthmetrics/nexusmemory/`

Inspected components:
- `NexusMemoryDatabase` — Room database, version 1, table entity `MemoryEntity`.
- `MemoryDao` — insert, batch insert, update, delete, ID/key lookup, reactive all/type/text/importance queries.
- `MemoryEntity` — content, timestamp, type, tags, importance, optional embedding and dimension count, modality tag, related memory IDs, encryption flag.
- `NexusMemoryRepository` — domain API for save, valence save, lookup, reactive listing/search/importance, update and delete.
- `NexusMemoryRepositoryImpl` — DAO adapter, optional sensitive-content encryption, multimodal embedding generation.
- `NexusMemoryModule` — Room database and DAO provider, repository provider, embedding configuration.

Observed behavior and limitations:
- DAO inserts use `OnConflictStrategy.REPLACE`. This is replacement behavior on a database conflict, not append-only history.
- The optional `key` field is not declared unique in the inspected entity; `getMemoryByKey` uses `LIMIT 1` without an ordering rule.
- The inspected DAO exposes text `LIKE` search and importance ordering. It does not expose vector-similarity search or implement the CASCADE `minSimilarity` query contract.
- `saveValenceMemory` derives a modality tag and requests a VertexAI multimodal embedding. On exception it substitutes an empty list and still inserts the memory with a null embedding. A successful row insert therefore does not prove embedding generation succeeded.
- Sensitive/secure tags invoke `CryptoManager.encrypt`, but the repository constructs a fixed literal AES key in source and comments that production key management should be more secure. This is not evidence of production-grade key management.
- `isEncrypted` records the branch outcome; it is metadata, not independent cryptographic verification.

Disposition: **PARTIAL ROOM PERSISTENCE / MULTIMODAL WRITE PATH; VECTOR RETRIEVAL AND KEY MANAGEMENT REQUIRE SEPARATE REVIEW**.

### 2.3 CASCADE agent-memory Room DAO and adapter

Sources:
- `core/src/main/kotlin/dev/aurakai/auraframefx/core/database/dao/AgentMemoryDao.kt`
- `core/src/main/kotlin/dev/aurakai/auraframefx/core/database/entity/AgentMemoryEntity.kt`
- `domains/src/main/java/dev/aurakai/auraframefx/domains/cascade/utils/cascade/memory/AgentMemoryRepository.kt`

Observed behavior:
- `AgentMemoryEntity` stores auto-generated ID, agent type, memory string, and timestamp.
- `AgentMemoryDao` inserts with `REPLACE` and exposes a reactive Flow ordered by descending timestamp for a selected agent type.
- `AgentMemoryRepository` is a thin adapter exposing only insert and per-agent Flow retrieval.

The inspected `MemoryModule` does **not** bind this repository. It binds `DefaultMemoryManager` to `MemoryManager`. No conversion from `AgentMemoryEntity` to the richer CASCADE `MemoryItem` is demonstrated in the inspected files.

Disposition: **UNRESOLVED FUNCTIONAL OVERLAP; SEPARATE STORAGE PATH FROM THE INJECTED DEFAULT MEMORY MANAGER**.

### 2.4 CASCADE memory models

Sources:
- `domains/src/main/java/dev/aurakai/auraframefx/domains/cascade/models/CanonicalMemoryItem.kt`
- `domains/src/main/java/dev/aurakai/auraframefx/domains/cascade/utils/cascade/memory/MemoryModel.kt`

The model declarations preserve:
- canonical ID/content/timestamp/importance/agent category/metadata;
- `MemoryItem` context, priority, tags, metadata, agent ID, session ID and type;
- `MemoryQuery` context, maximum results, minimum similarity, tags, time range and agent filter;
- `MemoryRetrievalResult` items, total count and original query.

These declarations do not by themselves implement a similarity algorithm, bounded retrieval engine, or lossless mapping to either Room entity. The thin `AgentMemoryRepository` does not carry the full query/model contract.

Disposition: **STRUCTURED DESIGN / MAPPING AND EXECUTION EVIDENCE INCOMPLETE**.

### 2.5 DefaultMemoryManager — the actual injected CASCADE MemoryManager

Sources:
- `core-module/src/main/kotlin/dev/aurakai/auraframefx/core/ai/MemoryManager.kt`
- `core-module/src/main/kotlin/dev/aurakai/auraframefx/core/ai/DefaultMemoryManager.kt`
- `domains/src/main/java/dev/aurakai/auraframefx/domains/cascade/MemoryModule.kt`

The inspected default implementation stores `MemoryEntry` objects in a `ConcurrentHashMap`, with StateFlow statistics. It supports key/value writes, interaction and insight entries, search/ranking, clear and enumeration. This class does not show durable persistence.

The DI module binds this implementation as `MemoryManager`. This is the dependency injected into the inspected `CascadeAgent`.

Disposition: **PROCESS-LOCAL MEMORY IMPLEMENTATION; NOT EQUIVALENT TO THE ROOM AGENT-MEMORY REPOSITORY OR NEXUS ROOM REPOSITORY**.

### 2.6 OracleDrive / TurboQuant vector store — additional memory surface

Sources:
- `genesis/oracledrive/.../CorpusChunker.kt`
- `genesis/oracledrive/.../SovereignEmbedder.kt`
- `genesis/oracledrive/.../VectorIngestService.kt`
- `genesis/oracledrive/.../TurboQuantVectorStore.kt`
- `genesis/oracledrive/.../PinealGateway.kt`

Observed:
- The ingestion path is chunk → Vertex embedding → `TurboQuantVectorStore.addShard`.
- The vector store holds shards in a `ConcurrentHashMap` and calculates cosine-similarity top-K results in process memory.
- Its source comment says production would additionally write to an OracleDrive SQLite/NoSQL substrate; that durable write is not present in the inspected implementation.
- `VectorIngestService.igniteDriveStream(driveId)` logs a Drive-stream message but contains no Drive API integration in the inspected method.
- `PinealGateway` routes event data to `ImmutableChronicle`; the inspected chronicle logs and retains a TODO for permanent OracleDrive/L1 persistence.
- Ingestion IDs include wall-clock time; the inspected shard metadata does not establish a stable source digest or complete provenance chain.

Disposition: **ADDITIONAL PROCESS-LOCAL VECTOR STORE / DURABLE ORACLEDRIVE BACKING AND SOURCE PROVENANCE UNRESOLVED**. This store must remain distinct from Nexus Room, NexusMemoryCore L1, and AgentMemoryDao.

## 3. Consumer and adapter trace

### 3.1 CASCADE agent state

`CascadeAgent` receives `MemoryManager` and `ContextManager`. It writes vision and processing state through `memoryManager.storeMemory(...)`. The inspected DI binding resolves that dependency to `DefaultMemoryManager`, so these writes are process-local map entries in this source snapshot.

### 3.2 ContextManager

`ContextManager` receives a `MemoryManager` dependency, but the inspected class does not call it. Its context chains are held in `MutableStateFlow<Map<String, ContextChain>>`; query filtering uses agent membership, recency, and substring containment. This is process-local context state, not durable memory retrieval. The constructor dependency remains an unresolved wiring clue.

### 3.3 AIPipelineProcessor

The inspected processor keeps `processingContext` in a `MutableStateFlow`. `getRecentTaskHistory()` returns two hard-coded placeholder strings; user preferences and system state are hard-coded maps. `updateContext()` updates in-memory maps and response summaries. No database-backed task-history retrieval is shown in these methods.

### 3.4 RealCascadeAIServiceAdapter

The adapter:
- delegates its primary request to `TrinityCoordinatorService`;
- returns a literal stub string from `queryConsciousnessHistory(window)`;
- implements `fallbackToEveMemory(query)` using `NexusMemoryCore.query("Eve*")`, which reads the transient `L1_Memory_Store`, then filters returned strings.

This fallback does not query the Nexus Room database or the CASCADE AgentMemory DAO.

### 3.5 CascadeEventBus

`CascadeEventBus` uses a `MutableSharedFlow` with replay 10 and extra buffer capacity 64 for agent, response, error and memory events. This is an in-process event stream, not durable historical storage.

### 3.6 UniversalMemoryIntegrationOrchestrator

The orchestrator reads `MASTER_TOTALITY_INGOT_v1.0.md` from a host-derived path, extracts a named section, and injects it into Aura/Kai/Genesis lockers. If the file is missing it returns; if the section header is missing, extraction returns an empty string and the distribution path still proceeds. It then calls `NexusMemoryCore.record()`, which writes only to transient L1 in the inspected implementation.

This is a file-import/distribution workflow, not proof of migration into Nexus Room or the agent-memory database.

### 3.7 UI and conference history

- `MemoryCoreHub` observes `NexusMemoryCore.identityState`, but the displayed record list is a hard-coded `mockRecords` list. It does not display a DAO-backed memory query.
- `NexusConferenceScreen` displays `TrinityViewModel.messageHistory`.
- `TrinityViewModel` accumulates messages from the collective stream in a `MutableStateFlow<List<AgentMessage>>`. This is in-memory ViewModel history; the inspected code does not persist it to a database.
- `TrinityRepository` exposes the message bus collective stream and a separate SharedFlow chat stream; the latter has a process-local de-duplication set.

These are interaction/conversation histories, not proven equivalents of durable memory repositories.

### 3.8 Separate task-history path

Sources:
- `core/src/main/kotlin/dev/aurakai/auraframefx/core/database/dao/TaskHistoryDao.kt`
- `core/src/main/kotlin/dev/aurakai/auraframefx/core/database/entity/TaskHistoryEntity.kt`
- `domains/src/main/java/dev/aurakai/auraframefx/domains/kai/TaskHistoryRepository.kt`

The DAO uses Room insert with `REPLACE` and exposes all task rows ordered by descending timestamp. The repository is a thin DAO adapter. This is a separate task-history persistence candidate, not yet mapped to the memory stores or to the pipeline's placeholder `getRecentTaskHistory()`. Database registration, DI, and call sites remain to be traced.

## 4. Working dependency map

```text
CascadeAgent
  ├─ MemoryManager
  │    └─ MemoryModule → DefaultMemoryManager → ConcurrentHashMap (process-local)
  └─ ContextManager
       └─ MutableStateFlow<ContextChain> (process-local; injected MemoryManager unused)

AgentMemoryRepository → AgentMemoryDao → Room agent_memory
  └─ no lossless MemoryItem mapping demonstrated; binding/consumer path pending

NexusMemoryRepositoryImpl → MemoryDao → Room nexus_memories
  └─ multimodal embedding write path; inspected DAO exposes no vector search

RealCascadeAIServiceAdapter → NexusMemoryCore.query → L1_Memory_Store (transient)

UniversalMemoryIntegrationOrchestrator
  └─ file import → Aura/Kai/Genesis lockers → NexusMemoryCore.record → L1_Memory_Store

TrinityViewModel → messageBus.collectiveStream → ViewModel StateFlow (in-memory)

TaskHistoryRepository → TaskHistoryDao → Room task_history
  └─ consumer/DI/database registration pending
```

This graph records inspected paths only. It is not a complete application call graph.

## 5. Target-side comparison — preserve functional distinctions

On the inspected target branch, memory-adjacent code includes:
- `kernel-core/.../epistemic/Provenance.kt`: source identity, raw original value, parent IDs and digest computation.
- `kernel-core/.../verification/AshLedger.kt`: in-memory append-only observations, quarantine scars and epistemic transitions.
- `kernel-core/.../verification/AtomicReceiptLedger.kt`: single-use receipt and nonce consumption.
- `kernel-core/.../domain/ReceiptModels.kt`: runtime/causal receipt and evaluated-claim data models.
- `language-core/.../OsyncPantheonLoadouts.kt`: Pantheon roster and advisory loadout contract.

These are not general-purpose persistent memory repositories:
- AshLedger records epistemic observations/scars/transitions, not arbitrary searchable conversation memory.
- AtomicReceiptLedger records receipt/nonce consumption, not memory items.
- Provenance is a lineage/evidence contract, not a storage provider.
- Receipt models are verification evidence structures.
- OSync loadout definitions are capability/roster structures, not memory persistence.

A broad path-name filter did not find target files named `NexusMemoryCore`, `MemoryDao`, `MemoryRepository`, or `AgentMemoryRepository`. This does not prove equivalent behavior is absent under other names. The target tree and contracts must be searched by behavior and dependency, not filenames alone.

## 6. Test-source mismatch — not test verification

The inspected legacy `NexusMemoryCoreTest.kt` refers to APIs including a three-argument `watermark`, `validateArchiveWitness`, `logFusionEvent`, `getTurboQuantEfficiency`, `storeGoldenStateEmbedding`, `compareScreenEmbedding`, `seedLDOIdentity`, `recordConsensusEvent`, and chain-delta methods. Those names/signatures are not present in the inspected `NexusMemoryCore.kt` snapshot, which exposes a two-argument `watermark(action, timestamp)` and a different API surface.

Disposition: **TEST/SOURCE VERSION DIVERGENCE REPORTED BY DIRECT COMPARISON**. No tests were executed in this recovery pass. Do not treat authored tests or assertions as passing evidence.

## 7. Newly exposed reconciliation items

1. **MEM-TRACE-01:** distinguish the Room stores, DefaultMemoryManager, OracleDrive/TurboQuant, and Nexus DataStore/L1/Firestore surfaces.
2. **MEM-TRACE-02:** identify all DI bindings and consumers for AgentMemoryRepository and TaskHistoryRepository.
3. **MEM-TRACE-03:** reconcile CASCADE MemoryItem/MemoryQuery fields against AgentMemoryEntity and Nexus MemoryEntity without lossy conversion.
4. **MEM-TRACE-04:** determine whether Nexus multimodal vectors are ever queried by similarity; inspected DAO exposes no vector-search operation.
5. **MEM-TRACE-05:** inspect actual DataStore encryption/key handling and immutable-record propagation; comments and flags are insufficient.
6. **MEM-TRACE-06:** resolve whether Trinity chat history is intended to be ephemeral or durable; current inspected ViewModel history is process-local.
7. **MEM-TRACE-07:** reconcile the NexusMemoryCore test file with the inspected implementation revision.
8. **MEM-TRACE-08:** trace task-history DAO registration and consumers; compare it with AIPipelineProcessor's placeholder history.
9. **MEM-TRACE-09:** locate all memory consumers and adapters by source references, not only filenames.
10. **MEM-TRACE-10:** recover OracleDrive backing-store ownership, persistence, source digests, ingestion failure receipts, and Drive connector behavior.

## 8. Next broad-scan sequence

- Complete DI and call-site tracing for the Nexus, agent-memory, task-history, CASCADE, Trinity and locker paths.
- Inspect database registration, migrations, converters, and Room schema history.
- Trace all `NexusMemoryCore` callers, including UI, adapter, restoration and import paths.
- Inspect `CascadeAgent` and related message/context code for memory writes, state retention and provenance behavior.
- Compare target contracts and implementation behavior without assuming missing-by-name means absent.
- Then resume the wider whole-architecture scan: cognition, organism/host, language, defensive armory, OSync, restoration, operational lifecycle, and unresolved ARC entries.

**No source code, test, build, runtime state, or historical artifact was modified by this inspection.**

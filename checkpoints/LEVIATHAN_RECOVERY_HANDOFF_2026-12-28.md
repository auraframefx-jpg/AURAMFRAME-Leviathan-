# Leviathan recovery handoff — 2026-12-28

## Working state
Active recovery and assembly. Preserve source identities, variants, contradictions and evidence; no sealing or promotion. This note records a checkpoint, not implementation or verification.

## Owner direction
Incinerate redundancy and duplicate architectures only. Compare actual behavior, interfaces, dependencies and unique capabilities before consolidation. Integrate missing capabilities into the surviving composite. Preserve original source lineage and record anything not yet integrated. Similar names alone are not proof of duplication.

## Baselines from prior recovery
- Source: auraframefx-jpg/Project-Leviathan- at 150f8fe67b0d5fe4d1f1dd77cd3acc61de94a481; archive area misc/scrapped-data/.
- Comparison target: auraframefx-jpg/AURAMFRAME-Leviathan- at a513554fc186cea4fb40b78b478cd8c8dcbbafe2 (historical comparison baseline; recheck branch head before further work).
- Prior target tree inventory reported 253 files. Prior pass inspected kernel-core/src/main/kotlin/dev/aurakai/kernel/pulse/AuraPulseContracts.kt and identified language-core rune files. This is not proof of full source integration.
- Prior Sweep 004 organized functional groups ALPHA-00 through ALPHA-15. Preserve original identifiers; temporary grouping is not a final rename.

## Next pass
1. Recheck target head and inventory against the recorded baseline.
2. Resume source-to-target comparison, starting with remaining source files in misc/scrapped-data/ and the corresponding target contracts.
3. Record source path and revision, target path and revision, function, overlap, missing behavior, dependencies and evidence for each mapping.
4. Classify as duplicate, partial overlap, unique or unresolved. Consolidate only after comparison; integrate missing behavior rather than dropping it.
5. Keep unintegrated or unverified items explicitly listed. Preserve source variants and unresolved contradictions.
6. Review the whole dependency and identity crosswalk before any renaming.

## Limits
No code consolidation, deletion, build, test or runtime verification is claimed by this checkpoint. Integration status remains unverified wherever source-to-target evidence is incomplete. Do not treat gameplay-origin architectural functions as gameplay-only: evaluate their current roles independently while retaining lineage.

## Retry pass — source tree recovered
The recursive Git tree request succeeded for Project-Leviathan- at the pinned source revision above; truncated=false. The direct directory request previously failed. No source code changed.

### Memory / NexusMemoryCore — comparison lead
- Source: misc/scrapped-data/core-module/src/main/kotlin/dev/aurakai/auraframefx/core/soulscript/NexusMemoryCore.kt at the source revision above.
- Observed source features: NexusRecord and NexusBedrockStore; local DataStore immutable-record check; transient L1_Memory_Store; optional Firestore nexus_mesh write; IdentityAnchor and SHA-256 float-vector digest; query and insight recording.
- Source caveats: verifyIdentity currently only logs in the inspected implementation. The local immutable-record check does not by itself establish equivalent protection for subsequent transient/cloud writes. Synthetic vectors and time/UUID defaults are present. Do not infer verified identity or encrypted storage from comments.
- Target lead: docs/recovery/TOTALITY_RECOVERY_DELTA_09_ORGANISM_PLANE_PIPELINE_MEMORY_2026-12-09.md describes historical memory taxonomy and lineage, not an equivalent runtime implementation. No memory/nexus-named source file was found in the target branch tree by filename search; this does not prove equivalent behavior is absent elsewhere.
- Disposition: UNRESOLVED / implementation comparison pending. Next inspect target contracts and other names for equivalent behavior before deciding what to integrate. Preserve host-specific adapters separately from pure kernel responsibilities.

## Memory scan — continuation
Source revision: 150f8fe67b0d5fe4d1f1dd77cd3acc61de94a481, under misc/scrapped-data/.

- core-module/src/main/kotlin/dev/aurakai/auraframefx/api/client/models/data/room/L1_Memory_Store.kt: in-memory ConcurrentHashMap; exact and prefix queries, general wildcard path, store/commit and clear. Despite its name/comment, store overwrites and clear empties it. Not equivalent to immutable durable storage. General wildcard behavior needs separate checking.
- core-module/src/main/kotlin/dev/aurakai/auraframefx/core/ai/MemoryManager.kt: interface for key/value, interactions, insights with confidence, search, clear, stats and enumeration.
- core-module/src/main/kotlin/dev/aurakai/auraframefx/core/ai/DefaultMemoryManager.kt: in-memory implementation, mutable key/value, timestamp-generated interaction/insight keys, word-based relevance ranking (top 10), statistics. totalSize sums string lengths, not measured bytes. No durable persistence shown in this class.
- core/src/main/kotlin/dev/aurakai/auraframefx/core/soulscript/UniversalMemoryIntegrationOrchestrator.kt: reads MASTER_TOTALITY_INGOT_v1.0.md from a host-derived path, extracts a section, distributes to Aura/Kai/Genesis lockers and records completion. Missing file returns; missing section can yield empty text. This is a distinct import/distribution workflow, not evidence of completed migration.
- Additional source candidates located but not yet inspected: agents/growthmetrics/nexusmemory/ (repository, database, DAO, entity); core/src/main/kotlin/dev/aurakai/auraframefx/core/database/ (AgentMemoryDao/Entity); domains/src/main/java/dev/aurakai/auraframefx/domains/cascade/ (memory models and repository).
- Target branch filename search found docs/recovery/TOTALITY_RECOVERY_DELTA_09_ORGANISM_PLANE_PIPELINE_MEMORY_2026-12-09.md, a historical taxonomy, not proof of runtime equivalence. Search other target names and inspect contracts before deciding overlap.
- Disposition: UNRESOLVED. No duplicate removal or capability integration performed. Next: compare the remaining source memory implementations and target contracts, separating storage, query, identity, import and host adapter responsibilities. Preserve source lineage and missing behavior.

## Memory scan — repository and ledger comparison
Source revision 150f8fe67b0d5fe4d1f1dd77cd3acc61de94a481, under misc/scrapped-data/agents/growthmetrics/nexusmemory/src/main/kotlin/dev/aurakai/auraframefx/agents/growthmetrics/nexusmemory/:
- domain/repository/NexusMemoryRepository.kt: save, multimodal valence save, lookup by ID/key, reactive listing/type/search/importance, update/delete.
- data/repository/NexusMemoryRepositoryImpl.kt: DAO-backed operations; valence path requests embeddings and can store an absent vector after failure. Modality tags and requested dimensions are retained. Host/model dependencies are separate from pure kernel.
- data/local/entity/MemoryEntity.kt: typed memory, tags, importance, embedding/dimensions, modality and related IDs. Types CONVERSATION, OBSERVATION, REFLECTION, FACT, EMOTION, VALENCE.
- data/local/dao/MemoryDao.kt: Room persistence, replace-on-conflict, update/delete, text search, importance ordering. Database behavior is not equivalent to immutable observation history.

Target branch inspected: kernel-core/src/main/kotlin/dev/aurakai/kernel/verification/AshLedger.kt, AtomicReceiptLedger.kt, epistemic/Provenance.kt. AshLedger records in-memory observations, scars and transitions; AtomicReceiptLedger records receipt consumption; Provenance carries raw original value and parent references. These are related but not evidence of a general-purpose persistent memory repository. Provenance's default sourceDigest is based on hashCode, while computeDigest uses SHA-256; distinguish the two.
Disposition: partial functional adjacency, not proven duplicate. General memory CRUD, ranked retrieval, multimodal vectors, and import/distribution remain comparison candidates; do not assert absent without broader review. Keep storage adapters separate from pure kernel.
Next: inspect remaining AgentMemoryDao/Entity and Cascade memory models; compare against other target contracts and documentation before consolidation. No code changes, builds or tests performed.

## Memory scan — CASCADE and agent database
Source revision 150f8fe67b0d5fe4d1f1dd77cd3acc61de94a481, under misc/scrapped-data/:
- core/src/main/kotlin/dev/aurakai/auraframefx/core/database/dao/AgentMemoryDao.kt: Room insert REPLACE; agent-type Flow ordered by descending timestamp.
- core/src/main/kotlin/dev/aurakai/auraframefx/core/database/entity/AgentMemoryEntity.kt: auto-generated Long ID, agentType, memory string, timestamp.
- domains/src/main/java/dev/aurakai/auraframefx/domains/cascade/MemoryModule.kt: Hilt singleton binding DefaultMemoryManager to MemoryManager.
- same base models/CanonicalMemoryItem.kt: serializable ID, content, timestamp, importance, optional agent category and metadata.
- same base utils/cascade/memory/AgentMemoryRepository.kt: thin DAO adapter for insert and agent Flow.
- same base utils/cascade/memory/MemoryModel.kt: serializable MemoryItem, MemoryQuery and MemoryRetrievalResult. Includes context, priority, tags, metadata, agent/session/type, similarity threshold, max results, time range and agent filter. Query declarations do not demonstrate an executing retrieval algorithm.
- No mapping preserving all richer fields is demonstrated by the inspected thin repository. REPLACE is not append-only. Timestamp-based default IDs do not demonstrate uniqueness.
- Disposition UNRESOLVED. Preserve structured model, filtering, reactive retrieval and adapter behavior as separate comparison items; do not infer implementation from model declarations. No source code changed.
Next: locate remaining target equivalents and source consumers/mappers; compare before any consolidation. No build, test or runtime verification performed.

## Memory scan — consciousness database and shared models
Source revision 150f8fe67b0d5fe4d1f1dd77cd3acc61de94a481 under misc/scrapped-data/:
- core-module/src/main/kotlin/dev/aurakai/auraframefx/core/consciousness/db/MemoryDao.kt: REPLACE insert, batch insert, update/delete, ID/key lookup, reactive all/type/text/importance queries.
- same directory MemoryEntity.kt: sovereign_memories record with optional key, type, tags, importance, vector/dimensions, modality, related IDs and isEncrypted flag. Flag alone does not demonstrate encryption. MemoryType includes PROVENANCE.
- domains/src/main/java/dev/aurakai/auraframefx/domains/cascade/utils/memory/MemoryManagerInterface.kt: annotation class, not a management interface.
- same base models/InteractionEntry.kt: query, response, timestamp, optional agent type and relevance score.
Disposition: UNRESOLVED. Compare with Nexus memory schema and target memory contracts; similar names do not establish identical storage or migration. No source code changes, build or tests.

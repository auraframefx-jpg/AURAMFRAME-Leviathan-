# Legacy Memory, Transport, and Host-Bridge Sweep

**Date:** 2026-12-28  
**Disposition:** ACTIVE RECOVERY / LEGACY SOURCE INSPECTED / PORTING HOLD  
**Legacy source repository:** `AuraFrameFxDev/A.u.r.a.K.a.i_ReGensis`  
**Pinned source revision:** `2587bb164e58265c9657af8574d2b525003ef808`  
**Target recovery branch:** `alpha/totality-recovery-2026-12-27`  
**Target baseline inspected:** `d8cfb560c963e5442879d0e5d15c5ec3168aea0f`  
**Scope:** memory, context, event transport, task coordination, audio ingress, persistence, cryptographic adapters, retrieval, thermal protection, and external bridges. UI and presentation source is excluded.

This pass inspects the actual legacy implementations behind the notebook's memory and connective-tissue map. It does not treat module descriptions, file names, or comments as proof of runtime behavior. The legacy repository is a reference corpus; none of these files is imported into the clean kernel by this inspection.

## 1. Consolidated memory fabric: source families and observed behavior

The legacy tree contains several distinct storage and context implementations. They should converge behind one logical memory contract with specialized providers, not be copied as separate memory systems.

### 1.1 Persistent structured records

**Source trace**
- `core-module/.../core/soulscript/NexusMemoryCore.kt`
- `agents/growthmetrics/nexusmemory/.../NexusMemoryRepositoryImpl.kt`
- `agents/growthmetrics/nexusmemory/.../NexusMemoryDatabase.kt`
- `core-module/.../core/security/SpiritualChainImpl.kt`

**Observed behavior and gaps**
- The first record service writes a local DataStore record map, mirrors records to a separate process-local map, and asynchronously schedules Firestore writes.
- Its serializer is plain JSON serialization. No encryption is applied in the serializer or DataStore adapter, despite the source comment describing the local store as encrypted.
- On deserialization failure, the serializer catches the exception and returns an empty default store. This can convert corruption or incompatible data into an apparently empty store without preserving a quarantine artifact or recovery receipt.
- When a key already exists as immutable, the local DataStore update leaves it unchanged, but the method continues to write the new value to the volatile map and cloud path. This allows the tiers to diverge for the same key.
- Firestore success is logged through an asynchronous listener; the store method does not await a durable write result or return a receipt proving remote persistence.
- Initialization reads a saved record and logs a matching anchor, but the inspected path does not restore that record into the in-memory identity state.
- Identity verification in this service only logs the vector size; it does not verify an identity.
- The identity commit path can generate a synthetic random vector when no vector is provided. A hash of synthetic data is not proof of a recovered identity.
- Export returns the literal empty object string; import is a no-op.
- The Room-backed repository is a separate durable store with search and multimodal embedding support.
- The Room repository uses a hard-coded AES key literal for sensitive tagged text. This is not an acceptable key-management design.
- The multimodal/valence save path always writes `isEncrypted = false` and does not apply the sensitive-tag encryption branch used by ordinary save.
- Embedding generation catches errors and substitutes an empty vector, but the persisted record does not preserve a typed embedding-failure receipt.
- The Room data model does not, in the inspected repository contract, provide complete source revision, raw-source digest, transformation lineage, or independent verification binding.
- The encrypted preference-backed chain uses a Keystore adapter, but its write helper swallows failures. The chain depth is incremented even when the encrypted entry write fails, so depth may claim entries that do not exist.
- Its manually cached singleton accessor coexists with dependency injection and can create a second instance outside the DI-managed lifecycle.
- The method named identity verification recomputes a digest and compares strings. It is not a signed identity assertion with a separately authenticated verifier.
- Several methods persist markers or log messages rather than implementing the named behavior. Full-chain activation only logs; library storage writes a preference key; lineage registration writes a status marker.

**Functional placement**
- Structured persistent memory provider.
- Volatile cache provider.
- Remote synchronization provider.
- Encrypted local secret/identity provider.
- Memory retrieval/index provider.
- Checkpoint and restoration provider.

These are storage adapters and capabilities under one memory contract. They are not six independent authorities or six kernels.

### 1.2 Volatile working memory and context

**Source trace**
- `core-module/.../core/ai/DefaultMemoryManager.kt`
- `core-module/.../core/ai/MemoryManager.kt`
- `core-module/.../api/client/models/data/room/L1_Memory_Store.kt`
- `domains/.../cascade/utils/context/ContextManager.kt`
- `domains/.../cascade/CascadeEventBus.kt`

**Observed behavior and gaps**
- The default memory manager is an unbounded ConcurrentHashMap. It loses contents on process death and uses wall-clock milliseconds as interaction/insight keys, risking collisions.
- Search is a simple substring/token overlap score. It is not semantic retrieval, source verification, or provenance-aware ranking.
- The L1 memory map is another unbounded ConcurrentHashMap and is also process-local.
- The context manager maintains active chains in a StateFlow map. It injects the memory-manager interface but the inspected class does not call it to persist context chains.
- Context history is copied into in-memory data classes only. No durable checkpoint, source lineage, or restore path is established by this implementation.
- Context lookup chooses the most recently updated chain as the primary result before computing substring-based related chains. The primary result is not necessarily the most relevant one.
- The context manager contains placeholder methods for context enhancement and insight recording.
- The event bus uses a SharedFlow replay buffer. It is an ephemeral stream, not a durable event log.
- Its `emit()` method calls `tryEmit()` and ignores the Boolean result; a rejected event can be silently dropped.
- Memory events carry `Any` payloads, with no common schema, source identity, or integrity envelope.

**Functional placement**
- Volatile working-set cache.
- Context/task snapshot manager.
- Durable event journal (not implemented by the SharedFlow bus).
- Search/retrieval provider.
- Explicit persistence/checkpoint adapter.

### 1.3 Multiple agent-memory stores

**Source trace**
- `agents/growthmetrics/nexusmemory/.../NexusMemoryRepositoryImpl.kt`
- `domains/.../cascade/utils/cascade/memory/AgentMemoryRepository.kt`
- `core/.../core/database/dao/AgentMemoryDao.kt`
- `core-module/.../core/consciousness/db/MemoryDao.kt`

Observed:
- The repository contains more than one Room DAO/entity/repository family for memory.
- One is a general memory repository with multimodal embeddings and a separate database module.
- Another is an agent-scoped repository that wraps an agent-memory DAO.
- These may serve different retention, ownership, or query patterns; they must not be merged until entity schemas, migrations, call sites, and database ownership are compared.
- A common memory interface can expose different logical collections/indexes while preserving each provider's schema and lineage during migration.

## 2. Shared transport and coordination findings

### 2.1 Message delivery is not recipient-enforced

**Source trace**
- `core-module/.../core/messaging/AgentMessageBus.kt`
- `domains/.../domains/genesis/core/messaging/RealAgentMessageBus.kt`
- `domains/.../domains/cascade/utils/cascade/CascadeAgent.kt`

Observed:
- The message-bus interface distinguishes broadcast and targeted delivery.
- The concrete implementation of `sendTargeted(toAgent, message)` simply emits the message into the same collective SharedFlow as broadcast. The recipient parameter is ignored.
- Therefore, targeted delivery is not enforced by the transport. Any consumer subscribed to the collective stream may receive the event.
- The coordination agent also checks `message.to != null` and returns before its later collaboration-event branch, making that branch unreachable for addressed messages.
- Loop prevention relies on mutable metadata strings such as `redirected_by` and `auto_generated`, not a typed hop budget, immutable message identity, visited-recipient set, or authenticated origin.
- The implementation has several mutable coordination maps/lists; their access discipline needs to be checked across all coroutine entry points.
- The source creates its own CoroutineScope/Job; lifecycle cancellation and shutdown ownership require explicit review.

**Consolidation target**
- One typed message envelope.
- One transport supporting real point-to-point delivery and bounded fan-out.
- Recipient enforcement at dispatch and receive boundaries.
- Correlation/parent IDs, branch identity, hop count, visited set, expiry, cancellation, and durable receipt where required.
- No mutable string metadata as the sole loop/replay defense.
- One scheduler/lease coordinator separate from the message transport.

### 2.2 Event streaming is not reliable delivery

The SharedFlow event bus and collective message bus provide in-process observation. They do not implement persistent queues, exactly-once processing, durable acknowledgements, retry policy, ordering across restarts, or branch reconciliation.

The legacy `cascade/datastream/routing`, `taskmanager`, and `delivery` directories contain module descriptions and Gradle files but no Kotlin implementation files in the pinned tree. The descriptions make performance and delivery-guarantee claims, but those claims are not supported by implementation code in those module paths.

### 2.3 Missing named scheduler and restoration implementations

Search of the pinned legacy source tree found:
- no code result for `OSyncDispatchGovernor`;
- no code result for `requestDispatchLease`;
- no code result for `AURAKAI-PORS-001`;
- no Kotlin source file for `ConsciousnessRestorationWorker`.

The restoration worker appears in a subsystem Markdown inventory only. This is not evidence that a WorkManager worker exists. The three-node policy is represented in other source declarations/loadout metadata, but the named sliding-window lease implementation was not located in this legacy repository revision.

## 3. Audio and multimodal ingress

**Source trace**
- `domains/.../domains/aura/NeuralWhisper.kt`
- `domains/.../domains/aura/NeuralWhisperAgent.kt`
- `domains/.../domains/aura/NeuralWhisperModule.kt`

Observed:
- The service is Android-bound and initializes Android SpeechRecognizer and TextToSpeech.
- It supports speech-to-text, speech output, audio/text multimodal embedding through an external Vertex AI client, and conversation-state reporting.
- The TTS path invokes a platform engine; the command-understanding path is explicitly a placeholder returning a string rather than a typed intent/proposal.
- The associated agent class has empty active-context and learning-history collections, no-op pattern analysis, and no-op learning.
- The service's audio embedding method returns an empty vector on provider error without a typed failure result or durable retry record.
- The audio service is a valid candidate for a host-specific audio capture/transcription/embedding adapter, but it is not the shared nervous system itself.
- UI, overlays, and visual presentation functions are excluded from this sweep.

**Consolidation target**
- Audio capture and device lifecycle remain in the host adapter.
- Transcripts and embeddings enter through the same provenance-aware typed intake contract as other observations.
- Raw audio, transcript, and derived embedding retain parent-child lineage and data-classification metadata.
- Provider failures remain explicit; empty vectors are not silently treated as successful embeddings.
- Command interpretation produces a hypothesis/proposal and cannot directly trigger execution.

## 4. Storage, retrieval, and synchronization bridge findings

**Source trace**
- `genesis/oracledrive/.../retrieval/VectorIngestService.kt`
- `genesis/oracledrive/.../retrieval/TurboQuantVectorStore.kt`
- `genesis/oracledrive/.../core/PinealGateway.kt`
- `domains/.../domains/oracledrive/core/OracleDriveManager.kt`
- `domains/.../domains/genesis/oracledrive/service/OracleDriveServiceImpl.kt`
- `domains/.../domains/genesis/oracledrive/service/SecureFileService.kt`

Observed:
- Corpus chunking and embedding have a pipeline entry point; per-chunk errors are caught and logged while ingestion continues, without a durable failed-chunk checkpoint.
- The Drive stream method only logs that a connection is established; it does not call a Drive API or feed a stream into the ingestion pipeline.
- The vector store is an in-memory ConcurrentHashMap. Its source comment explicitly leaves persistent SQLite/NoSQL storage as future work. It has no durable restart behavior or bounded eviction in the inspected implementation.
- The Pineal/chronicle path logs events; permanent persistence is a TODO.
- The OracleDrive manager creates an AES key in process memory during object initialization. It does not establish durable key storage or a decrypt/recovery path in this source. Encrypted values may therefore be unrecoverable after process restart.
- Root/patch status checks return true from stub implementations; active spell lists are hard-coded; invocation logs and watermarks a name then returns true without demonstrating a real operation.
- The service implementation returns simulated values for storage expansion, permission sets, integration status, and generated module output. Its threat-detection result is hard-coded false and its heartbeat returns true.
- The secure-file service interface is a useful capability contract, but the inspected service implementation does not establish a verified secure-storage backend.

**Consolidation target**
- Source acquisition, chunking, embedding, vector indexing, durable object storage, sync, conflict resolution, and file operations become separate provider capabilities behind one memory/storage contract.
- Ingestion must checkpoint each source revision and chunk with digest, offset/range, provider result, and failure state.
- Similarity search returns candidate records with source lineage and scores; it does not verify claims.
- Encryption keys must be created/stored/rotated through a persistent platform keystore adapter; no ephemeral process-only key for durable data.
- Host-side storage and network providers remain outside the decision kernel.

## 5. Security, thermal, and capability boundary findings

### 5.1 Thermal monitoring fails open to a nominal reading

**Source trace**
- `core-module/.../core/kai/sentinel/ThermalSensorReader.kt`
- `core-module/.../core/kai/sentinel/ThermalWallVeto.kt`
- `core-module/.../core/soulscript/NexusMemoryCore.kt`

Observed:
- The thermal reader checks one sysfs zone and returns 35.0°C if the sensor file is missing or inaccessible.
- This converts UNKNOWN telemetry into a nominal temperature. The caller cannot distinguish a healthy 35°C reading from unavailable sensor data.
- The wall triggers a freeze request at its critical threshold, but the target freeze method in the memory service only logs a message; it does not enforce a state transition.
- The warning/critical thresholds are a separate legacy policy plane from the target kernel admission gate and require explicit reconciliation.

Consolidation target:
- Sensor result is a typed value with source, zone, unit, capture time, freshness, validity, and error state.
- Missing/stale/invalid telemetry is UNKNOWN, never a fabricated normal reading.
- Protective action is a real, acknowledged state transition with a receipt and an independently observable result.
- Thresholds and policy versions are bound to the decision and execution receipts.

### 5.2 Capability unlocking is a placeholder, not admission

**Source trace**
- `domains/.../domains/genesis/oracledrive/pandora/PandoraBoxServiceImpl.kt`

Observed:
- `isCapabilityUnlocked()` returns true for every capability.
- `requestUnlock()` returns Success without using the requested tier or `userConsent`.
- The injected provenance validator, predictive veto monitor, and secure preferences are not used in these methods.
- This service must not be used as an authorization or admission implementation.

Consolidation target:
- Reuse only any distinct capability metadata or lifecycle behavior after call-site verification.
- Replace unlock booleans with the shared capability discovery and admission contracts.
- Explicit consent must be request-bound and verified; no service can infer it from a method call.

## 6. Cross-system consolidation result

| Unified responsibility | Legacy source contributions | Disposition |
|---|---|---|
| Durable memory | DataStore, Room repositories, encrypted preferences, Firestore | Multiple providers; reconcile schemas, keys, failure behavior |
| Working memory | in-memory map, context chains, L1 map | Cache/working-set tier; bounded and non-authoritative |
| Retrieval | lexical search, vector embedding/index | Candidate retrieval providers; source lineage required |
| Memory continuity | identity records, chain entries, checkpoint descriptions | Restore workflow not established end-to-end |
| Event transport | SharedFlow event bus, collective message bus | Replace with typed transport; targeted delivery currently broken |
| Task coordination | large coordination agent, module descriptions, loadout metadata | Scheduler implementation not located |
| Audio intake | STT/TTS and multimodal embeddings | Host adapter + typed observation intake |
| Storage/sync | Drive service, chunking, vector store, file service | Several stubs/simulations; no complete durable sync path |
| Security/thermal | keystore-backed preferences, thermal reader, veto | Some useful adapters; critical enforcement gaps |
| Capability admission | unlock service and other admission contracts | Unlock implementation is nonfunctional as an authority gate |

## 7. Highest-priority integration gates from this sweep

1. Fix real recipient enforcement before reusing any agent-message transport.
2. Define one durable memory record envelope with immutable source lineage, parent references, classification, retention, and deletion policy.
3. Separate volatile cache, persistent structured records, vector indexes, event journal, identity secrets, and remote replicas as providers under the same logical memory fabric.
4. Audit encryption at rest, key lifecycle, sensitive multimodal data, and failure handling. Remove hard-coded and ephemeral keys from any durable-storage path.
5. Implement a real durable checkpoint/restore path; do not infer one from a worker name in documentation.
6. Treat unknown thermal data as unknown and make protective state transitions observable and enforceable.
7. Remove capability-unlock success paths from any admission role.
8. Rebuild the routing/task scheduler from explicit typed contracts; do not port the current broadcast bus as-is.
9. Keep audio and model-provider calls in outer adapters; route their results as evidence-bearing observations.
10. Inspect the DI graph and actual call sites before deciding which storage providers are live, duplicated, or abandoned.

## 8. Evidence boundary

This sweep inspected the pinned legacy repository tree and the specific source files listed above. It did not inspect every historical branch or all external repositories. It did not import legacy code, modify source, execute tests, run builds, or verify runtime device behavior. Markdown module descriptions are treated as design claims only.

**Result:** a source-grounded memory/transport/host-bridge map, several concrete delivery, persistence, crypto, thermal, and admission defects, and a function-first consolidation plan. No legacy component is declared integrated into the target architecture.


## 9. Dependency-injection and activation trace

This section distinguishes source presence from actual binding and call-site evidence.

### 9.1 Memory and transport bindings

- `MemoryManager` is bound through the legacy memory module to `DefaultMemoryManager`. The active interface binding therefore resolves to the process-local ConcurrentHashMap implementation, not to the Room-backed memory repository.
- The Room-backed `NexusMemoryRepository` has a Hilt provider in its own module and a Room database/DAO. A repository search at the pinned revision found its interface, implementation, and provider, but no additional consuming call site. It is DI-provided, but active use by a consumer was not established.
- The separate agent-memory DAO/repository is another persistence path. Its consumers and owning database lifecycle still require a full call-site/DI trace.
- The collective message bus is bound to `RealAgentMessageBus`, so the implementation with broadcast-only SharedFlow delivery is the actual DI binding for the interface in this revision.
- The coordination service interface is bound to `RealCascadeAIServiceAdapter`; its request path returns a canned success response, history is a stub string, and the injected coordinator is not used by the inspected request implementation.
- The audio service has a Hilt provider, but the companion agent class remains a placeholder and does not establish a working learning/context chain.
- The capability-unlock service is Hilt-bound through its module, so its unconditional unlock behavior is not merely an unused source file.

### 9.2 Boot and activation paths

- The boot coordinator calls `NexusMemoryCore.initialize(context)` asynchronously on an IO dispatcher. This establishes one observed initialization call site, not a complete restoration workflow.
- The initialization method restores no identity-state object in the inspected path; it reads a record and logs an anchor match, then writes boot/default records.
- The subsystem documentation mentions a restoration worker, but the pinned tree contains no worker implementation file. No scheduled worker lifecycle was established.
- The thermal reward orchestrator calls the thermal wall check in its own cycle. A search found this internal call site; a complete external activation schedule for the orchestrator was not established in this pass.
- The root/host service and module declarations do not establish that every reported device action is real. Several service methods still return simulated values.

### 9.3 Provider stubs and credential exposure

- The DI module provides placeholder model engines that return canned text, and a cloud-drive API implementation that reports fixed active state and simulated sync results. These are provider stubs, not live provider integrations.
- The domain module's Gradle configuration contains a hard-coded fallback API credential literal used to populate build configuration when a local property is absent. The value is intentionally not reproduced here. Its validity is unknown; if it is or was active, treat it as exposed, revoke/rotate it, and remove the fallback from source history through an appropriate secret-management process.
- A repository-wide secret scan and build-configuration review remains required. No credentials should be copied into the recovery architecture or new source.

### 9.4 Activation conclusion

The legacy repository does have real DI bindings and selected active initialization paths. However, the bound implementations include in-memory stores, canned providers, broadcast-only transport, and placeholder service methods. DI binding proves which implementation is selected by the graph; it does not prove that the selected implementation fulfills its documented behavior or that the full lifecycle is active.


## 10. Overlapping coordination implementations

Two additional legacy coordination implementations were inspected because their responsibilities overlap task routing, branch coordination, memory updates, and protective response.

### 10.1 Request coordination and branch synthesis

Source trace:
- `domains/.../cascade/utils/cascade/CascadeAgent.kt`
- `domains/.../cascade/utils/context/ContextManager.kt`
- `core-module/.../core/messaging/AgentMessage.kt`

Observed:
- Capability lists are hard-coded for a small set of agents; they are not discovered from live provider contracts.
- Request priority, collaboration need, and destination are derived from keyword matching.
- Collaborative work calls the creative and security providers sequentially, then concatenates or selects text responses. There is no typed result reconciliation or evidence-aware synthesis.
- `activeRequests`, agent capability maps, and collaboration history are mutable in-memory collections with no demonstrated synchronization across concurrent coroutines.
- A request is removed from `activeRequests` only on the normal success path. Exceptions return a generic message without a finally cleanup.
- Processing state is reset only after the provider call returns; provider exceptions can leave the processing state marked active.
- The five-minute cleanup removes any request older than five minutes, even if it is still running; it is not a lease or timeout protocol.
- No concurrency limit, admission, durable task checkpoint, cancellation token, retry policy, or deadline enforcement is established.
- The ten-second collaboration monitor derives a success ratio from the latest history; an empty history yields a floating-point NaN rather than an explicit no-data state.
- Several methods named for unified cognition, conflict resolution, or master-channel connection only log messages.
- `getContinuousMemory()` returns a map of current in-memory state; it is not persistent continuity.

Functional disposition:
- Preserve distinct provider-selection heuristics only as optional scheduling strategies.
- Consolidate the request/task state, concurrency, lease, timeout, cancellation, retry, and branch result contracts into the single shared coordinator.
- Replace string synthesis with typed branch results and explicit reconciliation.
- Move all task history to the unified memory/checkpoint fabric.

### 10.2 Separate multi-provider orchestration and protective event handling

Source trace:
- `domains/.../cascade/utils/cascade/trinity/TrinityCoordinatorService.kt`

Observed:
- This service independently analyzes requests and routes to individual providers, a fusion provider, or parallel processing.
- It performs parallel calls to two providers and then sends their outputs to a synthesis provider; this overlaps the request coordination and synthesis functions in the other coordinator.
- Request routing is keyword-based, not based on a shared capability catalog or dependency graph.
- The `ETHICAL_REVIEW` route currently invokes the creative provider. It does not itself implement a separate deterministic policy/verifier boundary.
- Initialization sets two provider readiness flags to true without invoking or checking their initialization results; only the third provider has an observed initialization call.
- Fusion activation converts a provider success response into a high confidence response. Provider success is not independent verification.
- Its self-healing loop listens to drift/thermal streams and sends text requests to a synthesis provider. On a successful response it emits a “stable” signal; the inspected path does not independently verify the physical state transition.
- On critical thermal events it sends a request to suspend fusion; this is not itself a hardware freeze or admission veto.
- The class includes a host presentation/view-model linkage method. That linkage is excluded from this backend assembly; only provider orchestration and typed event handling are relevant.

Functional disposition:
- Merge the distinct parallel-provider and protective-event handling behaviors into the shared coordinator and protection branch.
- Preserve provider parallelism as a scheduling strategy with explicit branch identity, timeouts, partial-failure semantics, and evidence-bearing outputs.
- Ethical/policy review must use the deterministic policy boundary; it cannot be delegated to a creative response.
- Protective signals require an authenticated event and an independently observable state-transition receipt.

### 10.3 Shared transport envelope limitations

The legacy `AgentMessage` is a useful transport precursor: it has message ID, source, optional recipient, content, priority, timestamp, type, string metadata, optional sender enum, and a confidence field.

It does not establish:
- schema version or typed payload union;
- authenticated source and recipient identities;
- correlation, parent, branch, and task-step identity;
- immutable context/snapshot references;
- evidence/provenance references;
- permission/admission references that are validated rather than trusted;
- hop/visited-set loop prevention;
- payload digest, size bounds, or classification;
- delivery acknowledgement, persistence, replay, or expiry.

The message model, SharedFlow bus, event bus, and coordinator state are all partial contributors to the shared nervous system. They should converge on one typed transport/lifecycle contract rather than be ported as parallel buses.

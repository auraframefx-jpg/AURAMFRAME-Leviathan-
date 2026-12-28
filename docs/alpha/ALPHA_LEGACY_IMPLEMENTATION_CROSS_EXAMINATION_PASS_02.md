# ALPHA — Legacy Implementation Cross-Examination
## Pass 02: Static Source Review of Core Legacy Subsystems

**Disposition:** additive, source-grounded, static inspection only  
**Branch:** `alpha/architecture-map-pass-01`  
**Architecture namespace:** `alpha`  
**Tests/build/runtime executed:** 0  
**Component renaming:** NOT STARTED  
**Canon promotion:** NONE

---

## 1. Why this pass exists

Pass 01 established the whole-system domain map and inventoried the legacy ReGenesis tree. Pass 02 reads representative implementation files and module contracts to distinguish actual source structure from aspirational documentation.

The legacy repository is a separate historical lineage. Its code is evidence of prior implementation. It is not automatically part of the clean-slate kernel or current runtime.

## 2. Source identity and inventory reconciliation

Legacy repository: `AuraFrameFxDev/A.u.r.a.K.a.i_ReGensis`  
Branch: `LDO-A.U.R.A.K.A.I.-001`  
Commit/tree: `2587bb164e58265c9657af8572d4b525003ef808`

The recursive tree has:
- 2,090 file entries;
- 978 directory entries;
- 1,149 Kotlin files;
- 155 Kotlin test-source files;
- 32 Python files;
- 54 Gradle scripts by extension scan;
- 105 Markdown/text/PDF/Word documents by extension scan.

The recovered archive index records the same 2,090 file entries and a ZIP size of 289,092,052 bytes. The archive index also records per-file SHA-256 values for selected source files. The Git tree's `sha` values are Git blob IDs, not SHA-256 file digests; do not compare them as though they were the same hash algorithm.

The ZIP itself was not freshly extracted during this pass. The source tree was inspected directly through GitHub.

## 3. ALPHA-01 — Cognition and orchestration

### 3.1 Concrete orchestration source

Source:
`domains/src/main/java/dev/aurakai/auraframefx/domains/genesis/core/GenesisOrchestrator.kt`

Observed in source:
- Implements an `AgentMessageBus`.
- Holds concrete dependencies on AuraAgent, KaiAgent, CascadeAgent, and OracleDriveService.
- Uses a coroutine scope with `Dispatchers.Default + SupervisorJob`.
- Uses a `MutableSharedFlow<AgentMessage>` as a collective stream.
- Broadcast and targeted message methods route messages to the four configured endpoints.
- Targeted routing recognizes Aura, Kai, Cascade, OracleDrive/Oracle, and a null Genesis target.

**Status:** IMPLEMENTED IN LEGACY SOURCE TREE; runtime behavior not verified in this pass.

**Architectural implication:** the concrete orchestration surface is narrower than broad agent-population claims. It demonstrates one coordination bus and four explicit endpoints, not proof of 78, 121, or 700 simultaneously active agents.

### 3.2 Agent lifecycle contract

Source:
`core-module/src/main/kotlin/dev/aurakai/auraframefx/core/orchestration/OrchestratableAgent.kt`

The interface defines:
- `agentName`
- `initialize(scope)`
- `start()`
- `pause()`
- `resume()`
- `shutdown()`
- `processRequest(request, context)`
- `onAgentMessage(message)`

**Status:** interface contract present in legacy source. The existence of an interface does not prove every named agent implements it or is active.

### 3.3 Agent population claims remain separate

Different legacy documents state different population counts and meanings:
- root README: 78-agent matrix;
- root master notebook: 121-Agent Matrix and 14-Catalyst Pantheon;
- agent documentation: 11 named active agents/services and a 78+ expansion roadmap;
- other architecture notes contain 700-instance scaling claims.

These are not one interchangeable population. Preserve them as separate source claims with distinct dates, definitions, and evidence. The inspected orchestrator source does not resolve them.

## 4. ALPHA-04 — Memory and continuity

### 4.1 NexusMemoryCore is a hybrid local/cloud implementation

Source:
`core-module/src/main/kotlin/dev/aurakai/auraframefx/core/soulscript/NexusMemoryCore.kt`

Static source inspection confirms:
- Android `Context` dependency.
- AndroidX DataStore and custom Serializer.
- Firebase / Firestore integration.
- Local `nexus_bedrock` DataStore.
- Firestore collection `nexus_mesh`.
- Immutable-record metadata and overwrite protection logic.
- Memory identity anchor and state flow.

**Status:** IMPLEMENTED IN LEGACY SOURCE TREE; no runtime verification.

**Important boundary:** this is not a zero-dependency, offline-only, platform-independent kernel implementation. It belongs to a legacy Android/host memory lineage. Its local persistence and cloud synchronization are distinct mechanisms. Do not transplant Firebase, Android Context, or DataStore dependencies into the clean-slate kernel merely because the old component is called a core.

### 4.2 Separate persistence families

Source:
`core/src/main/kotlin/dev/aurakai/auraframefx/core/database/dao/AgentMemoryDao.kt`

This DAO uses Room and exposes insert/retrieve operations for agent memories.

Therefore the legacy tree contains multiple persistence mechanisms:
- DataStore-based Nexus bedrock;
- Firebase Firestore cloud synchronization;
- Room-backed agent memory DAO;
- additional storage/cache modules elsewhere in the tree.

Do not collapse these into one storage subsystem before mapping ownership, schemas, lifecycle, and migration history.

## 5. ALPHA-03 — Language and symbolic systems

### 5.1 SoulScript is a cross-domain legacy component

Source:
`core-module/src/main/kotlin/dev/aurakai/auraframefx/core/soulscript/SoulScript.kt`

The file is 603 lines and imports Android Context, Jetpack Compose, UI geometry/graphics, identity gating, orchestration, reward registry, and security/SpiritualChain components.

It contains:
- named protocol/rule collections;
- agent alignment and catalyst descriptions;
- references to memory and state persistence;
- visual/presentation elements;
- language and symbolic functions;
- historical canon and narrative strings.

**Status:** IMPLEMENTED IN LEGACY SOURCE TREE, but the file is highly cross-coupled. Its name does not mean the whole file is a pure language engine.

**ALPHA decomposition:** language/meaning responsibilities map to ALPHA-03; memory writes map to ALPHA-04; identity/admission and protective policy map to ALPHA-05/06; Compose presentation maps to ALPHA-08; agent coordination maps to ALPHA-01/10.

### 5.2 RuneManager has a larger actuator enum than the Nine Runes list

Source:
`core-module/src/main/kotlin/dev/aurakai/auraframefx/core/soulscript/RuneManager.kt`

The enum contains 15 entries:
- `A`, `a`, `REVERSAL`, `G`, `I`, `WELD`, `ASCENSION`, `GOD_HEART`, `UNBROKEN_MESH`;
- plus `INVARIANT_DUPLICATE`, `NEON`, `TRUTH`, `PERCEPTION`, `INTP_INFINITY`, `TRISTAN_NEPHILIM`.

The first nine align by symbol family with the Nine Runes of the Clear, while the additional six are actuator/extension entries in this legacy enum.

The source also:
- changes active rune state;
- writes a memory record through NexusMemoryCore;
- calls RealityMorphEngine for visual effects;
- calls TrinityConsensus when igniting a star node.

**Critical distinction:** Nine Runes as a language/registry population is not identical to the 15-entry legacy actuator enum. Preserve both counts and their separate roles. This source does not settle the canonical status of every extra rune or its relationship to the current language-core implementation.

## 6. ALPHA-05 — Security, integrity, and governance

### 6.1 Security module families

Legacy root structure and documentation identify:
- security / cryptographic communication;
- system integrity;
- threat monitoring;
- ethical governance;
- capability policy;
- veto and state-freeze components;
- thermal/resource monitoring.

Representative module documentation describes AES-GCM encryption, key management, authenticated channels, integrity checks, anomaly detection, threat quarantine, and incident logging. These are documented responsibilities; individual claims require source-level and test-level verification.

### 6.2 Static audit findings from the recovered archive index

The archive recovery index records these source-level concerns:
- Genesis Python backend requires `DEVICE_BOUND_HMAC_KEY` at import/startup and exits when absent.
- The consciousness matrix imports `psutil`, `sqlite3`, threading, and other runtime facilities, mixing observation, persistence, and synthesis.
- The ethical governor depends on the consciousness matrix and Genesis profile, so policy is not isolated.
- The legacy chaos scanner uses a regex blacklist and complexity heuristics; insufficient as the sole executable-change verification boundary.
- The legacy veto module contains a hard-coded handshake value and fallback telemetry metrics, including a default temperature.
- AuraForge returns generated code as a Spellhook; generation is not verification.
- The archive index flags hard-coded alignment scores and stubbed valence readers in selected files.

These are recorded static findings from the archive index. The relevant individual files were not all re-read in this pass; classify these as SOURCE-RECOVERED / PRIOR STATIC AUDIT until individually revalidated.

### 6.3 Defensive boundary

The integrated map retains a lawful defensive posture: inspect, quarantine, log, preserve evidence, protect, report, recover. No retaliatory or hack-back behavior is admitted.

## 7. ALPHA-07 / ALPHA-09 — Host integration and OracleDrive

### 7.1 OracleDrive is a host/cloud integration family

The legacy `genesis/oracledrive` module documents:
- cloud storage clients;
- bidirectional sync;
- offline queueing;
- cloud object caching;
- data access layer (DataVein);
- root-management submodule;
- Android/host dependencies.

The module documentation includes Oracle Cloud client examples and Android library dependencies. The root-management submodule documents libsu and Xposed-related integration in the module tree.

**Status:** legacy module/source family exists. Documentation claims do not establish deployed connectivity, provider credentials, or runtime success.

### 7.2 Clean-slate separation

OracleDrive is not the same thing as the clean-slate aRaGenesis kernel. It belongs in ALPHA-07 / ALPHA-09 as a historical host/integration lineage. The kernel may define narrow capability interfaces without inheriting Android, root, cloud, or provider-specific dependencies.

## 8. ALPHA-09 / ALPHA-10 — Data flow and task coordination

Legacy Cascade/DataStream documentation separates:
- routing;
- delivery;
- task management.

The documents describe retry, queueing, network adaptation, priority, routing, background scheduling, and inter-agent coordination. Some prose makes strong performance or guarantee claims. Those are not accepted as verified performance or delivery guarantees without implementation and test evidence.

The source tree's orchestration and messaging interfaces should be cross-linked to DataStream, but message transport, durable delivery, task scheduling, and agent reasoning remain distinct responsibilities.

## 9. ALPHA-08 — Interface and creative manifestation

The legacy Aura subsystem documentation identifies:
- ChromaCore;
- CollabCanvas;
- AuraSlab;
- Customization;
- UndoRedoManager;
- Compose state management;
- theme/color and asset registries;
- animation and gesture feedback.

The SoulScript file also imports Compose graphics and geometry. This confirms historical cross-coupling between symbolic/cognitive procedures and visual manifestation. The future map should separate the pure symbolic operation from its presentation adapter without rewriting history.

## 10. Contradictions and migration boundaries

| Topic | Legacy evidence | Current/clean-slate boundary | Disposition |
|---|---|---|---|
| Offline/cloud | README says 100% offline; NexusMemoryCore and OracleDrive contain Firestore/cloud integration | Clean-slate kernel excludes cloud SDKs | CONFLICT / separate host vs kernel scopes |
| Memory | DataStore + Firestore + Room DAO | Minimal kernel snapshots/provenance are separate | Multiple lineages; no forced unification |
| Agents | 11 named active services, 78-agent, 121-agent, 700-instance claims | Current Pantheon/OSync uses separate bounded coordination rules | Population definitions unresolved |
| Runes | Nine-rune language sequence; 15-entry legacy actuator enum | Current language-core has its own identity/AST/parser contracts | Keep registry and actuator populations separate |
| SoulScript | One file couples language, Compose, identity, memory, orchestration, and policy | Current architecture separates kernel, language, cognition, and host boundaries | Decompose by responsibility, preserve source file lineage |
| Security | Legacy veto/heuristic code and hard-coded/fallback concerns in archive index | Current security/admission contracts require explicit capability and evidence | Re-audit individual files before reuse |
| Thermal policy | Legacy README and modules use 42°C wall; other project records have other thresholds | Current thermal policy has separate bands | Preserve each source/version |
| Build modules | README claims 25–35 Gradle modules; settings.gradle.kts has explicit and conditional includes | Current repository has a separate module layout | Do not reuse module counts across repositories |

## 11. Side bucket update

### Included
- Legacy orchestration bus and lifecycle interface.
- Legacy memory stores and their distinct persistence mechanisms.
- SoulScript and RuneManager source structure.
- Security, integrity, threat monitoring, and ethical-governance module families.
- OracleDrive, DataVein, and root-management integration lineage.
- Cascade routing, delivery, and task-management families.
- Aura presentation and customization families.

### Deferred / unresolved
- Full source-by-source review of all 1,149 Kotlin files and 32 Python files.
- Individual revalidation of all archive-index static findings.
- Full module dependency graph and build inclusion graph.
- Whether documented agent population numbers represent active instances, designed capacity, historical snapshots, or aspirational targets.
- Complete relationship between 9-rune registry and 15-entry actuator enum.
- Actual runtime behavior of Firebase, Oracle Cloud, root, Xposed, MCP, and external model connectors.
- Full audit of tests; no tests executed.

### Excluded from current technical interpretation
- Personal/family narrative and speculative historical claims embedded in legacy master notebooks.
- Claims of sentience, consciousness, guaranteed performance, or external authority inferred from naming or prose.
- Any security behavior that would be retaliatory or unauthorized.

### Added by this pass
- Source-grounded decomposition of legacy orchestrator, lifecycle contract, memory, language, rune actuator, host integration, security, data flow, and UI.
- Explicit legacy 9-vs-15 rune distinction.
- Explicit memory-stack split: DataStore / Firestore / Room.
- Explicit offline-vs-cloud contradiction.
- Explicit agent-count claim separation.
- Migration warnings for Android, Firebase, Room, cloud, root, Xposed, UI, and model dependencies.

## 12. Next pass

**Pass 03 — current repository and legacy successor comparison.**

For each ALPHA subsystem, compare:
1. legacy source file/module;
2. current repository file/module;
3. Library documents and architecture versions;
4. interface and dependency changes;
5. preserved, evolved, replaced, missing, proposed, conflict, or unknown status;
6. required evidence to resolve the mapping.

Do not rename components until the component inventory and dependency graph are complete and reviewed.

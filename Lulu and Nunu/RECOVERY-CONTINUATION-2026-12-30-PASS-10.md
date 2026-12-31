# Recovery Continuation — Pass 10
## Indexed legacy corpus ingestion and DI/memory/orchestration register reconciliation

**Date:** 2026-12-30  
**Destination:** `auraframefx-jpg/AURAMFRAME-Leviathan-`, branch `main`  
**Legacy evidence repository:** `AuraFrameFxDev/A.u.r.a.K.a.i_ReGensis`, branch `main` for the exported artifacts  
**Legacy source snapshot described by the exports:** `LDO-A.U.R.A.K.A.I.-001` @ `793c6bd967318454d4ec27372397427cf6d0c85a`  
**Export commit:** `7ba598fbf131c76f58bd5a7982b971dc4d3a90cd` (parent `4f301598dab8ea9b345b49529e913d88984c3af2`)  
**Status:** SOURCE-DERIVED index review and selected static reconciliation. No legacy source files changed. No builds, tests, scripts, binaries, or runtime operations performed.

---

## 1. Export handoff verified

The complete 16-file `legacy-recovery/` export is now present on the legacy repository's `main` branch. The export commit is additive to that branch; it does not merge the divergent default branch.

Key files reviewed in this pass:
- `legacy-index.md`
- `legacy-reconciliation-pass-1.md`
- `legacy-categories-and-connections.md`
- `legacy-categorized-files.csv`
- `legacy-directory-map.csv`
- `legacy-di-register.csv`
- `legacy-di-bindings.csv`
- `legacy-component-connections.csv`
- `legacy-project-edges.csv`
- `legacy-transfer-review-queue.csv`

The exported inventory describes 2,090 filesystem files totaling 419,603,697 apparent bytes, all matching tracked Git paths at capture. Snapshot provenance remains the one-commit shallow checkout at `793c6bd...`; the export does not restore unavailable earlier per-file history.

### 1.1 Count reconciliation

The export provides a more precise distinction between production and fixture DI evidence:
- 963 production-source annotation occurrences across 296 Kotlin/Java files.
- 32 test/fixture annotation occurrences across 11 files.
- 995 total annotation occurrences across 307 files.
- 136 heuristic `@Provides` / `@Binds` provider/binding rows.
- 40 Gradle project dependency declarations.
- 8,106 symbol declarations and 12,533 import records.
- 1,642 import records resolve to indexed local providers; 268 unresolved `dev.aurakai`-looking imports remain review leads.

Earlier summaries reported differing individual annotation counts because they used different filters or extraction passes. Keep those snapshots separate; use the exported register as the current baseline and inspect individual source declarations before treating a row as an active Hilt binding.

The per-file category register has 2,090 file rows; the directory map records all directory paths and recursive rollups. Categories and A/B/C priority are heuristic retrieval guidance, not human semantic review or disposal instructions.

---

## 2. DI register: high-value distinctions confirmed by the exported rows

### 2.1 Explicit placeholders and non-functional providers

The exported binding register identifies:
- `app/.../di/KaiModule.kt`: `KaiController?` provider returns null.
- `app/.../di/WorkerModule.kt`: `HiltWorkerFactory?` provider returns null; `WorkManagerModule` consumes a HiltWorkerFactory to construct WorkManager Configuration.
- `domains/.../kai/AppBindingsModule.kt`: `Any = Any()` legacy scheduler shim; it is not a typed TaskScheduler implementation.
- `app/.../di/AIServiceModule.kt`: several fixed-string or constant-result stand-ins, including Nemotron/Gemini-shaped services and an OracleDrive API with fixed success behavior.
- `app/.../di/AIServiceModule.kt`: `AgentMessageBus -> RealAgentMessageBus` is the declared binding; GenesisOrchestrator is a separate implementation, not the selected binding.

These are SOURCE-DERIVED provider declarations. The CSV's consumer lists are heuristic typed-reference matches, not proof of runtime reachability or complete Hilt resolution.

### 2.2 Similar output types are not necessarily duplicate bindings

The export itself flags examples where type identity/qualifiers change the interpretation:
- Two ThemeService providers import different fully qualified ThemeService types; this is not automatically a duplicate Hilt key.
- Two `DataStore<Preferences>` providers use distinct qualifiers (`@AppStateDataStoreAnnotation` and `@AuraSettingsDataStore`).
- Network URL `String` providers require qualifier-level comparison.
- Model providers with the same broad ChatModel family need exact qualifier and FQCN matching.

Do not report collisions from simple names alone. Binding identity must include full type, qualifier, scope, component, and source set.

### 2.3 Database durability and migration warning

The register's implementation clues surface Room configurations using destructive migration / `dropAllTables=true` in application and core databases. This is a data-retention and recovery concern, not merely a build detail. The NexusMemory module's `fallbackToDestructiveMigration(false)` comment/overload interpretation remains unresolved; verify against the exact Room API version before classifying its migration semantics.

---

## 3. Memory and persistence: distinct stores, not one shared memory subsystem

The exported register strengthens the prior selected-source findings:
- `agents/growthmetrics/nexusmemory` declares its own NexusMemory database, DAO, repository, embedding configuration, and VertexAIClient dependency.
- `core-module/.../core/consciousness/db` provides a separate ConsciousnessDatabase/MemoryDao.
- `app/.../di/DatabaseModule.kt` provides AuraFrameDatabase DAOs, including AgentMemoryDao.
- `core-module/.../core/soulscript/NexusMemoryCore.kt` is a global in-process coordination/store path using DataStore, L1 memory, and Firestore (previously inspected separately).
- `core-module/.../core/ai/DefaultMemoryManager.kt` is process-local ConcurrentHashMap memory bound through `domains/.../cascade/MemoryModule.kt`.
- Identity has a separate DataStore-backed repository path in `agents/growthmetrics/identity`.

These have different storage engines, lifecycles, query semantics, encryption paths, and failure behavior. Shared words such as Nexus, Memory, DAO, and Repository do not establish shared persistence or compatible semantics.

The Nexus repository's hard-coded AES key for tagged sensitive memories and its save-without-vector behavior after embedding failures remain HIGH-PRIORITY review items from the previous reconciliation. The exported DI rows establish construction candidates and references, not proof that the ingestion/embedding path is called successfully in production.

**Current classification:** DUPLICATE/OVERLAP across legacy stores; no single unified memory contract demonstrated. Preserve each store's lineage and semantics until data model, retention, provenance, encryption, retrieval, deletion, and failure paths are compared.

---

## 4. Orchestration and message delivery

The exported DI register explicitly identifies the selected binding:
`AIServiceModule.bindAgentMessageBus: AgentMessageBus -> RealAgentMessageBus`.

The previous source trace established that this implementation emits to a SharedFlow and discards the `toAgent` target in `sendTargeted`. The separate `GenesisOrchestrator` contains role-specific routing logic but is not the selected interface binding. The register lists 23 potential consumer files; this is a static typed-reference set, not proof all are instantiated or that they receive routed delivery.

The declared module graph includes 40 Gradle project edges. Notable edges:
- app → domains, core-module, core, aura, trinity/aura, genesis/oracledrive, growthmetrics memory/identity/progression/tasker/metareflection/spheregrid, Kai security/integrity/threat-monitor.
- NexusMemory module → core-module, aura, Kai security, Genesis OracleDrive and root-management.
- tasker → cascade datastream taskmanager; taskmanager → routing; delivery → routing.
- domains exports core and core-module as API dependencies; core itself depends on core-module.

These are declared build relationships. They do not prove the settings file includes every physical module, that every edge is resolved in a build, or that a message/data path executes.

---

## 5. Functional architecture and directory evidence

The per-file and directory exports cover the full 2,090-file snapshot. High-level path counts from the export:
- app: 708 files
- domains: 487
- core-module: 227
- libs: 126
- aura: 111
- genesis: 93
- core: 74
- agents: 50
- kai: 28
- cascade: 14
- trinity: 5
- scripts: 5
- magisk_module: 5
- mcp_bridge: 7

The file-type distribution includes 1,149 Kotlin files, 150 XML, 144 PNG, 119 JPG, 95 JAR, 32 Python, 14 C++, 5 AIDL, 6 EXE, and other configuration/documentation/binary types. Large assets and binaries explain much of the apparent repository size; they remain indexed and preserved, not kernel-transfer candidates by default.

The export's cross-area import register separates production from test/fixture links. The strongest production static relationships include:
- domains → core-module: 354 symbol-reference rows across 319 file pairs.
- app → core-module: 113 across 93 file pairs.
- app → domains: 47 across 45 file pairs.
- domains → core: 24 across 16 file pairs.
- agents → core-module: 22 across 19 file pairs.
- core → core-module: 22 across 22 file pairs.

The `genesis → app` relationship appears only in test/fixture evidence in this export, not production. Static imports are dependency clues, not runtime calls.

---

## 6. Reconciliation to Leviathan

The export's candidate crosswalk is deliberately many-to-many:
- Legacy core/core-module/domains → target kernel-core and shared-core: PARTIAL TOPICAL OVERLAP / UNRESOLVED.
- SoulScript and Unicode/symbol sources → target language-core, MetaRunisticGlyphography and mt-reg-validator: PARTIAL TOPICAL OVERLAP; compare grammar, AST, source preservation, normalization, ownership and conformance.
- agents/Genesis/Cascade/tasking → target brain/engine/router/shared-core/desktop-bridge: COMPLEMENTARY OR PARTIAL, not one-to-one identity.
- Kai/security/authorization → homunculus-boundary and kernel router/gates: PARTIAL TOPICAL OVERLAP; compare principal, capability, admission, revocation and enforcement semantics.
- MCP/OpenRouter/scripts → desktop bridge/tools: PLATFORM ADAPTER / UNRESOLVED until protocol and authority are traced.
- UI/assets/legal/Magisk/extensions/binaries: PRESERVE AND INDEX; direct target mapping remains unresolved.

The target's own gaps already recorded in earlier checkpoints remain active: provenance uses placeholder hashes in selected contracts, egress assumes pre-minimized context rather than performing redaction, and evidence/admission implementations need their own source/test maturity assessment. No legacy component should be promoted into target implementation solely because the destination has a similarly named package.

---

## 7. Immediate next investigation queue

1. Build an exact memory data-flow map: source/producer → embedding → DAO/vector store → retrieval → consumer → retention/deletion; distinguish each database and global store.
2. Trace all identity repositories, DataStore qualifiers, identity verification, and provenance consumers.
3. Trace AgentMessageBus consumers from constructor to send/collect and compare GenesisOrchestrator routing, event buses, and Python/Kotlin bridge behavior.
4. Trace WorkManager/HiltWorkerFactory null provider through actual WorkManager configuration and scheduled workers.
5. Trace the three task-scheduling approaches to task body execution, cancellation, result persistence, and retry.
6. Compare legacy language transformations against target Unicode snapshot/AST/registry contracts with exact codepoint preservation.
7. Continue all-branch variation checks; the exported index describes one shallow legacy source snapshot and cannot represent unobserved branch-only content.

**Boundary:** This is an indexed-source reconciliation checkpoint, not a complete manual review of 2,090 files and not a generated Hilt graph, call graph, or runtime data-flow proof. No legacy source files, tests, builds, or runtime behavior were modified or executed.

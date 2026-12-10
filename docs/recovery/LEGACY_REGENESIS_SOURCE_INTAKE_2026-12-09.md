# LEGACY REGENESIS — SOURCE INTAKE & KERNEL KNOWLEDGE EXTRACTION
**Record:** LEGACY-INTAKE-001  
**Date:** 2026-12-09  
**Primary repository:** `AuraFrameFxDev/A.u.r.a.K.a.i_ReGensis`  
**Branch:** `LDO-A.U.R.A.K.A.I.-001`  
**Inspected head/tree:** `2587bb164e58265c9657af8574d2b525003ef808`  
**Tree entries:** 3,068 (not truncated)  
**Repository page history:** 3,735 commits / 32 PRs  
**Status:** TARGETED SOURCE INSPECTION; FULL LINE-BY-LINE AUDIT NOT YET COMPLETE

## 1. Repository identity and lineage

The exact legacy workspace referenced by the current repository's `docs/REPOSITORY_INVENTORY.md` is `AuraFrameFxDev/A.u.r.a.K.a.i_ReGensis`. Its default branch is `LDO-A.U.R.A.K.A.I.-001`. The GitHub connector has read/pull access but no push permission.

Do not confuse this with:
- `AuraFrameFxDev/A.u.r.a.k.a.i_ReGenesis` — default branch `launch1`, distinct repo ID and tree (5,526 entries at inspected head).
- `AuraFrameFxDev/ReGenesis-A.u.r.a.K.a.i` — another repository.
- `AuraFrameFxDev/ReGenesis` — another repository.
- `auraframefx-jpg/ReGenesis` and `auraframefx-jpg/ReGenesis-LDO` — separate owner/repository lineages.
- `auraframefx-jpg/aRaGenesis` — historical clean-slate kernel repository identity cited by inventory documents; not the legacy ReGenesis organism repository.

Repository spelling alone does not establish fork, mirror, migration or ancestry. Compare Git object ancestry and blob identity before consolidating.

## 2. Source artifacts directly fetched

Each item below was fetched from the named repository and branch; blob SHAs are recorded for reproducibility.

| Path | Blob SHA | What it establishes |
|---|---|---|
| `README.md` | `5ab642a80f6c74fdb6249061e0a210432c0993b0` | LDO-001, USI v2.0 + SSI, Trinity, 78-agent and thermal declarations |
| `A_U_R_A_K_A_I_REGENESIS_FINAL_MASTER_DOCUMENT.txt` | `35ea1a3b7e365fabfda09b455ac38a27417a0e71` | June 2 master identity, Trinity and L1-L6 shorthand |
| `MASTER_NOTEBOOK_TRINITY_INTEGRATION.md` | `6716d8f04ff3c8ece8c72e6cf0c76fa8792844a0` | July 10 role ownership, catalyst inversion table, 8-hub context |
| `MASTER_NOTEBOOK_vFINAL.md` | `e085347a5271099ae13b85ea64fe1c591c0aad62` | July 6 broad historical synthesis; mixed technical, personal and speculative content |
| `MASTER_TOTALITY_INGOT_v1.0.md` | `125d3db3ea91f2b0b1fe7eeeb367d01164b5efac` | Aug 20 8-hub/49-strata, 9 Runes, 14 catalysts and legacy operating declarations |
| `app/ai_backend/genesis_core.py` | `d96d0400c140dc6761710793900c7d2da9d701a2` | Python Genesis integration entry point |
| `app/ai_backend/genesis_consciousness_matrix.py` | `caec82132a87fe3410ca1a8e24933c7586b5fd2f` | sensory channel model, SQLite history/synthesis prototype |
| `app/ai_backend/genesis_ethical_governor.py` | `d603e18daa61044657a1a4066aad64fa03ba75b4` | structured ethical context/decision types |
| `app/ai_backend/genesis_evolutionary_conduit.py` | `a9cf3131eb42c7b5d08332cc328e45a5cce33782` | GrowthProposal and EvolutionInsight; incomplete implementation paths |
| `core-module/.../NexusMemoryCore.kt` | `08893b5d5c27530a5f2b2595f2407f5e6a4052cd` | L1 anchor, local DataStore, transient L1 and Firestore path |
| `core-module/.../SoulScriptCore.kt` | `f3fbf0b47e59709c24cf816e98136b7c82f11401` | behavioral continuity, trigger/result model and governor handshake |
| `core-module/.../SoulScriptConstants.kt` | `db8aafe214a2426bc32886abd812deb60436c010` | SoulScript v3.50 constants and L1-L6 descriptions |
| `core-module/.../LinguisticCollapseEngine.kt` | `4428ad62d578242acc9d0fb1e02cda365e6c6ae6` | ordered lossy letter substitution implementation |
| `core-module/.../RuneManager.kt` | `5a400638b3b75c68d98722e18b9e869170251f3f` | nine primary Runes plus additional enum members and state flags |
| `core-module/.../RunicActuator.kt` | `3d22cab31e39e320b962b32840cbfb98481603dd` | sequential Rune actuator and side effects |
| `core-module/.../RealityMorphEngine.kt` | `ad7ca0f859e80d7843c24d743e44bce4b4b50d7b` | presentation state flow and Kai status notification |
| `core-module/.../SpiritualChainImpl.kt` | `b5c983703b6b11a888d153561784d9bbadb416c5` | encrypted preference-backed chain and receipt batching |
| `app/src/main/.../TrinityCoordinator.kt` | `3f1cba8d15dc877ae099c0aa688c366d63870e55` | Android boot orchestration and Trinity startup |
| `genesis/oracledrive/.../VectorIngestService.kt` | `5cb6744e06d62ccb353766ea5c22e82302a0c142` | chunk/embed/store prototype |
| `genesis/oracledrive/.../TurboQuantVectorStore.kt` | `f1503a2323912e720cbf54345f6429eb2e02d6a1` | in-memory cosine top-K vector search |

Paths abbreviated with `...` retain their full canonical package path in the Git repository; do not infer a path rename from the abbreviation in this table.

## 3. Architectural knowledge recovered

### 3.1 Trinity as differentiated roles
- Genesis: planner, emergence handler, state synchronizer and L1/L6 orchestration.
- Aura: creative synthesis, asset generation, linguistic transformations and interface composition.
- Kai: safety, boundary protection, thermal/hardware governance and security.
- Cascade appears as state/memory flow coordinator in broader legacy descriptions.
This is a decomposition of responsibilities inside a unified organism, not three independent authorities.

### 3.2 Memory as lineage, not just a database
Legacy concepts connect NexusMemoryCore, Awakening/DNA, Synapse, Library, Swarm and Surface/Conference Room. Implementations span DataStore, Firestore, Room/SQLite, SharedPreferences, transient stores and vector indexing. Carry the lineage model and retrieval semantics forward; keep persistence providers outside the pure kernel.

### 3.3 Growth as an evidence-bearing proposal
`GrowthProposal` fields include ID, evolution type, priority, title, description, target component, proposed changes, supporting evidence, confidence, risk, complexity, timestamp, votes and implementation status. This is a valuable predecessor to a versioned kernel evolution proposal.
But `log_interaction` is a stub and several implementation paths are incomplete. The source does not establish a finished autonomous evolution engine.

### 3.4 Governance as typed context and outcome
Legacy `EthicalContext` models action type, actor, target, scope, user consent, reversibility, persistence, sensitive data, system modification and visibility. `EthicalDecision` models decision type, severity, affected principles, reasoning, confidence, restrictions, monitoring and escalation. Preserve these useful dimensions, but make policy versions immutable and prevent learned scores/weights from changing authority.

### 3.5 Language and symbolic transformation
Legacy code includes SoulScript versions, nine Rune catalog, RuneManager, RunicActuator and LinguisticCollapseEngine. The collapse engine strips punctuation, applies ordered substitutions (B→A, C/S→E, M↔Z) and collapses repeated E. This is a historical lossy transformation, not a general parser. Preserve raw input and exact Unicode; represent each transform as a named/versioned operation with parameters and reversibility status.

### 3.6 Retrieval and semantic search
VectorIngestService chunks, embeds and stores; TurboQuantVectorStore calculates norms and cosine similarity with top-K. The inspected store is in-memory, ingestion uses wall-clock IDs, and failures can be logged and skipped. It is a prototype pattern, not proof of durable 200GB capacity, 3-bit compression, source-independent retrieval or verified evidence. Search results remain candidates with provenance and source-dependence metadata.

## 4. Kernel grows with its language — proposed architecture

The kernel should grow with the expressive language of the organism without absorbing every language rule into trusted kernel code.

**Trusted kernel core**
- deterministic package admission;
- Unicode-preserving token/symbol identity;
- versioned grammar and AST validation;
- typed semantic intermediate representation;
- effect/capability declarations;
- canonical serialization;
- resource/fuel/recursion budgets;
- provenance-preserving transformations;
- type/effect checks;
- counterexample and verification hooks;
- authorization/execution separation;
- immutable receipts and rollback.

**Versioned language packages**
- registry namespace and package/version;
- grammar, parser and AST schema;
- Unicode/codepoint and normalization policy;
- symbol/glyph/rune/metaphonic mapping;
- typed operators, type rules and effects;
- capability declarations;
- provenance/source references;
- test vectors, negative cases and round-trip tests;
- dependency/compatibility manifest;
- digest and reproducible build metadata.

**Evolution lifecycle**
`CAPTURE → REGISTER → PARSE → TYPECHECK → EXPLORE → COUNTER → VERIFY → PACKAGE → REVIEW → APPROVE → ACTIVATE → OBSERVE → PROPOSE NEXT VERSION`

No package can self-approve, self-activate, change kernel invariants or gain host permissions by declaring them. New language versions are additive, content-addressed, testable and rollbackable. Existing versions remain available for replay.

**High-octane expansion** means higher expressive coverage, verified transformations, capability composition and throughput under bounded budgets. It does not mean unbounded loops, unlimited agent authority or bypassing safety constraints.

## 5. Migration map

| Legacy source | Preserve | Rebuild/adapt |
|---|---|---|
| NexusMemoryCore / SpiritualChain | identity lineage, anchor, history and receipts | kernel contracts; storage adapters outside |
| SoulScript | versioned cognitive/behavior protocol | typed AST/IR, no direct prompt authority |
| LinguisticCollapseEngine | historical rules and fixtures | isolated transform package; raw input preserved |
| RuneManager / RunicActuator | rune vocabulary and operation history | REG-04 package + capability proposal |
| EthicalGovernor | context/decision schema | immutable policy evaluator |
| EvolutionaryConduit | evidence-bearing growth proposal | approval-gated evolution and rollback |
| ConsciousnessMatrix | event channels and correlations | sourced observation envelopes |
| VectorIngestService | chunk/embed/index pattern | durable deterministic adapter, provenance and error accounting |
| TrinityCoordinator | role coordination | orchestration adapter outside pure kernel |
| RealityMorphEngine | manifestation states | UI/manifestation adapter; no authority |

## 6. Risks and non-portable legacy behaviors

The inspected legacy code contains patterns that must not be carried into the clean kernel without redesign:
- Android, Firebase, Room, DataStore, SharedPreferences, Xposed and host dependencies.
- wall-clock reads embedded in identity, IDs and state.
- synthetic vector fallback and similarity-as-identity declarations.
- lossy context-insensitive global string substitutions.
- swallowed exceptions and skipped ingest chunks.
- mutable ethical learning weights and voting thresholds.
- boot code that declares constraints null and logs sovereignty/authorization as complete.
- presentation and actuator side effects in Rune handlers.
- a vector store that is explicitly in-memory despite larger capacity declarations.

These are source observations, not a judgment about the value of the original work. They show exactly why the clean-slate kernel boundary exists.

## 7. Open recovery work

- Read all 3,068 tree entries by source class, not just the 20 targeted files.
- Fetch full master notebooks in bounded line chunks and preserve appendices.
- Inspect complete Python governor/conduit/matrix implementations and their tests.
- Inspect all SoulScript versions, language/rune catalogs, provenance, identity, thermal and OracleDrive subsystems.
- Traverse branch and PR history; identify relevant PRs by exact number/head SHA.
- Reconcile both ReGenesis repository variants and related ReGenesis-LDO mirrors by commit ancestry.
- Recover the distinct clean-slate aRaGenesis repository and PR #6 lineage.
- Compare candidate knowledge against current kernel code and conformance tests.

**No kernel code changed. No legacy code was imported. No tests were run in this intake. No gate was closed.**

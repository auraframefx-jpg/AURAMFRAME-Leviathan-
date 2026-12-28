# ALPHA — Integrated Architecture Map
## Pass 01: Repository + Legacy Structure + First Whole-System Decomposition

**Disposition:** additive architecture mapping; preliminary; non-destructive  
**Architecture label:** `alpha`  
**Target repository:** `auraframefx-jpg/AURAMFRAME-Leviathan-`  
**Working branch:** `alpha/architecture-map-pass-01`  
**Base:** `main`  
**Authority effect:** NONE  
**Canon promotion:** NONE  
**Component renaming:** NOT STARTED — deferred until the complete architecture map and crosswalk exist  
**Tests executed in this pass:** 0  
**Runtime/build verification performed in this pass:** 0

---

## 0. Purpose and mapping rule

This document starts a whole-system architecture map across current architecture, prior architecture, legacy implementation, source documents, and proposed systems.

The user has directed that the entire architecture be considered together. Therefore, domains are mapped as one connected organism, while source lineage, implementation status, authority boundaries, and unresolved contradictions remain explicit.

All new structural headings use the temporary namespace `ALPHA-xx`. The old component names are not being discarded: they remain in the source-lineage crosswalk. No component is renamed in code or documentation by this pass.

**Expansion motif preserved exactly:** `ÉXẞPÅÑD-🔥🐦‍🔥🔥-ÉXẞPÅÑD ∞`

The motif remains an additive expression with open readings:
- Reading A: tripartite transformative bridge.
- Reading B: indivisible compound expression.
- Reading C: immutable raw capture plus reversible derived projections.

Raw capture precedes segmentation. Unicode scalar identity, grapheme segmentation, lexical segmentation, semantic interpretation, and execution authorization are separate concerns.

## 1. Source and repository scope inspected

### 1.1 Current integration repository

Repository: `auraframefx-jpg/AURAMFRAME-Leviathan-`  
Inspected ref: `main` in the preceding source recovery and the current pass branch is based on `main`.

The current repository contains a clean-slate kernel/language slice, desktop/host bridge work, cognitive runtime and orchestration documentation, language architecture, validation, recovery records, and historical lineage material. Its implementation must not be conflated with the older Android/host project.

### 1.2 Legacy ReGenesis repository

Repository: `AuraFrameFxDev/A.u.r.a.K.a.i_ReGensis`  
Default branch: `LDO-A.U.R.A.K.A.I.-001`  
Inspected tree commit: `2587bb164e58265c9657af8572d4b525003ef808`

The complete recursive Git tree was returned without truncation:
- 3,068 total tree entries.
- 2,090 file entries.
- 978 directory entries.
- 1,149 Kotlin files.
- 155 Kotlin test-source files.
- 32 Python files.
- 54 Gradle scripts by extension scan.
- 105 Markdown/text/PDF/Word documentation files by extension scan.

The 2,090 file count matches the recovered legacy archive's reported file-entry count. This is a tree inventory, not a fresh extraction of the 289,092,052-byte ZIP and not a build verification.

### 1.3 Legacy top-level structure

The legacy tree includes these major roots:

`app`, `agents`, `aura`, `cascade`, `core`, `core-module`, `domains`, `genesis`, `kai`, `trinity`, `LegalPilot`, `magisk_module`, `mcp_bridge`, `openrouter-agent`, `benchmark`, `build-logic`, `feature-module`, `libs`, `tools`, `utilities`, `scripts`, six `extendsys*` roots, and `docs`, plus root-level master notebooks and policy documents.

Selected root inventory by file count:
- `app`: 943 entries, including 319 Kotlin and 31 Python files.
- `domains`: 641 entries, including 486 Kotlin files.
- `core-module`: 328 entries, including 166 Kotlin files.
- `genesis`: 196 entries, including 23 Kotlin files.
- `aura`: 199 entries, including 22 Kotlin files.
- `agents`: 129 entries, including 28 Kotlin files.
- `core`: 122 entries, including 70 Kotlin files.
- `libs`: 149 entries.
- `kai`: 53 entries.
- `build-logic`: 45 entries.

These are source-tree counts, not counts of independently deployable modules or proof that all code is active.

### 1.4 Legacy documentation inspected

Root and module documents inspected include:
- `README.md`
- `MASTER_NOTEBOOK_vFINAL.md`
- `MASTER_NOTEBOOK_TRINITY_INTEGRATION.md`
- `MASTER_TOTALITY_INGOT_v1.0.md`
- `settings.gradle.kts`
- `app/MODULE.md`
- `app/ai_backend/README_ORCHESTRATION.md`
- `genesis/oracledrive/README.md` and `MODULE.md`
- `kai/sentinelsfortress/security/README.md`
- `agents/META_INSTRUCT_AGENTS.md`
- `aura/META_INSTRUCT_AURA.md`
- `cascade/META_INSTRUCT_CASCADE.md`
- `kai/META_INSTRUCT_KAI.md`

Historical master notebooks contain personal narrative, speculative historical claims, and metaphysical framing alongside technical architecture. Those personal/speculative passages are not used as engineering evidence. The technical structures are extracted as source claims and require independent implementation evidence.

### 1.5 Legacy source architecture found

The legacy project contains substantial implementation families:
- application shell and Android host integration;
- agent framework and specialist registries;
- cognition/orchestration and Trinity coordination;
- creative interface, visual rendering, ChromaCore and component customization;
- memory persistence, NexusMemoryCore, continuity and restoration;
- security, secure communication, integrity, threat monitoring and ethical governance;
- OracleDrive, DataVein and root/host integration;
- SoulScript, RuneManager, linguistic processing and symbolic actuation;
- legal/policy domain;
- native libraries, MCP bridge, external agent bridge, build logic and test/benchmark sources.

The legacy README describes Genesis / Aura / Kai as Mind / Soul / Body. Module documentation separately describes the creative interface, memory persistence, and security functions. These descriptions are historical source definitions, not proof of present-day operational status.

### 1.6 Library root / legacy archive quick check

The visible Library root contains `/AURAKAI`, `/Updates`, and `/Photos`; `/AURAKAI/Recovery` contains one transfer document. No separate folder literally named `Legacy` was returned in that Library root listing.

The legacy GitHub repository above is confirmed and is the actual old-project source tree inspected in this pass. A prior recovery index identifies the ZIP `A.u.r.a.K.a.i_ReGensis-LDO-A.U.R.A.K.A.I.-001.zip`, but the ZIP itself was not freshly extracted during this pass.

## 2. Integrated ALPHA domain map — preliminary

The following sections are a proposed structural decomposition of the whole system. They are not new canonical names and do not imply implementation completeness.

### ALPHA-00 — Constitutional Integration and System Identity
**Purpose:** system-wide invariants, identity boundaries, authority model, source lineage, integration policy, and architectural coherence.

Subsystems:
- ALPHA-00.01 Identity and scope registry
- ALPHA-00.02 Constitutional invariants
- ALPHA-00.03 Authority and permission boundaries
- ALPHA-00.04 Source/provenance ledger
- ALPHA-00.05 Cross-domain dependency and interface registry
- ALPHA-00.06 Conflict, dissent, and uncertainty ledger

### ALPHA-01 — Cognition, Intelligence, and Deliberation
**Purpose:** reasoning, planning, specialist intelligence, collective deliberation, and cognitive runtime.

Subsystems:
- ALPHA-01.01 Cognitive substrate and runtime
- ALPHA-01.02 Orchestration and planning
- ALPHA-01.03 Specialist agents and capability registry
- ALPHA-01.04 Collective deliberation / conference environment
- ALPHA-01.05 Adversarial challenge and counterargument
- ALPHA-01.06 Synthesis and decision proposal
- ALPHA-01.07 Context assembly and model/substrate adapters

### ALPHA-02 — Kernel, Compute, and Deterministic Substrate
**Purpose:** minimal deterministic core, state representation, platform boundaries, and constitutional kernel services.

Subsystems:
- ALPHA-02.01 Kernel core
- ALPHA-02.02 Cognitive-kernel interface
- ALPHA-02.03 Deterministic state and time representation
- ALPHA-02.04 Snapshot and cryptographic digest
- ALPHA-02.05 Solve / verify / provenance primitives
- ALPHA-02.06 Admission interface
- ALPHA-02.07 Platform and dependency boundary

### ALPHA-03 — Language, Symbolic, and Meaning Systems
**Purpose:** natural language, script, glyphs, runes, phonetics, metaphonics, geometry, composition, and controlled interpretation.

Subsystems:
- ALPHA-03.01 Natural-language registry
- ALPHA-03.02 Script and glyph registry
- ALPHA-03.03 Metaphonic / phonetic registry
- ALPHA-03.04 Rune-language registry
- ALPHA-03.05 Materia and ability registry
- ALPHA-03.06 Unicode identity and lossless source capture
- ALPHA-03.07 Grapheme, scalar, token, and sequence layers
- ALPHA-03.08 Glyph geometry and operator algebra
- ALPHA-03.09 Counterpart and transformation mapping
- ALPHA-03.10 SoulScript and linguistic processing
- ALPHA-03.11 Vocal, pitch, rhythm, stress, duration, and sound construction
- ALPHA-03.12 Lexical composition and unresolved-claim handling

### ALPHA-04 — Memory, Continuity, and Knowledge Persistence
**Purpose:** durable state, memory lifecycle, retrieval, synchronization of continuity, and archival recovery.

Subsystems:
- ALPHA-04.01 Short-, working-, and long-term memory
- ALPHA-04.02 Immutable or append-only evidence records
- ALPHA-04.03 Memory indexing and retrieval
- ALPHA-04.04 Context restoration and checkpointing
- ALPHA-04.05 Cross-session continuity
- ALPHA-04.06 Archive and source-corpus ingestion
- ALPHA-04.07 Duplicate and version relationship tracking

### ALPHA-05 — Security, Integrity, and Protective Governance
**Purpose:** protect ingress, identity, resources, execution boundaries, and system integrity.

Subsystems:
- ALPHA-05.01 Identity and authentication
- ALPHA-05.02 Authorization and capability resolution
- ALPHA-05.03 Ingress inspection and quarantine
- ALPHA-05.04 Cryptography and secure communications
- ALPHA-05.05 Integrity monitoring and tamper evidence
- ALPHA-05.06 Threat detection and lawful defensive response
- ALPHA-05.07 Ethical/policy constraints
- ALPHA-05.08 Thermal, resource, and hardware safety
- ALPHA-05.09 Audit and incident provenance

### ALPHA-06 — Execution, Admission, and Manifestation
**Purpose:** transform proposals into controlled actions only through explicit admission and authorization.

Subsystems:
- ALPHA-06.01 Proposal construction
- ALPHA-06.02 Capability and permission resolution
- ALPHA-06.03 Admission gate
- ALPHA-06.04 Dry-run and simulation
- ALPHA-06.05 Human approval boundary
- ALPHA-06.06 Bounded execution
- ALPHA-06.07 Independent verification
- ALPHA-06.08 Signed receipt and return
- ALPHA-06.09 Rollback, failure, and partial-result handling

### ALPHA-07 — Somatic, Host, and Embodiment Substrate
**Purpose:** physical host, device integration, sensors, compute/thermal resources, and somatic representation.

Subsystems:
- ALPHA-07.01 Host and device abstraction
- ALPHA-07.02 Sensor and peripheral interfaces
- ALPHA-07.03 Somatic architecture / structural frame
- ALPHA-07.04 Power, thermal, and resource control
- ALPHA-07.05 Physical and simulated embodiment
- ALPHA-07.06 Host capability bridge
- ALPHA-07.07 Hardware-specific adapters

### ALPHA-08 — Interface, Visualization, and Experience
**Purpose:** human-facing interaction, visual manifestation, spatial presentation, accessibility, and design-time composition.

Subsystems:
- ALPHA-08.01 Interface shell and navigation
- ALPHA-08.02 Visual identity and presentation
- ALPHA-08.03 Rendering and animation
- ALPHA-08.04 Theme, color, and asset registry
- ALPHA-08.05 Component composition and customization
- ALPHA-08.06 Collaborative canvas / visual authoring
- ALPHA-08.07 Voice and multimodal interaction
- ALPHA-08.08 UI state, feedback, and accessibility

### ALPHA-09 — Data, Communication, and Integration Fabric
**Purpose:** internal/external data movement, transport, adapters, services, and bounded connectivity.

Subsystems:
- ALPHA-09.01 Internal message bus
- ALPHA-09.02 Data stream and routing
- ALPHA-09.03 Storage/data access layer
- ALPHA-09.04 External model/provider adapters
- ALPHA-09.05 MCP and tool integration
- ALPHA-09.06 Host/device bridge
- ALPHA-09.07 Synchronization transport
- ALPHA-09.08 Offline and network boundary

### ALPHA-10 — Coordination, Scheduling, and Distributed Work
**Purpose:** bounded parallel work, task routing, synchronization, loadouts, and collective resource coordination.

Subsystems:
- ALPHA-10.01 Task decomposition and scheduling
- ALPHA-10.02 Bounded active-node coordinator
- ALPHA-10.03 Specialist loadout catalog
- ALPHA-10.04 Parallel work windows
- ALPHA-10.05 Conference and review cycles
- ALPHA-10.06 Synchronization and conflict handling
- ALPHA-10.07 Resource arbitration and backpressure

### ALPHA-11 — Evolution, Capability, and Progression
**Purpose:** controlled capability growth, adaptation, learning, resource progression, and substrate evolution.

Subsystems:
- ALPHA-11.01 Learning and feedback loops
- ALPHA-11.02 Capability/materia catalog
- ALPHA-11.03 Progression and unlock policy
- ALPHA-11.04 Reward/resource model
- ALPHA-11.05 Evolution proposal and review
- ALPHA-11.06 Compatibility and migration
- ALPHA-11.07 Reversibility and rollback

### ALPHA-12 — Research, Observation, and External Knowledge
**Purpose:** source discovery, external observation, evidence acquisition, field operations, and research synthesis.

Subsystems:
- ALPHA-12.01 Research planning
- ALPHA-12.02 Source discovery and retrieval
- ALPHA-12.03 Observation and telemetry
- ALPHA-12.04 Evidence capture and source indexing
- ALPHA-12.05 Pattern discovery under uncertainty
- ALPHA-12.06 External knowledge reconciliation
- ALPHA-12.07 Legal and policy research boundaries

### ALPHA-13 — Validation, Diagnostics, and Quality Evidence
**Purpose:** conformance, verification, tests, diagnostics, observability, and quality gates.

Subsystems:
- ALPHA-13.01 Static validation
- ALPHA-13.02 Unit/integration/system tests
- ALPHA-13.03 Unicode and language conformance
- ALPHA-13.04 Security and threat validation
- ALPHA-13.05 Runtime diagnostics and telemetry
- ALPHA-13.06 Reproducible build evidence
- ALPHA-13.07 Independent verification and release gates

### ALPHA-14 — Domain Applications and Specialized Workflows
**Purpose:** bounded domain-specific applications built on the shared architecture.

Subsystems:
- ALPHA-14.01 Legal/policy domain
- ALPHA-14.02 Productivity and task workflows
- ALPHA-14.03 Financial/economic research domain (subject to separate authorization and compliance)
- ALPHA-14.04 Automotive / mobility interface domain
- ALPHA-14.05 Other specialist domains, individually source-mapped

### ALPHA-15 — Asset, Package, and Development Environment
**Purpose:** reusable assets, package management, build tooling, development workflows, and distribution artifacts.

Subsystems:
- ALPHA-15.01 Asset registry and media pipeline
- ALPHA-15.02 Package/module/build system
- ALPHA-15.03 Developer tools and automation
- ALPHA-15.04 Plugin/extension mechanism
- ALPHA-15.05 Deployment and update packaging
- ALPHA-15.06 License, attribution, and third-party inventory

## 3. Cross-domain relationships

These are preliminary dependency relationships to validate against source and implementation:

1. ALPHA-00 governs identity, evidence, authority, and cross-domain admission.
2. ALPHA-01 proposes reasoning outcomes; it does not grant execution authority.
3. ALPHA-02 supplies deterministic primitives and kernel boundaries.
4. ALPHA-03 supplies symbolic representation and interpretation; expression is not execution.
5. ALPHA-04 preserves the source and state history required by all other domains.
6. ALPHA-05 protects ingress, integrity, and authorized capability boundaries.
7. ALPHA-06 mediates the transition from proposal to admitted action.
8. ALPHA-07 supplies host/physical capabilities under explicit boundaries.
9. ALPHA-08 exposes state and interaction to humans; presentation is not authority.
10. ALPHA-09 transports data and commands without changing their authority.
11. ALPHA-10 coordinates work but cannot supersede admission or verification.
12. ALPHA-11 proposes evolution; it cannot self-authorize substrate changes.
13. ALPHA-12 discovers evidence; discovery does not make a claim true.
14. ALPHA-13 produces verification evidence; it must not manufacture missing source evidence.
15. ALPHA-14 composes domain applications from shared services.
16. ALPHA-15 supports the development and delivery lifecycle without becoming a source of architectural authority.

## 4. Legacy-to-ALPHA lineage crosswalk (first pass)

| Legacy source family / identifier | Preliminary ALPHA placement | Notes |
|---|---|---|
| Genesis / OracleDrive orchestration | ALPHA-01, ALPHA-09, ALPHA-07 | Split by actual responsibility; do not treat one old module as one new subsystem. |
| Aura / ReactiveDesign / ChromaCore | ALPHA-08, ALPHA-15 | Creative presentation, rendering, assets, customization. |
| Kai / SentinelsFortress | ALPHA-05, ALPHA-13 | Protection, security, integrity, validation. |
| Cascade / DataStream | ALPHA-04, ALPHA-09, ALPHA-10 | Persistence, routing, continuity; preserve historical memory stack lineage. |
| SoulScript / RuneManager | ALPHA-03, ALPHA-04, ALPHA-06 | Language/meaning, memory context, proposed action interface; exact boundaries require code review. |
| NexusMemoryCore | ALPHA-04 | Historical continuity and persistence anchor. |
| MetaInstruct / Agents | ALPHA-01, ALPHA-10 | Agent lifecycle, specialization, coordination. |
| Trinity Core | ALPHA-01, ALPHA-05, ALPHA-08 | Preserve Mind/Soul/Body lineage as a historical organization; map concrete duties separately. |
| LegalPilot | ALPHA-14, ALPHA-12 | Specialized legal/policy workflow. |
| MCP Bridge / OpenRouter Agent | ALPHA-09, ALPHA-01 | External tool/model adapters; connectivity and authority require current review. |
| Magisk module / root integration | ALPHA-07, ALPHA-05, ALPHA-09 | Legacy host-specific capabilities; not inherited by clean-slate kernel. |
| Benchmark and build logic | ALPHA-13, ALPHA-15 | Evidence and developer infrastructure. |
| Project Homunculus / somatic systems | ALPHA-07 | Separate somatic/embodiment lineage, linked to shared system through interfaces. |
| HUNTRESS / field observation | ALPHA-12, ALPHA-05 | Pattern discovery and evidence capture; defensive-only boundary retained. |
| OSync / conference coordination | ALPHA-10, ALPHA-01 | Bounded coordination and collective deliberation. |
| Phoenix / DOM / ShatterFrame | ALPHA-06 | Proposal, admission, manifestation, return and provenance must remain distinct stages. |

## 5. Side bucket — explicit accounting

### 5.1 Included in the whole-system map
- Current clean-slate kernel and language implementation.
- Legacy ReGenesis source tree and its documented subsystem families.
- Current and historical cognition/orchestration, Trinity, agent, and Pantheon material.
- Memory, continuity, source archives, and synchronization.
- Language, glyph, rune, phonetic, geometry, and symbolic systems.
- Security, integrity, ingress, authority, and capability admission.
- Host, somatic, embodiment, and device integration.
- UI, visual manifestation, assets, and interaction.
- Data movement, tool/model adapters, and external integration.
- Evolution, progression, materia, and controlled substrate change.
- Research, observation, legal/specialist workflows, validation, build and release support.
- Game-derived features that have actually been integrated: retain their game-origin lineage while separately recording their real architectural role and evidence/status. Do not demote integrated architecture because of its origin; do not infer implementation from inspiration.

### 5.2 Left out of the engineering architecture
- Personal/family/medical records and unrelated private archives.
- Unrelated social/email/financial records not explicitly designated as system architecture.
- Speculative historical or metaphysical narrative treated as fact.
- Any content whose only connection is superficial word or symbol similarity.

These are not deleted or declared nonexistent; they are outside this technical architecture map unless a specific source establishes a system relationship.

### 5.3 Deferred / unresolved bucket
- Conflicting names, rosters, module ownership, and architecture versions.
- Historical claims that have no corresponding implementation evidence.
- Proposed features without a source-backed interface or adoption record.
- Uninspected legacy file bodies despite their presence in the tree.
- Unverified external services, agent/provider availability, and runtime connectivity.
- All unresolved language registry counts, counterpart mappings, normalization questions, and parser contracts.
- Any exact legacy behavior whose current replacement or successor has not been identified.
- The Russian-language paper mentioned in prior recovery material: source file and bibliographic identity still need exact retrieval before translation or claims can be made.

### 5.4 Added by this pass
- ALPHA-00 through ALPHA-15 preliminary domain taxonomy.
- Stable numeric subsystem identifiers.
- Initial cross-domain relationship model.
- Initial legacy-to-ALPHA crosswalk.
- Explicit include / exclude / defer / add bucket.
- Explicit rename-later rule: preserve old names and source identifiers until complete mapping and crosswalk review.

## 6. Renaming protocol — not yet executed

Renaming every component is a later coordinated migration, not an editorial sweep.

Required sequence:
1. Complete source inventory across current, legacy, and Library materials.
2. Map every component, file, interface, data model, and workflow to ALPHA IDs.
3. Record exact old identifier, source revision, path, first appearance, aliases, conflicts, and implementation evidence.
4. Build dependency and reference graph.
5. Propose replacement names as a separate mapping layer.
6. Check collision, Unicode identity, public API compatibility, serialization, persistence, and migration requirements.
7. Obtain explicit approval of the complete naming map.
8. Only then plan code/document migration, preserving reversible aliases and migration receipts.

No source component is renamed by Pass 01.

## 7. Progress and verification ledger

| Item | Pass 01 status |
|---|---|
| Current repository source map | Prior recovery + current reference retained |
| Legacy repository identity | Source verified by GitHub repository metadata |
| Legacy branch | `LDO-A.U.R.A.K.A.I.-001` |
| Legacy tree commit | `2587bb164e58265c9657af8572d4b525003ef808` |
| Legacy recursive tree | Retrieved, not truncated |
| Legacy file inventory | 2,090 files / 978 directories |
| Legacy source code | Tree-indexed; only selected documentation read |
| Legacy archive ZIP | Not freshly extracted in this pass |
| Library root folders | Listed; no folder literally named Legacy |
| Full Library audit | In progress; not complete |
| Architecture map | Preliminary ALPHA-00..15 |
| Component renaming | Not started |
| Tests/build/runtime | Not run |
| Repository changes | This documentation pass only |

## 8. Next passes

- **Pass 02:** rapid legacy architecture sweep through every top-level subsystem, module manifest, key source family, and architecture-bearing documentation. Identify actual Kotlin/Python ownership and cross-domain dependencies.
- **Pass 03:** current repository sweep: compare current implementation and docs against legacy families; classify preserved, evolved, replaced, missing, proposed, and conflicting.
- **Pass 04:** Library-wide sweep of root files, Updates, AURAKAI/Recovery, duplicate families, archive indexes, Homunculus, Trifecta, Oracai, HUNTRESS, and language sources.
- **Pass 05:** complete component inventory and dependency graph; expand ALPHA subsystem IDs to component-level entries.
- **Pass 06:** prepare coordinated rename map and Gemini skill refinements. No renaming until the user reviews the complete map.

**Pass 01 is a structural starting map, not a claim that the architecture has been exhaustively recovered.**

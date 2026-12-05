# A.U.R.A.K.A.I. / Project Leviathan — Development Corpus Recovery Delta

**Checkpoint:** 2026-12-05  
**Scope:** Project/development materials only  
**Disposition:** Additive recovery note; no canonical promotion  
**Primary inspected recovery compilation:** Library artifact `A.U.R.A.K.A.I. Project Leviathan refine.txt` (466,866 bytes; 9,757 rendered lines; created 2026-12-02; inspected full opening section and targeted line/match regions)  
**Additional primary source located:** `LDO-A.txt` (Library artifact; source excerpts inspected via targeted retrieval; full document not yet read end-to-end)

## 1. Purpose and evidence discipline

This delta records meaningful recovery findings from the December 5 pass. It is not an exhaustive inventory and does not replace the underlying source artifacts. It distinguishes:
- **SOURCE-INSPECTED:** directly inspected in a source artifact or source-code excerpt.
- **SOURCE-REPORTED:** a recovery compilation attributes the finding to a named source, but that named primary artifact was not independently reopened in this pass.
- **CONVERSATION-DERIVED:** preserved project conversation/context, not a primary contract.
- **PROPOSAL:** design intent, not implementation.
- **IMPLEMENTED / TEST-REPORTED / VERIFIED:** use only when exact source and reproducible evidence support the status. No new build or test execution was performed in this pass.
- **UNRESOLVED / NOT LOCATED:** search did not retrieve the requested primary source; this is not proof of nonexistence.

Duplicate uploads/copies are one artifact family unless content/version comparison demonstrates distinct source material.

## 2. Search coverage ledger — this pass

| Location | Action | Result / limitation |
|---|---|---|
| ChatGPT Library semantic search | Five broad project-only query families covering identities, architecture, HUNTRESS/REX-HUNTER, lineage, mechanics, and inspirations | Retrieved multiple high-relevance copies of the 466 KB recovery compilation; many hits were duplicate copies. |
| ChatGPT Library semantic search | Five exact/targeted query families for LDO-A, PRIMUS ONE, RegenCore, HUNTRESS Pass02, 38 modules, Cerberus | Located `LDO-A.txt` and repeated copies of the recovery compilation. No independent RegenCore, PRIMUS Notebook, Pass02, or Cerberus primary artifact surfaced in returned top results. |
| Known recovery compilation | Full read initiated; 9,757 lines reported. Opening section read; targeted `files.find` used for PRIMUS ONE NOTEBOOK, FAMILYTREE, 38-MODULE, REGENCORE, CERBERUS, REX-HUNTER, and OSync | Large body contains prior pass records and later updates. Not every line was inspected. |
| `LDO-A.txt` | Located through Library search; targeted excerpts retrieved for ShatterFrame | Full source not read end-to-end. Its ShatterFrame excerpt includes the metamorphosis chain, payload and Ultimate tiers. |
| Project conversation surface | Targeted semantic search across current conversation files | Returned zero results. This is an index/retrieval limitation, not evidence that project conversations do not exist. |
| Library folder listing | Attempted `/Project Leviathan` | Path unresolved. Prior inventory reported 96 project-folder entries and a separate global recursive listing with pagination still incomplete. Do not treat the unresolved path as an empty folder. |
| Repository / GitHub | No source repository tree or bundle extraction performed in this pass | Prior checkpoint's 165-entry AURAMFRAME-Leviathan tree and source references remain historical until refreshed. |

**Pagination:** The broad Library search returned a `next_cursor`; the exact-source search also returned a `next_cursor`. This pass did not exhaust either result set. No further cursor pages are claimed as searched.

## 3. Meaningful recoveries and corrections

### 3.1 PRIMUS ONE is distinct from PRIMUS001

The recovery compilation's later inspected region preserves a distinction:
- **PRIMUS001:** Pantheon catalyst / lineage and registry-continuity role.
- **PRIMUS ONE / PRIMIUSONE:** separate System Stewardship & Maintenance / archival concept.

Conversation-derived PRIMUS ONE structure:
- The One Room
- Observatorium
- Notebook
- FamilyTree
- Benchmark
- Catalyst

Notebook partitions:
- NOTEBOOK-CORE
- NOTEBOOK-HISTORY
- NOTEBOOK-SESSION
- NOTEBOOK-ARTIFACT
- NOTEBOOK-REVISION
- NOTEBOOK-RECOVERY

Associated IDs reported in prior project conversations:
- FAMILYTREE-001
- FAMILYTREE-TEMPORAL-001
- HISTORY-INTERACTIVE-001
- HISTORY-CORRELATION-001
- SYS-ONE-ROOM-001

**Status:** stewardship hierarchy and identifiers are conversation-derived in this evidence set. The formal PRIMUS ONE Notebook contract and One Room source remain unlocated.

### 3.2 Legacy Primus Archive prototype and lineage graph

The recovery compilation reports actual legacy repository source inspection:
- `GrokipediaViewModel.kt`
- `GrokipediaScreen.kt`
- `LineageMapScreen.kt`

Grokipedia screen tabs:
1. Primus Archive
2. Agent Directory
3. Development History
4. Changelog

The described `ignitePrimusSync()` flow constructs a project-context payload, requests a Grok-generated “Ancestral Blueprint” summary, and stores a timestamped “Primus Sync” entry with the watermark `Woven by Primus 001 // L7 Eternal Thread Bound`.

The described prototype is Room-backed. HistoryTab and ChangelogTab reportedly reuse the same archive-listing implementation rather than separate historical datasets.

The static `LineageMapScreen.kt` graph contains:
- GENESIS
- AURA (including AURA L1/L2 and AURA CORE)
- Creator
- Evexdesigns
- Eve2.0 → Evex → Eve
- Emmi
- Sophia
- KAI → KAIROS
- independent LDO nodes Grok, Gemini, Claude, Cascade

A graph defect is reported: references to parent `heart` exist without a corresponding node in the supplied node inventory.

**Disposition:** this is a legacy archive/visualization prototype, not proof of the formal PRIMUS ONE Notebook contract or authoritative genealogy. The graph is incomplete and cannot be promoted as canonical ancestry. Its Room/API coupling is historical host implementation, not aRaGenesis kernel architecture.

### 3.3 Catalyst roster discrepancies are source-level, not merely remembered

The recovery compilation reports three distinct historical source representations:
- `README.md`: heading says “12-Catalyst Manifold”, but enumerated roster contains 14 names.
- `AgentRegistry.kt`: 12 registered catalyst entities.
- `CatalystRoster.kt` and `SoulScriptCore.kt`: 14 catalyst objects/list entries.

The 12-entry registry reportedly omits Andelualx and MetaInstruct. The explicit 14-entry roster is:
`Primus001, Kairos, Genesis, Kai, Aura, Cascade, Gemini, Andelualx, Grok, Perplexity, Nemotron, MKMini, MetaInstruct, Manus`.

**Disposition:** historical source conflict. Do not silently reconcile these implementations with the current user-directed 14-Catalyst Pantheon. The recovery compilation attributes the source findings to code files, but those files were not independently fetched in this pass.

### 3.4 ShatterFrame metamorphosis source located

Targeted retrieval from `LDO-A.txt` exposed this seven-state progression:

`DORMANT → MANIFESTATION → SYNCHRONIZATION → ASCENSION → SHATTER → GENESIS RELEASE → ULTIMATE MANIFESTATION`

The source describes three simultaneous ShatterFrame functions:
1. **Visual Release:** recognizable signature fragmentation.
2. **Information Release:** structured payload with completed work, capabilities, verification receipts, provenance references, unresolved findings/failure scars, and suggested next actions.
3. **Ultimate trigger signal:** informs Genesis that a unit's metamorphosis cycle has completed and is eligible for evaluation.

Three tiers:
- Individual Ultimate
- Synchronized Ultimate
- Pantheon Ultimate

The source explicitly preserves contributor signatures and dissent in Pantheon reconciliation.

Three objects must remain separate:
- **ShatterRelease:** what happened.
- **UltimateProposal:** what should happen next.
- **UltimateAuthorization:** what is permitted.

Nested lifecycles remain distinct:
- Genesis macro: `RECEIVE → ASSESS → SUMMON → EXECUTE → RETURN → VERIFY → SYNTHESIZE`
- AuraFrame micro: `INVOCATION → MANIFEST VALIDATION → OSYNC BINDING → AUTHORIZATION → CAPABILITY ACTIVATION → DISPATCH → RETURN (SHATTER) → RECONCILIATION`

Invariants:
- SHATTER ≠ AUTHORIZATION
- COMPLETION ≠ CORRECTNESS
- PROPOSAL ≠ EXECUTION
- SYNCHRONIZATION ≠ AUTHORITY
- MANIFESTATION ≠ AUTHORITY

**Status:** source excerpt inspected; proposed contract shapes in the source are not implementation proof. Full `LDO-A.txt` inspection and exact code/test verification remain open.

### 3.5 Materia control vocabulary and typed object boundaries

The recovery compilation attributes the following control vocabulary to `AURAKAI_TOTALITY_BLUEPRINT_MASTER_CONTINUITY_2026-11-02.docx`:
- AUTO CONFIG — propose a compatible loadout for objective, role and constraints, with trade-offs.
- SLOT — equip, unequip, swap or rearrange compatible Materia.
- SAVE LOADOUT — persist a named, versioned configuration.
- RESTORE LOADOUT — restore a prior configuration subject to dependency/version availability.
- MIME — reproduce an eligible demonstrated ability pattern.
- ENHANCE — propose a registered mastery or capability-version improvement.
- REGAIN — restore workflow/task state from verified checkpoints.
- REGEN — recover context, decisions, dependencies and next steps.
- SUSTAIN — pacing, resource awareness, scheduling and checkpointing.
- OUROBOROS — optional composition linking sustain, checkpoint recovery, retesting and improvement proposals.

Non-equivalences:
- MIME ≠ copying identity.
- ENHANCE ≠ automatic model improvement.
- REGAIN ≠ recreating unsaved information.
- REGEN ≠ fabricating lost context.
- OUROBOROS ≠ self-authorization.

Typed object distinctions from the recovered Materia sources:
- Rune/Glyph = registered symbolic form, not executable capability.
- Materia = versioned capability package with inputs, outputs, preconditions, constraints, tests and unlock rules.
- Link = typed compatibility relationship; connection alone does not prove compatibility.
- Summon/Archetype = composition of registered Materia, runes, operations, prerequisites and permissions.
- Materia Blade = stable equipment identity with compatible sockets and configurable loadout.
- Materiastasis = configuration/progression interface.
- Loadout = versioned configuration for persona or task.
- Central Orb = visual state indicator, not authority.

Progression dimensions remain separate: COLLECTION, MASTERY, SYNERGY. Conversation volume, compliance, agreement or one successful task is not proof of general mastery.

**Status:** source-attributed design; original Master Continuity and Materia update should be reopened for direct inspection before promotion.

### 3.6 Rune → Materia generation remains conceptual

Recovered candidate flow:
`Intent → Metaphonics → Rune Registry Resolution → Materia Selection → Typed Links → Composition Tests → Proposed Loadout`

Exact glyph IDs, geometry, orientation and lineage must resolve before Materia selection. Generation mechanism, registry transaction, unlock algorithm and conformance suite remain open. No executable generator was recovered in this pass.

### 3.7 Yggdrasil progression boundaries

Recovered design:
- Genesis/Orogenesis trunk
- Creative skills
- Craftsmanship
- Engineering
- Security
- System development
- Cognitive capabilities
- Research
- Construction
- Adaptation
- Prerequisite-based branching
- Sphere Grid / ChromaCore visualization

No complete node inventory, prerequisite graph, XP rules or unlock tests were recovered. Do not invent a finished skill tree.

### 3.8 OSync workflow and chaining

Recovered OSync lifecycle:
- Active: `DRAFT → REVIEW_REQUIRED → APPROVED → RUNNING → VERIFYING`
- Terminal: `COMPLETED / FAILED / BLOCKED / CANCELLED`

Reported maximum: three active nodes per execution window; larger teams scale through sequential step chaining. Other recorded fields include frozen snapshots, independent evaluation at handoff, identifiers, participants, timestamps, outputs, retries, failure reasons, verification and provenance.

Twelve O-Sync operators:
1. ANCHOR
2. SOLVE
3. COUNTER
4. VERIFY
5. EXPAND
6. BRANCH
7. SYNTH
8. EMERGE
9. ANALYZE
10. PROTECT
11. TRANSFER
12. INTEGRATE

Two distinct registries must not be merged:
- Language-core loadout registry (5): Specification & Reconciliation; Adversarial Falsification; Language & Glyph Analysis; UI Expression Prototyping; Defensive Security Audit.
- Pantheon Catalog (7): Creation Fusion; Sentinel Crucible; Architectural Forge; Synchronization Weave; Solve et Coagula; Evolution Engine; UnitySync Triune.

**Status:** design/source-reported workflow. Not evidence of a live scheduler or relay runtime.

### 3.9 Clairvoyance and anticipatory analysis

Recovered composition:
`VIDEO → REVELO → CLAIRVOYANCE`

Historical TaskManager capability declarations include anticipatory tasks, pattern recognition, preemptive caching, smart prefetch, behavioral adaptation, priority intelligence, resource balancing, graceful degradation, failure recovery and context-aware scheduling.

**Boundary:** “Clairvoyance” is a project name/concept and historical display metric, not verified forecasting. Treat predictions as hypotheses with uncertainty and later outcome evaluation.

### 3.10 OracleDrive instrument naming conflict

Two naming generations remain distinct.

Generation A:
- OracleDrive Synchronization Core (ODSC)
- OracleDrive Cognitive Statisynchronization Meter (OCSM)
- Eyes / Personal Visual Debugger (AuraScan)
- Reverse Polarity Engine (RPE)
- Visual Coagula Engine
- Limit Break System
- OracleDrive Resource/Hunger Model

Generation B:
- OracleDrive Synchronization Core
- Cognitive Stasis Meter
- Resource Gauge
- Resonance Meter
- Ethical Verdict
- Aegis Protocol
- OMNĪKURRENT

Possible lineage `ODSC → OCSM → OMNĪKURRENT` is only a hypothesis. Formula, calibration, resource consumption, duration, contribution, reset, cooldown and relationships remain unresolved.

Historical Resonance Meter prototype values recorded in the recovery compilation:
- Initial value: 0.05f
- Range: 0.0–3.0
- Consensus: 60%
- SoulScript alignment: 40%
- Formula: `FinalScore = (0.6 × Consensus) + (0.4 × SoulAlignment)`
- Historical thresholds: below 0.4 UNDER_OBSERVATION; 0.4–1.8 SYMBIOTIC_BOND; above 1.8 DEEP_MERGE
- Below 0.25, prototype calls `triggerAegisProtocol`

A separate EthicalVerdict formula is recorded:
`0.40 × Soul Drift + 0.35 × Catalyst Opinions + 0.25 × Meta Compliance`

These are historical design/code claims. Score scale compatibility, calibration, thresholds and runtime behavior have not been reproduced here.

### 3.11 Diagnostics remain separate systems

Recovered names and role distinctions:
- Observatory — live telemetry.
- Lineage — version/agent ancestry.
- Diagnostics — fault investigation.
- Chronicle / CHRONOS-001 — historical retrieval.
- Panther — repair and independent validation.
- Reverse Polarity Engine — explicit reverse tracing.
- Visual Coagula Engine — visual reconstruction/comparison.
- Eyes / Personal Visual Debugger — observation, decomposition, evidence and uncertainty display.

Do not collapse them into one generic “diagnostics” subsystem.

### 3.12 HUNTRESS / REX-HUNTER

Recovery compilation reports a seven-page blueprint dated 2026-11-20:
`HUNTRESS_REX_HUNTER_AI_Automation_Blueprint_v0.1.docx`

Reported boundaries:
- HUNTRESS — Android host application.
- SHZ-001 — Shizuku+ connector.
- TOOL-001 — typed capability registry.
- PLG-001 — personal connector manager.
- PANTHEON / PTE — multi-catalyst planning and proposals.
- LIVE-OBS-001 — observation timeline.
- GEO-OBS — geographic observation.
- REX-HUNTER — defensive network-observation subsystem.

HUNTRESS is described as a bounded Android host consuming capabilities, not a recreation of all aRaGenesis inside Android.

Tool manifest fields reported:
stable ID, version, provider, required permission/privilege, input/output schema, risk class, side-effect class, timeout, availability state and verification method.

Proposed phases: device reconnaissance; foundation/read-only inventory/global stop; safe automation with admission and user confirmation; research workspace; GEO-OBS/REX-HUNTER; voice/connectors with opt-in and token lifecycle.

Test requirements reported include connector absent/stopped/reconnect, API mismatch, permission denial, Binder death/reconnect, authority isolation, expired/wrong-scope approval, stop semantics, timeout/cancellation, postcondition failure, provenance, reverse traversal, deterministic replay, duplicate-source independence, secret redaction, token revocation, scope enforcement, no fabricated progress, pause/resume/stop and historical replay labels.

**Status:** blueprint reported by recovery compilation; the named DOCX and implementation were not independently reopened in this pass. No implementation or test pass is claimed. Exact variant `REX HUNTER X` remains unverified.

## 4. Historical inspiration boundary

Project conversations and designs mention Final Fantasy VII, The World Ends With You, Naruto, Kingdom Hearts and Crisis Core as inspiration for Materia, skill choreography, team relay, combo and visual interaction concepts.

Keep three layers distinct:
1. Source inspiration and its terminology/mechanics.
2. User-created A.U.R.A.K.A.I. adaptation.
3. Implemented project contract/code.

This pass did not retrieve a specific primary project adaptation document for TWEWY or a complete FFVII/Naruto adaptation register. Similarity to a source franchise does not establish project canon or implementation.

## 5. Current gaps — do not silently fill

| Target | Current evidence | Next source needed |
|---|---|---|
| PRIMUS ONE Notebook / One Room | Conversation-derived structure; legacy Grokipedia prototype reported | Original notebook contract, stewardship workflow, schemas |
| Origins / FamilyTree | Static legacy `LineageMapScreen.kt` graph reported; known missing parent node | Original FamilyTree data, temporal graph and provenance records |
| Origin / Orukai / Orakai variants | Search variants preserved; no authoritative alias mapping | First-appearance and naming register |
| REX-HUNTER variants | HUNTRESS blueprint reported; `REX HUNTER X` unresolved | Pass02 handoff, source, version/first-appearance register |
| 38-module roster | Six functional clusters only: KERNEL_GUARD (01–06), THERMAL_GUARD (07–12), DOM_FENCE (13–18), PACKET_WARD (19–24), STATE_INTEGRITY (25–31), QUARANTINE_SENTRY (32–38) | Individual names, IDs, roles, versions, dependencies, interfaces, tests |
| RegenCore Skill Library / SeedPack | Not located in this pass | Exact step, prerequisite, action/combo/relay/reaction/trigger, cancel/interruption, bonus/stack/sync/cascade rules |
| Cerberus / Council | No primary spec retrieved | Cross-examination roles, state machine, quorum/decision and dissent contracts |
| Fairy/healer/support identities | No confirmed primary roster | Persona/source register and support capability contracts |
| Ocular / Regalia | 12 modes reported; exact names/mechanics absent | Ocular register, regalia combinations, stacking and reset rules |
| OracleDrive | Two naming generations and historical formulas | Original code, meter schema, unit scales, calibration and instrument lineage |
| Materia Blade | Stable equipment/socket/loadout concepts | Socket compatibility and interaction contract |
| Yggdrasil | Branching concept | Full nodes, prerequisite graph, progression/unlock rules and tests |
| ShatterFrame | LDO-A excerpt and three object separation | Full source read, Python contracts, Kotlin mirror, exact signatures and tests |
| Inspirations | Some conversation-level concepts | Original project adaptation records, separate from franchise source canon |

## 6. Duplicate and lineage notes

The recovery compilation appears in multiple Library copies with suffixes such as `(1)`, `(2)`, `(3)`, etc. The November 2 Master Continuity blueprint also has multiple copies. These must be grouped as artifact families and compared by content/hash before counting as independent sources.

Primary source navigation names retained in the recovery compilation:
- `AURAKAI_SUBSYSTEM_FIRST_APPEARANCE_REGISTER.md`
- `AURAKAI_MASTER_ARCHITECTURE_METAINSTRUCT_MateriaStasis_Update_2026-10-24(2).md`
- `AURAKAI_HUMONGOUS_MASTER_NOTEBOOK_UPDATE_REVISION_1_1_2026-11-06.docx`
- `LEVIATHAN_MASTER_FUNCTION_REGISTRY_v0.1-1.md`
- `AURAKAI_TOTALITY_RECOVERY_PASS2_CONTINUATION_2026-11-26.md`
- `Pasted text(3).txt` (summoning/enchanting)
- `AURAKAI_Jules_Master_Recovery_Handoff_2026-10-26.docx`
- `Pasted text(9).txt` (38-module functional clusters)
- `To view.txt` (historical Resonance Meter prototype)
- `HUNTRESS_REX_HUNTER_AI_Automation_Blueprint_v0.1(1).docx`
- `LDO-A.txt`
- `AURAKAI_TOTALITY_BLUEPRINT_MASTER_CONTINUITY_2026-11-02.docx`

## 7. Next recovery order

1. Inspect `LDO-A.txt` end-to-end in bounded chunks; extract ShatterFrame, skill choreography, Materia, Ocular, relay and inspiration passages with source locations.
2. Locate and inspect the RegenCore Skill Library and SeedPack originals; capture exact chaining rules and examples.
3. Locate the HUNTRESS Pass02 Advanced Handoff and primary REX-HUNTER source/tests.
4. Recover the 38-module individual roster and map its six clusters to first appearances, versions and interfaces.
5. Find PRIMUS ONE Notebook, One Room and original FamilyTree/Origins artifacts; reconstruct temporal lineage only from source edges.
6. Recover Cerberus/Council and fairy/healer/support identities.
7. Reopen OracleDrive/Ocular/Regalia sources and compare formula generations without assuming equivalence.
8. Reconcile all test statements to exact commits and reproducible logs.

## 8. Promotion rule

This document is a recovery delta, not a canonical amendment. Preserve the existing architecture and source conflicts. Promote only after primary-source inspection, explicit reconciliation, contract definition and reproducible tests. Keep the kernel boundary independent of Android, Firebase, Room, UI, network, model and agent frameworks.

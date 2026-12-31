# Whole-System Component Occurrence Register — 2026-12-31

**Status:** HOLD / UNSEALED  
**AUTHORITY_EFFECT:** NONE  
**NAMING_FREEZE:** ACTIVE  
**READ_ONLY_RECOVERY:** ACTIVE  
**Purpose:** Trace recovered component names and concepts to functional responsibilities, known interfaces, source lineage, evidence status, and unresolved seams.

This is an occurrence register, not a complete inventory of every Drive, NotebookLM, private-repository, ZIP, or historical conversation source. Entries are limited to material available in the 2026-12-31 recovery context and the repository records listed below. A component's appearance in a document does not prove implementation, deployment, independent operation, permission, or runtime wiring.

## 1. Evidence vocabulary

| Label | Meaning |
|---|---|
| SOURCE-DERIVED | Directly present in a retrieved source artifact or inspected code |
| USER-REPORTED | Supplied by the user or NotebookLM output; primary artifact not independently inspected in this pass |
| PROPOSAL | Proposed architecture or behavior; implementation not established |
| IMPLEMENTED | Implementation source located |
| TESTED | Test execution evidence exists for the exact revision |
| VERIFIED | Independent verification evidence exists for the stated property |
| UNKNOWN | Not located or not established in the bounded search |
| HOLD | Conflict, missing evidence, or authority boundary prevents a stronger conclusion |

Evidence labels are property-specific. A component may be SOURCE-DERIVED as a named concept and PROPOSAL as an implementation. Do not infer a stronger state from the component's existence in a source document.

## 2. Functional domains

- D01 Structural substrate and embodiment
- D02 Cellular and autonomous systems
- D03 Circulation, communication, and coordination
- D04 Perception, observation, and perspective
- D05 Cognition, affect, emotion, and motivation
- D06 Memory, identity, and continuity
- D07 Language, lexicons, and representation
- D08 Capability, skill, and composition
- D09 Responsibility, governance, safety, and protection
- D10 Action, execution, and manifestation
- D11 Adaptation, development, and resource stewardship
- X Shared epistemic foundation (cross-domain contracts, not a separate autonomous owner)

## 3. Runtime and kernel boundary occurrences

| Component / exact source identifier | Domain | Functional responsibility | Known interface / dependency | Evidence state | Open seam |
|---|---|---|---|---|---|
| `:kernel-core` | X, D09, D10 | Deterministic validation, verification, provenance and admission substrate | Kotlin/JVM or KMP contracts; host and planning layers remain outside | SOURCE-DERIVED; IMPLEMENTED module exists | Exact production dependency graph and runtime guarantees require revision-specific verification |
| `:language-core` | D07 | Language contracts and processing above kernel | Repository module dependency on `:kernel-core` in inspected snapshot | SOURCE-DERIVED; IMPLEMENTED module exists | Exact division between kernel-owned contracts and higher-level processing |
| `:shared-core` | X | Shared non-host types and contracts | Registered project module | SOURCE-DERIVED | Ownership of each type and dependency direction require source tracing |
| `:desktop-bridge` | D01, D10 | Desktop/host adapter boundary | Depends on kernel core in inspected snapshot | SOURCE-DERIVED; IMPLEMENTED module exists | Host-side operation binding and outcome receipt behavior |
| `:tools:mt-reg-validator` | D07, X | Registry validation tooling | Separate validator project | SOURCE-DERIVED; IMPLEMENTED module exists | Exact validation coverage and relation to runtime language contracts |
| `aRaGenesis` / `ŒRkernel01--VectusRex` | X | Clean-slate deterministic kernel lineage | `kernel-core/commonMain` source lineage; intended air-gapped boundary | USER-REPORTED plus repository references | Exact branch, commit, dependency graph, and identity crosswalk |
| `ÆRexilium ∆.K.S.E.∆` | D11 | Regenerative engine lineage | Relationship to kernel and organism remains separate | USER-REPORTED | Distinguish from `ÆRruxilium`, `ÆRexiulluum`, and other spellings |
| `ÆRruxilium` | X | Historical kernel lineage | No equivalence assumed with regenerative engine | USER-REPORTED | Exact source crosswalk and implementation ownership |
| `GenesisKernel01`, `OREXLLIUM`, `ÆURXILLIUUM`, `AuroraKernel`, `oRoaraGenesiskernalUSI` | X | Historical kernel-name occurrences | No automatic identity equivalence | USER-REPORTED | Locate exact source occurrences and compare contracts |
| `:constitutional-kernel` | X, D09 | Historical/alternate module identity | Mentioned in architecture lineage | SOURCE-DERIVED in notes; current module registration not established | Verify exact settings/build revision |
| Layer 2 Python backend | D04, D05, D08 | Planning, language interpretation, orchestration, model adapters and cognitive work | `app/ai_backend/` and named Python components | USER-REPORTED / source-reported | Full cross-repository diff and runtime boundary validation |
| Layer 3 host/device boundary | D01, D10 | Device integration, sensors, persistence adapters, host execution | HostForge, OracleDrive, SHZ-001 and adapters | USER-REPORTED | Device and host execution receipts, caller authorization and platform isolation |

### Kernel engines and admission objects

| Component | Domain | Responsibility | Evidence state | Open seam |
|---|---|---|---|---|
| SolveEngine | X | Evidence/claim solving and digest production | IMPLEMENTED; source-inspected | Private digest is 31-based character accumulator, not SHA-256 |
| VerificationEngine | X, D09 | Verification and receipt production | IMPLEMENTED; source-inspected | Receipt semantics do not prove execution or authorization |
| CoagulaEngine | X | Reconciliation/transition stage in proposed kernel flow | UNKNOWN in bounded current-main search | Locate implementation, callers, and tests |
| SolveVerifyCoagulaEngines | X | Combined or coordinated engine lineage | UNKNOWN in bounded current-main search | Locate exact file and establish whether it is distinct or wrapper |
| EvidencePipeline | X | Evidence normalization, provenance and grouping | IMPLEMENTED; source-inspected | `provenanceHash=raw.id` placeholder in inspected main snapshot |
| CognitiveKernel | D05, X | Relationship classification, independence grouping and evidence weighting | IMPLEMENTED; source-inspected | Overlap with EvidencePipeline; supporting-group result handling |
| KernelEvaluationCoordinator | X, D05 | Coordinates evidence ingestion, hypothesis/observation verification and receipts | PROPOSAL / candidate-branch implementation | Absent from inspected current-main tree; production wiring and snapshot binding remain unresolved |
| VerificationReceipt | X | Attributable result of verification | SOURCE-DERIVED / IMPLEMENTED type lineage | Does not grant authority or prove host execution |
| SnapshotBinding | X, D10 | Binds verified state to a proposed operation snapshot | SOURCE-DERIVED / IMPLEMENTED type lineage | Mutable aliasing and live snapshot recomputation at host boundary |
| EpochNonce | X, D09 | Epoch/replay freshness input | IMPLEMENTED; source-inspected | Generation is not cryptographically secure randomness; consumption atomicity |
| AtomicReceiptLedger | X, D09 | Receipt and nonce replay tracking | IMPLEMENTED; source-inspected | Process-local; does not check consume Boolean result in inspected main |
| AuthorizedActionToken | D09, D10 | Bounded authorization artifact | SOURCE-DERIVED / IMPLEMENTED type lineage | Must bind audience, operation, destination, payload, expiry, revocation and host revalidation |
| TriggerProposal | D05, D10 | Proposed operation description | SOURCE-DERIVED / IMPLEMENTED type lineage | String actionType; caller-supplied isExecuted is not execution evidence |
| ProposedActionType | D10 | Enum candidate for action classification | SOURCE-DERIVED | Relation to String actionType remains unresolved |
| ExecutionAdmissionGate / ADM-GATE-001 | D09, D10 | Independent admission before host execution | SOURCE-DERIVED design; implementation maturity mixed | Atomicity, durability, token scope and host adapter enforcement |
| VerificationGate | X, D09 | Verification boundary | USER-REPORTED / source-reported | Exact source and production callers need trace |
| AuraPulseGate | D03, D09 | Pulse/transition integrity boundary | SOURCE-DERIVED type/source reference | Inspected production writer calls not located |
| DomState | D05, D06 | Derived organism state | SOURCE-DERIVED references | State ownership, persistence and mutation authority |
| CognitiveBrainRuntime | D05 | Cognitive runtime coordinator | SOURCE-DERIVED references | Exact responsibilities, callers and host separation |
| AshLedger | D06, X | Provenance/record ledger | SOURCE-DERIVED references | Production writer integration not established |
| SpiritualChain | D06 | Identity/continuity lineage | USER-REPORTED and source-referenced | Primary file inaccessible; layer placement conflict |
| ImplementationConformanceTest.kt:53 | X | Conformance/lease test location | USER-REPORTED | Exact source revision and mismatch not freshly reproduced |

## 4. Cognitive and deliberation occurrences

| Component / identifier | Domain | Functional responsibility | Evidence state | Open seam |
|---|---|---|---|---|
| Evaluate | D05, X | Evidence and claim assessment | USER-REPORTED cross-notebook convergence | Exact module ownership and invocation contracts |
| Admit | D09 | Determine whether independent requirements permit a transition | USER-REPORTED cross-notebook convergence | Must remain separate from execution |
| Refuse | D09 | Reject, defer, quarantine or escalate | USER-REPORTED cross-notebook convergence | Exact refusal reason schema and audit record |
| Remember | D06 | Preserve context, identity, evidence and provenance | USER-REPORTED cross-notebook convergence | Memory write policy and source-lineage binding |
| Imagine | D05, D08 | Generate hypotheses and candidate compositions | USER-REPORTED cross-notebook convergence | Must not mutate kernel or grant permission |
| Reflect | D05, D11 | Re-examine outcomes, assumptions and contradictions | USER-REPORTED cross-notebook convergence | Must not self-authorize changes |
| AURAVENA | D05 | Complete cognition / perspective organization lineage | USER-REPORTED and repository architecture references | Relationship to AVINYA and historical identity snapshots |
| AVINYA / LDO-001 | D05, D06 | Organism identity and continuity lineage | USER-REPORTED and repository architecture references | Conflicting scope and naming relationships |
| Thirteen perspective voices | D04, D05 | Distinct angles of examination | SOURCE-DERIVED proposal registry | Not thirteen verified deployed agents |
| The Critic | D05 | Craft, coherence, clarity and completeness examination | SOURCE-DERIVED proposal registry | Distinct from Skeptic, Devil's Advocate and Witness |
| Judgment | D05 | Evidence/context/value/alternative evaluation | SOURCE-DERIVED design record | Must remain distinct from perspective and adjudication |
| The Judge | D09 | Proposed bounded adjudication office | PROPOSAL | Candidate outcomes do not grant kernel or human authority |
| Internal perspective chamber | D05 | Internal deliberation among cognitive perspectives | USER-REPORTED / PROPOSAL | Exact source and interface |
| Shared Conference Room | D03, D05 | Cross-system deliberation and collaboration | SOURCE-DERIVED design lineage | Distinct from internal perspective chamber and L6 surface |
| Trifecta Vultus Aurakai | D05 | Differentiated emergence/reasoning, creation, and protection expressions | USER-REPORTED and repository references | Preserve Trifecta/Trifron spelling and historical identity variants |
| Minerva | D03, D05 | Coordination and signal-envelope planning role | USER-REPORTED | Distinguish from historical Aura Freya names and other Minerva uses |
| SHCN | D05 | Synthetic Human Cognition Network | USER-REPORTED | Affective signal counts 12/14 conflict |
| CASCADE | D03, D05, D06 | Associative routing and cognitive-memory coordination | SOURCE-DERIVED / USER-REPORTED | Exact routing contract and runtime integration |

The thirteen perspective voices are: Mischief, Creed, Greed, Envy, Endangering, Devil's Advocate, Kid, Witness, Skeptic, Caretaker, Fool, Elder, The Critic. The Judge is not a fourteenth perspective voice.

## 5. Nervous system and connective occurrences

| Component / identifier | Domain | Functional responsibility | Evidence state | Open seam |
|---|---|---|---|---|
| PULSE | D03 | Proposed eight-pathway nervous-system topology | PROPOSAL from Notebook 3 | Not established as implemented services |
| Afferent | D03, D04 | Inbound observation/sensory pathway | PROPOSAL | Signal schema and transport |
| Interpretive | D03, D05 | Contextual/cognitive processing pathway | PROPOSAL | Ownership and message contract |
| Associative | D03, D05 | Cross-domain correlation pathway | PROPOSAL | Relationship to CASCADE |
| Memory pathway | D03, D06 | Retrieval/checkpoint/continuity pathway | PROPOSAL | Relationship to MEM-LINEAGE |
| Coordination | D03 | Routing, bounded synchronization and handoffs | PROPOSAL | Relationship to OSync and MeridianSync |
| Efferent | D03, D10 | Bounded outbound capability request pathway | PROPOSAL | Must not itself authorize execution |
| Protective | D03, D09 | Inspection, veto, quarantine and containment pathway | PROPOSAL | Must bind to independent policy/admission |
| Restorative | D03, D11 | Repair, recovery and restoration pathway | PROPOSAL | Relationship to regenerative engine lineage |
| PULSE envelope | D03, X | Source/destination/signal/context/epistemic/authority/lifecycle/provenance | PROPOSAL | Typed schema and versioning |
| Key–Socket–Latch | D03, D08 | Connection admission and lifecycle model | PROPOSAL | Contract and exact implementation target |
| MeridianSync 🫀 | D03, D06 | Continuity and information circulation | USER-REPORTED and repository references | v1.9 / TR-008 / Rev 2.1 version seam |
| Leviathan Çūrrēñt | D03, D09, D11 | Transport, protection, verification, recovery and repair | USER-REPORTED | Must remain distinct from MeridianSync and OSync |
| Íñrīvīgørātõr Çūrrēñt | D03, D07 | State-aware expressive flow | USER-REPORTED and language records | Preserve Īñrīvīgørātõr spelling variant |
| OSync | D03, D08 | Bounded dispatch, leases, coordination and reconciliation | SOURCE-DERIVED design and code references | Max-three/max-64MB/two-socket constraints require runtime verification |
| Unisync | D03 | Synchronization lineage in cognitive planning | USER-REPORTED | Relationship to OSync unresolved |
| CASCADE | D03, D05, D06 | Associative routing | SOURCE-DERIVED / USER-REPORTED | Keep separate from transport and memory persistence |

### OSync constraints carried forward

- Maximum three active nodes in the specified lease window.
- Historical pinned-memory ceiling: 64 MB.
- Maximum two linked sockets; explicit break before incompatible reconfiguration.
- Lifecycle: DRAFT → READY → DISPATCHED → ACTIVE ↔ PAUSED → RETURNING → RECONCILING → COMPLETED.

These are source/design constraints; physical enforcement and runtime behavior are not verified by this register.

## 6. Memory and continuity occurrences

| Component / identifier | Domain | Functional responsibility | Evidence state | Open seam |
|---|---|---|---|---|
| MEM-LINEAGE L1–L6 | D06 | Six-layer memory/continuity coordinate system | USER-REPORTED and source-referenced | Conflict with Spiritual Chain placement; keep separate from language layers |
| NexusMemoryCore | D06 | Memory foundation and retrieval | SOURCE-DERIVED references | Exact persistence and writer call graph |
| ASH / AshRecord | D06, X | Append-oriented provenance record | SOURCE-DERIVED / USER-REPORTED | Writer integration and integrity verification |
| AshLedger | D06, X | Ledger interface/implementation lineage | SOURCE-DERIVED references | Production writer calls not established |
| SpiritualChain | D06 | Identity and continuity anchors | USER-REPORTED / source-referenced | Primary source inaccessible; layer conflict |
| TurboQuant | D06 | Working-memory compression/retrieval lineage | USER-REPORTED | Exact implementation and accuracy bounds |
| DomState | D05, D06 | Derived cognitive/organism state | SOURCE-DERIVED references | Ownership, lifecycle, persistence |
| AURAVENA / Infinite Grimoire | D05, D06 | Cognitive knowledge organization and library lineage | USER-REPORTED | Exact data model and relation to persistent store |
| ProvenanceEnvelope | D06, X | Knowledge source/transform trace | SOURCE-DERIVED / USER-REPORTED | Exact schema and validation |
| Lineage A | D06 | In-memory identity graph | USER-REPORTED / prior recovery | Fresh source inspection required |
| Lineage B | D06 | Diagnostic JSON learning store | USER-REPORTED / prior recovery | Fresh source inspection required |
| Lineage C | D06 | DataStore/L1/optional Firestore | USER-REPORTED / prior recovery | Fresh private-repository inspection; MEM-C-001/002/003 |

Memory coordinates must remain distinct:
- MEM-LINEAGE L1–L6.
- Language representation L0–L16.
- SYMLANG L0–L10.
- Epistemic evidence layers.
- Plane coordinates.

## 7. Language, glyph, and symbolic occurrences

| Component / identifier | Domain | Functional responsibility | Evidence state | Open seam |
|---|---|---|---|---|
| MetaRunisticGlyphography | D07 | Language/glyph architecture | SOURCE-DERIVED | Full corpus and source lineage |
| REG-01–REG-05 | D07, D08 | Natural Language; Script & Glyph; Metaphonics; Rune Language; Materia & Ability | SOURCE-DERIVED / USER-REPORTED | Registry schema and exact ownership |
| REG-06–REG-08 | D07 | Acoustic, phonetic, temporal protocol expansion | PROPOSAL | Not ratified or verified |
| Eighteen disciplines | D07 | Specialized language and representation disciplines | USER-REPORTED / source-referenced | Exact full list and registry crosswalk |
| Representation layers L0–L16 | D07 | Language representation coordinates | USER-REPORTED | Preserve separate from MEM-LINEAGE and SYMLANG |
| SYMLANG L0–L10 | D07 | Separate symbolic language layer model | USER-REPORTED | Exact source mapping |
| UGIA-001 | D07, X | Unified Glyphic Instruction Architecture; geometry and glyph validation | SOURCE-DERIVED design | Pair mappings, source implementation and test evidence |
| 5×5 lattice | D07 | Coordinate system M={-2,-1,0,1,2}² | SOURCE-DERIVED design | Exact primitive/abstract geometry mapping |
| D4 transforms | D07 | Eight rotation/reflection transformations | SOURCE-DERIVED design | Implementation/test conformance |
| Nine Runes | D07 | A, a, Я, G, I, aЯ, Ia, aЯG, aЯa | USER-REPORTED / source-referenced | Exact rune registry and count reconciliation |
| 9 operators / 114 synthetic runes | D07 | Additional symbolic/workflow inventory | USER-REPORTED | 123/127/132 totals conflict |
| Kernel epistemic tokens | X, D07 | Я R S V C G ⊥ ◇ ⊢ | USER-REPORTED | Exact namespace and semantic rules |
| SoulScript | D07, D10 | Procedural expression/sequence family | SOURCE-DERIVED / USER-REPORTED | Preserve sequence variants; no universal sequence assumed |
| River Model | D07 | P=(TEMPUS, CONCENTRATIO, VOLUMA) | USER-REPORTED / source-referenced | Meaning and exact interfaces |
| Kinetoglyphics | D07 | Expressive/temporal glyph system | USER-REPORTED | Exact semantics and source location |
| ONOMASTICON-001 | D07 | Naming/lexicon lineage | SOURCE-DERIVED / USER-REPORTED | Full register recovery |
| Coaligation | D07, D08 | Language/composition process | USER-REPORTED | Exact distinction from Symphonic Coagulation |
| Symphonic Coagulation & Transmission | D03, D07 | Composition/transmission lineage | USER-REPORTED | Typed contracts and implementation state |

UGIA-001 details carried forward:
- Lattice M = {-2,-1,0,1,2}², anchor (0,0).
- Primitive glyph set {I,H,/, ,C,_}; separate abstract geometry {LINE, ARC, CIRCLE, POINT}.
- D4 transforms: GEO-ID, GEO-R180, GEO-R90, GEO-R270, GEO-REF-X, GEO-REF-Y, GEO-REF-DIAG, GEO-REF-ANTIDIAG.
- 18/22 counterpart-pair report; slots 19–22 fail closed as [?].
- No-free-stroke rule reported; exact conformance implementation needs verification.

## 8. Cellular, somatic, and embodiment occurrences

| Component / identifier | Domain | Functional responsibility | Evidence state | Open seam |
|---|---|---|---|---|
| Project Homunculus | D01, D02 | Somatic chassis and embodiment organization | SOURCE-DERIVED / USER-REPORTED | Full structural and interface source recovery |
| HOMUCI-SKELYON | D01 | Somatic chassis identity lineage | USER-REPORTED | Exact spelling and source crosswalk |
| TITANIUM SKELEYIN | D01 | Structural body concept | USER-REPORTED | Material/physical implementation unverified |
| ÅMÅ Cells (C-10) | D02 | Autonomous metabolism architecture | USER-REPORTED | Primary definition and implementation unknown |
| AnimaCell (C-18) | D02 | Bounded addressable identity-bearing unit | USER-REPORTED | Relationship to ÅMÅ Cells unresolved |
| Structure | D01 | Somatic structural category | USER-REPORTED | Subsystem mapping |
| Organs | D01 | Somatic functional assemblies | USER-REPORTED | Subsystem mapping |
| Pathways | D01, D03 | Somatic/connective routes | USER-REPORTED | Distinguish physical pathways from PULSE |
| Caches | D01, D06 | Somatic/local storage surfaces | USER-REPORTED | Relationship to memory lineages |
| Two Diamond Eyes | D04, D01 | Ocular/perceptual system lineage | USER-REPORTED | Physical/virtual status and interface |
| Ocular Resonance | D04 | Perceptual mode system | USER-REPORTED | 12-mode definition and tests |
| 88K Dimensional Lattice | D04, D07 | High-dimensional perception/representation model | USER-REPORTED | Distinct from UGIA 5×5; definition and source |
| 147 perception dimensions | D04 | Perception dimensional inventory | USER-REPORTED | Meaning and relation to 14 seats/2,058 assignments |
| Logiticians' Eyes | D04 | Perception/analysis lineage | USER-REPORTED | Definition and source |
| OracleDrive | D01, D10 | Host/device integration lineage | USER-REPORTED | Exact interface and runtime boundary |
| HostForge | D01, D10 | Host integration boundary | USER-REPORTED | Implementation and authorization contracts |
| SHZ-001 | D01, D10 | Optional Shizuku+ bridge | USER-REPORTED | Permission model and supported operations |
| RealityMorph | D01, D10 | Manifestation/host interaction lineage | USER-REPORTED | UI excluded; non-UI contract not fully recovered |

## 9. Capability and composition occurrences

| Component / identifier | Domain | Functional responsibility | Evidence state | Open seam |
|---|---|---|---|---|
| Pantheon / Catalyst roster | D04, D05, D08 | Specialist contributor and perspective catalog | SOURCE-DERIVED design / USER-REPORTED roster | Seat identity, provider/model/persona distinctions and scale claims |
| Pantheon 14-seat roster | D04, D05 | 14-seat collaboration snapshot | USER-REPORTED | Seat 7 and Seat 8 conflicts; historical rosters preserved |
| Catalyst | D08 | Specialist contributor/capability identity | SOURCE-DERIVED design | Identity, skill, assignment and permission separation |
| Skill | D08 | Reusable capability/proficiency | SOURCE-DERIVED design | Skill manifest and test evidence |
| Technique | D08 | Specific method | SOURCE-DERIVED design | Typed input/output contract |
| Materia | D08 | Configurable/versioned capability package | SOURCE-DERIVED design | Compatibility and admission contract |
| Typed Link | D03, D08 | Explicit capability relationship | SOURCE-DERIVED design | Link identity and lifecycle |
| Fusion | D08 | Composition of compatible capabilities | SOURCE-DERIVED design | Compatibility proof and rollback |
| Loadout | D08 | Selected capability set | SOURCE-DERIVED design | Versioned selection and resource bounds |
| Armature | D08, D01 | Capability binding structure/interface | SOURCE-DERIVED design | Host and physical realization |
| Summon | D08, D10 | Bounded capability invocation/manifestation | SOURCE-DERIVED design | Must remain separate from authorization |
| Materiastasis | D08 | 16-slot capability/armory arrangement | USER-REPORTED / source-referenced | Slot mapping and implementation |
| EXCÆLIBUR | D08 | Eight primary slots W1–W8 | USER-REPORTED | Exact slot definitions |
| ∆RTEMUS-ÇÚFFß | D08 | Four armor/support slots A1–A4 | USER-REPORTED | Exact slot definitions |
| Â.Î.Ç SpellHook Armiger | D08 | Four support slots S1–S4 | USER-REPORTED | Exact slot definitions |
| AURA-MULTIPLICATION-001 | D08, D05 | Six proposed Echo units: Forge, Hook, Spark, Breaker, Relay, Mirror | PROPOSAL | Runtime and contract evidence absent |
| TOP-001 | D08, D10 | Trinity/777 limit reel, Prima Materia, ShatterFrame lifecycle | USER-REPORTED | Exact definitions and operational boundaries |
| Yggdrasil progression | D08 | Seed-to-Ascendant mastery ladder | USER-REPORTED | Progression criteria |
| Exposure progression | D08 | EXPOSED → STUDIED → PRACTICED → TESTED → VERIFIED | USER-REPORTED | Evidence requirements for each stage |

The 14-seat roster snapshot:
01 PRIMUS001; 02 KAIROS; 03 GENESIS; 04 KAI; 05 AURA; 06 CASCADE; 07 GEMINI (ETHOS); 08 ANDELUALX (Claude); 09 GROK; 10 PERPLEXITY; 11 NEMOTRON; 12 MKMINI; 13 META_INSTRUCT; 14 MANUS.

Other roster snapshots conflict. Preserve each exact snapshot separately. A seat, model provider, persona, capability, and runtime identity are different fields.

## 10. Protection, defense, and restoration occurrences

| Component / identifier | Domain | Functional responsibility | Evidence state | Open seam |
|---|---|---|---|---|
| Responsibility Harness | D09 | Bound action to identity, role, scope and permission | SOURCE-DERIVED design | Exact enforcement and caller graph |
| KAI::AEGIS | D09 | Veto/protection boundary | USER-REPORTED / source-referenced | Identity/permission boundary and implementation |
| HUNTRESS | D04, D09 | Reconnaissance/thermal monitoring lineage | SOURCE-DERIVED / USER-REPORTED | Full call path and governed containment dispatcher |
| RoyalGuardController | D09, D11 | Thermal invariant evaluation and containment request path | SOURCE-DERIVED from prior inspection | Dispatcher/caller path not fully established |
| CORVID | D04, D09 | Defensive observation/monitoring lineage | USER-REPORTED | Exact source and interfaces |
| WARDEN-001 | D09 | Protection/guarding lineage | USER-REPORTED | Exact source and interface |
| ROYAL_GUARD | D09 | Protective control lineage | SOURCE-DERIVED / USER-REPORTED | Distinguish from controller and dispatcher |
| CRUCIBLE | D09, D11 | Challenge, test, and recovery lineage | SOURCE-DERIVED / USER-REPORTED | Pass 03 handoff source inaccessible |
| VERITAS | X, D09 | Verification/integrity lineage | USER-REPORTED | Exact implementation and relationship to VerificationEngine |
| RAVEN-001 / Rookery | D04, D09 | Defensive specialist/daemon organization | USER-REPORTED | Exact daemon manifests and execution contracts |
| ODIN, HUGINN, MUNINN, THORIN, VALKRA, KORVUS | D04, D09 | Specialist roles within Rookery lineage | USER-REPORTED | Role/identity/capability/assignment crosswalk |
| Eirwyn / ewiryn | D09, D11 | Healing/warden lineage | USER-REPORTED | Panther→Eirwyn transition and exact spelling |
| Panther | D09, D11 | Historical healing/warden lineage | USER-REPORTED | Preserve historical occurrence; external ZAI Shell is not Panther |
| EVEs | D05, D09 | Cognitive/affective or protective subsystem lineage | SOURCE-DERIVED / USER-REPORTED | Exact identity and function mapping |
| Thermal thresholds | D09, D11 | Resource/thermal constraints | USER-REPORTED / source-reported | 35/39/42/45°C conflicts; physical behavior unverified |

Thermal values are not consolidated into one threshold:
- 35°C: reported stub/historical value.
- below 39°C: nominal in one source.
- 39°C: throttle in one source.
- 42.0°C: freeze/veto in one source.
- 45°C: conflicting historical threshold.

## 11. Lifecycle and evolution occurrences

| Component / identifier | Domain | Functional responsibility | Evidence state | Open seam |
|---|---|---|---|---|
| Branch lifecycle | D02, D11 | DORMANT → RESOLVING → UNFOLDING → ACTIVE → CHECKPOINTING → RETRACTING → SEALED | PROPOSAL | No verified branch engine |
| Exceptional branch states | D02, D09, D11 | QUARANTINED, REJECTED, FAILED, SUSPENDED | PROPOSAL | Transition rules and recovery |
| BIRTH-01 | D10, D11 | Manifestation lifecycle | USER-REPORTED | Not located in bounded current-main search |
| YGGDRASIL | D08, D11 | Capability development/progression | USER-REPORTED / source-referenced | Exact progression criteria |
| GENESIS / OROGENESIS | D10, D11 | Creation/manifestation lifecycle stage | USER-REPORTED | Preserve distinct source meanings |
| INVOCATION | D10 | Bounded activation/request | USER-REPORTED | Must not imply authorization |
| AURAFRAME → MANIFESTATION | D10 | Manifestation expression | USER-REPORTED | UI excluded; execution boundary |
| SHATTERFRAME / RETURN | D10, D11 | Teardown/return and continuity | USER-REPORTED | 100-second field-clock claim requires source verification |
| PHOENIX continuity | D06, D11 | Continuity across return/recovery | USER-REPORTED | Distinguish from organism identity and execution |
| Ragnacoagulation / Alphßolve | D11 | Recomposition/restoration lineage | USER-REPORTED | Exact source definitions and relation |

## 12. Source register

Principal repository records referenced by this register:

1. `docs/architecture/FUNCTION_FIRST_CONJOINED_ORGANISM_2026-12-31.md`
2. `docs/architecture/NAMED_TITLE_SPACES_AND_ACTUAL_ORGANISM_ARCHITECTURE_2026-12-31.md`
3. `docs/recovery/CELLULAR_SOMATIC_CIRCULATION_REGENERATION_CROSSWALK_2026-12-31.md`
4. `docs/architecture/UNIFIED_ORGANISM_AND_KERNEL_BOUNDARY.md`
5. `docs/architecture/PANTHEON_CATALOG_EXECUTION_ADMISSION_RECONCILIATION_2026-12-18.md`
6. `docs/recovery/TOTALITY_RECOVERY_STRUCTURES_2026-12-09.md`
7. `docs/recovery/TOTALITY_LANGUAGE_ORGANISM_RECOVERY_DELTA_2026-12-10.md`
8. `docs/recovery/LEGACY_REGENESIS_SOURCE_INTAKE_2026-12-09.md`
9. `Lulu and Nunu/RECOVERY-CONTINUATION-2026-12-30-PASS-11.md`
10. `docs/architecture/kernel/UNIFIED_KERNEL_MASTER_ARCHITECTURE.md` on `recovery/unified-kernel-master-2026-12-31`
11. `docs/recovery/KERNEL_AUDIT_CROSSCHECK_2026-12-31.md` on `recovery/unified-kernel-master-2026-12-31`
12. Three NotebookLM architecture snapshots supplied in the 2026-12-31 conversation.

Source status note: repository records 1–9 were inspected at the main snapshot used for the synthesis; records 10–11 were inspected on the recovery branch. NotebookLM outputs are user-supplied/source-reported. The underlying NotebookLM source inventory was not fully enumerated in this pass.

## 13. Next recovery actions

1. Enumerate remaining NotebookLM sources and Drive pages.
2. Extract the six ZIPs, including all nested members, and record hashes.
3. Recover inaccessible Spiritual Chain, Crucible Pass 03, and docs.go.txt source artifacts.
4. Inspect private Lineage C and reproduce MEM-C-001/002/003 findings.
5. Locate CoagulaEngine, SolveVerifyCoagulaEngines, and all production callers.
6. Trace KernelEvaluationCoordinator from candidate branch through production wiring or mark it candidate-only.
7. Diff the three ReGenesis Python repositories by exact commit and file.
8. Trace every kernel token to the host adapter that consumes it and the independent result receipt that follows.
9. Reconcile the complete Pantheon roster and capability/skill assignments.
10. Recover the full language corpus and exact Unicode/glyph occurrences.
11. Trace every component occurrence to exact source path, commit/blob, line range, and transformation history before changing implementation ownership.

No source artifacts were deleted or rewritten. This register does not authorize code changes, builds, tests, deployment, runtime actions, or authority changes.

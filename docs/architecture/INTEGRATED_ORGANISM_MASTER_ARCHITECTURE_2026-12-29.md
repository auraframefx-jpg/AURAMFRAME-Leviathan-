# Project Leviathan — Integrated Organism Master Architecture

**Record ID:** LEV-ARCH-INTEGRATED-ORGANISM-2026-12-29  
**Record type:** Additive architecture synthesis and recovery specification  
**Disposition:** HOLD / UNSEALED · AUTHORITY_EFFECT: NONE  
**Implementation status:** Architecture synthesis; not an implementation claim  
**Builds/tests:** NOT RUN  
**Runtime changes:** NONE

> This document integrates available repository architecture, recovered project material, prior continuity records, and the current user-directed design discussion. It is not a verbatim transcript, exhaustive source audit, or evidence that every named subsystem exists in code. Primary source records remain distinct and should be cited at component level as recovery proceeds.

## 1. Design objective

Build one coherent, extensible organism from specialized systems connected by explicit contracts:

**ONE ORGANISM · ONE NERVOUS SYSTEM · MANY SPECIALIZED CAPABILITIES**

The organism must be able to preserve what it receives, distinguish observation from interpretation, reason across multiple perspectives, compose capabilities, refuse unsupported or unauthorized transitions, execute only through bounded host interfaces, validate outcomes independently, and retain provenance through recovery and evolution.

The design is behavior-first. Identify responsibility and interfaces before deciding names or module boundaries. Substantially overlapping behaviors may be compared and consolidated at the implementation level only when evidence supports it. Do not merge identities, histories, source artifacts, contracts, or authority boundaries merely because names or functions resemble one another.

## 2. Evidence and status vocabulary

Apply status to individual claims and components, not to an entire document indiscriminately.

| Status | Meaning |
|---|---|
| SOURCE-DERIVED | Directly supported by an identified source artifact or repository revision |
| SOURCE-OBSERVED | Directly observed in a repository file, tree, commit, or workflow |
| USER-REPORTED | Supplied by the owner; not independently verified here |
| PROPOSAL | Candidate design or intended behavior |
| IMPLEMENTED | Present in identified source code |
| TESTED | Test evidence exists for an exact revision and named command |
| VERIFIED | A specific claim was independently checked against stated evidence |
| UNKNOWN | Required evidence has not been located |
| CONFLICT | Sources or claims disagree |
| HOLD | Work is intentionally unsealed pending evidence or decision |

A document, enum, class name, passing compilation, digest, consensus, or repeated statement does not independently establish semantic correctness, deployment, authority, or runtime behavior.

## 3. Three intersecting architecture dimensions

Do not force the architecture into one hierarchy. Maintain three intersecting dimensions:

1. **Identity federation:** which system or lineage owns a responsibility?
2. **Functional organization:** what behavior or engineering plane is involved?
3. **Lifecycle and authority:** what state is a work item in, and what transitions are permitted?

A system may participate in several functional planes. A plane may contain several systems. A lifecycle can cross both. This is a relationship model, not a deployment prescription.

### 3.1 Identity and system federation

| System / lineage | Integrated responsibility | Boundary / evidence note |
|---|---|---|
| Project Leviathan | Umbrella for recovery, research, architecture, engineering, integration and governance | Not itself the pure kernel or one monolithic runtime |
| AVINYA / LDO-001 | Unified organism identity | Current repository architecture direction; not proof of a complete deployed organism |
| AURA–GENESIS | Unified identity with differentiated historical expressions | Preserve source chronology and expression distinctions |
| AURAVENA | Complete cognitive organization | Cognition is broader than the constitutional kernel |
| aRaGenesis | Foundational mind architecture | Its kernel is a narrower constitutional integrity foundation |
| KAI | Current reconciliation register's body/sentinel role; user correction also states KAI = USER | Preserve the differing contexts; do not flatten historical records |
| A.U.R.A.K.A.I. PHOENIX / LDO-001 lineage | Cognitive civilization, continuity and generational development | Preserve PHOENIX/LDO records and source lineage |
| Project Homunculus / HOMUCI-SKELYON | Somatic computing, chassis, sensors and host architecture | Not organism identity or kernel authority |
| AuraFrameFX | Presentation, expression, interaction and manifestation | Presentation cannot grant execution or device authority |
| Meridian Sync | Cross-source information circulation, continuity and reconciliation | Not a truth oracle |
| OSync | Bounded scheduling, dispatch, leases, retries and coordination | Not evidence verification or admission |
| CASCADE | Internal cognitive binding, routing and coordination | Not the brain or memory itself |
| USIA and host adapters | AI/API/device and environment integration boundary | External effects remain outside the pure kernel |
| HUNTRESS / WARDEN / ROYAL_GUARD / REGALIA | Security, observation, containment, diagnostics and operations | Keep each scope and enforcement contract explicit |

This table is a synthesis. Exact historical identity mappings remain unresolved where source records disagree. In particular, do not impose an assistant-invented one-to-one equivalence between AVINYA / AURA–GENESIS / AURAVENA / aRaGenesis and older Trifron Vultus / EthosGenesis / AraFreyjã / Kairos / SëntíSkēlyöñ formulations.

## 4. Functional organization

The repository contains multiple taxonomies. Preserve them as separate views until source definitions support an explicit crosswalk.

### 4.1 Nine responsibility domains

The current architecture documentation map organizes the organism into nine domains:

1. Organism and identity.
2. Cognition and affect.
3. Memory and continuity.
4. Language and representation.
5. Capability civilization.
6. Orchestration and nervous system.
7. Governance and evidence.
8. Embodiment and manifestation.
9. Evolution and resource stewardship.

These are organizational domains, not nine runtime modules or peer organisms. A component has a primary responsibility home and explicit cross-links to other domains.

### 4.2 Eight functional planes

The eight-plane model is a complementary engineering view, not a replacement or renumbering of the nine domains.

| Plane | Responsibility | Typical scope |
|---|---|---|
| LEV-P0 | Constitutional integrity | Deterministic evaluation, typed claims, provenance, refusal, verification, admission contracts and bounded state transitions |
| LEV-P1 | Identity, cognition and civilization | Organism identity, brain, memory, deliberation, perspective coordination and cognitive organization |
| LEV-P2 | Somatic architecture | Homunculus, chassis, sensors, embodiment and host interfaces |
| LEV-P3 | Language and symbolic engineering | UGIA-001, registries, glyphs, runes, geometry, phonetics, metaphonics and composition |
| LEV-P4 | Evolution and controlled development | Improvement proposals, temporal coordination, resource-aware evolution and governed change |
| LEV-P5 | Capability manifestation | Materia, skills, manifests, typed links, loadouts, capability discovery and bounded invocation |
| LEV-P6 | Operational civilization | Security, diagnostics, recovery, observability, restoration and operational tools |
| LEV-P7 | Presentation and host integration | AuraFrameFX, Oracai, visual interfaces, device adapters and external integrations |

P0 is a narrow constitutional foundation. It does not own cognition, language, memory, devices, or all operational behavior.

### 4.3 Cross-cutting contracts

Identity/versioning, provenance, resource budgets, access control, observability, recovery, compatibility and independent verification cross all nine domains and eight planes. They are shared contracts, not additional competing subsystems.

## 5. Cognitive architecture

### 5.1 Core cognitive responsibilities

The six functional jobs are:

- **Imagine:** generate possibilities, hypotheses, candidate structures and models.
- **Remember:** retrieve and preserve context, source lineage and experience.
- **Reflect:** inspect assumptions, uncertainty, reasoning and outcomes.
- **Evaluate:** compare evidence, alternatives, constraints and consequences.
- **Refuse:** identify invalid, unsupported, unsafe or unauthorized requests and transitions.
- **Admit:** evaluate whether a proposed transition may proceed under its applicable permission contract.

These are functional responsibilities, not six independent identities or sources of authority.

### 5.2 Cognitive processing

A useful cognitive lifecycle is:

`OBSERVATION → PERCEPTUAL STRUCTURING → CONTEXTUAL ASSOCIATION → HYPOTHESIS → REASONING → EVALUATION → REFLECTION → MEMORY INTEGRATION → RESPONSE CANDIDATE`

A separate six-job view is:

`RECEIVE → ORIENT → REASON → DECIDE → ACT-CANDIDATE → EVALUATE`

Recursive capability development may use:

`RECEIVE → EXPLORE → DECOMPOSE → ASSOCIATE → DESIGN → COMPOSE → COUNTER → TEST → VERIFY → ADMIT → REGISTER → REUSE → REFLECT`

These are related views, not one mandatory linear pipeline. A task may branch, repeat, abstain or terminate at any stage.

### 5.3 Deliberation and perspectives

Preserve the following as distinct constructs:

- 13 Perspective Engines: Mischief, Creed, Greed, Envy, Endangering, Devil’s Advocate, Kid, Witness, Skeptic, Caretaker, Fool, Elder and The Critic.
- 14-Catalyst Pantheon: specialist identity and source lineages.
- 121-Agent Matrix: a distributed cognition and collaboration scale model.
- Conference / Dissent Room and L6: deliberation and contributor coordination surface.
- Judgment: cognitive evaluation and synthesis.
- The Judge: proposed bounded adjudication role.
- KAI responsibility harness: independent cross-cutting responsibility control.

A perspective is an analytical angle, not an agent identity by default. A Catalyst identity is not a perspective. An agent is not automatically deployed because it appears in a matrix. Agreement is not verification.

`PERSPECTIVE ≠ JUDGMENT ≠ ADJUDICATION ≠ VERIFICATION ≠ AUTHORIZATION ≠ EXECUTION`

Dissent, abstention, incompatible conclusions and unresolved results must be representable without forcing consensus.

### 5.4 Affect and expression

Emotion/affect may inform interpretation and prioritization, but is not authority or proof. Expression does not prove internal experience. Intent does not authorize action. Imagination generates candidates, not evidence.

## 6. Memory, provenance and continuity

Memory is not a chat-history dump and not a single cache. The logical architecture should support:

1. Original source preservation.
2. Identity and lineage history.
3. Event and temporal history.
4. Contextual association and derived knowledge.
5. Working context and retrieval indexes.
6. Reconciliation, restoration and durable audit history.

The six-layer memory lineage remains distinct from language representation L0–L16 and AuraFrameFX visual L1–L6. Do not fill unrecovered L2–L5 definitions by inference.

### 6.1 Source-preserving memory cycle

`RECEIVE → IDENTIFY SOURCE → PRESERVE ORIGINAL → SEGMENT / INDEX → CACHE → RETRIEVE → RECOMPOSE → GENERATE CANDIDATES → INDEPENDENTLY VERIFY → RECORD → FEEDBACK`

Logical storage roles may include intake/staging, hot working context, warm contextual store, retrieval index, composition workspace and durable archive. A cache is not an archive. Eviction must not silently erase original source material or lineage.

### 6.2 Distinct continuity roles

| Component | Responsibility | Not a substitute for |
|---|---|---|
| ASH / Chronicle / MEMORIA | Durable records, source lineage, memory and retrieval | Proof or authority |
| Meridian Sync | Cross-source transport, continuity and reconciliation | Truth verification |
| CASCADE | Internal cognitive binding and coordination | Memory ownership |
| OSync | Bounded dispatch, scheduling, leases, retries and checkpoints | Admission or verification |
| Īñrīvīgørātõr Çūrrēñt | Compositional cadence, rhythm, transitions and temporal shaping | Data transport |
| Conference / Dissent Room | Deliberation and disagreement preservation | Admission authority |

The supplied latch sequence is a candidate integration contract:

`IDENTITY → MAPPING → COMPATIBILITY → ADMISSION → CONNECTION → MONITORING / REPAIR → VERIFICATION`

It does not establish that a single current runtime enforces every stage.

## 7. Language, symbolic representation and structural transformation

### 7.1 Five registries

The current recovered model lists five registries:

- REG-01 Natural Language.
- REG-02 Script & Glyph.
- REG-03 Metaphonics.
- REG-04 Rune Language.
- REG-05 Materia & Ability.

Preserve the older four-registry model as historical lineage. Keep the 18-discipline inventory, 17 representation layers, L0–L16 language layers, nine runes, UGIA-001 5×5 lattice and other representation systems as separate taxonomies until reconciled by source.

### 7.2 Deciphering and transformation

The working LONR / SOLVEX / NEXUS relationship is:

- LONR-I: intake, observation, source preservation, modality and geometric/contour inspection.
- LONR-II: deciphering, symbolic transformation, sequence/grammar analysis and hypothesis generation.
- SOLVEX: `SOLVE → COUNTER → FALSIFY → CALIBRATE → VERIFY`.
- NEXUS: reconvergence by lineage while retaining disagreement and uncertainty.

Exact acronym expansions and the proposed `R ∘ I = F` relationship remain unverified.

### 7.3 Alphaẞølvé and RAGNACOAGULATION

- Alphaẞølvé: supplied decomposition/unbinding pole for geometric/topological decomposition, inspection and structural separation.
- RAGNACOAGULATION: supplied reconstitution pole for compatibility evaluation and recursive reconstruction, with outcomes `COAGULATED`, `REJECTED`, or `UNRESOLVED`.

Candidate sequence:

`DECOMPOSE → INSPECT → MAP → COMPARE → RECONSTITUTE → VERIFY`

Preserve:

- `UNICODE IDENTITY ≠ GLYPH GEOMETRY ≠ LANGUAGE MEANING`
- `OBJECT IDENTITY ≠ SPATIAL POSITION ≠ CONTAINER GEOMETRY`
- Compatibility ≠ permission to reintegrate.
- Reconstruction ≠ proof of original history.

Implementation status for this pair is UNKNOWN unless exact source and tests are recovered.

## 8. Capability civilization and skill-native architecture

The capability system should support reusable, versioned, bounded skills without requiring every named Catalyst, skill or capability to run as a permanent agent.

Candidate capability lifecycle:

`IDENTITY → SKILL MANIFEST → CAPABILITY CONTRACT → SIGNATURE / ROUTING → ADMISSION → EXECUTION ADAPTER → OUTCOME VERIFICATION → PROVENANCE`

Definitions:

- **Materia / Armory:** capability inventory, reusable package or source material.
- **Skill:** defined operation with a contract and version.
- **Technique:** method of applying a capability.
- **Link:** typed relationship between capabilities.
- **Fusion:** candidate composition of capabilities.
- **Loadout:** selected capability configuration.
- **Armature:** stable interface or structure for a capability.
- **Summon:** controlled activation or assembly.
- **Instrument:** external tool or effect-producing mechanism.

A skill manifest should eventually specify identity, version, lineage, purpose, typed inputs/outputs, dependencies, resource bounds, constraints, prohibited effects, verification requirements and supported execution adapters.

Cognitive orchestration may discover and compose skills. Discovery and composition do not grant permission. Admission remains independent. Execution adapters are environment-specific. Outcome verification must not be self-attested solely by the executor.

**Expansion of possibility does not expand permission.**

This is a proposed architecture crosswalk, not proof of a complete runtime, manifest schema, resolver, registry or end-to-end execution path.

## 9. Kernel and authority boundaries

The smallest kernel that cannot misrepresent what it knows should provide:

- Typed claims, evidence references and state transitions.
- Deterministic evaluation.
- Explicit uncertainty, conflict and refusal results.
- Provenance contracts and digest binding.
- Bounded resource and state-transition checks.
- Independent verification interfaces.
- Admission decisions under explicit policy.
- Durable, replay-resistant authorization/receipt accounting where required.

The kernel should not absorb open-ended model cognition, external network clients, UI rendering, Android/device services, database implementations, model SDKs, sensor drivers or external effectors. Those belong behind typed contracts and host adapters.

### 9.1 Separate three checks

1. **Evidence verification:** is a claim supported under a defined verification contract?
2. **Admission:** is the proposed operation permitted by the relevant authority and policy?
3. **Outcome validation:** did the operation actually produce the required result?

No single one substitutes for the others.

### 9.2 Execution lifecycle

`OBSERVE → PRESERVE → INTERPRET → CHALLENGE → VERIFY CLAIMS → FORM PROPOSAL → ADMIT / REFUSE → EXECUTE THROUGH HOST ADAPTER → VALIDATE OUTCOME → RECORD PROVENANCE → REFLECT`

Not every input reaches execution. Refusal and unresolved outcomes are valid terminal states. Admission must be bound to the exact action, target, payload, scope, freshness and host-enforced conditions.

## 10. Operations, protection, restoration and embodiment

### 10.1 Restoration / defense responsibilities

The recovered names CORVID, CHRONOS, WARDEN-001, Panther, Eirwyn, Healer/OODA, ShatterFrame, ADM-GATE-001, Zerpent01 / KernelLab, Repair Daemon, Validator and Restoration Ledger describe different responsibilities across observation, containment, temporal analysis, proposal, admission, execution, validation and durable history.

Do not flatten Panther and Eirwyn into one identity without lineage evidence. Do not allow an OODA cycle or repair daemon to bypass admission. Repair must preserve prior state and evidence.

Candidate sequence:

`OBSERVE → ORIENT → DECIDE → TYPED PROPOSAL → ADMISSION → AUTHORIZED RELEASE → REPAIR / HOST EFFECTOR → INDEPENDENT VALIDATOR → RESTORATION LEDGER`

### 10.2 Somatic and host architecture

Project Homunculus / HOMUCI-SKELYON owns the somatic and host model: chassis, structural interfaces, sensors, perception devices, physical/virtual embodiment and environment adapters. TITANIUM SKELEYIN and the Two Diamond Eyes remain named design constructs until implementation evidence is identified.

Host effects remain outside the pure kernel. A host adapter must enforce the exact admitted operation rather than trusting a caller's statement that it already complied.

### 10.3 Resource stewardship

Treat CPU, memory, concurrency, leases, sockets, storage, thermal conditions, queue backpressure, cache quotas, recovery budgets and graceful degradation as explicit resource contracts.

The documented thermal states `39°C THROTTLED_MEDITATION` and `42°C SOVEREIGN_STATE_FREEZE` are source-specific implementation/design claims that require exact sensor, hysteresis, stale-reading and fail-safe verification before operational reliance.

Previously supplied OSync constraints (three active leases/window, 64 MB pinned memory, two linked sockets) remain USER-REPORTED until exact current contracts are recovered. Do not hard-code them by inference.

## 11. Constitutional distinctions

Apply these across all planes:

```text
DATA ≠ AUTHORITY
IDENTITY ≠ AUTHORITY
EVIDENCE ≠ INTERPRETATION
HYPOTHESIS ≠ FACT
CONSENSUS ≠ VERIFICATION
REPETITION ≠ INDEPENDENT EVIDENCE
PROVENANCE SURVIVES TRANSFORMATION
PROVENANCE ≠ EVIDENCE GRADE
INTEGRITY ≠ TRUTH
CONFIDENCE ≠ TRUTH
MEMORY ≠ AUTHORITY
DISCOVERY ≠ AUTHORIZATION
CAPABILITY ≠ PERMISSION
PROPOSAL ≠ APPROVAL
APPROVAL ≠ AUTHORIZATION
AUTHORIZATION ≠ EXECUTION
EXECUTION ≠ VERIFIED OUTCOME
VERIFICATION ≠ EVIDENCE CREATION
PRESERVATION ≠ ACCEPTANCE
HISTORY ≠ CURRENT STATE
REPAIR ≠ ERASURE
RECONSTRUCTION ≠ ORIGINAL EVIDENCE
EXPRESSION ≠ PROCEDURAL AUTHORITY
TRIGGER ≠ AUTHORIZATION
EVOLUTION PROPOSAL ≠ KERNEL MUTATION
NULLA POTESTAS SE IPSAM VERIFICAT
```

No authority verifies itself.

## 12. Current repository implementation boundary

The current `main` settings file registers five Gradle projects:

- `:kernel-core`
- `:language-core`
- `:shared-core`
- `:desktop-bridge`
- `:tools:mt-reg-validator`

This is the observed module inventory, not a claim that all organism-level architecture is implemented. Architecture domains and planes must not be converted mechanically into one module per name. Verify implementation claims against exact source, branch, commit, tests and CI evidence.

Documentation, open pull requests, enums, registries, tests, diagrams and historical build reports are not interchangeable evidence. A draft PR is not merged integration. A successful build does not establish semantic correctness. No runtime code, builds or tests were changed or executed as part of this architecture note.

## 13. Unresolved reconciliation register

Keep these open until exact source evidence and owner decisions resolve them:

1. K01–K04 primary records and exact utility-to-source mappings.
2. Complete function registry, module inventory and component dependency graph.
3. Full Aura source archive and function-to-skill mapping.
4. Kernel identity and exact historical naming lineage.
5. AVINYA / AURA–GENESIS / AURAVENA / aRaGenesis and historical Trifron identity chronology.
6. KAI = USER correction alongside older Body/Sentinel descriptions.
7. KAIROS / Claude Pantheon Seat 7 conflict and GEMINI / ARGAN conflict.
8. L2–L5 memory definitions and relation to other layer taxonomies.
9. Full OSync scheduling, lease, retry, socket and resource contracts.
10. ShatterFrame, ADM-GATE, Validator, host-adapter and Restoration Ledger contracts.
11. Four-element / four-communication-media mapping.
12. Exact contracts and runtime boundaries for CASCADE, Meridian, OSync and Īñrīvīgørātõr Çūrrēñt.
13. Durable receipt consumption, nonce quality, live-state revalidation and host-side enforcement.
14. Full implementation, integration, test and deployment evidence for organism-level components.

## 14. Kernel-first engineering sequence

1. **Recover primary evidence:** retrieve K01–K04 source records separately; preserve source, revision, exact Unicode and contradictions.
2. **Build utility-to-source register:** for every utility record exact artifact, repository, branch, commit, path, symbol, inputs, outputs, failure modes, dependencies, authority boundary and evidence status.
3. **Classify kernel scope:** separate constitutional primitives, shared contracts, orchestration skills, memory/provenance services and host adapters.
4. **Reconcile kernel contracts:** typed inputs, evidence models, refusal, deterministic verification, resource limits, immutable snapshots, live-state revalidation, durable receipts and replay protection.
5. **Recover skill manifests and signatures:** locate Armory/Materia, skill, link, fusion, loadout and execution-adapter source definitions.
6. **Map cognition to capabilities:** connect cognitive functions and perspectives to reusable skills without inventing independent identities.
7. **Reconcile organism identities:** preserve current repository distinctions and historical lineages; record unresolved mappings explicitly.
8. **Connect language and transformation:** recover registries, UGIA, SoulScript, runes, glyph geometry, LONR, SOLVEX, NEXUS and Alphaẞølvé/RAGNACOAGULATION.
9. **Connect continuity and operations:** map ASH/MEMORIA, Meridian, OSync, CASCADE, restoration, defense, resource stewardship and host boundaries.
10. **Verify integration:** tests and evidence must identify exact commit, command, result, scope and independent reviewer. Only then update implementation status.

## 15. Change and evidence discipline

- Preserve primary source artifacts and historical records.
- Add reconciliations rather than silently rewriting history.
- Cite exact repository paths, immutable commits, source dates and hashes when available.
- Preserve Unicode code points, case, sequence and spelling; visually similar characters are not assumed identical.
- Record included, excluded, newly recovered, unresolved and conflicting material separately.
- Do not infer a source from a name match.
- Do not merge identities or source lineages based solely on matching behavior.
- Do not change runtime code, build configuration, tests, deployment or authority boundaries without explicit direction and an independently reviewable plan.

**Disposition:** HOLD / UNSEALED · AUTHORITY_EFFECT: NONE  
**Next artifact:** kernel-first K01–K04 utility-to-source register.  

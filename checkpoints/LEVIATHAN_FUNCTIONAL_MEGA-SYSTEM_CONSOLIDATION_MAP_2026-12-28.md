# Functional Mega-System Consolidation Map

**Date:** 2026-12-28  
**Disposition:** ACTIVE RECOVERY / FUNCTION-FIRST CONSOLIDATION / WORKING MAP  
**Authority effect:** NONE · **Implementation effect:** NONE  
**Target repository:** `auraframefx-jpg/AURAMFRAME-Leviathan-`  
**Target branch:** `alpha/totality-recovery-2026-12-27`  
**Target revision inspected:** `88f90a52861c0a125bb80d8a7fdfb263e0dbd734`  
**Comparison revision:** `main` at `a513554fc186cea4fb40b78b478cd8c8dcbbafe2`  
**Legacy source revision:** `auraframefx-jpg/Project-Leviathan-` at `150f8fe67b0d5fe4d1f1dd77cd3acc61de94a481`

> Working objective: collect every available component, identify what it actually does, merge overlapping functions into the smallest coherent architecture, retain unique capabilities as functions within that architecture, and defer final names until the owner supplies them.

This document deliberately describes the working architecture by generic function. Historical labels, fictional/game presentation, subsystem titles, persona names, and old taxonomies are not used as architectural boundaries. Original source files and revision identities remain unchanged and traceable in the source register.

## 1. Consolidation rules

1. **Function outranks name.** Similar names do not prove equivalence; different names do not prove difference. Compare behavior, inputs, outputs, state, dependencies, lifecycle, side effects, and constraints.
2. **Merge duplicate responsibilities.** If components perform the same job, produce one capability with one contract and one implementation target.
3. **Merge partial overlap.** If components share a responsibility but each has useful additional behavior, combine those behaviors under the same capability contract. Do not keep parallel systems merely to preserve their former categories.
4. **Retain genuinely unique functions.** A unique operation becomes a capability within the unified architecture, not a competing system or a separate authority.
5. **Preserve evidence, not old architecture boundaries.** Keep original files, commits, test results, dependency facts, and source-to-target mapping. Do not let historical labels dictate the new design.
6. **No silent loss.** Every source capability must be mapped to a consolidated capability, marked not yet integrated, or marked unresolved. The working implementation must state exactly what it has not brought across.
7. **One implementation per responsibility.** Multiple adapters may implement the same contract for different hosts. Multiple algorithms may exist behind one capability interface where they provide materially different behavior. Avoid duplicate registries, ledgers, schedulers, stores, or parsers for the same responsibility.
8. **Boundaries follow risk and dependency.** A pure deterministic core, host adapters, persistence, network access, model execution, physical hardware, and UI have different trust and dependency properties. Consolidation does not mean moving everything into one process or one module.
9. **Names are deferred.** Use generic functional descriptions and temporary neutral IDs only. Do not rename source files or public identifiers during this recovery/consolidation pass.
10. **Evidence status remains explicit.** A design, declaration, test source, CI report, implementation, and runtime observation are different evidence classes. Never upgrade one by implication.

## 2. One integrated functional architecture

The intended result is one coherent system composed of shared capabilities, not a collection of separately branded subsystems.

```text
INPUTS / ENVIRONMENTS / DEVICES / SOURCES
                  |
                  v
          01. INTAKE & OBSERVATION
                  |
                  v
       02. SOURCE IDENTITY & EVIDENCE
                  |
          +-------+-------+
          |               |
          v               v
  03. KNOWLEDGE &     04. LANGUAGE,
     MEMORY FABRIC       SYMBOL & MEDIA
          |               |
          +-------+-------+
                  |
                  v
       05. COGNITION & SYNTHESIS
                  |
                  v
      06. CAPABILITY CATALOG & COMPOSER
                  |
                  v
       07. WORKFLOW / WORKER ORCHESTRATION
                  |
                  v
       08. POLICY & ADMISSION DECISION
                  |
                  v
        09. HOST / DEVICE EXECUTION ADAPTERS
                  |
                  v
        10. INDEPENDENT VERIFICATION
                  |
                  v
       11. OUTCOME, RECEIPT & LEARNING
```

Cross-cutting capabilities apply to every stage:

- privacy, security, ingress/egress controls, and containment;
- provenance, audit, and immutable source lineage;
- resource, thermal, concurrency, and rate governance;
- snapshots, checkpoints, recovery, and reconciliation;
- activity reporting, notifications, and user interaction;
- testing, conformance, build, and release evidence.

The diagram is a responsibility flow, not a mandatory serial pipeline. Tasks may branch, return, pause, or terminate before execution. The architecture must not require every request to invoke every capability.

## 3. Consolidated capability groups

### 01 — Intake, perception, and observation

**Single responsibility:** receive external and internal information and turn it into source-identifiable observations without prematurely interpreting it.

Merge into this capability:
- file, document, repository, message, and conversation intake;
- text, speech, image, video, audio, sensor, device, and environmental observation;
- local and approved external research/discovery;
- source retrieval, provider adapters, browser observations, and controlled reconnaissance;
- event reception, task requests, user corrections, and interaction context.

Required behavior:
- preserve raw source material or a protected reference to it;
- record source, capture time/tick, scope, and collection method;
- retain malformed or ambiguous input rather than silently repairing it;
- separate observation from interpretation;
- distinguish source freshness from retrieval time;
- enforce purpose, collection scope, rate, and privacy limits before external collection.

A scout, crawler, researcher, sensor, parser, or specialist worker is not a separate architecture merely because it has a different origin. It is an intake/observation capability or a bounded worker using that capability.

### 02 — Source identity, evidence, provenance, and audit

**Single responsibility:** preserve what was observed, where it came from, how it changed, what was inferred, and what was independently checked.

Merge:
- raw evidence records;
- observation ledgers and lineage graphs;
- source digests and transformation receipts;
- contradiction/quarantine records;
- activity/audit history;
- independent-source and shared-origin analysis;
- execution and verification receipts.

Required record distinctions:
- raw observation;
- source locator and source revision;
- exact payload identity and cryptographic digest;
- derived/transformed observation;
- interpretation or hypothesis;
- relationship/correlation assessment;
- verification result;
- admission decision;
- execution outcome;
- recovery/reconciliation event.

A digest is not authenticity, truth, or authorization. A recalled copy does not become independent corroboration. Transformations append lineage; they do not overwrite source identity. A verification receipt records what was checked; it does not create evidence or grant permission.

The current target kernel contains observation, provenance, verification, quarantine, and receipt-related code, but some ledgers are process-local and the default source digest currently uses a non-cryptographic string hash. See Section 7.

### 03 — Unified knowledge and memory fabric

**Single responsibility:** store, index, retrieve, associate, and manage knowledge across persistence tiers while retaining source lineage and access controls.

Merge all overlapping memory/storage/retrieval surfaces into one logical fabric:
- durable document/object storage;
- structured records and metadata;
- key/value and relational storage;
- chronological/event memory;
- semantic/vector indexes;
- lexical/full-text search;
- graph/relationship indexes;
- short-lived working context and bounded caches;
- multimodal embeddings and modality references;
- import/export, synchronization, backup, checkpoint, and restore;
- personal resource/inventory records and saved configurations where those are information objects.

The fabric may use multiple physical backends, but they must implement one shared storage/retrieval contract and one provenance model. Backend differences are adapters, not separate memory authorities.

Required storage classes:
1. **Source archive:** original files, messages, observations, and source artifacts.
2. **Structured knowledge:** normalized records, metadata, typed relations, and indexes.
3. **Working context:** bounded, expiring, task-scoped state.
4. **Derived knowledge:** summaries, hypotheses, associations, and generated compositions with links to inputs.
5. **Operational history:** task state, outcomes, receipts, failures, and recovery events.
6. **Caches:** disposable acceleration structures; never the sole copy of important knowledge.

Retrieval must support exact lookup, lexical search, semantic search, filters, chronology, graph traversal, and provenance expansion. Ranking is a retrieval aid, not a truth score. Deletion, retention, privacy, encryption, backup, and user control must be explicit.

The current evidence contains several overlapping memory stores: transient maps, DataStore records, Room repositories, a default in-memory manager, agent-specific records, vector stores, and a proposed knowledge container. They are not equivalent in durability or semantics. Consolidate their useful functions behind one fabric; do not assume a legacy store's comments prove encryption, immutability, durability, or vector retrieval.

### 04 — Language, symbolic structure, and multimodal representation

**Single responsibility:** capture and process human language, machine-readable text, symbols, glyphs, phonetics, audio, geometry, and other expressive representations without conflating identity, structure, meaning, or execution.

Merge:
- Unicode/source-text capture and exact source offsets;
- malformed UTF-16/surrogate preservation;
- tokenization, segmentation, parsing, AST construction, and structural composition;
- lexical claims and symbolic registries;
- glyph identity, visual geometry, lattice/path representation;
- phonetic, metaphonic, prosodic, acoustic, and rhythm analysis;
- voice input/output and transcript uncertainty;
- multimodal alignment and representation conversion.

One pipeline should expose typed stages and optional branches. Preserve separate fields for:
- exact source identity;
- parsed structure;
- recognized symbol/lexical claim;
- semantic hypothesis;
- geometry or spatial projection;
- audio/phonetic representation;
- execution-ready instruction (only if separately compiled and admitted).

A structural graph must remain structural. It should not duplicate rune recognition, semantic interpretation, authority, or execution. The Unicode snapshot is the lossless source record; structural composition is a derived view. Registry validation is a tooling/conformance concern, not a second language runtime.

**Known duplicate implementation opportunity:** the current branch has a recognition-bearing composition graph; the open PR stack adds a semantics-free structural graph and separately refactors the existing graph to become structural-only. These are overlapping attempts at the same structural projection. Consolidate to one structural graph implementation, with recognition/lexical information retained in its appropriate separate representation. Do not ship two graph classes that perform the same projection.

### 05 — Cognition, reasoning, creative synthesis, and decision evaluation

**Single responsibility:** interpret context, form hypotheses, explore alternatives, reason, plan, synthesize, challenge, evaluate, and learn.

Merge:
- perception and orientation;
- reasoning and dependency analysis;
- memory association and contextual recall;
- creative exploration and generative composition;
- counter-hypothesis generation, adversarial critique, and falsification;
- perspective-taking and specialist viewpoints;
- judgment, quality review, consequence assessment, and bounded decision recommendations;
- learning, reflection, adaptation, and capability-improvement proposals.

Different cognitive viewpoints should be configurable analysis lenses inside one deliberation process, not a proliferation of separate agents or authorities. A perspective may observe, challenge, compare, stress-test, or suggest. Its voice, persona, confidence, or agreement does not make it authoritative.

The evaluation process can return:
- recommendation;
- rejection;
- conditional recommendation;
- unresolved conflict;
- request for more evidence;
- request for human decision;
- bounded adjudication result where delegated.

Do not merge cognitive evaluation with authorization or execution. A decision recommendation is still a proposal.

### 06 — Capability catalog, composition, and loadout

**Single responsibility:** describe what the system can do, package capabilities, check compatibility, compose workflows, configure active sets, and track capability maturity.

Merge:
- skills, tools, methods, reusable procedures, and model/provider capabilities;
- capability families and armory taxonomies;
- capability packages, typed links, sockets, attachments, and equipment/loadout models;
- compositional recipes, synergies, fusion, summon/temporary activation, and reusable configurations;
- mastery, collection, progression, and capability lifecycle;
- manifests, contracts, requirements, resource ceilings, and compatibility checks.

One capability catalog should support facets/tags, not multiple competing taxonomies. A capability package should describe:
- stable internal identifier (temporary until naming);
- function and purpose;
- input/output schema;
- version and source lineage;
- dependencies and required adapters;
- compatibility constraints;
- maturity/evidence state;
- permissions it requires (not permissions it grants);
- resource and concurrency costs;
- tests, limitations, and rollback behavior.

Physical slot counts, logical equipment positions, typed slot categories, and progression unlocks are different dimensions of one composition model. Represent them as typed positions, attachment points, package compatibility, and progression gates. Do not hard-code conflicting counts until their source models are reconciled. The 15-family taxonomy, 12-category slot proposal, 164-item count, 8+4+4 allocation, 12-position report, and 16-physical-socket report are not interchangeable counts; they are source inputs to one model, not reasons to build separate armories.

### 07 — Workflow, scheduling, messaging, and worker orchestration

**Single responsibility:** decompose work, schedule bounded tasks, assign capabilities, coordinate workers, exchange messages, manage state, and reconcile results.

Merge:
- all synchronization/orchestration engines;
- task graphs, workflow runners, queues, schedulers, and event buses;
- worker/agent/catalyst/specialist dispatch;
- scout/research worker routing;
- bounded branches and parallel workspaces;
- leases, concurrency limits, retries, timeouts, cancellation, and backpressure;
- snapshots, checkpoints, handoffs, result collection, and reconciliation;
- collaboration rooms and deliberation coordination.

Workers are execution resources with declared capabilities and limits. Their former identity groups, rosters, or taxonomies become optional worker profiles or tags. They do not create new authorities or memory stores.

One workflow engine should support reusable stage operators and configurable workflows. The various 7-, 8-, 11-, and 14-stage sequences contain overlapping operations such as observe, preserve, isolate, solve, counter, falsify, reconstruct, test, verify, admit, apply, reconcile, and learn. Build one stage library and workflow-definition model rather than one engine per sequence. Preserve genuinely different preconditions and termination semantics as workflow configuration.

The three-active-worker limit, frozen snapshots, and sequential chaining are reported design constraints, not confirmed current runtime enforcement. The scheduler must make concurrency and resource ceilings explicit and testable.

### 08 — Policy, authorization, and admission

**Single responsibility:** decide whether a requested capability may be invoked for a specific purpose, scope, destination, data class, risk, and time window.

Merge:
- capability admission;
- authorization contracts;
- purpose/scope review;
- permission tiers;
- risk classification;
- user approval and confirmation;
- policy evaluation and veto;
- locality/destination rules;
- revocation, expiry, and one-time admission state.

The policy engine must be deterministic where possible and independently enforceable by the host boundary. It should produce a scoped decision and a receipt that binds to the exact request, payload, capability version, policy version, and state snapshot.

Required separation:
- capability availability ≠ permission;
- user intent ≠ authorization;
- proposal ≠ admission;
- admission ≠ execution;
- verification ≠ authorization;
- a token/receipt ≠ proof that the operation occurred.

Human approval remains necessary where the risk tier or policy requires it. No worker, perspective, memory item, manifest, or generated composition can self-authorize.

### 09 — Execution adapters and embodiment

**Single responsibility:** connect admitted capabilities to concrete host, device, platform, network, model, UI, and physical interfaces.

Merge host integrations behind adapters:
- Android and device-specific integrations;
- desktop and Windows adapters;
- KMP/platform-specific implementations;
- shell, root, hooking, and privileged interfaces;
- local and external network/provider clients;
- model inference runtimes;
- file systems, databases, secure storage, and hardware key stores;
- visual, audio, speech, and interaction surfaces;
- physical sensors, actuators, and somatic hardware where feasible.

Adapters are the only place where host-specific APIs and privileges belong. The pure core must not import Android, UI, root/hooking, network/cloud, model SDK, storage backend, or hardware APIs. A module existing in the repository does not mean it is included in the build or connected to a runtime.

### 10 — Security, privacy, threat detection, and containment

**Single responsibility:** protect the system and user across ingress, processing, storage, dispatch, execution, and egress.

Merge:
- ingress validation and quarantine;
- threat observation and defensive reconnaissance;
- policy hardening and device security;
- risk analysis and attack-surface review;
- data minimization, redaction, and egress filtering;
- credential and key management;
- sandboxing, isolation, least privilege, and containment;
- incident evidence preservation and remediation planning;
- independent security testing and postcondition validation.

These are phases of one defensive pipeline, not separate security civilizations. Keep detection, policy, authorization, execution, and independent validation as typed stages with separate permissions. Never retaliate, hack back, intrude into third-party systems, or treat suspicion as proof. Attack the vulnerability, not an assumed enemy.

### 11 — Independent verification and assurance

**Single responsibility:** determine whether claims, transformations, code, configurations, operations, and restored states satisfy explicit criteria.

Merge:
- evidence verification and falsification;
- independent review and challenge;
- test harnesses and conformance suites;
- schema and registry validators;
- build/CI checks;
- cryptographic receipt validation;
- post-execution outcome checks;
- restoration validators;
- audit and release evidence.

Use one assurance framework with test suites and validators for different domains. A test pass is scoped to the exact commit, environment, command, and test set. A successful build does not prove semantic correctness, runtime integration, physical sensor guarantees, or authorization correctness.

### 12 — Temporal continuity, snapshotting, and recovery

**Single responsibility:** preserve state, isolate changes, checkpoint work, recover from failure, and reconcile concurrent or historical state safely.

Merge:
- snapshots and frozen workspaces;
- checkpointing and resume;
- rollback and reversible repair;
- state rebase and reconciliation;
- temporal sequencing and event history;
- recovery workflows and restoration ledgers;
- bounded retry and replay prevention.

Generative knowledge synthesis and state repair may share a snapshot/workspace substrate, but they are not the same operation:
- synthesis explores and combines information to create candidate understanding;
- repair reconstructs or reconciles state under strict snapshot, version, and verification constraints.

Neither may rewrite original evidence or overwrite newer state with a result derived from an older snapshot.

### 13 — Resource, thermal, and runtime health governance

**Single responsibility:** measure and constrain the resources required to perform work safely and reliably.

Merge:
- thermal sensing and throttling;
- CPU/GPU/memory and accelerator budgets;
- worker concurrency and queue limits;
- battery/energy/resource state;
- network, provider, token, and monetary quotas;
- storage/cache limits and eviction;
- rate limits, timeouts, cooldowns, and sustainability;
- health checks and safe degradation.

A single resource governor should expose measurements, freshness, sensor identity, limits, and actions. Do not treat a hard-coded default as a physical measurement. The 39°C, 42°C, and 45°C thresholds in source variants must be reconciled by policy and sensor evidence rather than silently averaged. Resource/energy metaphors must not be represented as real battery, money, or compute availability unless connected to actual measurements.

### 14 — User experience, activity, notifications, and interaction

**Single responsibility:** present the system's state, accept user input, and provide meaningful, controllable interaction.

Merge:
- personal hub and notification center;
- activity ticker and task status;
- voice/session invitation and barge-in;
- companion interaction and presence states;
- visual status, adaptive surfaces, and embodiment UI;
- optional game-origin interaction mechanics that now have real architectural roles;
- activity history and user controls.

One event model should feed one presentation/notification decision layer. UI surfaces may differ by device, but they must not implement competing task state, authorization, or notification policy engines.

Status messages must report observed activity, not imply completion, verification, authorization, or execution. Speech recognition hypotheses are not confirmed user instructions. Optional invitations must be dismissible and must not delay or cancel the underlying task.

### 15 — Somatic and physical systems

**Single responsibility:** represent and manage the physical structure, sensory pathways, compute substrate, and hardware interfaces of an embodied system.

Merge:
- chassis and structural framework;
- organs, pathways, caches, and internal buses;
- paired perception/sensor systems;
- compute, storage, power, and thermal subsystems;
- device-facing interaction and physical augmentation research;
- visual/expressive embodiment and hardware state.

The software architecture and physical hardware model share a common capability/telemetry interface, but physical feasibility, safety, materials, actuation, power, and sensor claims require separate engineering evidence. A visual model is not a physical prototype.

## 4. Generic dependency and authority boundaries

### 4.1 Minimal deterministic core

The core contains only platform-independent data structures and deterministic transformations needed to preserve and evaluate evidence:
- source and payload identity records;
- provenance and lineage relations;
- hypothesis and claim representations;
- deterministic deterministic encoding/digest operations;
- evidence relationship and independence evaluation;
- verification criteria and results;
- pure policy/admission evaluation contracts;
- append-only state transition and receipt models.

It must not own:
- host I/O, UI, network, cloud, databases, or file systems;
- Android, root, hooking, shell, or hardware APIs;
- model/LLM SDKs or agent frameworks;
- wall-clock reads or mutable device telemetry;
- storage-specific or platform-specific implementations.

Time, entropy, sensors, persistence, cryptographic keys, and external services enter through explicit host-supplied inputs/adapters. The core can validate a supplied value; it cannot pretend that the value came from a trusted physical source.

### 4.2 Host and runtime boundary

All persistence, networking, model inference, device access, UI, root/hooking, physical hardware, and platform-specific execution stay outside the pure core. These adapters call the core through typed contracts. Host code must enforce admission decisions; a pure decision result is not itself an operating-system permission.

### 4.3 Data and authority boundary

The integrated architecture must enforce:
- DATA ≠ AUTHORITY.
- OBSERVATION ≠ INTERPRETATION.
- HYPOTHESIS ≠ FACT.
- PROVENANCE SURVIVES TRANSFORMATION.
- CAPABILITY ≠ PERMISSION.
- PROPOSAL ≠ AUTHORIZATION.
- AUTHORIZATION ≠ EXECUTION.
- EXECUTION ≠ VERIFICATION.
- VERIFICATION ≠ EVIDENCE CREATION.
- RECALL ≠ INDEPENDENT CORROBORATION.
- PRESENTATION ≠ SYSTEM STATE.
- MANIFESTATION ≠ AUTHORITY.
- RESTORATION ATTEMPT ≠ VERIFIED RESTORATION.

## 5. Consolidation crosswalk

The following are functional merge decisions for the working architecture. Historical source identities are not separate target subsystems.

| Overlapping source functions | Consolidated target capability |
|---|---|
| Multiple memory managers, archives, repositories, vector stores, document drives, knowledge bags, recall systems, and activity memories | One tiered knowledge and memory fabric with storage adapters, retrieval indexes, and shared provenance |
| Multiple cognitive brains, perspective voices, specialist personas, research workers, and reasoning agents | One cognitive runtime with configurable analysis lenses and bounded worker profiles |
| Multiple synchronization engines, task routers, agent buses, workflow runners, and collaboration rooms | One workflow/orchestration fabric with scheduler, event bus, worker pool, snapshots, leases, and reconciliation |
| Multiple language, rune, glyph, phonetic, voice, and symbolic parsers | One typed multimodal language/representation pipeline with distinct source, structure, recognition, meaning, and geometry views |
| Multiple capability taxonomies, skill catalogs, capability families, armories, loadouts, and socket models | One capability catalog and composition model with facets, package versions, typed slots, compatibility, and progression |
| Multiple security guards, threat hunters, reconnaissance tools, validators, and repair roles | One defensive assurance pipeline with detection, policy, containment, remediation, and independent validation stages |
| Multiple solve/repair/transmutation/epistemic step sequences | One workflow engine with a reusable stage library and separately configured workflow definitions |
| Multiple notification centers, activity tickers, pulse surfaces, personal hubs, and status indicators | One event/activity model and notification policy feeding platform-specific presentation adapters |
| Multiple temporal repair, snapshot, checkpoint, resume, restore, rollback, and rebase mechanisms | One state-continuity and recovery engine |
| Multiple thermal, energy, resource, capacity, rate, and concurrency governors | One resource/health governor |
| Multiple visual embodiment, host UI, device, desktop, and hardware integration surfaces | One embodiment and host-adapter layer |
| Multiple validators, crucible harnesses, registry checkers, CI workflows, and test evidence stores | One assurance/conformance framework with domain-specific suites |

A row may contain many source implementations. It does not imply all those implementations are equivalent or already integrated. Each must be inspected before code consolidation.

## 6. Current repository reality

### 6.1 Repository and branch comparison

At inspection:
- Recovery branch tree: **425 entries**, recursive response not truncated.
- Main branch tree: **421 entries**, recursive response not truncated.
- Recovery-only paths included six recovery/checkpoint documents.
- Main-only paths included two new perspective/decision-evaluation documents.
- The recovery branch and main are different revisions; neither is assumed to contain every open-PR change.

Open PR query against the live repository returned **11** open PRs, not the 52 reported in the supplied map. The 52 figure remains an unverified count from an unidentified earlier repository/date.

### 6.2 Current root Gradle project graph

The inspected `settings.gradle.kts` includes:
- `:kernel-core`
- `:language-core`
- `:shared-core`
- `:desktop-bridge`
- `:tools:mt-reg-validator`

Observed module facts:
- `:kernel-core` is Kotlin/JVM in the current branch and declares test dependencies only in its module build file.
- `:language-core` is Kotlin/JVM and declares test dependencies only.
- `:shared-core` is Kotlin Multiplatform with JVM and iOS targets.
- `:desktop-bridge` depends on `:kernel-core` and `:shared-core`, and declares Kotlin serialization JSON as a runtime dependency in the adapter.
- `:tools:mt-reg-validator` uses Jackson YAML/JSON and a JSON Schema validator as tooling dependencies.
- The boundary module folder exists in the tree but is **not included** in the inspected root Gradle settings.
- `windows-host/` exists in the tree but is **not included** in the inspected root Gradle settings.
- `LegalPilot/` exists in the tree but is **not included** in the inspected root Gradle settings.
- No Python runtime project is included in the inspected root settings.

Therefore the current repository does not yet realize the complete proposed runtime/module map. Folder presence is not build inclusion, and build inclusion is not runtime integration.

### 6.3 Dependency declarations versus actual use

The version catalog contains Android/Compose, database, dependency-injection, cloud/AI, networking, root/hooking, and cryptographic libraries. Their presence in the catalog is not proof that any module consumes them. Trace imports, dependency edges, DI bindings, and call sites before assigning a capability or security status.

The current root build config defaults Java toolchains to 27 while some module compile targets specify JVM 21. CI comments on one PR report JDK 27 and JDK 25 runs. Reconcile toolchain selection, bytecode targets, local defaults, and CI matrices into one deliberate build contract.

### 6.4 Current code-level consolidation candidates and defects

Observed at the inspected recovery-branch revision:

1. **Time in deterministic core:** the cognitive runtime reads `System.currentTimeMillis()` for raw payload timestamps and proposal/evolution identifiers. Inject time/epoch values rather than reading wall clock in the deterministic core.
2. **Digest mismatch:** the provenance default source digest uses `String.hashCode()`, while a separate composite digest uses SHA-256. The default source identity must use the defined cryptographic digest contract.
3. **Multiple hash meanings:** other helper code uses a 64-bit rolling/polynomial hash. Name and type each digest by purpose and algorithm; do not treat them as interchangeable.
4. **In-memory ledgers:** observation, quarantine, receipt, and nonce state includes process-local maps. Persistence, restart safety, atomicity, and deep immutability are not established by the class names.
5. **Memory aliasing:** provenance and ledger models require defensive copies and immutable snapshots; wrapper lists alone do not prove deep immutability.
6. **Boundary module exclusion:** the boundary source and tests exist but are not in the root Gradle project graph. Its tests are not part of the root project test task unless separately invoked/configured.
7. **Egress result binding:** the inspected boundary coordinator obtains a filtered dispatch payload but its callback path was observed passing the original minimized context. The executor must receive the exact filtered object that passed egress review.
8. **Unused constraints:** invocation limits, timeouts, and hardware-verification requirements are declared in the boundary contract; enforcement was not established in the inspected path.
9. **Task-state enforcement:** the task policy checks permission/revocation but pause state, pending/completed steps, and task-step binding to the kernel proposal/receipt were not established.
10. **Thermal input:** a default thermal value exists in the target kernel code; a production sensor adapter and full throttle/freeze/recovery state machine were not established.
11. **Scheduler gap:** the loadout registry is present, but it does not prove the full scheduler, lease manager, snapshot coordinator, retries, fairness, or terminal-state handling.
12. **Legacy storage gap:** older storage code includes transient maps, incomplete persistence, stubbed secure storage, optional encryption, hard-coded/fixed test keys, and in-memory vector stores. Do not promote comments to security guarantees.
13. **Legacy provider stubs:** some older service methods return fixed values, unconditional success, echo responses, or placeholder strings. Treat them as stubs, not integrations.
14. **Visual grid gap:** a randomized in-memory visualization is not a durable knowledge graph or retrieval engine.

These are source-level inspection findings, not claims of a reproduced exploit or failed test. No tests or builds were executed for this map.

## 7. Current open pull-request consolidation map

The live query returned these 11 open PRs. They should be evaluated by function and dependency, not merged in bulk.

| PR | Functional contribution | Consolidation handling |
|---:|---|---|
| 169 | Runtime dependency version update | Evaluate separately for compatibility, usage, and build impact; not an architecture merge |
| 168 | Refactors existing composition graph to structural-only roles | Combine with the structural-graph work below; avoid duplicate graph implementations |
| 167 | Binds contradiction quarantine to the assessed payload subject; changes replay protection to ledger-based consumption | Review as one kernel correctness change; verify nonce consumption and proposal/receipt binding |
| 166 | Adds malformed low-surrogate boundary test before a valid supplementary scalar | Include in the unified source-identity conformance suite |
| 165 | Preserves nonzero offsets for empty structural spans | Include in the unified structural-source-coordinate implementation |
| 164 | Adds an immutable semantics-free structural composition graph | Merge functionally with PR 168 into one structural projection |
| 163 | Restores a continuity checkpoint | Treat as source/recovery evidence, not runtime implementation |
| 162 | Adds recovery evidence for capability composition, reconnaissance, and governed repair | Mine for unique functions and missing contracts; do not create separate subsystems from its historical categories |
| 76 | Adds a documentation/TOC checkpoint | Compare with overlapping documentation recovery changes before integration |
| 40 | Preserves project synthesis and a module-structure review | Compare with PR 76 and existing documentation; merge only unique source information |
| 33 | Integrates language architecture, Unicode source identity, registry validation, and conformance CI | Treat as a larger language/registry integration track; inspect the full diff and branch base before selecting changes |

### 7.1 Stacked language changes

The structural graph changes are a dependent chain:
- PR 164 introduces the structural projection.
- PR 165 fixes empty-span source offsets.
- PR 166 adds malformed-surrogate boundary coverage.
- PR 168 removes recognition/semantic fields from the existing graph and makes its structure-only boundary explicit.

Target result: **one structural composition graph**, one lossless source snapshot, and separate recognition/semantic/geometry representations. Do not merge both graph implementations as separate long-lived capabilities.

PR 167 is based on the larger language integration branch, not the structural-graph stack. Keep its quarantine subject correction separate from graph work while reconciling its exact base and test changes.

### 7.2 Test evidence reported on a PR

A PR comment for PR 162 reports successful CI at its exact head `c3c52eb576baeea8dbbd0fd0d977cceaace6ff88`, including 194 tests per JDK 27 and JDK 25 in one configured suite and separate language/registry suites. This is **PR-comment-reported evidence** for that exact source head. It is not a test run of the recovery-branch revision in this document and does not verify the recovered architecture claims.

## 8. Source-to-target mapping contract

For every source component, record:

| Field | Required content |
|---|---|
| Source reference | Repository, path, exact commit/revision, and source artifact type |
| Observed behavior | What the code/document actually does, not its name or comment |
| Inputs / outputs | Types, schemas, side effects, and error behavior |
| Dependencies | Direct/transitive libraries, host APIs, services, and DI bindings |
| State | In-memory, persistent, external, derived, cached, or unknown |
| Lifecycle | Creation, update, cancellation, failure, restart, deletion, and recovery |
| Security | Trust boundary, privilege, data classification, secrets, and egress |
| Overlap | Exact duplicate, partial overlap, unique behavior, or unresolved |
| Target capability | Generic consolidated function receiving the behavior |
| Missing behavior | Useful capability not yet represented in the target |
| Integration status | Not inspected / inspected / mapped / ported / tested / runtime-verified |
| Evidence | Exact code path, test, CI run, artifact, or user-reported source |

Allowed overlap classifications:
- **DUPLICATE:** same inputs, outputs, state semantics, and behavior; one implementation should remain.
- **PARTIAL OVERLAP:** shared responsibility with additional unique behavior; combine into one capability contract and retain distinct operations as subfunctions.
- **COMPLEMENTARY:** different stages of one lifecycle; connect through explicit contracts.
- **UNIQUE:** no equivalent behavior found after a sufficient search; integrate as a distinct capability.
- **UNRESOLVED:** insufficient source or dependency evidence; do not guess.

## 9. Immediate engineering order

1. **Freeze renaming and bulk merging.** Work only with neutral functional labels until the new naming scheme is supplied.
2. **Reconcile the repository graph.** Decide which source folders are intended modules, which are excluded references, and which require host-adapter boundaries. Verify actual Gradle dependency edges.
3. **Build the complete source inventory.** Continue through the legacy tree and all current target branches; inspect code and consumers, not only filenames.
4. **Consolidate memory and storage first.** Compare all legacy memory stores, vector retrieval, document ingestion, task history, and target ledgers; design one storage contract with multiple backends.
5. **Consolidate orchestration and worker routing.** Trace message buses, schedulers, leases, snapshots, concurrency, retries, and consumers. Do not treat a roster or loadout registry as a running scheduler.
6. **Consolidate capability packaging.** Map all capability families, skills, slot models, loadouts, mastery, compatibility, and progression into one catalog/composition contract.
7. **Consolidate language processing.** Select one source snapshot and one structural graph implementation; keep recognition, semantics, geometry, and execution separate.
8. **Unify security/admission.** Connect ingress, privacy, policy, authorization, execution, verification, and audit without bypass paths.
9. **Unify recovery and assurance.** Use one stage library, state-recovery engine, receipt model, and conformance framework.
10. **Integrate host adapters last.** Only after core contracts and dependency directions are stable.
11. **Run tests and builds against exact commits.** Record command, environment, full results, artifact digests, and scope. No test status transfers across commits.
12. **Perform a whole-system omission audit.** Every discovered source capability must map to one target function or remain explicitly unresolved.

## 10. Source register used for this map

The generic architecture above was assembled from the following inspected repository artifacts and branch-specific evidence. Their filenames are retained here only as retrieval coordinates; they do not define the new architecture's names or boundaries.

### Current target and recovery checkpoints
- `checkpoints/LEVIATHAN_BROAD_ARCHITECTURE_SCAN_2026-12-28.md`
- `checkpoints/LEVIATHAN_BROAD_SCAN_CONTINUATION_2026-12-28.md`
- `checkpoints/LEVIATHAN_MEMORY_CONSUMER_TRACE_2026-12-28.md`
- `checkpoints/LEVIATHAN_NAMESPACE_DEFENSE_AND_ORCHESTRATION_CROSSWALK_2026-12-28.md`
- `checkpoints/LEVIATHAN_RECOVERY_HANDOFF_2026-12-28.md`
- `checkpoints/LEVIATHAN_RECOVERY_DOCUMENT_GROUP_INDEX_2026-12-28.md`

### Architecture and specification sources
- `docs/architecture/LEVIATHAN_UNIFIED_SYSTEM_ARCHITECTURE.md`
- `docs/architecture/UNIFIED_ORGANISM_AND_KERNEL_BOUNDARY.md`
- `docs/architecture/IGNIS_ZERO_BLUEPRINT_MAP.md`
- `docs/architecture/OWNER_DIRECTED_SYSTEM_DELTA_2026-12-17.md`
- `docs/architecture/AVINYA_AURAVENA_INTEGRATED_ORGANISM_MASTER_2026-12-05.md`
- `docs/architecture/cognition/avinya/AVINYA_ARCHITECTURE.md`
- `docs/architecture/cognition/imagination/IMAGINATION_ENGINE_AURA_METHODOLOGY_PROPOSED_REALIZATION.md`
- `docs/architecture/discovery/HUNTERS_UNIFIED_DISCOVERY_ENGINE.md`
- `docs/architecture/capabilities/AURA_SKILL_CIVILIZATION_2026-12-05.md`
- `docs/architecture/language/UGIA-001_UNIFIED_GLYPHIC_INSTRUCTION_ARCHITECTURE.md`
- `docs/architecture/language/UNIFIED_LANGUAGE_RUNOLOGY_DECIPHERING_STACKING_GEOMETRY_ENGINE_2026-12-05.md`
- `docs/AURA_PULSE_SPECIFICATION.md`
- `docs/PHS_PERSONAL_HUB_SYSTEM_SPECIFICATION.md`
- `docs/KINETIC_SYMBIOTIC_INTELLIGENCE_MATERIA_SPEC.md`
- `docs/ARCHITECTURE_RECONCILIATION_WORKPLAN.md`
- `docs/RUNTIME_DEPENDENCY_MATRIX.md`

### Current code surfaces inspected
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/brain/CognitiveBrainRuntime.kt`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/epistemic/Provenance.kt`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/epistemic/Ash.kt`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/verification/AshLedger.kt`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/verification/AtomicReceiptLedger.kt`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/router/CapabilityRouter.kt`
- `language-core/src/main/kotlin/dev/aurakai/language/UnicodeSequenceSnapshot.kt`
- `language-core/src/main/kotlin/dev/aurakai/language/RuneSymbolIdentity.kt`
- `language-core/src/main/kotlin/dev/aurakai/language/ast/RuneAst.kt`
- `language-core/src/main/kotlin/dev/aurakai/language/ast/RuneCompositionGraph.kt`
- `language-core/src/main/kotlin/dev/aurakai/language/OsyncPantheonLoadouts.kt`
- `homunculus-boundary/src/main/kotlin/dev/aurakai/homunculus/`
- `desktop-bridge/src/main/kotlin/dev/aurakai/desktop/bridge/`
- `shared-core/src/commonMain/kotlin/dev/aurakai/shared/RuntimeDescriptor.kt`

### Legacy source corpus
- `auraframefx-jpg/Project-Leviathan-` at `150f8fe67b0d5fe4d1f1dd77cd3acc61de94a481`, particularly `misc/scrapped-data/`.
- Relevant source families include memory stores and repositories, retrieval/vector ingestion, secure file storage, provider adapters, UI hooks, device/root integrations, agent buses, worker memory, and visualization code. These remain legacy source evidence until each component is mapped and integrated.

## 11. Work completed and limits

- Inspected the recovery branch and main tree at exact revisions; both recursive tree responses were complete and not truncated.
- Inspected the current root Gradle settings and selected module build files.
- Inspected current kernel, language, boundary, and adapter source files listed above.
- Inspected the current open PR inventory and selected PR diffs/changed-file lists.
- Compared current code behavior against the supplied migration map and previous recovery checkpoints.
- Added this functional consolidation map as documentation only.

**Not done:** no source code was moved, merged, renamed, deleted, or rewritten; no PR was merged; no build or test was executed; no runtime or device behavior was verified. This map is a working consolidation target and source-navigation aid, not evidence that the target architecture has been implemented.

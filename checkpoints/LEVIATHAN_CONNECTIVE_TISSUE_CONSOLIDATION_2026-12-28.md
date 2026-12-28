# Functional Connective-Tissue Consolidation — Backend Only

**Date:** 2026-12-28  
**Disposition:** ACTIVE RECOVERY / FUNCTION-FIRST ASSEMBLY / HOLD  
**Authority effect:** NONE · **Implementation effect:** NONE  
**Repository:** `auraframefx-jpg/AURAMFRAME-Leviathan-`  
**Branch:** `alpha/totality-recovery-2026-12-27`  
**Inspected revision:** `db86df85d878216b8a5624dcd637f2ffd7f23d3c`  
**Scope:** nervous system, routing, memory, cognition, verification, admission, security, lifecycle, and host bridges.  
**Explicit exclusion:** all UI/presentation surfaces, including Oracai, AuraFrameFX, Crystal Lair, RealityMorph UI, SvelteKit, Compose screens, dashboards, visual overlays, and notification rendering.

> Working objective: one deterministic decision kernel, one shared typed connective system, and multiple specialized capabilities attached through explicit contracts. This is a functional consolidation target, not a claim that the full architecture is implemented.

This document adds the supplied connective-tissue map to the existing functional consolidation work. Historical names are retained only in source-trace fields to locate evidence. They do not define architectural ownership or require parallel systems to survive.

## 1. Consolidated target shape

```text
EXTERNAL SOURCES / USERS / FILES / REPOSITORIES / TOOLS / SENSORS
                             |
                             v
                  INTAKE & OBSERVATION
                             |
                             v
                  TYPED SIGNAL ENVELOPE
                             |
               +-------------+--------------+
               |             |              |
               v             v              v
          INTERPRETATION   MEMORY         PROTECTION
               |          & CONTEXT       & RECOVERY
               |             |              |
               +-------------+--------------+
                             |
                             v
                   COGNITIVE PROCESSING
                             |
                             v
                 CAPABILITY COMPOSITION
                             |
                             v
                  TASK / BRANCH ROUTING
                             |
                             v
                  POLICY & ADMISSION CORE
                             |
                             v
                 HOST-SPECIFIC ADAPTERS
                             |
                             v
                    SIDE EFFECT / ACTION
                             |
                             v
                INDEPENDENT VERIFICATION
                             |
                             v
             RECEIPT / LEDGER / RECONCILIATION
```

This is not a compulsory linear pipeline. Intake, memory retrieval, interpretation, cognition, protection, and recovery can branch and run concurrently. Routing can pause, retry, cancel, or reconcile branches. No stage can manufacture the authority of another stage.

### 1.1 The three structural constraints

- **One decision kernel:** deterministic, platform-independent policy, state-transition, verification, and admission rules. It is not the memory database, model runtime, task scheduler, host executor, or UI.
- **One connective nervous system:** a shared typed event/context/routing/lifecycle contract used by all participating capabilities. It is not a second kernel and does not grant authority.
- **Many specialized limbs:** storage providers, retrieval engines, parsers, model adapters, workers, security monitors, hardware adapters, and host execution adapters implement bounded contracts. They do not create competing copies of shared registries, schedulers, ledgers, or admission policy.

## 2. The shared typed signal and routing contract

The proposed common envelope is a typed transport record. Its fields must be explicit and versioned:

- message/event identity;
- source identity and destination identity;
- correlation and parent/branch identity;
- task and step identity;
- typed payload reference or bounded payload;
- context and snapshot references;
- evidence and provenance references;
- policy/admission/authority reference identifiers;
- lifecycle state and timestamps/ticks;
- resource budget and deadline where applicable;
- integrity digest and schema version.

**The envelope carries references; it is not itself evidence, permission, a verification receipt, an admission token, or an execution command.** A caller must not be able to assert an authority reference and thereby create the referenced authority. Each receiver validates the source, schema, scope, freshness, payload integrity, and applicable contract.

The nervous system is more than a broadcast bus. It needs:
- typed point-to-point delivery;
- bounded fan-out and explicit recipient sets;
- correlation IDs and parent/child branch tracking;
- bounded hops, visited-set loop prevention, and replay protection;
- backpressure, queue limits, deadlines, cancellation, and retry policy;
- lease-based concurrency limits;
- ordered lifecycle transitions and terminal-state rules;
- durable checkpointing where the task requires recovery;
- branch result aggregation without erasing dissent or failed branches;
- egress minimization and host-specific policy enforcement.

### 2.1 Functional pathways (one routing fabric)

These are logical pathways over the same shared contract, not independent kernels or separately branded message buses:

1. **Ingress / afferent:** receive user requests, documents, repositories, tool responses, observations, sensor data, diagnostics, and approved external information.
2. **Interpretive / associative:** normalize transport shape without normalizing away meaningful source identity; classify, parse, correlate, and attach context.
3. **Memory / cognition:** retrieve relevant records and snapshots while cognitive processing develops hypotheses and candidate plans. These branches can operate in parallel.
4. **Coordination:** decompose tasks, discover capabilities, map dependencies, assign bounded workers, manage leases, and reconcile branch outputs.
5. **Protection / restoration:** apply quarantine, privacy, egress restrictions, resource containment, checkpoint repair, and recovery concurrently with other branches.
6. **Egress / efferent:** send only bounded, admitted requests to host adapters; capture outcome evidence and return it through the same typed fabric.

The supplied twelve-mode perception and signal/communication-pathway references are source candidates for ingress and interpretive functions. Their exact contracts were not located in the inspected target tree and remain source-recovery items, not assumed implementations.

## 3. Consolidated routing, coordination, and lifecycle

All overlapping dispatch, agent messaging, task decomposition, branch management, synchronization, and lifecycle orchestration should converge on one coordinator contract with pluggable scheduling strategies.

### 3.1 Shared coordinator responsibilities

- Interpret an already formed task/intent request; do not claim to determine truth or permission.
- Decompose the objective into typed task boxes / steps.
- Resolve capability requirements against one capability catalog.
- Build a dependency graph and identify parallelizable work.
- Assign workers/providers using eligibility, scope, resource budget, and locality.
- Acquire/release bounded execution leases.
- Enforce the current concurrency policy; the supplied three-active-node sliding window is a candidate policy, not yet proven by the current target implementation.
- Track branch lineage, state, progress, errors, cancellation, timeout, and retries.
- Reconcile results, preserving conflicting results and minority dissent.
- Produce a typed completion package for independent verification.

Different worker types may remain specialized. They must use the same task, event, lease, and result contracts. A model roster or worker identity is a provider inventory, not an architecture layer and not an authority source. Loadout presets become declarative scheduling profiles only if their capability requirements, constraints, and fallback behavior are explicit and testable.

### 3.2 Lifecycle state machine

The supplied lifecycle is consolidated as a task lifecycle with separate admission and execution states:

`REQUESTED → VALIDATED → PLANNED → RESOURCES_BOUND → ADMISSION_PENDING → ADMITTED → DISPATCHED → RETURNED → VERIFIED → RECONCILED`

Terminal or side paths include `REJECTED`, `CANCELLED`, `EXPIRED`, `FAILED`, `QUARANTINED`, and `RECOVERY_REQUIRED`.

Important distinctions:
- Manifest/schema validation is not authorization.
- Capability binding is not permission.
- A dispatch lease is not admission.
- A successful return is not verification.
- A verified result is not automatically permission for a subsequent operation.
- Reconciliation does not overwrite the source branch history.

## 4. Unified memory and continuity fabric

All memory stores, retrieval engines, context managers, checkpoints, identity records, conversation archives, vector indexes, and continuity services are one logical knowledge fabric with different storage tiers and provider adapters.

### 4.1 Functional memory responsibilities

- **Identity/policy state:** versioned identity and policy definitions, schemas, and boot/recovery anchors.
- **Active working state:** current task graph, context window, temporary synthesis, branch state, and working-set cache.
- **Long-horizon knowledge:** source artifacts, conversation archives, indexed documents, code corpora, and retrieval metadata.
- **Coordination history:** task/worker events, branch outputs, leases, failures, and reconciliation.
- **Deliberation history:** alternative interpretations, dissent, counterarguments, and unresolved conflicts.
- **Checkpoint and restoration:** snapshots, version comparisons, replay-safe recovery, and rebase proposals.

These are logical data classes, not necessarily six databases or six services. A source may be stored in one provider and indexed in another, but there must be one coherent memory contract, identity model, provenance chain, and access policy.

### 4.2 Six responsibility strata

The supplied six-layer model is retained as a functional decomposition, not six competing systems:
- base integrity and deterministic rules;
- identity and policy definitions;
- active working state;
- persistent knowledge/library;
- distributed work and coordination history;
- deliberation and interaction state.

The first stratum maps to the single decision kernel. The other strata are external state/services and adapters. Do not create a second kernel inside memory. The top interaction/presentation stratum is excluded from this backend-only assembly; only its deliberation state and typed outputs remain in scope.

### 4.3 Memory acceptance requirements

- Raw source identity and content digest remain recoverable.
- Derived records reference their parents and transformation.
- Memory retrieval returns source and confidence metadata, not an unqualified assertion.
- Similarity retrieval is candidate discovery, not evidence verification.
- Cache eviction is bounded and explicit; no unbounded process-local maps for long-lived memory.
- Durable storage, cache, vector index, and identity anchor have distinct failure/recovery behavior.
- Checkpoints bind to the exact state version they represent.
- Restore/rebase is conflict-aware and never silently overwrites newer state.
- Deletion, retention, privacy, encryption, and export policies are explicit.
- A memory record cannot mint admission or execution authority.

## 5. Cognitive processing and specialist capabilities

Cognitive processing is one capability fabric that consumes observations and retrieved context and produces hypotheses, analyses, plans, and proposals.

It may use specialized model/provider adapters, structured reasoning, multimodal analysis, adversarial challenge, research, creative synthesis, and local inference. These are capability providers or processing strategies, not independent authority principals.

Required interfaces:
- input: typed task, source references, context snapshot, capability constraints;
- output: typed hypothesis/proposal, evidence references, assumptions, uncertainty, dependencies, resource cost;
- challenge: counter-hypotheses, falsification requests, alternate explanations;
- result: explicit outcome and provenance, including failures and unresolved results.

No consensus count, model confidence, worker identity, persona, loadout, or majority vote becomes verification. Independent verification is a separate capability and kernel contract.

## 6. One deterministic decision and admission kernel

The kernel is the smallest deterministic component that cannot misrepresent what it knows. It owns pure types and deterministic transitions for:
- source/evidence identity references;
- hypothesis and evidence-grade representation;
- verification result and receipt validation;
- policy evaluation;
- snapshot/epoch binding;
- admission decision and token construction;
- replay/nonce/receipt-consumption semantics;
- quarantine and state-transition rules.

It must not own:
- Android or desktop APIs;
- UI frameworks;
- persistence engines or databases;
- network/cloud clients;
- model SDKs or agent frameworks;
- root/hooking/shell/ROM modification;
- device sensor acquisition;
- host-side execution;
- mutable external telemetry sources.

Host and storage adapters provide data to the kernel through explicit immutable snapshots/contracts. The kernel must not import host code to acquire those facts.

### 6.1 Admission sequence

`PROPOSAL → EVIDENCE BINDING → VERIFICATION → POLICY EVALUATION → ADMISSION → TOKEN → HOST REVALIDATION → EXECUTION → OUTCOME CAPTURE → INDEPENDENT VERIFICATION`

The exact implementation must preserve these separate steps. The admission token must be scoped to the principal, action, payload digest, target, policy decision, snapshot/epoch, expiry/deadline, and single-use receipt/nonce as appropriate. The host adapter must validate it immediately before the side effect. Token issuance does not prove execution success.

The four hard separations supplied by the user are retained as functional invariants:
- hypothesis is not fact;
- capability is not permission;
- consensus is not verification;
- verification, admission, and execution are distinct states.

## 7. Protection, privacy, and restoration

One coordinated protective capability combines inbound inspection, source trust assessment, quarantine, privacy classification, egress minimization, defensive telemetry, resource containment, and recovery.

- Ingress inspection applies to files, messages, connections, peripherals, apps, tools, and external sources.
- Egress filtering must pass the actual minimized/filtered payload to the executor, not merely log or return a filtered copy while forwarding the original.
- Quarantine is a state with explicit evidence, reason, scope, and release requirements.
- Defensive operations remain lawful and scoped; no retaliation or unauthorized intrusion.
- Thermal governance uses a trusted sensor adapter, timestamp/freshness validation, explicit thresholds, and an auditable transition state machine.
- Recovery operates on isolated snapshots and cannot silently overwrite live state.
- The same event, provenance, and receipt contracts are used across protective branches.

## 8. Host and infrastructure bridges

Host integrations are adapters behind stable contracts, not part of the deterministic kernel:
- local filesystem and durable storage;
- encrypted file/key services;
- database and synchronization providers;
- network/cloud retrieval providers;
- Android/desktop/device bridges;
- privileged/root integrations where explicitly authorized and isolated;
- sensor/thermal telemetry providers;
- external model/runtime providers;
- Python research, repository crawling, AST indexing, and multi-source acquisition.

Every adapter declares capabilities, permissions required, data classes accessed, side effects, failure modes, and verification evidence. Research adapters must not spawn shells or execute repository content as part of source acquisition. A provider cannot self-assert a successful write, device operation, or remote mutation; outcome verification is separate.

## 9. Current target-repository inspection at the pinned revision

The current inspected branch head is `db86df85d878216b8a5624dcd637f2ffd7f23d3c`, not the older revision recorded in the earlier functional map.

### 9.1 What is present in the inspected target tree

- Gradle includes `kernel-core`, `language-core`, `shared-core`, `desktop-bridge`, and `:tools:mt-reg-validator`.
- `kernel-core/build.gradle.kts` applies the Kotlin JVM plugin and declares test dependencies. It is not currently a KMP `commonMain` module in this branch snapshot.
- `language-core` contains a loadout/roster registry. That file is a declarative capability/loadout catalog; it does not establish a live dispatch scheduler.
- `kernel-core` contains `ExecutionAdmissionGate`, `AuthorizedActionToken`, epoch management, quarantine registry, `AtomicReceiptLedger`, `AuraPulseGate`, and task-context contracts.
- `AuraPulseGate.evaluateStepAdmission` checks task existence, revocation, failed-procedure blacklist, and permission tier. In the inspected source it does not reject paused tasks, require the requested step to be pending, or reject completed steps.
- `PulseTaskContext` makes read-only copies, but its public constructor lists remain accessible; immutability is therefore incomplete.
- `executeAdmittedProposal` calls the kernel admission gate, but does not bind the proposal/receipt to a task ID, step name, pending-step state, pause state, or the task's permission decision.
- `AtomicReceiptLedger.consume` performs its own map checks and calls `EpochNonce.consume`, but ignores the Boolean return. Its in-memory maps are process-local; durability across process death is not established.
- `AuthorizedActionToken` currently contains action type, payload digest, and receipt-consumption record. The inspected token does not itself carry an explicit principal, target host, expiry, or capability scope.
- `ExecutionAdmissionGate.authorize` checks thermal freeze state, quarantine, active epoch, receipt veto/digest, at least one VERIFIED result, mandatory snapshot binding, proposal replay state, and atomic receipt/nonce consumption. It then returns the token.
- `CognitiveBrainRuntime.kt` also contains SHA-256 payload hashing, thermal telemetry, quarantine/epoch registries, and cognitive/policy contracts. Its default authoritative thermal monitor starts at a fixed 35°C; the inspected target path does not establish a production sensor adapter feeding it.
- `Provenance.sourceDigest` defaults to Kotlin `String.hashCode()` rendered as hex; `computeDigest()` separately computes SHA-256. The default source digest is not cryptographic.
- `Provenance.parentGraph` remains caller-owned while `parents` is a separately copied/sorted list; the public input and derived field can diverge.
- `SolveEngine.digest()` uses a 64-bit polynomial rolling hash, not SHA-256. The current SolveEngine passes that value as `sourceDigest`.
- `PrivacyAndEgress.kt` exists under the host-boundary module. Its full call-site integration must be traced before concluding that all execution paths consume the filtered payload.
- `language-core/OsyncPantheonLoadouts.kt` is a registry of candidate roster/loadout profiles. It does not establish the supplied lease scheduler or three-node sliding window.

### 9.2 Supplied components not located as implementations in this target tree

A search of the pinned target tree did not locate source files implementing the exact supplied names/contracts for:
- `OSyncDispatchGovernor`, `requestDispatchLease`, `acquireLease`, and `releaseLease`;
- a shared `PULSE` envelope carrying the complete proposed field set;
- `NeuralWhisper`;
- `AURAKAI-PORS-001` twelve-mode perception;
- a six-node routing/memory sluice implementation;
- `NexusMemoryCore` and `SpiritualChainImpl` as active target modules;
- the proposed `:ugia-engine` and `:orastasis-runtime` modules.

This means **not located in the inspected target tree**, not that the components never existed. They may exist in legacy repositories, historical branches, PRs, Library documents, or source corpora and require separate recovery and implementation tracing.

### 9.3 Specific implementation defects / gaps to retain in the work queue

1. Task admission lacks paused/pending/completed step enforcement and task-step binding.
2. Task-context input lists are not fully encapsulated.
3. Receipt/nonce consumption ignores the nonce-consume Boolean result.
4. Receipt consumption is process-local; durable single-use semantics are not established.
5. Admission token lacks explicit principal, target, expiry, and scoped capability fields in the inspected model.
6. Thermal state lacks an identified production sensor ingestion path in the inspected kernel implementation.
7. Default provenance source digest and SolveEngine digest are not cryptographic.
8. Provenance input-list aliasing permits divergence.
9. The shared envelope, branch routing, bounded lease scheduler, and three-node concurrency limit are not located in this target tree.
10. The roster/loadout catalog is not a scheduler and must not be mistaken for one.
11. Egress-filter integration must be traced to ensure the executor receives the filtered payload.
12. The current JVM module layout does not yet realize the intended multiplatform `commonMain` kernel boundary.

## 10. Reconciliation and migration rules

- Do not bulk-merge PRs. Map each PR's changed behavior to the single target contract, then integrate one capability at a time.
- Do not preserve parallel implementations just because each has a different historical label. Select one contract and one implementation target per shared responsibility; preserve useful variant algorithms as strategies only where their behavior is genuinely distinct.
- Do not copy legacy Android, root, cloud, UI, model, or database code into the kernel.
- Do not discard useful legacy behavior because it originated in a game mechanic, persona, agent, or old product surface. Translate the behavior into a generic capability and assess its evidence independently.
- Do not rename source files or public identifiers during this pass. Names are deferred; source traceability remains necessary.
- Do not call a component integrated until its code is mapped into the target implementation and the relevant dependency/call-site tests pass.
- Preserve exact source revisions, unresolved variants, and negative findings in the source register, but keep them out of the working architecture taxonomy.

## 11. Priority work sequence

**P0 — Establish the shared contracts**
1. Define the typed event/context/provenance envelope and schema evolution rules.
2. Define task, branch, worker, lease, cancellation, deadline, and result contracts.
3. Define the one capability catalog and provider contract.
4. Define the exact boundaries among verification, admission, host revalidation, execution, and outcome verification.

**P1 — Reconcile existing kernel contracts**
5. Fix cryptographic source-digest identity and deterministic byte encoding.
6. Deep-copy/encapsulate provenance and snapshot inputs.
7. Fix atomic receipt/nonce consumption and define durable single-use behavior.
8. Scope admission tokens to principal/action/target/payload/policy/epoch/expiry.
9. Connect thermal policy to trusted, fresh sensor input or fail closed without pretending a fixed default is live telemetry.

**P2 — Build one nervous system**
10. Implement bounded point-to-point routing, fan-out, correlation, hop/replay controls, backpressure, leases, and branch reconciliation.
11. Integrate task-state admission and bind every task step to the kernel proposal and receipt.
12. Reconcile the supplied three-node limit with actual resource budgets and measured concurrency behavior.

**P3 — Consolidate memory and adapters**
13. Map every memory store/index/cache/checkpoint to one logical memory fabric.
14. Recover the legacy persistence and retrieval behavior; distinguish durable stores from in-memory stubs.
15. Integrate source crawling, repository/AST indexing, and provider adapters through provenance-preserving ingress contracts.
16. Validate egress filtering at the actual side-effect call site.

**P4 — Independent assurance**
17. Add contract tests for routing, cancellation, replay, concurrency, task binding, recovery, and branch reconciliation.
18. Add host-adapter integration tests and fault injection.
19. Add reproducible build/dependency-boundary checks.
20. Record exactly which source capabilities remain unmapped.

## 12. Evidence boundary

This pass inspected the pinned target branch tree and selected source files. It did not inspect every legacy repository, every open PR, every historical branch, or every external source artifact. It did not move or delete source code, merge PRs, execute tests, run a build, or observe runtime behavior.

**Result:** a consolidated backend connective-tissue target and a source-grounded current-tree gap register. The full Megazord is not yet implemented.

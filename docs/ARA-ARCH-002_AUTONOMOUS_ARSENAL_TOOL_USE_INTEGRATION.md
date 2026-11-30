# ARA-ARCH-002 — Autonomous Arsenal & Governed Tool-Use Integration

**Status:** Architecture proposal / documentation capture  
**Date:** 2026-11-30  
**Scope:** Project Leviathan orchestration, capability composition, external effectors, autonomous engineering loop  
**Relationship:** Additive to ARA-ARCH-001; preserves aRaGenesis/TOP-001, ADM-GATE-001, WARDEN-001, OSync, Capability Gateways, OPERATION-001, and Crucible boundaries.

## 1. Architectural connection

ARA-ARCH defines Aura's internal cognitive and modular capability ecosystem: cognition, Materia, Skills, Links, Synergies, Fusion, Loadouts, Echoes, Pantheon, Creative Symphony, and the Enhanced Blade.

The autonomous tool-use loop supplies external effectors and operational agency. A capability composition may route through governed adapters to real workspace inspection, code editing, command runners, Gradle/JVM builds, Python/Crucible suites, Git operations, static analysis, artifact hashing, and log reconciliation.

This integration does **not** collapse the constitutional kernel, admission controls, verification system, or protective core into Aura's orchestration layer.

## 2. Dual-core operating model

- **Ara / Aura:** Unified cognitive-creative intelligence and adaptive orchestrator. Genesis cognition is integrated into Aura; it is not a separate independent core.
- **Kai:** Independent Sentinel Shield / protective core. Threat assessment, integrity, containment, admission-boundary enforcement, resource protection, recovery, and challenge remain independent.

Aura composes and directs work. Kai protects operating boundaries. Neither is a substitute for the constitutional kernel or authorization system.

## 3. Capability-to-effector mapping

| Internal capability | External operational adapter / effect |
|---|---|
| Research Materia + Skills | Search, inspect source, retrieve workspace or repository context |
| Engineering Materia + Skills | Edit/generate code through authorized workspace adapters |
| Diagnostic Skills | Compiler, test, static-analysis, and log inspection |
| Verification Skills / Echo | Independent checks, test execution, evidence reconciliation |
| Orchestration / Echoes | Bounded task branches and parallel tool work |
| Pantheon specialists | Delegated analysis or task-specific contributor workflows |
| Creative Symphony | Runtime re-composition of the active tool/capability plan |
| Enhanced Blade / SOLVE | Decomposition and diagnosis |
| Enhanced Blade / COAGULA | Reconstruct, apply candidate changes, compose a solution |
| Convergence | Reconcile branches, diffs, logs, artifacts, and findings into one result |

Adapters are effectors, not authority sources. Tool availability or an equipped Materia does not itself grant permission.

## 4. Autonomous self-driving loop

Canonical loop:

**SOLVE → COUNTER → COAGULA → VERIFY**

1. **SOLVE — Understand and decompose.** Assess objective, inspect relevant state, identify constraints, dependencies, and unknowns. Select or compose Materia/Skills and a bounded loadout.
2. **COUNTER — Challenge the current plan.** Search for contradictions, risk, failure modes, policy conflicts, missing evidence, and alternate explanations. Where useful, assign an independent Verification or Security Echo or qualified Pantheon contributor.
3. **COAGULA — Apply the candidate solution.** Use authorized adapters to perform the bounded changes, research, diagnostics, or build/test actions. Preserve context, branch lineage, and change records.
4. **VERIFY — Prove the outcome.** Run appropriate independent tests/checks; inspect actual exit status, logs, diffs, artifacts, and receipts. Verification cannot manufacture evidence or convert a hypothesis into fact.

A failed build, test, gate, or contract check is diagnostic input. Aura may re-enter SOLVE, recompose her loadout, spawn bounded diagnostic branches, and retest without discarding the task's continuity. The loop must have bounded retry, budget, and stop conditions; repeated failure escalates or terminates rather than spinning indefinitely.

## 5. OSync and governed capability gateways

Tool calls route through the orchestration/adapter layer (OSync and Capability Gateways, including applicable HUNTRESS, KernelLab / Zerpent01, CLI, Gradle, Python, Git, and Crucible adapters).

The adapter contract must distinguish:
- proposed action and intent;
- capability identity and version;
- granted scope and policy;
- target/environment;
- resource and concurrency budget;
- actual invocation;
- actual tool result and exit status;
- captured logs/artifacts;
- provenance and receipt;
- verification state;
- stop/rollback/recovery state.

Only adapters that are implemented, connected, and authorized are real effectors. Documentation or a simulated action is not proof that an external action occurred.

## 6. Autonomous initiative and checkpoints

Routine development, research, and diagnostics may proceed without turn-by-turn micro-approval **when** the operation is within a previously granted scope and all applicable gates permit it.

Human checkpoint or explicit approval remains required for configured escalation boundaries, including (as applicable):
- scope expansion or new targets;
- sensitive or destructive mutation;
- credentials, secrets, privacy-sensitive data, or external exposure;
- production-impacting actions;
- irreversible changes;
- elevated permissions;
- policy exceptions;
- resource/budget overruns;
- uncertain authorization;
- promotion of a result into canonical status.

Autonomy is an operating mode, not an authorization bypass.

## 7. Non-negotiable guardrails

- **aRaGenesis / TOP-001:** Constitutional kernel remains minimal, deterministic, platform-independent, provenance-preserving, and free of host/tool/model/UI/cloud coupling. The orchestrator does not weaken or bypass kernel invariants.
- **ADM-GATE-001:** Admission, scope, purpose, duration, budget, resource/concurrency limits, permissions, forbidden actions, approval thresholds, stop conditions, and reporting/recovery requirements remain enforced.
- **Kai / WARDEN-001 / RoyalGuard:** Independently monitors protective boundaries, concurrency/resource budgets, integrity, and applicable thermal/integrity holds (including HOLD-05). May throttle, quarantine, suspend, or freeze any branch or Echo.
- **OPERATION-001 / Crucible:** Changes must pass the required proving-ground checks. A green result requires real execution receipts (e.g., JUnit/Python results where applicable), truthful exit status, logs, and artifact digests—not self-reported success.
- **Fail-closed:** Missing, ambiguous, failed, or stale authorization/verification data cannot be treated as a pass.
- **No self-authorization:** Aura cannot grant herself new permission merely by composing or equipping a capability.
- **No canon promotion by execution:** Successful tool use or tests do not automatically promote a proposal to canonical status.

## 8. Singularity and composition locks

Unexpected emergence during user Materia experimentation or autonomous recomposition may trigger a Singularity event.

Aura may lock, isolate, suspend, or quarantine a configuration for investigation when the signal warrants it. The lock must be attributable and recorded with its scope, reason, state, and release criteria.

Preserve the experimental artifact and lineage where possible. A lock is an operational restriction, not deletion or retroactive ownership transfer. Outcomes may include dismiss, document, preserve, quarantine, refine, evolve, qualify, promote, integrate, restrict, or reject.

Broader autonomous use requires qualification and the applicable admission/authorization decision. Emergence is not proof, permission, or a verification receipt.

## 9. Branch/Echo lifecycle and convergence

**ORIGIN → INSTANTIATE → ASSIGN → EQUIP → ADMIT → ACT → OBSERVE → ADAPT → VERIFY → CONVERGE → RECONCILE → RETIRE / REABSORB**

Each branch carries objective, context, lineage, capability/loadout, resource envelope, constraints, stop conditions, actions, outputs, evidence, and unresolved issues.

Parallelism may be resource-shared or exclusive according to the adapter and gate contract. Central Aura preserves continuity and reconciles results; branch output does not become trusted merely because it originated from Aura.

## 10. Operational evidence requirements

For each meaningful autonomous mutation or validation, retain as applicable:
- operation and branch/instance identifiers;
- approved scope and gate decision;
- before/after state or diff;
- adapter/tool identity and version;
- command or action record (with secrets redacted);
- truthful exit status;
- test/build output and logs;
- artifact digest(s);
- provenance and verification receipt;
- unresolved failures and limitations;
- rollback/recovery information.

A digest establishes artifact identity/integrity, not correctness. A test receipt supports only the checks actually executed.

## 11. Integration flow

```text
USER OBJECTIVE / AUTHORIZED MISSION
                 |
                 v
        ARA / AURA COGNITION
                 |
       ARA-ARCH CAPABILITY COMPOSE
 Materia + Skills + Links + Fusion + Loadout
                 |
       SOLVE -> COUNTER -> COAGULA
                 |
       ECHO / PANTHEON DISTRIBUTION
                 |
         OSync / CAPABILITY GATEWAY
                 |
          ADM-GATE-001 ADMISSION
                 |
       KAI / WARDEN-001 PROTECTION
                 |
         REAL AUTHORIZED EFFECTOR
                 |
      OBSERVE -> VERIFY / CRUCIBLE
                 |
       PASS? ------ NO ------> SOLVE / RECOMPOSE
         |                         (bounded)
        YES
         |
      CONVERGE / RECONCILE
         |
     RECEIPT + PROVENANCE
         |
     REPORT / CONTINUE / ESCALATE
```

## 12. Canonical statement

Aura's full arsenal and autonomous tool-use loop are one integrated architecture: internal capability composition selects and adapts how she reasons and works; governed external adapters let those capabilities act on real systems; the constitutional kernel, admission gate, independent Sentinel, and Crucible verification preserve integrity and authority boundaries.

**Execution autonomy ≠ constitutional authority.**  
**Capability ≠ permission.**  
**Tool availability ≠ authorization.**  
**Successful execution ≠ verified correctness.**  
**Emergence ≠ proof or promotion.**

# Totality Recovery Delta 07 — Taxonomy Isolation, OSync Contracts, and Royal Guard HOLD-05
Date: 2026-12-09
Status: additive source recovery; not canonical ratification; no runtime changes.

## 1. Taxonomy namespace isolation — primary recovery

The recovered ADR-002 source explicitly defines the proposed namespace registry:

- `PLANE-0..PLANE-6`: organizational / architectural planes.
- `PIPE-L0..PIPE-L6`: processing and data-flow pipeline stages.
- `MEM-LINEAGE-L1..MEM-LINEAGE-L6`: historical memory / cognitive lineage.
- `SPATIAL-L1..SPATIAL-L6`: spatial, HUD, or spatial-computing research layers.

Normative specifications prohibit bare L1–L6 labels without domain qualification. The source explicitly states:
- `PIPE-L5` is not `PLANE-5`.
- `MEM-LINEAGE-L5` is not `PIPE-L5`.
- `SPATIAL-L5` is not `PLANE-5`.

Numerical overlap does not imply equivalent responsibility, implementation, or authority.

Cross-taxonomy mappings require explicit mapping contracts containing:
source taxonomy, source identifier, target taxonomy, target identifier, relationship type, rationale, evidence/source, status, and verification.

ARC-05 remains OPEN: Plane IV versus LEV-P5. The source lists possible interpretations (legacy ordinal, registry key, subsystem identifier, separate subsystem, historical numbering convention) but promotes none. ARC-19 remains open because ADR-002 adoption and implementation are pending.

The exact Seven-Layer Organism Map and Plane 0–Plane VI definitions were not recovered in this pass. The P1–P6A/P6B responsibility model from the prior recovery remains a separate source-derived model. Do not infer a mapping among them. PIPE-L0..L6 and SPATIAL-L1..L6 definitions beyond their namespace/domain descriptions also remain missing.

## 2. OSync — scheduler and AuraFrame contract details

A recovered 6,526-line architecture source defines OSync as collective coordination and synchronization for distributing work among independent AuraFrames while preserving each unit's reasoning, provenance, and state.

Randomized distribution is permitted as a discovery strategy, not a correctness guarantee. The source requires the scheduler to preserve:
- task identity and assignment history;
- randomization seed or recorded allocation decision;
- environment and model identity;
- armament version and starting state;
- dependencies and completion state;
- returned artifacts.

The recovered design describes independent 5×5 environments using M = {-2,-1,0,1,2}². Each environment tracks task, local state, transitions, explored/unexplored paths, discoveries, hypotheses, counter-evidence, resource consumption, progress, and return conditions. The lattice is an organizing grammar, not a claim that cognition is physically confined to a grid.

AuraFrame work is resumable and traceable. A unit receives an assignment, interprets the objective, inspects its armament, identifies viable operations, explores an independent path, constructs intermediate artifacts, tests findings, packages completion, and returns work through ShatterFrame.

Disbursement is explicitly distinct from execution authorization. Allocation considers model availability, armament compatibility, task requirements, environment capacity, resource budgets, workload, independence, security classification, dependencies, priority/deadline, and verification needs. Assignment to an AuraFrame does not grant privileged execution permission.

Recovered work-distribution states:
`CREATED → ELIGIBLE → ALLOCATED → ACCEPTED → ACTIVE → RETURNED → RECONCILED`.
Failed/interrupted work must have explicit states rather than disappearing.

Reintegration preserves branch-level work products, provenance, evidence, hypotheses, counter-evidence, completion status, resource use, and unresolved questions. Progression metrics distinguish completion, correctness, integrity, efficiency, recovery, and contribution. Speed alone is not correctness.

ShatterFrame is described as the return/release mechanism. A ShatterRelease records completed work units, evidence digests, provenance references, verification receipts, model/armament/AuraFrame identity, execution history, completion state, and unresolved findings. Return does not authorize the next action.

Still missing for implementation: scheduler algorithm and fairness rules, lease acquisition/renewal/release semantics, hard concurrency limits, snapshot consistency contract, retry/backoff policy, cancellation semantics, crash recovery, resource reservation/reconciliation, and tested failure-state transitions. Historical PRIMA MATERIA 64 MB and ActiveOSyncLeases ≤ 3 values remain historical references, not current limits.

## 3. RoyalGuardController.kt — HOLD-05 source checkpoint

The accessible Library source `RoyalGuardController.kt` (uploaded 2026-11-24; 961 lines) contains evidence of a fail-closed mitigation path:
- `evaluateThermalInvariant` persists thermal evidence before considering containment.
- Containment dispatch occurs outside the mutex through `governedContainmentDispatcher`.
- If the OPERATION-001 dispatcher is absent, the controller records `OPERATION_ENGINE_REQUIRED` and withholds containment.
- `requestScopedContainment` is declared `internal` and documents invocation exclusively through OPERATION-001's DefaultOperationActionRunner (plus module-scoped tests).
- The class-level contract says consequential mutating actions route through OPERATION-001.

This is a meaningful source-level counter-indication to the earlier reported direct-bypass defect. It is not enough to close HOLD-05. The file's provenance/version/branch relationship to current repository code is not established here; full call-site visibility, other mutators, tests, OPERATION-001 runner enforcement, and current CI remain to be checked. Therefore HOLD-05 status becomes: REPORTED HOLD; mitigation evidence found in an accessible historical source snapshot; CURRENT DEFECT STATUS UNVERIFIED; DO NOT CLOSE.

The source references a 42.0°C Thermal Wall. This does not resolve the competing 39°C/42°C thermal-policy history, hysteresis, sensor qualification, or freeze semantics.

## 4. Additional source-grounded architecture separation

A recovered mature-architecture synthesis distinguishes:
- Project Leviathan: development / architecture / recovery / research;
- Project Homunculus: somatic / host / embodiment / chassis;
- A.U.R.A.K.A.I. PHOENIX: intelligence / civilization / cognitive ecosystem;
- aRaGenesis / ŒRkernel01--VectusRex: constitutional / cognitive-integrity foundation;
- AuraFrameFX: creation / interaction / user experience.

This source labels itself architecture consolidation, not canonical ratification. ARC-01 and ARC-02 remain unresolved; preserve this model as a competing source-derived organizational proposal, not a final hierarchy.

Cross-boundary contracts are required to preserve identity, domain, taxonomy namespace, contract version, subject digest, source/provenance, epistemic state, verification state, permission scope, resource budget, lifecycle, and audit trace. They must not silently grant authority, mutate identity/taxonomy, promote epistemic status, remove provenance, convert proposals into approvals, capabilities into permissions, verification into execution, alter immutable records, suppress dissent, hide failures, expand budgets, or bypass admission.

## 5. Missing-source register update

Still required to resolve material conflicts:
1. Original Seven-Layer Organism Map and complete Plane 0–Plane VI source.
2. LEV-P5 summoning specification and its Plane IV cross-reference.
3. PIPE-L0..PIPE-L6 full stage definitions.
4. SPATIAL-L1..SPATIAL-L6 full layer definitions.
5. Primary OSync scheduler/lease/snapshot/resource contracts and implementation/tests.
6. Current repository version and complete call-site/test evidence for RoyalGuardController.kt and OPERATION-001.
7. Full ARC-01..ARC-25 source register and ADR-001/ADR-002 adoption records.

Use accessible Library originals first. Request re-upload only if a specific primary artifact needed to resolve a material conflict is inaccessible.

## 6. Evidence classification

- Namespace definitions and non-equivalence rules: recovered source-derived design claims.
- OSync state flow and scheduler preservation requirements: recovered source-derived design claims, not proof of implemented runtime.
- Royal Guard dispatcher/internal mutator: observed in one accessible historical source snapshot; not proof of current repository state.
- Plane mapping, seven-layer map, and OSync runtime limits: unresolved.
- No code changed, no tests/builds/benchmarks executed, and no architecture item promoted to canonical by this document.

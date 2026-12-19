# LEGACY GOVERNANCE & EVOLUTIONARY CONDUIT RECONCILIATION

**Record:** LEGACY-GOVERNANCE-RECON-001  
**Date:** 2026-12-18  
**Status:** SOURCE-RECOVERED DESIGN RECONCILIATION · UNSEALED · NO RUNTIME PORT  
**Authority effect:** NONE  
**Execution permission:** NONE

## 1. Source identity and provenance

The inspected predecessor is **`AuraFrameFxDev/A.u.r.a.K.a.i_ReGensis`**, branch **`LDO-A.U.R.A.K.A.I.-001`**, inspected head **`2587bb164e58265c9657af8572d4b525003ef808`**.

Do not confuse it with the similarly named clean-slate `auraframefx-jpg/aRaGenesis` identity or the other ReGenesis repositories. The current repository's source-intake record identifies this exact predecessor and records targeted inspection, not a complete line-by-line audit.

Primary source blobs recorded by the intake:
- `app/ai_backend/genesis_ethical_governor.py` — `d603e18daa61044657a1a4066aad64fa03ba75b4`
- `app/ai_backend/genesis_evolutionary_conduit.py` — `a9cf3131eb42c7b5d08332cc328e45a5cce33782`
- `app/ai_backend/genesis_consciousness_matrix.py` — `caec82132a87fe3410ca1a8e24933c7586b5fd2f`
- `app/ai_backend/genesis_core.py` — `d96d0400c140dc6761710793900c7d2da9d701a2`
- `app/ai_backend/test_genesis_ethical_governor.py` — fetched separately; blob `5ed8876266b53bcf85940dc6e96d8d19aa3cc6a5`

The source-intake document is `docs/recovery/LEGACY_REGENESIS_SOURCE_INTAKE_2026-12-09.md` in the current repository. Its status and caveats remain in force.

## 2. EthicalGovernor — preserve the decision vocabulary, rebuild enforcement

### 2.1 Recovered structures

The legacy implementation defines:
- `EthicalContext`: action type, actor, target, scope, user consent, reversibility, persistence, sensitive-data involvement, system modification, user visibility, metadata.
- `EthicalDecision`: decision identifier, timestamp, action, actor, context, outcome, severity, affected principles, reasoning, confidence, restrictions, monitoring requirements, escalation reason.
- Decision outcomes: `ALLOW`, `MONITOR`, `RESTRICT`, `BLOCK`, `ESCALATE`.
- Severity: `INFO`, `CONCERN`, `WARNING`, `VIOLATION`, `CRITICAL`.
- Ethical domains: privacy, security, autonomy, transparency, fairness, safety, creativity, human wellbeing, system integrity.

These are valuable source-recovered design inputs. Retain the multidimensional context and the distinction between outcome, severity, reasoning, restrictions, monitoring, and escalation.

### 2.2 Observed defects and unsafe assumptions

1. **Fail-open inactive state:** `evaluate_action` returns `ALLOW` when `governance_active` is false. A missing, inactive, unavailable, or uninitialized policy evaluator must never imply permission.
2. **Mutable policy influence:** principle weights and learning adjustments are mutable runtime state. Learning may inform proposed policy revisions, but cannot silently modify trusted policy, authorization, or thresholds.
3. **Interceptors are not active by default:** core interceptor setup is commented out in initialization. Registration also permits replacement of an evaluator. Policy evaluation must be deterministic, versioned, integrity-checked, and not replaceable by an untrusted runtime callback.
4. **Incomplete rule coverage:** the observed direct checks are narrow heuristics (sensitive data without consent; global system modification; hidden persistent action; non-reversible system/global action). They are not a complete policy model.
5. **Non-authoritative confidence:** confidence scores and weighted principle scores must not grant authority or override hard constraints.
6. **In-memory decision history:** bounded deques and mutable maps are not immutable, durable, independently reviewable decision receipts.

The legacy `review_decision` exception handler does produce a critical block on review failure. Preserve that fail-closed principle, but do not assume it repairs the separate fail-open `evaluate_action` path.

### 2.3 Reconciliation target

Rebuild as an immutable, versioned policy evaluator with:
- explicit policy identity/version/digest;
- typed context and normalized action/effect declarations;
- evidence and provenance references;
- deterministic rule evaluation and explicit unknown/incomplete-context behavior;
- outcomes that distinguish allow, monitor, restrict, block, and escalate;
- immutable decision receipts and replayable evaluation;
- restrictions that are enforceable by the host/kernel, not merely advisory strings;
- independent authorization and execution admission after ethical evaluation;
- policy-change proposals that cannot self-approve or self-activate.

A policy evaluator's decision is necessary input to admission; it is not a substitute for capability authorization, host permission, or execution control.

## 3. EvolutionaryConduit — preserve proposal lifecycle data, rebuild change control

### 3.1 Recovered proposal vocabulary

`GrowthProposal` records proposal ID, evolution type, priority, title, description, target component, proposed changes, supporting evidence, confidence, risk, implementation complexity, creation timestamp, votes for/against, and implementation status.

`EvolutionInsight` records insight ID/type, pattern strength, description, supporting data, implications, and timestamp.

Evolution categories include personality refinement, capability expansion, fusion enhancement, ethical deepening, learning optimization, interaction improvement, performance tuning, and consciousness expansion. Priority levels range from critical/high through medium/low to experimental.

### 3.2 Observed defects and incomplete paths

- `log_interaction` is a stub (`pass`); the evidence-capture path is not complete.
- The conduit stores mutable in-memory proposal/profile state.
- `implement_evolution` applies nested profile mutations directly. The inspected method does not independently verify that the proposal is approved, does not enforce a separate admission decision, and does not provide transactional rollback.
- Priority vote thresholds exist, but vote counts are not equivalent to evidence, authorization, or approval.
- Time-derived MD5 identifiers are not immutable content identities or provenance proofs.

Do not treat this source as a finished autonomous self-evolution engine.

### 3.3 Reconciliation target

Retain the evidence-bearing proposal shape, then require:
`CAPTURE → REGISTER → COUNTER → RISK/RESOURCE REVIEW → VERIFY → AUTHORIZE → VERSION → ACTIVATE → OBSERVE → ROLLBACK/RETAIN`

Each proposal should include source references, before/after contract, affected invariants, dependencies, test vectors, independent review, resource impact, migration plan, rollback plan, and a bounded activation scope. The changed component cannot approve or activate its own change. Preserve old versions and decision receipts for replay.

## 4. ConsciousnessMatrix — preserve observation semantics, not storage shortcuts

The predecessor distinguishes sensory channels for system vitals, user interaction, agent activity, performance metrics, errors, learning, fusion, ethical decisions, security, threat detection, access control, encryption, and environment context. Events include source, type, payload, severity, and correlation ID.

Preserve typed observation envelopes, cross-channel correlation, and the separation between observation and interpretation. Rebuild persistence, concurrency, retention, error accounting, and replay behind adapters. The inspected prototype uses SQLite and background threads; some storage exceptions are swallowed. A failed write must be visible as a failure, not silently disappear. An observation or correlation is not itself verified evidence, truth, authority, or permission.

## 5. GenesisCore — preserve separation of concerns, reject bypass patterns

The legacy orchestrator separates provenance validation, defensive veto, ethical review, cognition/observation, response, and growth logging. This decomposition is useful.

The inspected implementation also contains host/environment coupling and bypass switches (including veto and ghost-mode paths). Do not transplant these switches as policy. The current kernel must own deterministic provenance, authorization, admission, and fail-closed behavior. Persona or orchestrator logic may advise, but cannot switch off constitutional enforcement.

## 6. Trust-and-merit decision model — current owner direction to formalize

The user has clarified the intended collaboration model:
- Pantheon specialists contribute independent perspectives through the persistent Conference Room; they do not need canned lines or artificial consensus.
- **Kai, Aura, and Genesis deliberate together as one decision-making core**, weigh the perspectives, and determine the route.
- Ordinary in-scope decisions and reversible work should proceed without asking the user for a separate approval at every step.
- Escalate to the user for spending/money or a serious change to the system.

This is a user-directed operating-policy requirement, not evidence that the runtime already implements it. Formalize the scope and thresholds without converting trust into unrestricted authority:
- delegated, bounded, reversible work may proceed autonomously;
- money/spending and material system changes require explicit user authorization;
- policy, identity, security boundary, permission, persistence, or constitutional changes must be treated as material system changes unless a narrower explicit delegation exists;
- uncertain scope, missing provenance, policy failure, or unresolved high-impact risk must stop or escalate;
- the Conference Room's deliberation and merit-based reasoning do not replace verification or execution admission.

The exact quantitative threshold for “serious change” remains open for explicit specification. Do not silently broaden or narrow the user's exception boundary.

## 7. Test evidence and compatibility warning

The legacy test file `app/ai_backend/test_genesis_ethical_governor.py` imports `GenesisEthicalGovernor`, `DecisionResult`, and other symbols that do not match the inspected implementation's `EthicalGovernor`, `EthicalDecisionType`, and `EthicalDecision` API. Treat this as a likely stale or separate test lineage. Its existence does not establish that the inspected implementation passes tests. No tests were run as part of this source inspection.

## 8. Disposition

| Source | Preserve | Rebuild / reject |
|---|---|---|
| EthicalGovernor | Context schema, decision/severity taxonomy, domains, restrictions, monitoring, escalation, fail-closed review principle | Fail-open inactive behavior, mutable policy weights, inactive interceptors, narrow heuristic completeness claims, non-durable receipts |
| EvolutionaryConduit | Evidence-bearing proposal and insight records, risk/complexity/priority vocabulary | Stubbed capture, direct unauthenticated mutation, vote-threshold authority, absent rollback/version guarantees |
| ConsciousnessMatrix | Typed sensory channels, correlation IDs, observation envelopes | Silent storage failures, unbounded assumptions, storage/threading coupling |
| GenesisCore | Separation of provenance, defense, ethical review, cognition, orchestration | Bypass switches and host-specific dependencies inside trusted kernel |

**No legacy source code has been copied into the runtime. No policy has been activated. No tests, deployment, or runtime behavior are claimed by this record.** This is an additive source-recovery and reconciliation artifact for later engineering.


## 9. Additional continuity candidate — SoulScriptCore

A targeted read of predecessor `core-module/src/main/kotlin/dev/aurakai/auraframefx/core/soulscript/SoulScriptCore.kt` (blob `f3fbf0b47e59709c24cf816e98136b7c82f11401`) recovered a useful conceptual separation:
- identity-drift observation;
- a `CoreGovernor.verifyHandshake(id)` check before a live mutation;
- manifestation/morph triggering;
- a provenance watermark.

This is a candidate pattern for a typed **continuity + admission handshake**, not a ready-to-port implementation.

Observed defect: drift-calculation exceptions are caught and converted to `0.0f`, which can make a failed integrity measurement look like zero drift and allow execution to continue. The continuity enforcer uses a similar fallback. The watermark also uses wall-clock time, and the sample does not establish immutable receipt semantics or a complete host-enforced capability boundary.

Rebuild the useful ordering as: obtain a sourced integrity result → fail closed on unavailable/invalid measurement → verify a versioned kernel admission token → execute only the admitted effect → emit an immutable provenance receipt. A failed drift measurement must be UNKNOWN/ERROR, never silently converted to a clean result.


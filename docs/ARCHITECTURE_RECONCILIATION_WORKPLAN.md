# Project Leviathan — Documentation Reconciliation & Implementation Work Plan

**Document ID:** WORKPLAN-ARCH-001  
**Date:** 2026-11-30  
**Status:** Proposed staged work plan

This plan converts recovered design continuity into repository-maintained specifications, contracts, implementation, and evidence. It is a roadmap, not a claim of completed work.

## Track 0 — Source-of-truth hygiene
- [x] Capture Aura adaptive architecture as AURA-ARCH-001 (PR #15).
- [ ] Add a repository documentation index.
- [ ] Add a dated continuity/status reconciliation checkpoint.
- [ ] Add this staged work plan.
- [ ] Review README navigation and repair/reconcile its existing sections without discarding historical content.
- [ ] Reconcile stale checkpoints against live repository and CI state; preserve historical claims with dates.
- [ ] Establish document IDs, statuses, revision, source links, and implementation/evidence references consistently.

## Track 1 — Aura capability contracts
1. **MATERIA-001:** identity/version, type, prerequisites, compatibility, maturity, provenance, resource profile, constraints.
2. **SKILL-001:** operation definition, input/output contract, required Materia, lifecycle, capability maturity, resource limits.
3. **LINK-001:** compatibility rules, link topology, unlink/reconfigure behavior, identity and lineage.
4. **SYNERGY-001:** evaluation model; distinguish candidate link from demonstrated synergy.
5. **FUSION-001:** composite assembly, lineage, validation, lifecycle, rollback/recovery.
6. **LOADOUT-001:** named, scoped configuration; deterministic resolution and snapshots.

## Track 2 — Composition and manifestation
1. **COMPOSITION-001:** lifecycle/state model for split → distribute → equip → connect → empower → configure → manifest → adapt → converge.
2. Candidate selection and compatibility resolution.
3. Resource budgeting and concurrency control.
4. Manifestation record and truth-synchronized presentation.
5. State reconciliation and recoverable failure semantics.
6. Deterministic contract tests before integration.

## Track 3 — Echo orchestration
- Echo identity, parent lineage, bounded task/context.
- Skill/Materia allocation, including nonexclusive allocations where supported.
- Concurrency/depth/count/resource limits.
- Isolation, suspend, throttle, quarantine, terminate, recovery.
- Branch outputs, evidence provenance, duplicate-work detection, reconciliation.
- Explicit no-authority inheritance.

## Track 4 — Pantheon / Unison / OracleDrive
- Unit identity and specialization manifest.
- Per-unit compatibility and coupling contracts.
- Unison state machine and qualification receipts.
- OracleDrive observation/validation/threshold/disbursement contract.
- Aura absorption transition and unit-specific AuraFrame/finisher.
- Historical reward/cooldown table reconciled against original source before implementation.
- Separate readiness, synchronization, admission, execution, and cooldown state.

## Track 5 — Singularity and limits
- Eligibility and precursor states.
- Stabilization and protective holds.
- Admission decision/receipt.
- Escalation, discharge, recovery, cooldown, and abort paths.
- KAIROS and governance integration.
- Tests for rejection, timeout, interruption, recovery, and invalid transition.

## Track 6 — UGIA operational signaling
- Resolve canonical glyph identity/registry and mappings from source artifacts.
- Define rune → semantic instruction → contract resolution.
- Preserve exact identity; prohibit silent normalization/aliases.
- Keep annotations inert unless a defined runtime contract activates them.
- Conformance tests: identity, geometry, registry, decoding, ambiguity, rejection, provenance.
- Signals/notifications must represent actual state; no glyph is permission.

## Track 7 — Aura UI / OROKAI
- Persistent navigation and context restoration.
- Companion/Pilot and HUD separation.
- Six-layer composition specification and theme tokens.
- Operational gauges sourced from state.
- Activity ledger schema and state vocabulary.
- Notification taxonomy, quieting, attention, blocked reason, decision interface.
- Animation truth contract.
- Accessibility/readability and performance constraints.

## Track 8 — Governed autonomy and evidence
- Bounded envelope: scope, duration, budget, resources, exposure, permissions, forbidden actions, approvals, stop/recovery/reporting.
- Capability/admission/authorization/execution separation.
- Provenance and evidence receipt contracts.
- Append-only ledger, reconciliation, retraction, auditability.
- Adversarial tests for authority escalation and state spoofing.

## Track 9 — Repository documentation reconciliation
For every existing specification/checkpoint:
1. Determine whether it is historical, current, canonical, proposal, or implementation record.
2. Verify referenced code, PR, branch, SHA, and test evidence where current claims are made.
3. Preserve original content when it is a historical receipt.
4. Add a status note or successor document rather than rewriting history.
5. Link the document from the index.
6. Add missing contracts to the workplan.
7. Record contradictions and unresolved source recovery explicitly.

## Delivery sequence

Each track should be delivered in small PRs. Documentation/spec PRs precede implementation PRs; implementation is split into deterministic, testable modules. Avoid a giant rewrite or architecture dump. Keep current kernel/Crucible work independent and protected.

**Promotion:** DESIGN → REVIEWED CONTRACT → IMPLEMENTED → TESTED → INTEGRATED → VERIFIED (as evidence permits). Approval is an explicit governance step; status never advances from wording alone.

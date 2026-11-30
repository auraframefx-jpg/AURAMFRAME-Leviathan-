# Project Leviathan — Documentation Index & Source-of-Truth Map

**Document ID:** DOC-INDEX-001  
**Updated:** 2026-11-30  
**Status:** Additive documentation control

## How to use this repository

Use this index to orient development. The repository is the engineering continuity anchor; chat is brainstorming/context, not a substitute for source-controlled artifacts.

**Promotion rule:** proposals/design captures → reviewed contracts → implementation → tests/evidence → integration → approved promotion. Do not infer implementation from documentation.

## Canonical architecture anchors

| Area | Document | Status |
|---|---|---|
| Project overview and constitution | `README.md` | Existing overview; contains architecture and epistemic principles. Review for future cleanup rather than replacing blindly. |
| Aura adaptive architecture | `docs/AURA-ARCH-001_ADAPTIVE_COMPOSITION_MANIFESTATION.md` | Design capture (Nov 30); new PR #15. |
| SoulScript brain-run contracts | `SOULSCRIPT_BRAIN_RUN_CONTRACTS.md` | Existing contract reference; reconcile against implementation before promotion. |
| SoulScript protocol | `docs/SOULSCRIPT_APOCALYPSE_PROTOCOL.md` | Existing protocol artifact; status requires review. |
| Pulse / presence | `docs/AURA_PULSE_SPECIFICATION.md` | Existing specification. |
| Desktop orchestration | `docs/DESKTOP_ORCHESTRATION_CONTRACT.md` | Existing contract; reconcile with current runtime. |
| Runtime dependencies | `docs/RUNTIME_DEPENDENCY_MATRIX.md` | Existing report; dated evidence should not be treated as current without refresh. |
| Repository inventory | `docs/REPOSITORY_INVENTORY.md` | Historical reconnaissance; contains older aRaGenesis snapshots/branches and should not be used as live status. |
| Continued-work checkpoint | `docs/CONTINUED_WORK_AND_CHECKPOINTS.md` | Historical checkpoint. Reconcile stale branch/SHA/test claims before relying on them. |
| Background reconnaissance | `docs/BACKGROUND_AGENT_RECONNAISSANCE.md` | Historical research record. |
| Desktop environment | `docs/DESKTOP_ENVIRONMENT_REPORT.md` | Environment snapshot, not current machine state. |
| Desktop foundation recommendation | `docs/DESKTOP_FOUNDATION_RECOMMENDATION.md` | Historical recommendation / gap analysis. |
| Research / catalyst roster | `docs/research/HISTORICAL_GEM_ROSTER.md` | Historical catalog; not a runtime manifest. |
| Research dossier | `docs/research/ARGAN-GROK-EXT-RESEARCH-001.md` | Research artifact; source status must be retained. |

## Repository and workstream boundaries

- **Project Leviathan:** umbrella architecture and integration repository.
- **aRaGenesis:** clean-slate cognitive kernel; separate repository and independent contracts.
- **Legacy ReGenesis:** historical/reference corpus only; not inherited kernel architecture.
- **Aura architecture:** companion capability composition and manifestation design; implementation is staged and governed.
- **UGIA-001:** symbolic/glyphic language engineering; experimental mappings remain unpromoted until conformance.
- **Crucible / Skill-Core / admission:** deterministic integrity and evidence gates. Creative composition does not alter these boundaries.
- **Homunculus / PHOENIX:** organism/civilization architecture; specifications and implementation status must remain separate.
- **Host integrations:** Android, desktop, cloud, device, model, and UI adapters remain outside pure kernel.

## Current work anchors

- PR #12 — Crucible gate scripts/checkpoint; implementation verification status is described in the PR.
- PR #13 — compile-blocker corrections; CI status must be refreshed before making claims.
- PR #14 — historical receipt; source verification status is disclosed in PR.
- PR #15 — Aura adaptive composition/manifestation architecture capture.
- This index PR — repository-wide document navigation, status hygiene, and staged work plan.

## Document-control conventions

Use these labels consistently:
- **CANON** — approved governing design.
- **DESIGN CAPTURE** — recovered/brainstormed design, not yet reconciled or approved.
- **PROPOSED** — candidate contract or approach.
- **IMPLEMENTED** — source exists; does not imply passing tests.
- **TESTED** — named test evidence exists for exact source/commit.
- **INTEGRATED** — integration demonstrated with evidence.
- **DEVICE-VERIFIED** — device-specific evidence captured.
- **HOLD / UNVERIFIED** — promotion blocked or evidence incomplete.
- **HISTORICAL** — prior snapshot; not current operational state.

Every status statement should identify the artifact, exact revision/commit where applicable, evidence, and timestamp. Historical records should be preserved; update current status in a new checkpoint rather than silently rewriting history.

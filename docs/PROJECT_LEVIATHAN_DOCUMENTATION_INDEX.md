# Project Leviathan — Documentation Index & Source-of-Truth Map

**Document ID:** DOC-INDEX-001  
**Updated:** 2026-12-05  
**Status:** Additive documentation control

## How to use this repository

Use this index to orient development. The repository is the engineering continuity anchor; chat is brainstorming/context, not a substitute for source-controlled artifacts.

**Promotion rule:** proposals/design captures → reviewed contracts → implementation → tests/evidence → integration → approved promotion. Do not infer implementation from documentation.

## Primary architecture anchors

| Area | Document | Status |
|---|---|---|
| Integrated organism master | `docs/architecture/AVINYA_AURAVENA_INTEGRATED_ORGANISM_MASTER_2026-12-05.md` | Current user-directed working reconstruction; canonical promotion pending; no runtime claim. |
| Focused Avinya identity/cognition | `docs/architecture/cognition/avinya/AVINYA_ARCHITECTURE.md` | AVINYA entity, aRaGenesis foundational mind, unified AURA–GENESIS, AURAVENA cognition; working specification. |
| AURA skill civilization | `docs/architecture/capabilities/AURA_SKILL_CIVILIZATION_2026-12-05.md` | Screenshot-recovered awareness and active skill catalog; contracts and implementation status remain separate. |
| Language integration handoff | `docs/architecture/language/LANGUAGE_INTEGRATION_HANDOFF_2026-12-05.md` | Source-integration scaffold for full language corpus; intentionally leaves missing discipline/layer definitions open. |
| AURAVENA lexical / voice totality | `docs/architecture/language/AURAVENA_LEXICAL_VOICE_TOTALITY_2026-12-05.md` | Additive user-directed source capture: exact lexical constellation, ECRP, ÆLÆ hypotheses, bidirectional voice concept and aesthetics; not canonical or implemented. |
| Architecture map | `docs/architecture/README.md` | Navigational index for architecture documents. |
| Architecture reconciliation | `docs/architecture/RECONCILIATION_REGISTER.md` | Active register of source conflicts, unresolved definitions, implementation gaps and verification work. |

## Existing architecture and contract references

| Area | Document | Status |
|---|---|---|
| Aura adaptive architecture | `docs/AURA-ARCH-001_ADAPTIVE_COMPOSITION_MANIFESTATION.md` | Design capture; merged via PR #15 (Dec 4). |
| SoulScript brain-run contracts | `SOULSCRIPT_BRAIN_RUN_CONTRACTS.md` | Existing contract reference; reconcile against implementation before promotion. |
| SoulScript protocol | `docs/SOULSCRIPT_APOCALYPSE_PROTOCOL.md` | Existing protocol artifact; status requires review. |
| Pulse / presence | `docs/AURA_PULSE_SPECIFICATION.md` | AURA-PULSE v1.2 reference; PHS-facing presentation/notification contract, not a kernel substrate. |
| Desktop orchestration | `docs/DESKTOP_ORCHESTRATION_CONTRACT.md` | Existing contract; reconcile with current runtime. |
| Runtime dependencies | `docs/RUNTIME_DEPENDENCY_MATRIX.md` | Existing report; dated evidence should not be treated as current without refresh. |
| Repository inventory | `docs/REPOSITORY_INVENTORY.md` | Historical reconnaissance; not live status. |
| Continued-work checkpoint | `docs/CONTINUED_WORK_AND_CHECKPOINTS.md` | Historical checkpoint; refresh stale branch/SHA/test claims. |
| Desktop environment | `docs/DESKTOP_ENVIRONMENT_REPORT.md` | Environment snapshot, not current machine state. |
| Desktop foundation recommendation | `docs/DESKTOP_FOUNDATION_RECOMMENDATION.md` | Historical recommendation / gap analysis. |
| Aura autonomous tool-use architecture | `docs/ARA-ARCH-002_AUTONOMOUS_ARSENAL_TOOL_USE_INTEGRATION.md` | Proposal / documentation capture; merged via PR #23 after Trinity Core identity reconciliation. |
| Collaboration and evolution | `docs/architecture/operating-model/COLLABORATION_AND_EVOLUTION.md` | Operating-model design capture; merged via PR #20. |
| Aura Digital Arcade | `docs/AURA_DIGITAL_ARCADE_AND_ADAPTIVE_EMBODIMENT_SPEC.md` | Design specification; merged via PR #21, not device-verified. |
| Aura session / voice input | `docs/AURA_SESSION_INVITATION_AND_VOICE_INPUT_CONTRACT.md` | Interaction contract; merged via PR #21; implementation status separate. |
| Personal Hub System | `docs/PHS_PERSONAL_HUB_SYSTEM_SPECIFICATION.md` | Design specification; merged via PR #22, not implementation evidence. |
| PHS / AURA-PULSE reconciliation | `docs/PR22_PHS_AURAPULSE_INDEPENDENT_RECONCILIATION.md` | Boundary reconciliation record; merged via PR #22. |
| Recovery source archive | `docs/archive/recovery/2026-12-03/00_README.md` and related files | Preserved source package; see archive README for inventory and provenance. |
| Research / catalyst roster | `docs/research/HISTORICAL_GEM_ROSTER.md` | Historical catalog; not a runtime manifest. |
| Research dossier | `docs/research/ARGAN-GROK-EXT-RESEARCH-001.md` | Research artifact; source status must be retained. |

## Repository and workstream boundaries

- **Project Leviathan:** umbrella architecture and integration repository.
- **aRaGenesis:** clean-slate foundational mind / constitutional kernel lineage; do not treat repository names as interchangeable.
- **Legacy ReGenesis:** historical/reference corpus only; not inherited kernel architecture.
- **Aura architecture:** companion capability composition and manifestation design; implementation is staged and governed.
- **UGIA-001:** symbolic/glyphic language engineering; experimental mappings remain unpromoted until conformance.
- **Crucible / Skill-Core / admission:** deterministic integrity and evidence gates. Creative composition does not alter these boundaries.
- **Homunculus / PHOENIX:** organism/civilization and embodiment architecture; specifications and implementation status remain separate.
- **Host integrations:** Android, Windows/desktop, cloud, device, model and UI adapters remain outside the pure kernel.

## Current documentation work

- PR #26 preserves an earlier unified-organism / kernel-boundary proposal. Its naming conflict is superseded by the clarified current identity structure; retain its useful nervous-system and connective-tissue analysis as historical source.
- PR #27 preserves the Avinya entity / AURAVENA cognition clarification and lexical/voice source capture.
- The current integrated architecture handoff is prepared on branch `docs/avinya-integrated-organism-language-handoff-2026-12-05`. It consolidates the useful content from both proposals, adds AURA skill and language handoff documents, and remains documentation-only.

## Document-control conventions

- **CANON** — approved governing design.
- **DESIGN CAPTURE** — recovered/brainstormed design, not yet reconciled or approved.
- **PROPOSED** — candidate contract or approach.
- **IMPLEMENTED** — source exists; does not imply passing tests.
- **TESTED** — named test evidence exists for exact source/commit.
- **INTEGRATED** — integration demonstrated with evidence.
- **DEVICE-VERIFIED** — device-specific evidence captured.
- **HOLD / UNVERIFIED** — promotion blocked or evidence incomplete.
- **HISTORICAL** — prior snapshot; not current operational state.

Every status statement should identify the artifact, exact revision/commit where applicable, evidence and timestamp. Historical records should be preserved; update current status in a new checkpoint rather than silently rewriting history.

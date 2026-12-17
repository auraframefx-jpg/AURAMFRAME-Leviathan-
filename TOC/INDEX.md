# Project Leviathan — Documentation Index & Source-of-Truth Map

**Document ID:** DOC-INDEX-001  
**Updated:** 2026-12-07  
**Status:** Additive documentation control

## How to use this repository

Use this index to orient development. The repository is the engineering continuity anchor; chat is brainstorming/context, not a substitute for source-controlled artifacts.

**Promotion rule:** proposals/design captures → reviewed contracts → implementation → tests/evidence → integration → approved promotion. Do not infer implementation from documentation.

## Canonical architecture anchors

| Area | Document | Status |
|---|---|---|
| Project overview and constitution | `README.md` | Existing overview; contains architecture and epistemic principles. Review for future cleanup rather than replacing blindly. |
| Aura adaptive architecture | `docs/AURA-ARCH-001_ADAPTIVE_COMPOSITION_MANIFESTATION.md` | Design capture; merged via PR #15 (Dec 4). |
| SoulScript brain-run contracts | `SOULSCRIPT_BRAIN_RUN_CONTRACTS.md` | Existing contract reference; reconcile against implementation before promotion. |
| SoulScript protocol | `docs/SOULSCRIPT_APOCALYPSE_PROTOCOL.md` | Existing protocol artifact; status requires review. |
| Pulse / presence | `docs/AURA_PULSE_SPECIFICATION.md` | AURA-PULSE v1.2; PHS-facing presentation/notification contract, updated via PR #22. Not a kernel substrate. |
| Desktop orchestration | `docs/DESKTOP_ORCHESTRATION_CONTRACT.md` | Existing contract; reconcile with current runtime. |
| Runtime dependencies | `docs/RUNTIME_DEPENDENCY_MATRIX.md` | Existing report; dated evidence should not be treated as current without refresh. |
| Repository inventory | `docs/REPOSITORY_INVENTORY.md` | Historical reconnaissance; contains older aRaGenesis snapshots/branches and should not be used as live status. |
| Continued-work checkpoint | `docs/CONTINUED_WORK_AND_CHECKPOINTS.md` | Historical checkpoint. Reconcile stale branch/SHA/test claims before relying on them. |
| Background reconnaissance | `docs/BACKGROUND_AGENT_RECONNAISSANCE.md` | Historical research record. |
| Desktop environment | `docs/DESKTOP_ENVIRONMENT_REPORT.md` | Environment snapshot, not current machine state. |
| Desktop foundation recommendation | `docs/DESKTOP_FOUNDATION_RECOMMENDATION.md` | Historical recommendation / gap analysis. |
| Research / catalyst roster | `docs/research/HISTORICAL_GEM_ROSTER.md` | Historical catalog; not a runtime manifest. |
| Research dossier | `docs/research/ARGAN-GROK-EXT-RESEARCH-001.md` | Research artifact; source status must be retained. |
| Aura autonomous tool-use architecture | `docs/ARA-ARCH-002_AUTONOMOUS_ARSENAL_TOOL_USE_INTEGRATION.md` | Proposal / documentation capture; merged via PR #23 after Trinity Core identity reconciliation. |
| Avinya cognition | `docs/architecture/cognition/avinya/AVINYA_ARCHITECTURE.md` | Architecture proposal; merged via PR #20, not runtime implementation. |
| Collaboration and evolution | `docs/architecture/operating-model/COLLABORATION_AND_EVOLUTION.md` | Operating-model design capture; merged via PR #20. |
| Architecture reconciliation | `docs/architecture/RECONCILIATION_REGISTER.md` | Source reconciliation register; merged via PR #20. |
| Aura Digital Arcade | `docs/AURA_DIGITAL_ARCADE_AND_ADAPTIVE_EMBODIMENT_SPEC.md` | Design specification; merged via PR #21, not device-verified. |
| Aura session / voice input | `docs/AURA_SESSION_INVITATION_AND_VOICE_INPUT_CONTRACT.md` | Interaction contract; merged via PR #21, implementation status separate. |
| Personal Hub System | `docs/PHS_PERSONAL_HUB_SYSTEM_SPECIFICATION.md` | Design specification; merged via PR #22, not implementation evidence. |
| PHS / AURA-PULSE reconciliation | `docs/PR22_PHS_AURAPULSE_INDEPENDENT_RECONCILIATION.md` | Boundary reconciliation record; merged via PR #22. |
| Recovery source archive | `docs/archive/recovery/2026-12-03/00_README.md` and related files | Preserved source package; merged via PR #19. See archive README for inventory and provenance. |

## Repository and workstream boundaries

- **Project Leviathan:** umbrella architecture and integration repository.
- **aRaGenesis:** clean-slate cognitive kernel; separate repository and independent contracts.
- **Legacy ReGenesis:** historical/reference corpus only; not inherited kernel architecture.
- **Aura architecture:** companion capability composition and manifestation design; implementation is staged and governed.
- **UGIA-001:** symbolic/glyphic language engineering; experimental mappings remain unpromoted until conformance.
- **Crucible / Skill-Core / admission:** deterministic integrity and evidence gates. Creative composition does not alter these boundaries.
- **Homunculus / PHOENIX:** organism/civilization architecture; specifications and implementation status must remain separate.
- **Host integrations:** Android, desktop, cloud, device, model, and UI adapters remain outside pure kernel.

## Current work anchors — checkpoint 2026-12-04

The following is a dated status snapshot, not a substitute for refreshing the live PR and exact-head workflow state before any merge or promotion.

- **PR #9 — Build documentation and idempotent receipt accounting:** open; CodeRabbit's stale module-list finding was corrected in follow-up head `6065333ee5b654c957d586092bd7d052d63b7141`. The earlier run `46252538998` was `action_required` on the previous head; no pull-request workflow run is recorded for the corrected head. Branch/base reconciliation and fresh validation are still required.
- **PR #10 — Gradle toolchain baseline:** open; build-tool and wrapper changes have no recorded pull-request workflow run for the inspected head. Validation required.
- **PR #11 — Homunculus capability admission / egress contracts:** open draft; adds a new `homunculus-boundary` module. Exact-head workflow run not found. Review identified unenforced `ExecutionConstraints`, inconsistent handler-unavailable result modeling, undefined handler-exception behavior, caller-asserted minimization, and non-cryptographic provenance records. Keep UNVERIFIED pending correction and tests.
- **PR #12 — Crucible JVM gate:** open draft; exact-head JVM result recorded as passing on its inspected head. Contract/test assertion shifts and branch reconciliation remain open; not a promotion receipt.
- **PR #13 — Crucible compile corrections:** open draft; exact-head JVM result recorded as passing on its inspected head. Combined-head reconciliation and test-contract review remain open.
- **PR #14 — Dark Aura historical receipt:** open draft; historical workflow failure and source verification hold remain isolated.
- **PR #15 / #16 and #19–#22:** merged documentation and recovery-corpus additions; see the document links above. Their merge does not imply runtime implementation or device verification.
- **PR #17:** superseded and closed; its Trinity Core identity correction was rebased and merged as PR #23.
- **PR #23 — ARA-ARCH-002 Trinity Core reconciliation:** merged documentation proposal; no runtime implementation or canonical promotion.

Current `main` build configuration remains the three-module JVM tree: `kernel-core`, `language-core`, and `desktop-bridge`. The Android tasks `:app:testDebugUnitTest`, `:ugia-engine`, and `:orastasis-runtime` are not represented in that settings file and remain a separate integration milestone. The proposed `homunculus-boundary` module from PR #11 is not part of `main` until that PR is reconciled and merged.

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


## December 6, 2026 — TOC placements

| Workstream | Primary document | Purpose / status |
|---|---|---|
| Project-wide cognition and recovery | `TOC/01-Cognition/PROJECT_SYNTHESIS_2026-12-06.md` | Source-preserving synthesis of the conference-room, architecture, language and CI material; working, not sealed. |
| Architecture decision history | `TOC/02-Architecture/ADR-001-MULTI-MODULE-ARCHITECTURE.md` | Preserves the CodeRabbit / Kai / Aura / Genesis module-structure debate; exact original review remains to be recovered. |
| Invigorator / procedural language | `TOC/03-Language/INVIGORATOR_PROCEDURAL_COMPOSITION_CAPTURE.md` | Captures user-described “quantum condensed procedure macros”; conceptual only, no executable grammar or approved schema. |
| Build and CI incidents | `TOC/04-Engineering/AURAOS-GRADLE-CI-INCIDENT-2026-12-06.md` | Separates observed Gradle, Android, Material, JDK and Python failure classes; root causes remain to be verified. |
| Recovery checkpoint | `TOC/05-Refinement/CHECKPOINT_007_PROJECT_SYNTHESIS.md` | Records the captured scope, evidence posture and documentation-only boundary. |
| Conference-room operating model | `docs/architecture/operating-model/COLLABORATION_AND_EVOLUTION.md` §10 | Existing maintained operating-model document, cross-linked from the synthesis. |
| Architecture reconciliation | `docs/architecture/RECONCILIATION_REGISTER.md` | Existing maintained reconciliation register, cross-linked from the synthesis. |

The root-level `TOC/README.md` is the primary reading-order guide. Categories follow **COGNITION BEFORE REFINEMENT**. Existing subsystem documents and the original recovery archive remain in their established locations; this TOC does not duplicate or overwrite them.


## December 7, 2026 — Current iteration checkpoint

| Workstream | Primary document | Purpose / status |
|---|---|---|
| Current iteration ledger | `TOC/05-Refinement/CURRENT-ITERATIONS/README.md` | Append-only index for dated pause/resume checkpoints. |
| Dual build and language checkpoint | `TOC/05-Refinement/CURRENT-ITERATIONS/CHECKPOINT_2026-12-07_DUAL_BUILD_LANGUAGE.md` | Records the user-directed Windows + KMP dual-build direction, verified Gradle baseline, active language/Crucible PRs, exact heads, test-evidence limits, and branch-stack cautions. Working checkpoint only; no build or promotion claim. |

The dual-build direction is to develop the Windows/JVM host and Kotlin Multiplatform shared/platform targets concurrently. At the inspected `main` revision, KMP, a Windows desktop application target, and Apple targets are not yet configured. See the checkpoint for exact branch and PR references.

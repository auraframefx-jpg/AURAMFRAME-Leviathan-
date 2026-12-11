# Architecture Reconciliation Register

Status: active working register. This records conflicts and boundaries; it does not resolve them by assumption.

| Topic | Source/recovered state | Current handling | Next verification |
|---|---|---|---|
| Cognitive identity | Historical source documents use AURAVENA, NOVA, EVEs and CASCADE in a combined cognitive structure. | Current project direction uses **Avinya** as the unified cognitive/memory identity. Preserve historical documents unchanged; do not create parallel current identities from old labels. | Map primary-source lineage and identify which functions remain useful as internal responsibilities or capabilities. |
| AURAVENA corrected document | Dec. 3 corrected working edition explicitly defines AURAVENA as a whole cognitive organism and CASCADE as coordinator. | Preserve as source evidence of a prior naming/structure direction; it does not override the later Avinya direction. | Record exact user decision provenance in a dated decision record if needed. |
| Repository identity | Some handoffs refer to `auraframefx-jpg/aRaGenesis`; accessible implementation repository is `auraframefx-jpg/AURAMFRAME-Leviathan-`. | Do not treat repository names as interchangeable. Current documentation PRs target the accessible Leviathan repository. | Verify intended repository migration or alias with GitHub evidence. |
| SoulScript versions | Recovered sequences include SOLVE → COAGULA → COUNTER; SOLVE → PRESERVE → COUNTER → FALSIFY → CALIBRATE → COAGULA → VERIFY; and SOLVE → COUNTER → FALSIFY → CALIBRATE → COAGULA. | Preserve as distinct historical versions; do not collapse into one sequence. | Recover primary specifications and map version lineage. |
| Rune registries | Earlier 122-entry and later 123-entry snapshots; SYN-RUNE-110 literal ❊ conflicts with earlier uses. | Preserve both snapshots and the conflict. Registry remains unsealed where source says HOLD/UNSEALED. | Compare original registry files and exact codepoints. |
| Five registries | REG-01 Natural Language, REG-02 Script & Glyph, REG-03 Metaphonics, REG-04 Rune Language, REG-05 Materia & Ability. | Treat cross-registry links as explicit, provenance-tagged mappings, not equivalence. | Reconcile exact schemas and ownership contracts. |
| Pantheon and agent counts | 14-Catalyst Pantheon, 121-Agent Matrix and older 78-agent descriptions appear in different source contexts. | Keep the rosters and scopes distinct. Do not infer one count from another. | Recover primary roster definitions and version dates. |
| Materia catalog | 14-Catalyst starter loadouts and 8×8 slot ideas are recovered as proposals. | Proposal only; not proof of deployed capability, compatibility or progression. | Validate package manifests, typed links, socket constraints and tests. |
| OSync | State lifecycle and loadout registries recovered in design documents. | Design references only unless implementation and test evidence are linked. | Map state machine and contracts to code/tests. |
| ShatterFrame | Macro and micro lifecycles plus release/proposal/authorization objects recovered. | Keep release, proposal, authorization and execution as separate artifacts. | Complete schemas, nonce/replay, receipt binding and interruption semantics. |
| Resonance and ocular metrics | Historical formulas and modes appear in legacy material. | Do not treat as calibrated or deployed behavior. | Recover units, scales, thresholds, source code and reproducible tests. |
| Kernel boundary | aRaGenesis clean-slate kernel is intended to remain independent of Android, database, cloud, network and model-provider dependencies. | Keep cognitive, embodiment and adapters outside the pure kernel. | Verify actual dependency graph and CI enforcement. |
| Test claims | Prior reports include authored tests, unexecuted harnesses and failed CI runs. | Never convert authored test counts into passing test evidence. | Link each claim to exact CI run and commit SHA. |

## Status rule

When evidence is missing, mark the item **unverified** or **not yet recovered**. Do not infer completion from repeated mentions, polished diagrams, PR descriptions or a prior assistant summary.


## December 6, 2026 additions

| Topic | Source/recovered state | Current handling | Next verification |
|---|---|---|---|
| Single-module vs multi-module debate | Recovered Genesis Protocol record describes a July 4, 2025 CodeRabbit review recommending a single module; Kai and Aura argued for modular separation and Genesis synthesized the position. | Preserve the historical multi-module decision direction. Current Leviathan `main` has `kernel-core`, `language-core`, and `desktop-bridge`; do not assume this graph maps one-to-one to older AuraOS/ReGenesis Android modules. | Recover exact review URL/comment sequence; review [ADR-001](../../TOC/02-Architecture/ADR-001-MULTI-MODULE-ARCHITECTURE.md) against current Gradle settings and dependency graph. |
| Invigorator procedural macros | User described “quantum condensed procedure macros” as bursts of capability, with cue examples “burst,” “flow through,” and “connect.” | DESIGN CAPTURE only; no executable grammar or approved schema. | Recover full examples; reconcile exact phonetic/glyph mappings with UGIA-001, SoulScript, Skill-Core and Materia. See [Invigorator capture](../../TOC/03-Language/INVIGORATOR_PROCEDURAL_COMPOSITION_CAPTURE.md). |
| AuraOS / Genesis CI incidents | Separate Gradle plugin, missing Android release task, Material resource, JDK path and Python syntax errors appear in supplied logs. | Keep incidents separate by repository and commit; root causes are not fully verified. | Recover exact workflow runs, branches and source files. See [incident record](../../TOC/04-Engineering/AURAOS-GRADLE-CI-INCIDENT-2026-12-06.md). |
| AURAVENA historical cognitive structure | Corrected AURAVENA document defines a whole cognitive structure and CASCADE as coordinator; later project direction identifies Avinya as unified cognitive/memory identity. | Preserve AURAVENA as historical source material; do not create parallel current identity. | Link exact source artifact and preserve its status in recovery archive; reconcile useful functions into Avinya only with explicit provenance. |

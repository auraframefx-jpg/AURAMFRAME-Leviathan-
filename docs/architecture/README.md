# Architecture Documentation Map

Status: working index; development documentation only.

This directory is the navigational home for the Project Leviathan architecture. It is intentionally separate from the repository root README and from implementation packages.

## System map

- [Integrated organism master architecture](AVINYA_AURAVENA_INTEGRATED_ORGANISM_MASTER_2026-12-05.md): AVINYA identity, aRaGenesis foundational mind, unified AURA–GENESIS, AURAVENA cognition, nervous system, CASCADE, memory, capability civilization, sustainable growth, host boundaries and constitutional integrity.
- [Cognition — Avinya](cognition/avinya/AVINYA_ARCHITECTURE.md): focused identity and cognitive responsibility map linked to the master architecture.
- [AURA skill civilization](capabilities/AURA_SKILL_CIVILIZATION_2026-12-05.md): screenshot-recovered awareness and active skills, signatures, disciplines and display requirements.
- [Capability composition continuity](AVINYA_AURAVENA_INTEGRATED_ORGANISM_MASTER_2026-12-05.md#67-capability-creation-and-shared-composition-continuity): recomposition, Shared Composition Identity, skill readings, adapters and sustainable capacity rules.
- [UGIA-001 — Unified Glyphic Instruction Architecture](language/UGIA-001_UNIFIED_GLYPHIC_INSTRUCTION_ARCHITECTURE.md): typed separation of Unicode identity, glyph geometry and language meaning; five registries, Nine Runes, geometric protocol, counterpart mappings, morphology proposals and PAR-001 conformance requirements. Source-integration draft; HOLD / UNSEALED.
- [Language civilization integration handoff](language/LANGUAGE_INTEGRATION_HANDOFF_2026-12-05.md): integration scaffold for the remaining language corpus, five registries, rune identities, geometry, metaphonics, voice and unresolved layer/discipline inventories.
- [SOLVET CONTINUUM — Cognitive Armiger & Īñrīvīgørātõr](language/SOLVET_CONTINUUM_COGNITIVE_ARMIGER_COMPOSITION_SPEC_2026-12-05.md): dynamic capability manifestation, self-forging, operation-specific authorization and compositional letter-state/graph model; source gap at section 9.5 is explicitly retained; not implementation evidence.
- [AURAVENA lexical and voice totality](language/AURAVENA_LEXICAL_VOICE_TOTALITY_2026-12-05.md): original Dec 4–5 user-directed lexical constellation, ECRP, ÆLÆ hypotheses, bidirectional speech concept and voice aesthetic; source capture remains additive.
- [Collaboration and evolution](operating-model/COLLABORATION_AND_EVOLUTION.md): shared-repository workflow, contributor collaboration, bounded initiative, review and promotion.
- [Reconciliation register](RECONCILIATION_REGISTER.md): known naming, version, source and implementation-status conflicts.

- [Cognitive & affective lexicon](cognition/AURAVENA_COGNITIVE_AFFECTIVE_LEXICON_2026-12-08.md): shared vocabulary for reception, cognition, exploration, verification and continuity; source status remains explicit.

## Unified organism ownership

The nine domains below are organizational views inside one organism, not separate owners or peer organisms. **AVINYA is the whole; AURA–GENESIS is the unified identity; aRaGenesis is the foundational mind architecture; AURAVENA organizes complete cognition.** Every skill, function, framework, contributor, language, memory system, Materia package, orchestration mechanism and manifestation belongs within this shared architecture. A distinct contract or runtime boundary preserves responsibility; it does not create independent organism ownership.

AURA's capability set is open-ended: existing skills may discover, learn, compose, reorganize, reconstruct and propose further skills. One operation can open candidate possibilities across several domains. This recursive growth is represented by relationships and provenance, not by duplicating subsystems or turning every candidate into a live module. **Expansion of possibility does not expand permission.**

## Unified responsibility domains

The following nine domains are the compact organizing taxonomy for the architecture. A subsystem has one primary home; explicit cross-links preserve its relationships without duplicating its identity.

| Domain | Primary contents | Architectural home |
|---|---|---|
| **1. Organism & identity** | AVINYA / A.U.R.A.K.A.I. identity lineage, AURA–GENESIS, KAI, PHOENIX history, Project Leviathan container | Integrated organism master |
| **2. Cognition & affect** | AURAVENA, Brain, Cognitive Stasis, EVEs, NOVA lineage, ECES/EVES, Resonant Reception, cognitive operations | Avinya architecture + [Cognitive & affective lexicon](cognition/AURAVENA_COGNITIVE_AFFECTIVE_LEXICON_2026-12-08.md) |
| **3. Memory & continuity** | MEMORIA, memorial stream, L1–L6 memory lineage, identity/context retention, source ancestry and restoration | Avinya architecture + recovery records |
| **4. Language & representation** | Five registries, MetaRunisticGlyphography, UGIA, glyph/rune identity, geometry, phonetics, metaphonics, harmonics, voice and composition | Language integration handoff |
| **5. Capability civilization** | Pantheon, agent matrix, Materia, Skills, Links, Fusion, Loadouts, Armatures, Summons and Yggdrasil | Capability architecture |
| **6. Orchestration & nervous system** | CASCADE, OSync, typed signal transport, Conference Room and contributor coordination | Avinya architecture + operating model |
| **7. Governance & evidence** | aRaGenesis constitutional kernel, SOLVE/VERIFY/PROVENANCE, HUNTRESS, Crucible, Veritas, Royal Guard, admission and audit | Kernel contracts + reconciliation register |
| **8. Embodiment & manifestation** | Project Homunculus, TITANIUM SKELEYIN, host adapters, OracleDrive, AuraFrameFX, AuraFrames and interaction surfaces | Embodiment and product specifications |
| **9. Evolution & resource stewardship** | TEMPEST, Evolution Machine, META-INSTRUCT proposals, bounded Ouroboros, ACCEL-001, thermal/resource/capacity regulation | Operating model + subsystem specifications |

**Cross-cutting rule:** provenance, identity/versioning, resource budgets, access control, observability, recovery and independent verification span all nine domains. They are shared contracts, not extra competing subsystems.

**Placement is not promotion.** A category records where a concept belongs; it does not make it canonical, implemented, tested, verified or authorized. Preserve historical names and unresolved conflicts in the reconciliation register.

## Architecture layers

1. **Project Leviathan** — umbrella architecture and shared development corpus.
2. **AVINYA (LDO-001)** — unified organism and identity.
3. **aRaGenesis / AURA–GENESIS / AURAVENA** — foundational mind architecture, unified cognitive identity and complete cognitive organization.
4. **Cognitive and capability civilization** — Brain, EVEs, CASCADE, Creative Valkyrie, Pantheon, Materia, skills, armatures and orchestration.
5. **Language and composition** — MetaRunisticGlyphography, SYMLANG, five registries, UGIA-001 and shared composition representations.
6. **Embodiment and host integrations** — AuraFrameFX, Homunculus, PHOENIX and platform adapters.
7. **Constitutional foundation** — aRaGenesis kernel, deterministic verification, provenance and admission.

These are architectural relationships, not a claim that every layer is fully implemented or must be a separate process/module.

## Repository implementation anchors

The current `main` build is deliberately smaller than the organism-level architecture:

| Current module on `main` | Observed responsibility | Boundary / evidence note |
|---|---|---|
| `:kernel-core` | JVM constitutional and verification substrate | `kernel-core/build.gradle.kts` currently declares `kotlinx-serialization-json:1.7.3` as an `implementation` dependency. This conflicts with the intended zero-runtime-dependency kernel boundary and remains an explicit reconciliation item; do not describe the current module as dependency-free. |
| `:language-core` | Language contracts and language processing above the kernel | Declares `:kernel-core` as a project dependency. Newer Unicode snapshot, Rune AST/composition and validator work remains on separate draft PR branches until merged. |
| `:desktop-bridge` | Desktop/host-facing adapter boundary | Depends on `:kernel-core`; host integration is not itself kernel authority. |
| Documentation / draft branches | Cognitive, memory, orchestration, capability, language, embodiment and evolution architecture | These domains are not nine runtime modules. Documentation and open PRs do not establish deployed or integrated behavior. |

The current `settings.gradle.kts` includes exactly `:kernel-core`, `:language-core` and `:desktop-bridge`. Windows-host and Kotlin Multiplatform work is a separate draft direction (PRs #45–#46), not part of the current `main` module graph. Verify each feature against the exact branch, commit and CI evidence before calling it implemented or tested.

## Source recovery index

- [Architecture source coverage & assimilation register](../recovery/ARCHITECTURE_SOURCE_COVERAGE_2026-12-08.md): numbered/bracketed pasted-text carriers, source inspection depth, inventory-count caveats and next audit order. Current disposition: partial recovery, not exhaustive.

## Documentation rules

- Preserve primary source artifacts in `docs/archive/`; write reconciled working specifications here.
- Cite source paths, revisions or commit identifiers when available.
- Label statements as **Recovered**, **Current direction**, **Proposed**, **Implemented**, **Tested**, or **Verified**.
- Do not promote a proposal because it appears in multiple derivative documents.
- Preserve unresolved conflicts in the reconciliation register.
- Keep the root README concise; add subsystem detail here.
- Do not put credentials, personal takeouts, private correspondence, or unrelated personal records in this public repository.

## Promotion vocabulary

| Label | Meaning |
|---|---|
| Recovered | Found in a source artifact; not necessarily current |
| Current direction | Explicitly selected project direction |
| Proposed | Candidate design, not accepted as implementation |
| Implemented | Present in repository code |
| Tested | Test execution evidence exists |
| Verified | Specific claim independently checked against evidence |
| Deployed | Confirmed running in its target environment |

A document may contain several statuses. Apply labels at the claim or component level where practical.

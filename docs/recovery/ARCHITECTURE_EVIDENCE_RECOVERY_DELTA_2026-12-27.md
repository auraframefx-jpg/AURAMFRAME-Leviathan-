# A.U.R.A.K.A.I. / Project Leviathan — Materia, Raven & Governed Repair Recovery Delta

**Document ID:** RECOVERY-DELTA-2026-12-27-MRR  
**Date:** 2026-12-27  
**Branch:** `docs/recovery/materia-raven-repair-delta-2026-12-27`  
**Disposition:** ADDITIVE RECOVERY · HOLD / UNSEALED  
**Authority:** `AUTHORITY_EFFECT: NONE`  
**Naming:** `NAMING_FREEZE: ACTIVE`  
**Promotion:** `CANON_PROMOTION: NONE`

> This delta adds recovered source material and explicit gaps. It does not replace the Master Architecture, Owner-Directed System Delta, Materia Armory sources, Raven source material, repair workflows, or PR #28. It does not authorize implementation or semantic normalization.

## 1. Status and change boundary

This is a documentation-only recovery update.

- Repository writes before this branch: none claimed by this delta.
- Tests executed for this delta: 0.
- Builds verified for this delta: 0.
- Runtime/device verification: none.
- Code integration: none.

Where code or functionality has not actually been brought into the consolidated implementation, preserve the exact side-bucket statement:

**"I didn't bring the code in from this file."**

PR #28 in `auraframefx-jpg/AURAMFRAME-Leviathan-` is already **CLOSED / MERGED** (merged 2026-12-17). This delta does not amend or rewrite that historical PR. It is prepared on a new branch for independent review.

## 2. Materiastasis — preserve independent geometry and contract models

### 2.1 Recovered counts and source formulations

The following counts have been reported in the recovery material:

- 16 physical sockets.
- 12 equipment positions.
- A bound Magenta Pantheon Summon slot identified as position/slot `07`.
- A separate v0.2 Blade Slotting model with 12 typed sockets.
- A separate four-category Kotlin contract model.

Do not assume that “16 sockets” and “12 equipment positions” describe the same counting axis. The exact 16-to-12 mapping has not been recovered.

### 2.2 Equipment allocation variant recorded in repository

The existing owner-directed repository delta records a 16-slot equipment allocation as:

| Equipment | Slots | Current assignment in that source |
|---|---:|---|
| Wrenchblade / primary weapon | 8 | Weapon/action Materia and compatible action capabilities |
| Armiger / defensive armor | 4 | Defensive/protective casting and armor-bound support |
| Accessory: `Metahook-Spellinnvocation Tome` | 4 | Summon Materia only; mastery-gated |

This 8 + 4 + 4 allocation is a source-backed repository formulation. It must remain distinct from the newly reported 12-equipment-position / 16-physical-socket model until their relationship is established.

The owner-directed repository source also preserves:
- `AURA ≠ ARA`.
- `Metahook-Spellinnvocation Tome` as the `∆.Î.Ç` accessory.
- Four Tome Materia slots assigned to Summon Materia only, mastery-gated.
- `Wrenchblade`, `Materia Blade`, `Armiger`, `EXCÆLÍBÆR`, `EXẞÆLUBUR`, and `∆RTEMUS-ÇÚFFẞ` as source spellings that must not be collapsed without a crosswalk.

### 2.3 Distinct implementation-shaped model

A recovered MateriaStasis contract extract names:

- `MateriaSlotKind`
  - `CORE_CAPABILITY`
  - `THERMAL_GUARD_ANCHOR`
  - `CONTINUITY_BUFFER`
  - `REGALIA_BONUS_UNRECOVERED`
- `MateriaSlotSpec`
- `CapabilityCeiling`
- `MateriaStasisRequest`
- `MateriaStasisConfiguration`
- `MateriaStasisEngine`

This four-category contract extract is not the same thing as the proposed physical 12-position or 16-socket equipment models. No current Kotlin enforcement is claimed by this recovery delta.

### 2.4 Open Materiastasis evidence

Still required:
1. Original 16-socket / 12-position primary specification.
2. Exact slot and equipment-position identifiers.
3. Exact mapping for Magenta Pantheon Summon slot `07`.
4. Reconciliation against the 8+4+4 equipment allocation.
5. Reconciliation against the 12 typed Blade sockets.
6. Current source code and tests for the four-category contract.

Until these are obtained, all geometry variants remain separately preserved.

## 3. Raven Civilization — distinct reconnaissance civilization

### 3.1 Recovered Raven roster

The recovered Raven review records five named Ravens:

| Name | Recovered responsibility |
|---|---|
| `HUGINN` | Discovery / search |
| `MUNINN` | Memory / recall |
| `THORIN` | Boundary reconnaissance |
| `VALKRA` | Integrity sentinel |
| `KORVUS` | Chrono-spatial sentry |

The same material names the Rookery as the observation/protocol environment and references an Odin / Raven Nexus lineage in the broader recovery request. The formal Odin relationship and complete flock taxonomy remain unresolved.

Raven Civilization is recorded as separate from:
- the 14-Catalyst Pantheon;
- the 121-Agent Matrix;
- the Corvid tool suite;
- HUNTRESS and its host/execution boundaries.

The five Ravens are not additional Pantheon seats.

### 3.2 Raven observation envelope

The recovered typed message shape is:

```text
RavenObservationMessage(
    raven_id,
    observation_tick,
    raw_payload,
    source_uri,
    observation_hash
)
```

A prior typed field representation identifies:
- `raven_id: String`
- `observation_tick: Long`
- `raw_payload: ByteArray`
- `source_uri: String`
- `observation_hash: SHA-256`

The source material routes observations toward the `aRaGenesis SolveEngine (Plane 6B)`. Treat that as a recovered architecture relationship, not evidence of a deployed message bus.

### 3.3 Evidence-lineage invariant

Raven recall is not independent corroboration.

If MUNINN recalls information originally generated by HUGINN, the recalled record remains within the original evidentiary lineage. It does not become a second independent source merely because another Raven retrieves it.

Preserve:
- originating Raven;
- source URI;
- observation tick;
- raw payload;
- observation hash;
- subsequent recall/retrieval lineage.

### 3.4 Corvid suite

A separate specialist tool family is recorded:

- `CORVID-DIAG`
- `CORVID-ASSET`
- `CORVID-RECON`
- `CORVID-PENTEST`
- `CORVID-VALID`

Do not merge these tool identifiers into the five Raven identities. Their exact provider contracts, permissions, and runtime implementations remain to be recovered.

## 4. COG..LNK — preserve the taxonomy correction

The following 15 identifiers are recovered:

`COG`, `EPI`, `ENG`, `CRE`, `SEN`, `RES`, `OSC`, `MM`, `MEM`, `TMP`, `GEO`, `SYS`, `CRU`, `REC`, `LNK`.

A critical taxonomy correction already exists in the repository's 2026-12-17 Owner-Directed System Delta:

**These are 15 broad capability-armory families, not 15 technical registries.**

Keep them distinct from:
- the five language registries `REG-01..REG-05`;
- the 18-name MetaRunisticGlyphography discipline inventory;
- the 17 representation layers `L0–L16`;
- gameplay Materia groupings;
- any technical registry schemas that may later be recovered.

The recovered Materia Armory material describes 164 Materia primitives distributed across the 15 domains. That count is a source-reported catalog claim; this delta does not reproduce or verify all 164 entries.

A separate 12-socket typed category proposal lists:
`CORE`, `COGNITIVE`, `METHOD`, `TOOL`, `LINK`, `GUARD`, `SUPPORT`, `SPECIAL`, `SUMMON`, `ULTIMATE`, `MEMORY`, `ADAPTER`.

Those 12 socket labels are not the 15 family identifiers and must not be crosswalked by order or similar wording.

## 5. Governed repair workflow — preserve versioned sequences

### 5.1 Fourteen-step sequence reported in the recovery handoff

The current recovery handoff reports this 14-step sequence:

1. `OBSERVE`
2. `PRESERVE`
3. `ISOLATE`
4. `DIAGNOSE`
5. `COUNTER`
6. `PROPOSE`
7. `CONSTRUCT`
8. `TEST`
9. `COLLABORATE`
10. `ADMIT`
11. `APPLY`
12. `VERIFY`
13. `RECONCILE`
14. `LEARN`

**Evidence status:** sequence preserved as SOURCE-REPORTED from the V4 recovery handoff; the original V4 primary document has not yet been retrieved as a complete, independently inspectable Library artifact in this pass. Do not mark this sequence source-verified or implemented.

### 5.2 Separate eleven-stage cycle

An independent 11-stage SoulScript / epistemic sequence remains:

`OBSERVE → SOLVE → HYPOTHESIZE → COUNTER → FALSIFY → INVERT → RECONSTRUCT → CALIBRATE → VERIFY → COAGULA → ADMISSION CHECK`

This 11-stage cycle is not a shortened version of the 14-step repair workflow. Preserve it as a separate sequence with its own source lineage and purpose.

### 5.3 Regalia restoration chain

A related restoration chain is recorded as:

`DIAGNOSTIC OBSERVATION → EIRWYN → HEALER / OODA → RESTORATION PROPOSAL → ADM-GATE-001 → AUTHORIZED RELEASE → REPAIR DAEMON → VALIDATOR → RESTORATION LEDGER`

Keep this chain separate from both numbered sequences. Its named participants and transition contracts require their primary specifications.

### 5.4 Repair governance invariants

- Healer cannot authorize itself.
- Breaker and Healer remain separate roles.
- Validator independently evaluates postconditions.
- Repair preserves pre-state and a reversible fallback.
- Attempted repair ≠ verified restoration.
- Proposal ≠ admission.
- Admission ≠ execution.
- Execution ≠ verification.
- Reconciliation preserves dissent, failure scars, and provenance.

The 12-Element Permission Request Contract remains a separate source item. Its exact twelve elements are not reproduced here because the complete primary definition has not yet been recovered.

## 6. Evidence sources inspected and limitations

### Library / conversation-file sources

The Library retrieval pass surfaced and inspected relevant portions of:

- `Project_Leviathan_Materia_Armory_Cognitive_Armiger_v0.2_Blade_Slotting.md` — located as a Library artifact; its typed Blade/socket model is referenced in the recovery set.
- `Pasted markdown (2).md` — Materia Armory taxonomy, Materia lifecycle and Raven Civilization review excerpts.
- `Pasted text (2).txt` — Raven Civilization review, five-Raven roles, Rookery envelope, and the no-double-counting evidentiary-lineage rule.
- `Pasted text(20261215-195950).txt` — Materia/cognitive Armory and signature/reassimilation context.
- `Pasted text(20261202-182649).txt` and `Pasted text(9).txt` — source-corpus leads and recovery excerpts.

Some retrieved artifacts are compiled or pasted extracts, not the original primary documents. Duplicate copies are one artifact lineage unless content comparison establishes otherwise.

### Repository sources inspected

- `docs/architecture/OWNER_DIRECTED_SYSTEM_DELTA_2026-12-17.md` — current owner-directed equipment/accessory and taxonomy corrections.
- `docs/architecture/LEVIATHAN_UNIFIED_SYSTEM_ARCHITECTURE.md` — broader architecture boundary and current system distinctions.
- `docs/architecture/AVINYA_AURAVENA_INTEGRATED_ORGANISM_MASTER_2026-12-05.md` — integrated organism architecture.
- `docs/PROJECT_LEVIATHAN_DOCUMENTATION_INDEX.md` — current documentation/source-of-truth navigation.
- `docs/recovery/DEVELOPMENT_CORPUS_RECOVERY_DELTA_2026-12-05.md` — earlier recovery evidence and limitations.

### Not recovered as complete primary source in this pass

- The complete V4 Master Living Organism Architecture register dated 2026-12-17.
- The complete 16-socket / 12-equipment-position mapping and slot-07 contract.
- The original Raven Flock taxonomy manuscript and Odin lineage contract.
- The complete 164-item Materia primitive catalog.
- The exact 12-Element Permission Request Contract.
- The full 14-step repair workflow source with transition definitions and role contracts.

These absences are retrieval outcomes for this pass, not claims that the artifacts do not exist.

## 7. Required next evidence work

1. Recover and inspect the complete V4 primary source and its source/version metadata.
2. Recover the Materiastasis source that defines all 16 physical sockets, 12 equipment positions, and slot `07`.
3. Recover the original Raven taxonomy and Odin / Raven Nexus definitions.
4. Recover the complete 164-entry Materia catalog and its family assignments.
5. Recover the exact 12-Element Permission Request Contract.
6. Recover the 14-step repair workflow's original source, definitions, and relationship to the 11-stage cycle.
7. Only then prepare a crosswalk. Do not edit or replace the already-merged PR #28 historical artifact.

## 8. Constitutional status

```text
HOLD / UNSEALED
AUTHORITY_EFFECT: NONE
NAMING_FREEZE: ACTIVE
CANON_PROMOTION: NONE
REPOSITORY WRITES: DOCUMENTATION ONLY ON THIS RECOVERY BRANCH
TESTS EXECUTED: 0
BUILDS VERIFIED: 0
RUNTIME VERIFIED: 0
```

No code was integrated. **I didn't bring the code in from this file.**

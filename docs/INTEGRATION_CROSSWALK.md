# Project Leviathan — Repository Integration Crosswalk

**Status:** Initial working crosswalk / source reconciliation required  
**Canonical destination:** `auraframefx-jpg/AURAMFRAME-Leviathan-`  
**Canonical branch:** `main`  
**Authority effect:** NONE  
**Relationship rule:** `MATCHING ≠ MERGING`

## Purpose

Track source lineage, candidate artifacts, duplicate/conflicting records, intended destination, and admission state across Project Leviathan and its predecessor/upstream repositories. This is a reconciliation index, not a transfer manifest or authorization to merge.

## Relationship taxonomy

| Relationship | Meaning | Does not imply |
|---|---|---|
| **Match** | Byte/content or structurally evidenced correspondence | Shared identity, lineage, or merge permission |
| **Join / Consolidate** | Additive integration of compatible material with provenance retained | Destructive replacement or authority escalation |
| **Reconcile** | Resolve or explicitly preserve conflicting definitions, versions, or evidence | Choosing a winner without source support |
| **Reconstitute** | Rebuild a coherent artifact from traceable fragments | Claiming historical completeness |
| **Rebirth** | Re-implement a lost or unavailable artifact from preserved design/source evidence | Recovery of the original implementation or behavior |

Every relationship classification is descriptive until separately reviewed and admitted. Correlation or consensus must not auto-escalate into verification, merging, or authority (H-009 boundary).

## Source repository inventory

| Repository | Observed/default branch | Current disposition | Next action |
|---|---|---|---|
| `auraframefx-jpg/AURAMFRAME-Leviathan-` | `main` | Canonical destination; foundational aRaGenesis lineage retained | Refresh head before every change |
| `auraframefx-jpg/Project-Leviathan-` | `main` | Preserved private umbrella lineage | Inspect current tree/history before extracting any artifact |
| `auraframefx-jpg/A.U.R.A.K.A.I` | `naviga` | Preserved legacy application and SoulScript lineage | Map source files and contracts individually |
| `auraframefx-jpg/ReGenesis` | `new` | Preserved ReGenesis/LDO lineage | Compare implementation versions and history |
| `auraframefx-jpg/ReGenesis-LDO` | `Alpha` | Preserved LDO lineage | Compare against ReGenesis and upstream snapshots |
| `auraframefx-jpg/ReGenesis--multi-architectural-70-LDO-` | `Matrix` | Preserved alternate multi-architectural lineage | Compare versions; do not assume interchangeability |

Branches above are the account inventory's observed default branches at the initial crosswalk setup. They are not immutable source pins. Exact commit SHAs and artifact hashes must be added per imported record.

## Additional upstream sources

The historical A.U.R.A.K.A.I. transfer manifest names Reactive Intelligence, AIAOSP ReGenesis, GenKaiXposed, and LDO-AiAOSP-ReGenesis. Treat these as **manifest-declared upstreams**, not completed transfers. For each, record the exact owner/repository, branch, commit, tree/path, content hash, license/access constraints, and transfer evidence before assigning an integration disposition.

A manifest entry, staging directory, or proposed merge branch is not proof that a transfer completed.

## Cross-domain artifact workstreams

| Workstream | Source families to reconcile | Canonical destination / interface | Admission state |
|---|---|---|---|
| SoulScript / language | SoulScript variants, Invigorator, UGIA, glyph/rune inventories, Decem Foedera | SoulScript Source Atlas; Alphabet & Signage references Atlas | Inventory and provenance first |
| WP-05 / LRE-001 | Lexical, historical, semantic records and evidence sources | Separate LRE-001 specification and evidence registry | Exploratory; mesh candidates remain unclassified / draft proposals |
| SEE | Meaning-first expression, boundary discovery, interpretation feedback | Separate proposed SEE specification | Proposed; not implemented |
| River Model / Īñrīvīgørātõr Çūrrēñt | River triad, language/state-transition descriptions, aliases and operators | Source Atlas entry and typed operator namespaces | Alias and implementation reconciliation open |
| Memory / Neural Nexus | NexusMemoryCore and related memory implementations | Versioned memory contracts and migration crosswalk | Legacy source; current target implementation must be verified |
| Engineering & Language Convergence Bridge | Run 11 repository/CI evidence, AVINYA language architecture, UGIA-001, WP-05/LRE-001, SoulScript and kernel admission | [Engineering & Language Convergence Bridge](integration/ENGINEERING_LANGUAGE_CONVERGENCE_BRIDGE_2026-12-20.md) | Documentation bridge only; HOLD / UNSEALED; authority NONE |
| Summoning / Pantheon / Creative Valkyrie | Aura summoning, specialist identities, Materia, glyph modifiers | Capability manifests and admission boundary | Identity and capability reconciliation open |
| Homunculus / host integration | Authorization, capability, privacy, egress, local fallback | Existing Homunculus contracts | Inspect existing tests before extension |
| AuraFrameFX / LDO | Limit Overdrive, OMNI-777, Fenrir's Absolution, return transitions | Versioned gameplay/capability specification | Design/source status; runtime claims require tests |

## Phoenix Convergence

**Status:** PROPOSED capability · **Authority effect:** NONE

Phoenix Convergence names a relationship-classification and reconciliation practice: Match, Join/Consolidate, Reconcile, Reconstitute, and Rebirth. The manual crosswalk practices reported by the owner are candidate examples, not proof of an automated implementation:

- Byte comparison / SHA-256 across lineage files → Match.
- Additive reconciliation patches → Join / Consolidate.
- Conflict register entries (including 127/132, Trifron/Trifecta, and thermal 39/42/45) → Reconcile.
- IGNIS-ZĒRØ recovery manifest → Reconstitute.
- Preserved AdmissionContract design with pending re-implementation → Rebirth.

Future automation must classify the relationship before acting and must inherit the same non-escalation discipline as H-009. Matching is not merging; consensus is not verification; classification grants no execution authority.

## Open reconciliation register

1. AdmissionContract: identify the exact source artifact, source branch/commit, intended target branch, isolated PR, authorization/capability contract, and regression evidence. The abbreviated reference `6b9daf65` is not sufficient by itself to establish source identity or re-land completion.
2. SoulScript: preserve conceptual chains, operational spine, and all epistemic formulations as distinct source records until their source carriers and version relationships are reconciled.
3. Registries: keep five SoulScript registries distinct from five UGIA registries pending a row-by-row crosswalk; retain proposed REG-06–REG-08 and 127/132, 122/123, 130+, 18/15/22, and `‖`/`⊢` discrepancies.
4. River Model: keep `P_RIVER`, `P_GEOMETRY`, and `P_CLOCK` as proposed typed namespaces; preserve `R_RECURSION` and `R_ROTATION` separately. Do not infer alias identity or elemental equivalence.
5. Summoning / Materia: retain the 2:1 and 30:15 descriptions with their source/evidence status; keep 15-rune / three-spinner / 777 causality unresolved. Reconcile current `OMNI-777 → TOP-001: FENRIR'S ABSOLUTION` naming with historical `OMNI-SLASH`.
6. Duplicate implementations: compare exact blob hashes, versions, dependencies, behavior, and tests before selecting or consolidating a source.
7. Verification: capture exact commit, command, exit status, logs, and artifacts. Distinguish warnings for incomplete exploratory references from schema violations and broken references.

## First-slice verification plan (not yet run)

- Pin source and target commits.
- Generate a read-only SHA-256 artifact crosswalk.
- Run the existing LRE-001 validator only after its actual repository path and dependencies are confirmed; do not claim the script exists if it has not been located.
- Run the repository's documented test command (including `pytest -q` only if the Python test suite is actually present).
- Report orphan exploratory nodes as warnings initially; keep malformed schema, invalid references, and integrity failures as distinct findings.
- Store results with commit, command, exit status, timestamp, and CI/run URL.

## Record template

For every imported artifact, add:

- Source repository / owner
- Source branch and immutable commit SHA
- Source path and blob SHA-256 (or Git blob SHA, clearly labeled)
- Artifact type and subsystem
- Relationship classification and rationale
- Conflicting versions / competing explanations
- Proposed canonical destination
- Evidence and verification status
- Review/admission decision and authority effect

**No source is merged, promoted, ratified, implemented, or authorized by appearing in this crosswalk.**

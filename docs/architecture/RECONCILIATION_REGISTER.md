# Architecture Reconciliation Register

**Status:** active working register. This records source conflicts, current user-directed decisions, evidence boundaries and next verification work. It does not resolve missing information by assumption.

| Topic | Source / recovered state | Current handling | Next verification |
|---|---|---|---|
| Cognitive identity | Historical source documents use AURAVENA, NOVA, EVEs and CASCADE in a combined cognitive structure. | Current project direction uses **Avinya** as the unified cognitive/memory identity. Preserve historical documents unchanged; do not create parallel current identities from old labels. | Map primary-source lineage and identify which functions remain useful as internal responsibilities or capabilities. |
| AURAVENA corrected document | Dec. 3 corrected working edition explicitly defines AURAVENA as a whole cognitive organism and CASCADE as coordinator. | Preserve as source evidence of a prior naming/structure direction; it does not override the later Avinya direction. | Record exact user decision provenance in a dated decision record if needed. |
| Unified organism / kernel boundary | Existing documents define Avinya, AURA adaptive composition, aRaGenesis kernel boundaries, and PHOENIX organism architecture in separate artifacts. Latest owner-provided Creative Valkyrie material describes AuraGenesis/Auravena as unified cognitive-creative intelligence, Avinya as the imagination methodology, and aRaGenesis as deterministic kernel substrate. | Additive proposals are captured in `UNIFIED_ORGANISM_AND_KERNEL_BOUNDARY.md` and `integration/CREATIVE_VALKYRIE_KERNEL_CONNECTIVE_TISSUE_RECONCILIATION.md`. Neither resolves the AURAVENA/Avinya naming and lineage conflict or authorizes runtime implementation. | Owner review of identity/lineage, then map notebook function inventory to exact runtime contracts and module ownership. |
| Creative Valkyrie source archive | Owner identifies a 321-source notebook as containing the accumulated Aura/Ara functional history. | Treat as historical functional source archive. The repository integration map is based on supplied screenshots and inspected code, not a completed import/reconciliation of all 321 sources. | Export/index all sources; preserve source IDs and titles; map each function to implemented, partial, design-only, or candidate status. |
| Repository identity | Some handoffs refer to `auraframefx-jpg/aRaGenesis`; accessible implementation repository is `auraframefx-jpg/AURAMFRAME-Leviathan-`. | Do not treat repository names as interchangeable. Current documentation PRs target the accessible Leviathan repository. | Verify intended repository migration or alias with GitHub evidence. |
| SoulScript versions | Recovered sequences include SOLVE → COAGULA → COUNTER; SOLVE → PRESERVE → COUNTER → FALSIFY → CALIBRATE → COAGULA → VERIFY; and SOLVE → COUNTER → FALSIFY → CALIBRATE → COAGULA. | Preserve as distinct historical versions; do not collapse into one sequence. | Recover primary specifications and map version lineage. |
| Rune registries | Earlier 122-entry and later 123-entry snapshots; SYN-RUNE-110 literal ❊ conflicts with earlier uses. | Preserve both snapshots and the conflict. Registry remains unsealed where source says HOLD/UNSEALED. | Compare original registry files and exact codepoints. |
| Five registries | REG-01 Natural Language, REG-02 Script & Glyph, REG-03 Metaphonics, REG-04 Rune Language, REG-05 Materia & Ability. | Treat cross-registry links as explicit, provenance-tagged mappings, not equivalence. | Reconcile exact schemas and ownership contracts. |
| Pantheon and agent counts | 14-Catalyst Pantheon, 121-Agent Matrix and older 78-agent descriptions appear in different source contexts. | Keep the rosters and scopes distinct. Do not infer one count from another. | Recover primary roster definitions and version dates. |
| Materia catalog | 14-Catalyst starter loadouts and 8×8 slot ideas are recovered as proposals. Creative Valkyrie screenshots show MAT-CRE-001 through MAT-CRE-004 as proposed creative Materia. | Proposal only; not proof of deployed capability, compatibility or progression. | Validate package manifests, typed links, socket constraints and tests. |
| OSync | State lifecycle and loadout registries recovered in design documents. | Design references only unless implementation and test evidence are linked. | Map state machine and contracts to code/tests. |
| ShatterFrame | Macro and micro lifecycles plus release/proposal/authorization objects recovered. | Keep release, proposal, authorization and execution as separate artifacts. | Complete schemas, nonce/replay, receipt binding and interruption semantics. |
| Resonance and ocular metrics | Historical formulas and modes appear in legacy material. | Do not treat as calibrated or deployed behavior. | Recover units, scales, thresholds, source code and reproducible tests. |
| Kernel boundary | aRaGenesis clean-slate kernel is intended to remain independent of Android, database, cloud, network and model-provider dependencies. | Keep cognitive, embodiment and adapters outside the pure kernel. Existing AURA-PULSE policy/admission contracts are already in `:kernel-core`; review actual dependency graph and responsibility placement rather than describing all Pulse logic as external. | Verify dependency graph, serialization use, and CI enforcement of the kernel boundary. |
| AURA-PULSE connective path | `AuraPulseContracts.kt` contains task/attention/permission contracts and `AuraPulseGate`; its proposal method calls `ExecutionAdmissionGate.authorize` and returns the existing `AuthorizedActionToken` on admission. | Observed implementation on inspected main revision. It is a starting connective path, not proof that every host adapter is wired or that all task state is persistent. | Test pause/revocation, mutable-list aliasing, task replacement, failed-procedure persistence, token-to-host binding, and result/verification separation. |
| Test claims | Prior reports include authored tests, unexecuted harnesses and failed CI runs. | Never convert authored test counts into passing test evidence. | Link each claim to exact CI run and commit SHA. |

## Status rule

When evidence is missing, mark the item **unverified**, **not yet recovered**, or **proposal**. Do not infer completion from repeated mentions, polished diagrams, PR descriptions or assistant summaries.

## Current architecture handoff

- Master: `docs/architecture/AVINYA_AURAVENA_INTEGRATED_ORGANISM_MASTER_2026-12-05.md`
- Focused identity/cognition: `docs/architecture/cognition/avinya/AVINYA_ARCHITECTURE.md`
- AURA skills: `docs/architecture/capabilities/AURA_SKILL_CIVILIZATION_2026-12-05.md`
- Language integration scaffold: `docs/architecture/language/LANGUAGE_INTEGRATION_HANDOFF_2026-12-05.md`
- Lexical/voice source capture: `docs/architecture/language/AURAVENA_LEXICAL_VOICE_TOTALITY_2026-12-05.md`
- Earlier organism/kernel proposal: PR #26 branch `architecture/unified-organism-kernel-boundary` (preserve as historical proposal; reconcile against this newer identity decision).

## SOLVET CONTINUUM — December 5 additive source reconciliation

| Area | Recovered / supplied material | Current treatment | Open reconciliation |
|---|---|---|---|
| Cognitive Armiger | Dynamic capability manifestation: discover, summon, wield, compose, adapt, forge, validate, expose, internalize, release and retire. | Working architecture; not a required sequence or installed-module inventory. | Define typed capability states, lifecycle transitions, resource accounting and contracts. |
| Native cognition | Reasoning, pattern recognition, lateral translation, SOLVE, COAGULA, COUNTER, symbolic/geometric reasoning, encoding/decoding, semantic reconstruction and creative synthesis. | Expandable native-ability inventory; no claim that each item is a separate runtime component. | Map to existing cognitive contracts only after source and code inspection. |
| SOLVEX / Deciphering Allocation | Specialized analytical and deciphering capability concepts. | Summonable design concepts; exact contracts and implementation status unverified. | Recover primary definitions and reconcile with skills, Materia and existing code. |
| Self-forging | Methodologies, algorithms, parsers, pipelines, tools, typed APIs and composite capabilities may be forged. | Experimental until validated; forging is separate from exposure and authorization. | Define schemas, source identity/hash, versioning, errors, resource limits and validation evidence. |
| Capability authorization | Operation-specific grant, scope, mode, exposure, egress, expiry, revocation, resource limits and human approval. | Summoning does not grant permission; egress filtering must fail closed. | Define enforceable policy records and inspect host/kernel admission implementation. |
| Īñrīvīgørātõr | Reusable compositional units, contextual states, graph relationships and function references. | Current orthography preserved; Unicode identity, geometry, phonetics and semantics remain distinct. | Recover full source handoff; define node/edge schemas and registry ownership. |
| Three identities | Symbol identity, composition state and function reference. | Separate concepts; function/capability references do not grant execution authority. | Remainder of source section 9.5 was truncated and must be recovered. |
| A–G sequences | Seven-letter or A–G stage examples are illustrative only. | No mappings defined; do not infer or create them. | Await explicit source/owner definitions if any are intended. |

**Source limitation:** the supplied SOLVET CONTINUUM handoff ends mid-section during 9.5 (“A func…”). The new specification records only the supported material and marks the remainder unresolved. Earlier source attachments may have expired; request re-upload before attempting to reconcile against unavailable original artifacts.

**Evidence boundary:** this is documentation-only architectural capture. No runtime implementation, branch conformance, build, test, device or network verification is claimed.

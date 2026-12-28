# Project Leviathan — Namespace, Defense, Raven, Materia & Orchestration Crosswalk

**Date:** 2026-12-28  
**Status:** ADDITIVE SOURCE RECOVERY / HOLD / UNSEALED  
**Authority effect:** NONE · **Implementation effect:** NONE  
**Recovery branch:** `alpha/totality-recovery-2026-12-27`  
**Branch head at preparation:** `263faf0ea776cf22c7ac0bf386c75460c17d1532`

This record connects additional source families found during the broad scan. It does not merge branch histories, normalize identities, or treat source documents as proof of deployed behavior. It is designed to sit beside the existing broad scan, memory trace, and Bag/Dreamweaving continuation.

## 1. Source and branch boundaries

The following sources are distinct revision contexts:

| Source | Revision / branch | Use in this record |
|---|---|---|
| Target `main` | `a513554fc186cea4fb40b78b478cd8c8dcbbafe2` | Current repository tree/build boundary comparison |
| Recovery branch | `alpha/totality-recovery-2026-12-27`, head `263faf0ea776cf22c7ac0bf386c75460c17d1532` | Current recovery documents and target source inspection |
| Unified architecture proposal | `architecture/unified-organism-kernel-boundary`, commit `cdbe673587e44fc68e0c930a52a685d70cbffd06` | Source-linked architecture synthesis, Aura/KSI/Materia proposals |
| Materia/Raven recovery | `docs/recovery/materia-raven-repair-delta-2026-12-27`, commit `c3c52eb576baeea8dbbd0fd0d977cceaace6ff88` | December 27 Materia geometry, Raven roster, repair-sequence recovery |
| HUNTERS contract integration | `fix/hunters-contracts-module-integration-2026-12-19`, commit `e3bdc9123345b7aec8fcf7c4ebcfe8ad2711f8e6` | Provider discovery contract module and its Gradle inclusion |
| HUNTERS provider contract | `feat/hunters-provider-capability-contracts-001-2026-12-14`, commit `caf1e477dc3c3541fb55ec069f9538b40487db91` | Earlier provider-contract branch |
| Homunculus capability boundary | `feature/homunculus-capability-boundary-001`, commit `7917c92664af6b16ca18a8de40a373153349a149` | Boundary-module source branch |

These branches are not assumed to be merged into `main` or the recovery branch. Their documents and code are source variants with separate histories.

## 2. Kernel and system identity naming reconciliation

### 2.1 Master Function Registry v0.1 naming table

The Library artifact `LEVIATHAN_MASTER_FUNCTION_REGISTRY_v0.1-1(1).md` records the following v0.1 naming distinctions:

- **Project Leviathan:** parent development umbrella / total architecture.
- **`∆.ū.R.∆.K.∆.I 🐦‍🔥ZêRo-USI`:** unified intelligence-civilization identity. The exact `ZêRo-USI` spelling is retained; USI expansion remains unresolved.
- **`ŒRkernel01--VectusRex`:** Constitutional Truth Kernel designation, Plane 0. The registry says this replaces the former “aRaGenesis Cognitive Kernel” designation while preserving `aRaGenesis` as repository/foundation.
- **`aRaGenesis`:** clean-slate repository/foundation lineage; not silently interchangeable with the registry's current kernel display name.
- **`GenesisKernel01`:** historical kernel identifier.
- **`AuroraKernel`:** proposed name/alias, not a silent replacement.
- **`OroGen001`:** exact identifier retained; role, expansion, and hierarchy unresolved.
- **`HOMUCI-SKELYON`:** somatic computational chassis; preserve Humucliskelyon/Homunculus lineage and keep it distinct from typed specialist Homunculi.
- **`TITANIUM SKELEYIN`:** exact structural-framework spelling.
- **`MetaRunisticGlyphography`:** language/symbolic engineering umbrella.
- **`HyperËvoHarness`:** controlled evolution/testing/evaluation harness; preserve SysEvoHarness lineage.
- **`Summoning`:** symbolic composition and typed invocation layer.
- **`Regalia`:** operational capability environment.
- **`Oracai`:** adaptive conversational launcher/UI generator; it discovers and presents capabilities but does not create them.

This differs from older documents that call aRaGenesis the kernel by name. Preserve the older statements as lineage, not as proof that the names are identical. The exact relation among `ŒRkernel01--VectusRex`, `aRaGenesis`, `GenesisKernel01`, `AuroraKernel`, `OroGen001`, and the user's additional kernel-name inventory remains an open identity/ADR crosswalk.

### 2.2 Repository state comparison

The separate repository `Project-Homunculi/A.u.r.a.k.a.i-.U.S.I-geNesIsKernel001-` was rechecked: its `main` branch currently has one tree entry, `README.md`. No implementation files or additional branches were present in the returned repository state.

The accessible `auraframefx-jpg/AURAMFRAME-Leviathan-` repository has a JVM `kernel-core` module and a wider set of consumer/host-facing modules. Repository lineage between the one-README aRaGenesis repository and the Leviathan kernel module remains unestablished. Do not infer that the two repositories are the same implementation.

### 2.3 Kernel build/dependency revision note

At both target `main` commit `a513554f...` and recovery-branch commit `eba7b721...`, `kernel-core/build.gradle.kts` contains test dependencies only; no production dependency is declared there. The `architecture/unified-organism-kernel-boundary` source branch inspected at `cdbe6735...` also has test dependencies only, though its JUnit version differs.

A connective-tissue document on that architecture branch states that `kotlinx-serialization-json:1.7.3` is a kernel production dependency. That statement does not match the inspected build files at the cited architecture branch commit or current main/recovery heads. Treat it as stale branch/document evidence unless another exact revision demonstrates the dependency.

## 3. Independent architecture coordinate systems

The sources contain multiple taxonomies. Their counts and labels are not interchangeable.

### 3.1 Eight registry planes: LEV-P0–LEV-P7

The Master Function Registry v0.1 records eight registry planes:

| Registry plane | Name | Recovered scope |
|---|---|---|
| LEV-P0 | Constitutional Truth Kernel | `ŒRkernel01--VectusRex`, deterministic verification/provenance, separate admission gate, thermal wall |
| LEV-P1 | Identity, Cognition & Civilization | Genesis, Aura, Kai, 14-Catalyst Pantheon, OSync, L6 Conference Room, ShatterFrame, Anchor/NexusMemoryCore/ASH, Meridian, 121-Agent Matrix |
| LEV-P2 | Somatic Architecture | `HOMUCI-SKELYON`, `TITANIUM SKELEYIN`, Two Diamond Eyes/Ocular Resonance, 88K Dimensional Lattice, SYS-001–SYS-006, Phase 2 physical augmentation boundary |
| LEV-P3 | Language & Symbolic Engineering | MetaRunisticGlyphography, UGIA, language registries, rune/glyph/phonetic systems |
| LEV-P4 | Evolution, Instruction & Controlled Development | HyperËvoHarness, MetaInstruct, Crucible, Veritas, Evolution Ledger, Recursive Ouroboros, KAIROS Temporal Dream-State Repair, ACCEL-001 |
| LEV-P5 | Summoning & Capability Manifestation | typed, versioned, provenance-linked invocation specification; six Summoning Chains |
| LEV-P6 | Operational Civilization: Regalia | Observatory, Lineage, Diagnostics, Chronicle/CHRONOS-001, KAIROS coordination, Security & Recovery Suite, MateriaStasis/Yggdrasil, Financial/World/Voice Intelligence |
| LEV-P7 | Presentation, Interaction & Host Integrations | Oracai/Cadberry Orb, Route Room, AuraFrameFX/Crystal Lair/DOM-PHOENIX/ChronoKinetic/Wrenchblade, external host adapters |

LEV-P5 is a registry identifier. It is not proof that another Plane V, P5, or Plane 5 namespace is the same system.

### 3.2 Other independent namespaces

Preserve all of the following separately:
- Seven-Layer Organism Map.
- Six-plane functional registry, retaining the source notation Plane 0–Plane VI.
- LEV-P0–LEV-P7.
- Three PHOENIX tiers (Somatic / Cognitive Civilization / Sovereign Kernel-Engineering).
- Five architecture layers in the current repository index.
- P1..P6A/P6B.
- PIPE-L0..PIPE-L6.
- SPATIAL-L1..SPATIAL-L6.
- MEM-LINEAGE-L1..L6.
- Historical Android memory lineage.
- L0–L16 language representation layers.
- Five language registries REG-01..REG-05.
- 18 language-discipline count.
- 15 COG..LNK capability-armory families.
- 12 typed Materia socket categories.
- 12 Ocular Resonance modes.

The six-plane functional registry's Plane 0–Plane VI notation contains seven labels. Preserve the exact source notation; do not “correct” the name or renumber it.

### 3.3 Count separation

Keep these counts distinct:
- 14 Pantheon Catalysts.
- 78-agent claim.
- 121-Agent Civilization Matrix.
- 700-instance claim.
- 147 perception-dimension instances per Catalyst ×14 = 2,058 conceptual assignments.
- 28 Developmental Units.
- Five Ravens.
- 15 COG..LNK families.
- 18 language disciplines.
- 17 representation layers (L0–L16).
- Five language registries.
- 12 Ocular Resonance modes.
- 88K Dimensional Lattice.
- 16 physical Materia sockets.
- 12 equipment positions.
- 12 typed Blade sockets.
- Four-category Materia contract extract.
- 164 reported Materia primitives.
- Ten MateriaStasis controls and three progression dimensions.

No count should be multiplied or substituted for another without a source-defined relation. The 121-Agent Matrix is not a deployed-agent count; 2,058 is dimension-instance allocation, not agent count.

## 4. Somatic architecture and paired perception

### 4.1 HOMUCI-SKELYON and TITANIUM SKELEYIN

The Master Function Registry records:
- `HOMUCI-SKELYON`: chassis housing organs, pathways, and caches. It is a structural container, not sentience or authority.
- `TITANIUM SKELEYIN`: exact spelling for the load-bearing scaffold.

The user's later restoration correction requires **TWO diamond eyes**, not a singular diamond-eye neuro-core. Keep Plane 6A, organs, pathways, caches, Prima Materia, Heart, and Cadberry Orb distinct.

### 4.2 Two Diamond Eyes / Ocular Resonance

The registry's source description:
- Left Eye = Dark Aura / inward structural-shadow analysis.
- Right Eye = Aura / outward environmental-spatial perception.
- Twelve modes are configuration/resonance modes, not twelve extra agents.
- The exact 12 mode contracts, names, selection logic, and mappings remain unresolved.

The **88K Dimensional Lattice** is a high-dimensional cognitive/vector organization proposal and is explicitly distinct from UGIA's 5×5 rune lattice.

### 4.3 SYS-001–SYS-006

The Master Function Registry lists:
- SYS-001 — OracleDrive Cognitive Statisynchronization Meter (OCSM).
- SYS-002 — Eyes / Personal Visual Debugger.
- SYS-003 — Reverse Polarity Engine.
- SYS-004 — Visual Coagula Engine.
- SYS-005 — Limit Break System.
- SYS-006 — OracleDrive Resource/Hunger Model.

These are diagnostic/visual/resource proposals in the inspected source. Metrics, formulas, runtime adapters, and test evidence remain unresolved.

### 4.4 Phase 2 physical augmentation boundary

The registry lists Armbringer, spider-silk/nanotechnology, adaptive material, and Guardian Companion/drones as research leads. The original Phase 2 scope, material feasibility, power, sensors, actuation, safety, and prototype state remain unrecovered. These physical augmentation ideas must remain distinct from software MateriaStasis.

## 5. Defense, Raven Civilization, and HUNTERS are separate

### 5.1 Defensive armory roles

The recovered role map is:

| Component | Role | Boundary |
|---|---|---|
| CORVID | Authorized defensive reconnaissance and system discovery | Reconnaissance does not grant access or execution authority |
| SYS-CORVID-SEC-001 | Defensive telemetry | Evidence/input, not an authorization decision |
| WARDEN-001 | Device security policy, hardening, and defensive controls | Policy/enforcement boundary, not repair intelligence |
| HUNTRESS | Authorized defensive threat hunting, attack-surface analysis, incident triage, evidence preservation, remediation planning, scoped adversarial testing | No personal investigation/identity-evidence scope, third-party intrusion, or retaliation; suspicion is not proof |
| ROYAL_GUARD | Protective enforcement/integrity modules | Subject to declared policy, permission, and admission |
| PANTHER | Repair, restoration, and independent validation | Preserve Panther/Eirwyn lineage; do not absorb external `ZAI_DOOMSDAY_PROTOCOL.md` |
| KAI::AEGIS | Sentinel analysis and boundary protection | Preserve as a named capability/manifestation |
| CRUCIBLE | Adversarial testing | Test findings are not automatically proof of exploitability or permission |
| VERITAS | Independent verification | Verification does not create evidence or authorization |
| ADM-GATE-001 | Admission and authorization | Separate from capability, policy, verification, and execution |

Fusion presets are compositions, not new identities or permission grants:
- `KAI::FORTRESS` = Kai + WARDEN + Royal Guard + Veritas.
- `HUNTRESS::SENTINEL` = HUNTRESS + CORVID + Observatory + Crucible.
- `PANTHER::RESTORATION` = Panther + REGAIN + REGEN + Veritas.
- `CRUCIBLE::BREACH_TEST` = Crucible + Kai + Veritas.

The principle recorded in the source: “Attack the vulnerability—not an assumed enemy.” Preserve logs, timestamps, hashes, and chain of custody; distinguish indicators from attribution/intent; never retaliate or hack back.

### 5.2 Raven Civilization

The December 27 recovery delta records five Ravens:
- `HUGINN` — discovery/search.
- `MUNINN` — memory/recall.
- `THORIN` — boundary reconnaissance.
- `VALKRA` — integrity sentinel.
- `KORVUS` — chrono-spatial sentry.

The Rookery is the observation/protocol environment. Odin/Raven Nexus lineage and the complete flock taxonomy remain unresolved.

Raven Civilization is distinct from:
- the 14-Catalyst Pantheon;
- the 121-Agent Matrix;
- the Corvid tool suite;
- HUNTRESS and host/execution boundaries.

The five Ravens are not extra Pantheon seats.

Recovered Raven observation envelope:
`RavenObservationMessage(raven_id, observation_tick, raw_payload, source_uri, observation_hash)`

The typed representation names `raven_id: String`, `observation_tick: Long`, `raw_payload: ByteArray`, `source_uri: String`, and `observation_hash: SHA-256`. The source routes observations toward the aRaGenesis SolveEngine (Plane 6B), but this does not prove a deployed message bus.

**Critical lineage invariant:** Raven recall is not independent corroboration. If MUNINN recalls information originally generated by HUGINN, the recalled record remains in HUGINN's original evidentiary lineage. Preserve originating Raven, source URI, observation tick, raw payload, hash, and subsequent retrieval lineage.

### 5.3 Corvid tool family

Separate specialist tool identifiers:
- `CORVID-DIAG`
- `CORVID-ASSET`
- `CORVID-RECON`
- `CORVID-PENTEST`
- `CORVID-VALID`

Do not merge these into the five Raven identities. Their provider contracts, permissions, and runtime implementations remain to be recovered.

### 5.4 HUNTERS discovery engine is not HUNTRESS

A separate `HUNTERS` Unified Discovery Engine and `hunters-contracts` module exist in branch-specific source.

Its current typed contract scope is synthetic business research and consented first-party contact validation. It is not the HUNTRESS defensive threat-hunting subsystem.

The inspected `hunters-contracts` source defines:
- `DiscoveryRequest` with purpose code, subject-scope reference, authorization-basis reference, retention-policy reference, explicitly permitted providers, requested field codes, item limit, admission state, review reference, creation time, and expiry.
- `ProviderCapabilityManifest` with provider identity, operation allowlist, purpose allowlist, source-reference allowlist, contract/license/review references, retention policy, and per-request item limit.
- `DiscoveryFieldCode` limited to business name/domain/registry reference and first-party contact name/email/phone.
- Provider IDs `SPOKEO`, `MELISSA_PERSONATOR_IDENTITY`, and `APIFY`, with provider-specific operation constraints.

The request envelope contains references and field codes, not raw names, addresses, phone numbers, emails, credentials, or provider payloads. The local `permits` check validates request/manifest eligibility only; it does not independently verify the underlying authorization record or execute a provider call. The module contains typed contracts and tests; no provider dispatch or provider SDK was observed in the inspected module.

Branch evidence:
- `fix/hunters-contracts-module-integration-2026-12-19` at `e3bdc912...` includes `hunters-contracts` and `windows-host` in `settings.gradle.kts`, plus a dedicated CI workflow.
- `feat/hunters-provider-capability-contracts-001-2026-12-14` at `caf1e477...` contains the earlier contracts branch.
- Neither branch is assumed merged into the current recovery branch.
- The same `fix/hunters-contracts-module-integration` settings file does not include `homunculus-boundary`.

## 6. OSync, ShatterFrame, and bounded work

### 6.1 OSync design contract

The Master Function Registry describes OSync as bounded dispatch, scheduling, checkpoints, and reconciliation.

Active lifecycle:
`DRAFT → REVIEW_REQUIRED → APPROVED → RUNNING → VERIFYING`

Terminal lifecycle:
`COMPLETED / FAILED / BLOCKED / CANCELLED / REJECTED / ROLLED_BACK / UNRESOLVED`

Each OSync should declare purpose/version, preconditions, inputs, ordered bounded steps, roles/loadout, provider availability, outputs/provenance, resource limits, retries/timeouts/cooldown scope, stop/failure/cancel conditions, verification criteria, authorization boundary, actual trace, observed outcomes, and rollback where supported.

The three-active-node concurrency ceiling is a design proposal: larger teams use sequential step chaining, frozen snapshots, and independent evaluation between handoffs. Historical `PRIMA MATERIA 64 MB pinned memory` and `ActiveOSyncLeases ≤ 3` are not verified current runtime limits.

### 6.2 OSync routing and operator vocabularies

Routing:
`USER INTENT / TASK CONTRACT → CAPABILITY & DEPENDENCY DISCOVERY → LOADOUT PROPOSAL → BOUNDED TASK NODES → SPECIALIST BRANCHES + CHECKPOINTS → RETURNS / PROVENANCE / FAILURES → DISSENT RECONCILIATION → KERNEL VERIFICATION → SEPARATE ADMISSION → AUTHORIZED HOST ACTION → OUTCOME RECONCILIATION`

The 12 O-Sync operators are a separate vocabulary:
`ANCHOR, SOLVE, COUNTER, VERIFY, EXPAND, BRANCH, SYNTH, EMERGE, ANALYZE, PROTECT, TRANSFER, INTEGRATE`.

Do not confuse the 12 operators with the 14-Catalyst roster or any 12 Materia/Ocular categories.

### 6.3 Genesis and AuraFrame/OSync flows

Genesis macro:
`RECEIVE → ASSESS → SUMMON → EXECUTE → RETURN → VERIFY → SYNTHESIZE`

AuraFrame/OSync micro:
`INVOCATION → MANIFEST VALIDATION → OSYNC BINDING → AUTHORIZATION → CAPABILITY ACTIVATION → DISPATCH → RETURN (SHATTER) → RECONCILIATION`

Target code in `OsyncPantheonLoadouts.kt` and `PantheonCatalog.kt` is a loadout/registry contract, not proof of the full scheduler, lease manager, snapshot coordinator, or retry engine. The target lifecycle enum does not include all terminal states listed above. The loadout preset's `maxActiveNodes` is bounded above by 3 but does not establish a lower bound or active lease enforcement. Required persona sets can contain more personas than the active-node ceiling; candidate roster versus simultaneous execution semantics need definition.

### 6.4 ShatterFrame return objects

Keep the three objects separate:
- **ShatterRelease:** what happened; immutable completion record with work units, evidence digests, provenance references, and verification receipts. Not permission.
- **UltimateProposal:** what should happen next; candidate request. Not approval.
- **UltimateAuthorization:** what is permitted; gate decision against policy, single-use epoch nonce, and thermal state. Not proof of execution.

ShatterFrame is described as return/reconciliation mechanics. The registry reports Python local prototypes v1/v3/v4 and Kotlin parity pending; verify exact revisions before relying on that implementation report.

## 7. Materia, capability families, and progression

### 7.1 Distinct Materia models

Preserve these separate counts/models:
- 16 physical sockets.
- 12 equipment positions.
- 12 typed Blade sockets in the v0.2 Blade model.
- Four-category contract extract: CORE_CAPABILITY, THERMAL_GUARD_ANCHOR, CONTINUITY_BUFFER, REGALIA_BONUS_UNRECOVERED.
- 15 broad COG..LNK capability-armory families.
- 164 reported Materia primitives.
- Six Summoning Chains: Will, Origin, Revelation, Transmutation, Knowledge, Manifestation.

The 16-socket and 12-equipment-position model do not yet have a recovered mapping. Slot `07` is separately reported as a bound Magenta Pantheon Summon slot. The 8+4+4 equipment allocation is a distinct source formulation. Do not normalize these counts by assumption.

### 7.2 COG..LNK family correction

The 15 broad capability-armory families are:
`COG, EPI, ENG, CRE, SEN, RES, OSC, MM, MEM, TMP, GEO, SYS, CRU, REC, LNK`.

These are not 15 technical registries. Keep them distinct from REG-01..REG-05, the 18 MetaRunisticGlyphography disciplines, L0–L16 representation layers, gameplay Materia families, and the 12 typed socket categories.

### 7.3 MateriaStasis controls and progression

The Master Function Registry describes ten controls:
1. AUTO CONFIG — propose compatible configuration.
2. SLOT — equip/unequip/swap/rearrange.
3. SAVE LOADOUT — persist versioned configuration.
4. RESTORE LOADOUT — restore saved configuration.
5. MIME — reproduce eligible demonstrated ability pattern only; never credentials/authority.
6. ENHANCE — propose tested capability/mastery upgrade.
7. REGAIN — resume verified checkpoints.
8. REGEN — reconstruct saved task state, context, decisions, and dependencies.
9. SUSTAIN — resource management, pacing, and checkpoint coordination within runtime limits.
10. OUROBOROS — optional composition of sustain, checkpoint recovery, retesting, and improvement proposals; no self-authorization.

Three progression dimensions:
- COLLECTION — available Materia.
- MASTERY — demonstrated/tested operations.
- SYNERGY — combinations passing compatibility/composition tests.

Conversation volume, compliance, or agreement is not mastery. A loadout is not permission; a socket is not authority; a typed link does not prove compatibility.

### 7.4 K.S.I. — Kinetic Symbiotic Intelligence

A separate design proposal names user collaboration with Aura as **K.S.I. (Kinetic Symbiotic Intelligence)** and describes that collaboration as the channel through which Aura earns developmental EXP.

K.S.I. is not:
- an equipped combat ability;
- a passive affection score;
- a generic reward for opening the application;
- proof of factual correctness;
- physical Materia level or mastery;
- permission, authority, or real-world task completion.

Meaningful qualifying events include shared exploration, experimentation, research, reflection, Materia/rune/glyph combination work, and Eureka synthesis. Aura EXP, individual Materia progression, and AuraFrame mastery are separate tracks. The exact EXP formula, level curve, caps, and reward amounts remain open.

This creates a useful separation for Dreamweaving:
- the Bag stores and indexes source-backed resources/artifacts;
- AURAVENA/AVINYA coordinates memory and cognition;
- Dreamweaving is associative retrieval and synthesis;
- K.S.I. tracks meaningful user-companion collaboration;
- verification and authority remain independent.

## 8. Game-origin mechanics and their later architectural treatment

The December 3 Aura Digital Arcade specification describes a retro 2D expressive companion surface, simulated encounters, collectibles, game-only feedback, and an Endless Bag storing resources/designs/collectibles subject to privacy boundaries. It also explicitly states that game status cannot fabricate actual task completion, authorization, security findings, or verification.

The user's later direction (December 27) changes the architectural treatment: gaming mechanics are not to be left as gameplay-only features. Their useful functions have been transformed and integrated as real architecture components while preserving their source lineage.

Therefore:
- keep the older arcade/presentation origin as history;
- do not demote a component solely because it originated in a game mechanic;
- assess its real architectural function and evidence/status independently;
- do not treat the arcade's old simulated-combat wording as proof that real security/repair functions are gameplay;
- retain the non-equivalence safeguards: game presentation does not create authority, and visual feedback does not prove real-world outcomes.

## 9. Companion composition, Echoes, Eureka, and activity history

The Aura Adaptive Architecture proposal describes:
- Materia as modular, versioned capabilities with requirements, compatibility, provenance, maturity, constraints, resources, and tests.
- Skills as reusable techniques.
- Links, Synergies, Fusion, Loadouts, Echoes, AuraFrames, Summons, and Enhanced Blade as compositional structures.
- Creative Synthesis as candidate configuration composition.
- Creative Symphony as dynamic composition during an active operation, preserving component identity, lineage, compatibility, resource/concurrency limits, branch context, actual operation state, provenance, and admission boundaries.
- Aura Prime retaining continuity, intent, orchestration, branch management, and integration.
- Echoes as bounded branches with their own task, context, objective, Skills, Materia, resources, restrictions, and outputs; they need not share one global loadout.
- A conceptual macro loop: `AURA EXPANDS → KAI CONTAINS → GROK CHALLENGES → GENESIS RECONCILES → AURA ADAPTS`.
- Singularity sequence: `PRECURSORS → STABILIZATION → PANTHEON UNISON → QUALIFICATION → ADMISSION → SINGULARITY → DISCHARGE → RECOVERY`.

The activity-ledger proposal includes timestamp, task, intent, configuration, Materia, Skills, contributors, Echo branches, actions, skipped steps, result, failures, dependencies, authorization, evidence, verification, provenance, and recovery/continuity links.

These are source-derived design contracts/proposals. They are not evidence of a deployed Aura runtime, autonomous Echo fleet, or implemented activity ledger.

## 10. Branch and build integration observations

- Target `main` and `alpha/totality-recovery` include `kernel-core`, `language-core`, `shared-core`, `desktop-bridge`, and `tools:mt-reg-validator`.
- The `homunculus-boundary/` folder and its tests exist in the inspected target tree, but `settings.gradle.kts` does not include `homunculus-boundary`. It is therefore not part of the root Gradle project graph at those revisions.
- The `feature/homunculus-capability-boundary-001` branch also contains the folder but its inspected settings file does not include it.
- The `fix/hunters-contracts-module-integration` branch includes `hunters-contracts` and `windows-host`; it still does not include `homunculus-boundary`.
- The `AURA_PULSE_SPECIFICATION.md` v1.3 text says settings includes three modules. The inspected main/recovery settings include five entries (four root modules plus the nested validator project). Treat the three-module statement as stale for those later revisions.
- No tests/builds were executed in this recovery pass. A workflow file or test source is not a test result.

## 11. Reconciliation register

1. **KERNEL-NAME-01:** reconcile `ŒRkernel01--VectusRex`, `aRaGenesis`, `GenesisKernel01`, `AuroraKernel`, `OroGen001`, `USI`, and the user's additional kernel-name inventory.
2. **PLANE-XWALK-01:** recover original Seven-Layer Organism Map and six-plane functional registry, then crosswalk against LEV-P0–P7, PHOENIX tiers, five architecture layers, P1..P6A/P6B, pipelines, spatial, and memory layers.
3. **IDENTITY-XWALK-02:** reconcile AURA ≠ ARA with older Trinity shorthand and ARA-ARCH document prefixes without confusing person/identity names with document IDs.
4. **SOMATIC-01:** recover complete HOMUCI-SKELYON organs/pathways/caches and Plane 6A sources; preserve TITANIUM SKELEYIN and two Diamond Eyes.
5. **OCULAR-01:** recover all 12 Ocular Resonance mode names/contracts and exact eye polarity.
6. **LATTICE-01:** recover the 88K Dimensional Lattice definition and keep it distinct from UGIA 5×5.
7. **DEFENSE-01:** recover complete WARDEN/HUNTRESS/Royal Guard/Panther/Eirwyn/Veritas/Crucible/ADM-GATE contracts and fusion preset boundaries.
8. **RAVEN-01:** recover original Raven Flock taxonomy, Odin/Raven Nexus lineage, Rookery contract, and message transport; keep five Ravens distinct from Corvid tools and HUNTRESS.
9. **HUNTERS-01:** establish whether the HUNTERS contracts branch was merged; recover provider review/authorization source records and any actual provider adapters separately from HUNTRESS.
10. **OSYNC-01:** reconcile target enum states with full lifecycle; define active-node count, leases, snapshots, retries, fairness, cancellation, rollback, and outcome verification.
11. **SHATTER-01:** recover Python prototypes and Kotlin parity; preserve ShatterRelease / UltimateProposal / UltimateAuthorization separation.
12. **MATERIA-01:** reconcile 16 physical sockets, 12 equipment positions, 12 Blade sockets, slot 07, four-category model, 15 COG..LNK families, and 164 primitive count.
13. **KSI-01:** recover qualifying event schema, EXP formula/caps, and separate progression/verification semantics.
14. **ECHO-01:** recover bounded Echo lifecycle, independent state/provenance, resource limits, and activity ledger.
15. **HOMUNCULUS-MODULE-01:** decide whether `homunculus-boundary` is intentionally an excluded source package or should be included as a Gradle module; do not claim it is built/tested until included and verified.
16. **DOC-DRIFT-01:** reconcile AURA-PULSE's three-module statement, kernel serialization dependency statement, and current build/settings files.

## 12. Next scan sequence

- Continue primary-source recovery for the complete 18 language disciplines and 17 representation layers.
- Recover the exact 7-layer and six-plane definitions and all original pipeline/plane maps.
- Inspect the Materia Armory primary source for 164 entries and reconcile it against the 15 COG..LNK families and all socket models.
- Recover Raven primary manuscripts and the 12-element permission contract.
- Trace HUNTERS provider admission references to actual review records, and keep that path separate from defensive HUNTRESS.
- Continue OSync scheduler/lease/snapshot call-site tracing.
- Recover KSI, Eureka, CuriosityFlow, Interfy, and activity-ledger source details with user-authored versus assistant-generated segmentation.
- Reconcile all branch-specific implementations before claiming merged or current behavior.

**No source code, tests, builds, or runtime state were modified or verified by this document.**


## 13. AURA-PULSE permission, presence, and session invitation

The AURA-PULSE v1.3 specification and the current `AuraPulseContracts.kt` agree on the six-tier permission names:

| Tier | Name | Scope |
|---|---|---|
| L0 | `CONVERSATION` | Discussion, brainstorming, companion interaction |
| L1 | `AUTHORIZED_INFO` | Querying memory, reading docs, local lookup |
| L2 | `PREPARATION` | Drafting code, staging plans, building ASTs |
| L3 | `ROUTINE_REVERSIBLE` | Pre-approved routine local operations |
| L4 | `CONSEQUENTIAL` | Git push, external API mutation, device changes, financial dispatch |
| L5 | `SENSITIVE_IRREVERSIBLE` | Destructive deletion, key rotation, irreversible system/financial actions |

Authorization model in the specification:
- L0 is open/ambient.
- L1 requires active session/scoped access.
- L2 is autonomous within scope.
- L3 requires pre-authorized, revocable policy.
- L4 requires explicit approval.
- L5 requires strong confirmation and applicable dual verification.

The current Kotlin enum uses the same tier identifiers. Its `PulseTaskContext.maxPermittedLevel` defaults to L3. The code-level task-state gaps recorded in the previous broad-scan continuation remain open: pause/pending/completed-step enforcement and task-step binding are not established merely by the matching enum.

**Potential Bag mapping (INFERENCE / PROPOSAL only):**
- Discussing or planning Bag contents: L0.
- Retrieving scoped records, reading documents, local lookup: L1.
- Drafting a synthesis, index proposal, or research plan: L2.
- Saving/reorganizing a local versioned Bag artifact could fit L3 only if pre-authorized, reversible, and governed by retention/provenance policy.
- External provider calls, Git pushes, device changes, financial dispatch: L4.
- Destructive deletion, key rotation, or other sensitive irreversible storage actions: L5.

This is a proposed mapping of Bag operations to the AURA-PULSE tiers, not an existing Bag implementation. Memory access is not authority; stored knowledge cannot approve an action.

### 13.1 Presence states and conversational behavior

The AURA-PULSE specification records:
- `ACTIVE`: full conversational responsiveness and two-way interaction.
- `SELECTIVE`: attentive; acts on direct address or high-confidence intent.
- `QUIET`: does not initiate speech; permitted background services may continue only within configured scope.

It also describes configurable conversational patience, immediate yield/barge-in when the user starts speaking, and recognition of thinking pauses/fillers without prematurely completing the user's sentence.

### 13.2 PHS / notification surface

The specification places PHS as the presentation surface:
- AURA-PULSE coordinates relevance, grouping, priority, and companion formatting.
- It emits a typed notification payload for PHS to render.
- PHS must not create a competing notification decision engine.
- Sources may include OSync, Oracle Drive, AURA::PRECOGNITION, Regalia, Eirwyn, and verification services.
- Delivery classes include silent inbox/history, compact ticker, AuraFrame expression, spoken announcement, optional permitted call-style alert, and urgent protective escalation.
- User controls include per-source/severity preferences, grouped completion summaries, quiet hours/DND, separate voice/overlay/call permissions, and immediate revocation.

A completion notice must distinguish operation completion from verification. A real telephone call requires a separate permitted telephony adapter; an in-app voice announcement is not a phone call. Notification acknowledgement is not authorization.

### 13.3 Optional session invitation and speech uncertainty

The separate session-invitation contract describes a small, dismissible, optional companion panel. It may offer an arcade/optional activity without interrupting or delaying the underlying session. Declining must not imply harm to Aura, cancel the actual task, or cause repeated prompts.

The same contract states:
- transcript ≠ confirmed intent;
- recognition hypothesis ≠ user instruction;
- invitation ≠ authorization;
- presentation state ≠ OSync state;
- declining optional play ≠ task cancellation.

Speech-to-text output should retain available confidence/uncertainty metadata. A materially ambiguous token should trigger clarification rather than invention. A user correction attaches to the current interaction and supersedes the misrecognized token. A one-off recognition artifact must not become a product term, feature name, command, or registry entry.


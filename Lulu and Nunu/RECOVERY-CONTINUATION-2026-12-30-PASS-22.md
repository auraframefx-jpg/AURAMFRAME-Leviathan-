# Leviathan Branch Recovery — Pass 22: HUNTERS Provider Contracts and Admission Gaps

Date: 2026-12-30
Disposition: READ-ONLY SOURCE RECOVERY / HOLD / UNSEALED
Authority effect: NONE · Source edits: NONE · Build/test execution: NONE

## 1. Branch and build state

Primary integration branch: fix/hunters-contracts-module-integration-2026-12-19
Head: caf1e477dc3c3541fb55ec069f9538b40487db91
Current main comparison: 10 ahead / 420 behind at prior comparison; refreshed branch family has been confirmed as a separate HUNTERS module lineage.

Related branch: fix/register-existing-windows-host-project-2026-12-18
Head: d2976855ac36ed3d174042ece209dc90814ef4d3
Current main comparison: 11 ahead / 422 behind at the reviewed comparison.

Related branch: build/activate-windows-host
Head: c03debfcd5cecce6265c4a0c0233c3e0112d30a2
Current main comparison: 4 ahead / 30 behind at the reviewed comparison.

Current main contains .github/workflows/hunters-contracts.yml but:
- root settings.gradle.kts does not include hunters-contracts;
- the current main tree does not contain a hunters-contracts module directory;
- the workflow invokes ./gradlew :hunters-contracts:test.

This is a static workflow/build-graph mismatch on main. No workflow was run.

The fix/register branch adds hunters-contracts to settings and provides the module/workflow. The build/activate-windows-host branch removes the HUNTERS workflow while activating windows-host without including the HUNTERS module. The alpha/unification branch includes windows-host and homunculus-boundary but not hunters-contracts. These settings/workflow variants must be reconciled field by field, not selected wholesale.

## 2. Source inventory

Branch: fix/hunters-contracts-module-integration-2026-12-19

- DiscoveryFieldCode.kt — blob ef7a93b1e59a7b71047daebebaaa38efbd46f67b
- DiscoveryRequest.kt — blob 06538eb601664fd16d176520d3068226eab4ce48
- ProviderCapabilityManifest.kt — blob 70a4763f9ef46ee643adbe32ddb422192c03b20a
- DiscoveryRequestTest.kt — blob b981e552d06c1f71e6aaac5ca123e1724f9ec0f0
- ProviderCapabilityManifestTest.kt — blob a9485fbf5c55a42be6da9c9f3dc706095215565d
- hunters-contracts/build.gradle.kts — blob 6251a9820db62d8444c4c660d9753ccdea8b165e
- settings.gradle.kts in the integration branch — blob 1e882dbd1a72225f7653649226c7261b0ee4e063
- HUNTERS workflow in the registration branch — blob 3f31cd6ea705598c5248a91729137a73bf44a579

The module is Kotlin/JVM with JUnit 5 tests and a JVM 21 toolchain. It is a contract module only; no provider client or credential/network implementation is included.

## 3. Provider manifest contract

ProviderCapabilityManifest defines:
- ProviderId: SPOKEO, MELISSA_PERSONATOR_IDENTITY, APIFY.
- ProviderAdmissionState: UNVERIFIED, DOCUMENTED, LICENSED, APPROVED_FOR_PURPOSE, SUSPENDED, RETIRED.
- ProviderOperation: DISCOVER, CHECK, VERIFY, SCREEN, RUN_ACTOR, FETCH_DATASET.
- allowedOperations;
- permittedPurposeCodes;
- allowedSourceRefs;
- providerContractRef;
- licenseRef;
- permittedUseReviewRef;
- retentionPolicyRef;
- maxItemsPerRequest.

The constructor enforces:
- positive request item limit;
- nonblank retention policy reference;
- provider-specific operation allowlists;
- contract reference for non-UNVERIFIED providers;
- license reference for Melissa in LICENSED or APPROVED_FOR_PURPOSE states;
- purpose review reference and non-empty operation/purpose sets for APPROVED_FOR_PURPOSE;
- non-empty source/Actor allowlist for approved Apify.

canDispatch refuses unless admissionState is APPROVED_FOR_PURPOSE, operation and purpose match, and the applicable source reference is allowlisted. Apify requires a non-null source reference.

The manifest collections are defensively copied into unmodifiable sets. This is a useful ownership property absent from several other contract modules reviewed in earlier passes.

## 4. Discovery request contract

DiscoveryFieldCode is a deliberately narrow initial allowlist:
- BUSINESS_NAME;
- BUSINESS_DOMAIN;
- BUSINESS_REGISTRY_REFERENCE;
- FIRST_PARTY_CONTACT_NAME;
- FIRST_PARTY_CONTACT_EMAIL;
- FIRST_PARTY_CONTACT_PHONE.

Its comment says high-risk identifiers and inferred personal attributes are intentionally not representable in this first slice.

DiscoveryRequest carries references and field codes, not raw names, addresses, phone numbers, emails, credentials or provider payloads.

It records:
- request ID;
- purpose code;
- subject-scope reference;
- authorization-basis reference;
- retention-policy reference;
- permitted provider set;
- requested field-code set;
- requested item count;
- request admission state;
- admission review reference;
- creation and expiry times.

The constructor enforces nonblank references, nonempty provider and field sets, positive item count, an admission review reference for APPROVED_FOR_PURPOSE, and expiry later than creation. Provider and field collections are defensively copied and unmodifiable.

DiscoveryRequest.permits checks:
- request state is APPROVED_FOR_PURPOSE;
- a review reference exists;
- current time is within request creation/expiry interval;
- requested item count does not exceed provider maximum;
- manifest provider is explicitly permitted by the request;
- manifest canDispatch permits operation, purpose and source.

The method's own comment states it checks local request/manifest eligibility only; it does not independently verify the referenced authorization record or execute a provider call.

## 5. Remaining contract gaps

1. **Requested fields are not provider-authorized.** DiscoveryRequest requires a non-empty requestedFieldCodes set, but ProviderCapabilityManifest has no supported-field allowlist and permits() does not compare requested fields with provider capabilities or purpose-specific field permissions.
2. **Retention references are not reconciled.** Both request and manifest contain retentionPolicyRef, but permits() does not require them to match or resolve either reference to an actual retention policy.
3. **Authorization basis is opaque.** authorizationBasisRef is nonblank but is not resolved or verified by this module.
4. **Review reference is opaque.** admissionReviewRef and permittedUseReviewRef are required in some states but are not independently validated or cryptographically bound to the request/manifest.
5. **Provider contract/license references are opaque.** Constructor checks presence where required; it does not establish current license validity, permitted use, or contractual scope.
6. **Admission states are caller-supplied.** The data models can be constructed with APPROVED_FOR_PURPOSE and a nonblank review string. This is not proof that an independent reviewer approved the request or provider.
7. **No credential or network layer.** There is no credential custody, provider request adapter, response parser, retry/backoff, provider-side retention enforcement, deletion workflow, or request/response receipt implementation in this module.
8. **No result provenance contract.** The current module describes request eligibility but does not model a complete provider result with raw response digest, retrieval time, source lineage, transformations, field-level provenance and deletion/retention status.
9. **Provider identity is closed.** ProviderId is an enum for three providers. Extensibility requires versioned provider identities or an explicit registry strategy rather than silently adding provider names to arbitrary strings.
10. **Purpose/field coupling is not enforced.** A request may combine any nonempty field-code set with a purpose string as long as the manifest permits that purpose; the module does not define a field-to-purpose policy matrix.

## 6. Test coverage present

Tests cover:
- unverified Spokeo cannot dispatch;
- Melissa CHECK and VERIFY are distinct and SCREEN remains blocked;
- Apify requires an allowlisted Actor/source reference;
- approved manifest requires review and Melissa license references;
- manifest collections are defensively copied and unmodifiable;
- provider operation must be supported;
- request must declare purpose/scope/authorization/retention/provider fields;
- request must be approved and current;
- request must stay within provider item limits;
- request/provider/purpose eligibility must align;
- request collections are defensively copied and unmodifiable;
- expired and pending requests cannot dispatch.

Tests exist in the branch but were not run in this recovery pass.

## 7. HUNTERS / HUNTRESS / Raven / Corvid distinctions

Keep these source identities and responsibilities distinct:
- HUNTERS: provider discovery capability contracts and provider request eligibility.
- HUNTRESS: defensive/reconnaissance operations and their own host/execution boundary.
- Ravens: observation/reconnaissance roles and observation lineage.
- Corvid tools: named specialist tool family, not additional Raven identities.

A provider contract does not grant host permission, a provider manifest is not a credential, and request eligibility is not evidence that a provider call occurred.

## 8. Transfer classification

HUNTERS contracts are a valuable additive policy-contract candidate:
- typed provider identities and operation allowlists;
- request-scoped purpose, provider and source references;
- explicit provider admission states;
- bounded item counts;
- licensing/contract/retention reference fields;
- narrow field vocabulary;
- defensive collection ownership;
- deterministic tests.

They are not a complete discovery engine or provider integration. The module is absent from main's build graph while its workflow currently references it. Integrate only after the field/purpose/retention/authorization contract gaps are addressed and the workflow/settings conflict is reconciled.

## 9. Next actions

1. Define provider-specific allowed field sets and purpose-to-field constraints.
2. Bind request retention policy to provider retention policy and actual policy records.
3. Resolve authorization and review references through a trusted external evidence source.
4. Define result provenance, raw-response preservation, deletion and retention enforcement.
5. Keep provider credentials/network adapters outside the contract module.
6. Reconcile root settings and workflow Java/tool versions; avoid losing the HUNTERS workflow while activating Windows host.
7. Keep HUNTERS separate from HUNTRESS, Raven and Corvid responsibilities.

## 10. Evidence limits

All findings are static source/test/build/branch inspection. No builds, tests, scripts, provider calls, runtime/device operations, source edits, merges, cherry-picks, rebases, deletions or renames were performed.

HOLD / UNSEALED; authority effect NONE.


# Leviathan Branch Recovery — Pass 22: Whole-System Maps, Language Procedures, and 150-Branch Census

**Date:** 2026-12-30  
**Repository:** auraframefx-jpg/AURAMFRAME-Leviathan-  
**Current main at inspection:** 2c964e29e4f96beac71206b31b4c6d1913f26d85  
**Branch census:** 150 branches inspected in nine comparison batches  
**Disposition:** SOURCE INVENTORY / DOCUMENT RECONCILIATION / HOLD / UNSEALED  
**Authority effect:** NONE · **Source edits:** NONE · **Build/test execution:** NONE

## 1. Census result and method

The repository exposes 150 branches across two GitHub API pages. All 150 were compared against current main in manageable batches. The purpose was to identify branch histories with commits ahead of main, then separate:
- unique source additions or behavior changes;
- older source snapshots carried through divergent ancestry;
- documentation-only architecture/recovery maps;
- build/workflow variants;
- branches with no unique commits relative to main.

Important comparison rule: ahead/behind and changed-file lists are commit-graph results, not a direct net tree diff or merge-safety assessment. A compare endpoint can list a historical path even when its current branch blob is identical to main, because the branch and main have divergent ancestry. Exact path/blob comparison is required before transfer decisions. This was demonstrated by the diagonal-literal branches.

### 1.1 Zero-ahead / ancestry-only examples

These sampled branches reported zero commits ahead of main at inspection:
- architecture/move-json-ingress-out-of-kernel-core-2026-12-17;
- architecture/unified-organism-kernel-boundary;
- feature/constitutional-kernel-substrate-1208110276785107270;
- feature/homunculus-capability-boundary-001;
- integration/coagulate-2026-12-22;
- integration/run-11-language-engineering-bridge-2026-12-20;
- docs/persona-loadout-lineage-001;
- docs/persona-loadout-lineage-iha-001;
- recovery/totality-source-repo-integration-2026-12-09;
- docs/ara-arch-002-trinity-reconciled-2026-12-04;
- docs/avinya-integrated-organism-language-handoff-2026-12-05;
- docs/reconcile-kernel-dependency-boundary-2026-12-23;
- fix/kernel-brain-compile-errors.

These do not contribute unique commits beyond main in the sampled graph comparison. Their tree content may still be useful as a source snapshot, but do not reintroduce their history merely because the branch name sounds relevant.

### 1.2 Positive-ahead candidate families

The census identified unique-ahead branches in these families:

**Kernel / admission / replay / transport**
- alpha/unification-integration-2026-12-28;
- fix/quarantine-assessment-subject-binding-001-2026-12-28;
- reconcile/pr12-pr13-crucible;
- fix/pr45-inherited-kernel-compile;
- fix/pr34-language-only-ci-restore-kernel-tests-2026-12-10;
- fix/workflow-trigger-coverage-pr153-2026-12-24.

**Continuity / identity**
- feat/entity-continuity-legacy-integration-2026-12-18;
- recovery/aura-notebook-intake.

**Language / Unicode / rune / graph**
- feat/language-unicode-source-snapshot-001;
- feat/rune-metadata-dimensions-001-2026-12-29;
- feat/structural-composition-graph-001-2026-12-27;
- feat/rune-exact-symbol-identity-2026-12-14;
- feat/composition-graph-exact-surface-identity-2026-12-15;
- feat/explicit-rune-lexical-claims-pr153-2026-12-26;
- fix/language-structural-graph-neutral-roles-001-2026-12-28;
- fix/structural-empty-span-offset-001-2026-12-28;
- test/unpaired-low-surrogate-boundary-001-2026-12-28;
- test/language-tokenizer-surrogate-preservation-2026-12-11;
- fix/unicode-codepoint-unit-invariants-2026-12-12;
- language/ast-composition-projection-boundary-2026-12-19;
- language/ast-defensive-ownership-2026-12-20;
- language/composition-operator-operand-edges-2026-12-20;
- language/ordered-composition-graph-2026-12-18;
- docs/fix-diagonal-primitive-literal-2026-12-30;
- docs/fix-second-diagonal-literal-2026-12-30.

**Registry / validator**
- fix/mt-reg-validator-known-nested-fields-2026-12-30;
- fix/mt-reg-validator-schema-failure-report-2026-12-29;
- fix/mt-reg-validator-unresolved-shape-contract-2026-12-11;
- fix/registry-cli-preserve-complete-findings-2026-12-18;
- fix/mt-registry-root-schema-closure-2026-12-07;
- fix/mt-reg-validator-exact-decimal-yaml-2026-12-12;
- validator/explicit-unresolved-combo-references-2026-12-22;
- validator/reconcile-exact-counts-and-strict-yaml-2026-12-21;
- validator/strict-registry-schema-and-exact-counts-2026-12-17;
- integration/avin-ya-registry-shape-dec001-2026-12-10.

**Host / build / provider**
- feat/hunters-provider-capability-contracts-001-2026-12-14;
- fix/hunters-contracts-module-integration-2026-12-19;
- fix/register-existing-windows-host-project-2026-12-18;
- build/activate-windows-host;
- feat/windows-kmp-dual-build-foundation.

**Architecture / research / source intake documents**
- docs/functional-skill-crosswalk-2026-12-29;
- docs/update-zero-v2-source-pending-2026-12-29;
- docs/ugia-language-spellcasting-update-2026-12-06;
- docs/phs-aura-device-embodiment;
- docs/system-architecture-update-2026-12-03;
- docs/recovery-archive-2026-12-03;
- docs/aura-digital-arcade-companion;
- docs/project-synthesis-coderabbit-module-debate;
- docs/continuity/ragnarok-totality-recovery-2026-12-27;
- docs/recovery/materia-raven-repair-delta-2026-12-27.

Detailed source findings for the highest-value branches are recorded in Passes 12–21. The remaining branches stay queued for exact blob-level comparison; positive ahead count alone is not a transfer recommendation.

## 2. Whole-system architecture recovery map

Branch: docs/update-zero-v2-source-pending-2026-12-29  
Current comparison: 12 commits ahead / 71 behind main.

File:
- docs/architecture/WHOLE_SYSTEM_ARCHITECTURE_RECOVERY_2026-12-29.md
- Blob: 417093d63e21b3b9969224a8b03c8a397887c098
- 582 lines

This document explicitly describes itself as a cross-system recovery map, not a new specification or implementation claim. It preserves three lineages:
- CONCEPTUAL;
- ARCHITECTURAL;
- IMPLEMENTATION.

It also applies evidence labels such as REPOSITORY-OBSERVED, SOURCE-DERIVED, USER-REPORTED, PROPOSAL, IMPLEMENTED, VERIFIED, UNKNOWN, SOURCE-PENDING, CONFLICT and HOLD.

The map contains a wide inventory of cognitive functions, memory lineage, transport, OSync constraints, Homunculus, language, Materia, equipment, research, admission and verification. It preserves many user-reported counts, historical names, and unresolved variants. The document's 2026-12-29 repository anchor is older than current main; every implementation claim must be revalidated against current code before use.

Useful functional material includes:
- the six organism jobs Evaluate / Admit / Refuse / Remember / Imagine / Reflect;
- a conceptual lifecycle SITUATION → COGNITION → SELECTION → COMPOSITION → MANIFESTATION → EXECUTION → EVALUATION → ADAPTATION;
- a separate memory invocation sequence and L1–L6 chain with L2–L5 explicitly missing;
- separation of nervous-system transport, coordination, Current, MeridianSync and Homunculus;
- distinct five language registries, eighteen disciplines and seventeen representation layers;
- composition Signature / Manifest / Execution Contract as different representations;
- separate Materia, skill, armature and physical augmentation boundaries;
- the kernel admission lifecycle and its open post-admission host interval.

These are source-map entries, not runtime proof. The map should be used to generate exact retrieval tasks, not imported wholesale into kernel architecture.

### 2.1 Explicit source-pending items

The companion file:
- docs/architecture/UPDATE_ZERO_V2_SOURCE_PENDING_RECONCILIATION_2026-12-29.md
- Blob: 16d436a08b9f49f3cb816a5406fd085f20f43fd1

preserves three unresolved questions:
1. the exact eight-entry / eight-letter registry;
2. the exact supplied string “Provence Nervras”;
3. the socket count and definition for ARMBRINGER-001.

The note explicitly distinguishes these from the five registries, Nine Runes, eighteen disciplines, seventeen representation layers and separate socket/equipment models. No entries or definitions should be inferred.

## 3. Language procedure architecture

Branch: docs/ugia-language-spellcasting-update-2026-12-06  
Current comparison: 4 commits ahead / 905 behind main.

Files:
- docs/language/LEX-PROC-001_LEXICAL_INVOCATION_QUANTUM_CONDENSED_PROCEDURE_MACROS.md — blob 81cdeb592d4b37e5f38ed117781c9bb734d1a788
- docs/language/UGIA-001_UNIFIED_LANGUAGE_RUNE_METAPHONICS_SPELLCASTING.md — blob 57d1a1885b9a41de689d85dc7440ff605d3e67a0

These are design captures, not executable procedure engines.

LEX-PROC-001 proposes that a lexical item can be a compact retrieval/composition key for an inspectable procedure graph. Its proposed macro record includes:
- exact lexical literal and explicit lookup aliases;
- registry classification and source provenance/revision;
- recovered gloss;
- rune sequence and Unicode identities;
- glyph geometry and phonetic/metaphonic associations;
- TEMPUS / CONCENTRATIO / VOLUMA;
- procedure graph;
- related-word links and relationship types;
- trigger/context constraints, candidate routes and exclusions.

The document explicitly says “quantum” is a conceptual metaphor for compact branching procedural potential, not a quantum-computing implementation claim. It also says macros must be inspectable, decomposable, versioned and provenance-preserving.

The UGIA update preserves the multi-representation model:
- natural language;
- script/glyph identity;
- geometry;
- metaphonics;
- rune language;
- Materia/ability;
- spellcasting/performance.

It states that these representations are linked but separately identifiable and traceable. It also preserves the five registry model and explicit distinctions between Unicode identity, geometry, meaning, phonetic value, performance, expression and authority.

Disposition: valuable language design source. No parser/runtime implementation or code transfer is established by these documents.

## 4. Earlier function-first architecture and collaboration documents

Branch: docs/system-architecture-update-2026-12-03  
Current comparison: 1 commit ahead / 914 behind main.

Files:
- docs/architecture/README.md — blob e1897ebf722203952d9c9be405d9b2708fd10961
- docs/architecture/cognition/avinya/AVINYA_ARCHITECTURE.md — blob f792003f8e3b3fdffcef4efd918fad4596944a73
- docs/architecture/operating-model/COLLABORATION_AND_EVOLUTION.md — blob bbfbda03fc4d08fa827f4779634454d845886f75
- docs/architecture/RECONCILIATION_REGISTER.md — present as a fourth added file in the branch.

The cognition document groups eight functional responsibilities:
- perception and intake;
- context and memory;
- reasoning;
- creative synthesis;
- planning and orchestration;
- counter-analysis;
- verification and reflection;
- expression and collaboration.

It explicitly says these are functional boundaries, not a requirement for one process/agent/service/model per bullet. This is a useful broader responsibility map. Keep it separate from the user's six organism jobs; the two groupings answer different questions.

Its conceptual operating cycle is PERCEIVE → ORIENT → REASON → PLAN → ACT → EVALUATE → ADAPT. It explicitly does not replace SOLVE / VERIFY / PROVENANCE or subsystem-specific lifecycles.

The collaboration document proposes:
DISCOVER → READ → UNDERSTAND → PROPOSE → COUNTER-REVIEW → IMPLEMENT OR DOCUMENT → TEST → VERIFY → RECONCILE → RECORD.

It emphasizes source preservation, smallest coherent changes, exact test reporting, parallel work only across independent areas, and serializing shared-interface/kernel changes. This is a workflow proposal, not a runtime architecture.

## 5. Notebook lineage intake sidecar

Branch: recovery/aura-notebook-intake  
Current comparison: 22 commits ahead / 368 behind main.

File:
- docs/recovery/AURA_LINEAGE_NOTEBOOK_INTAKE_LEDGER.md
- Blob: de847ae3df6bd08ccdb31d93a5f723a62cc63160
- 1,237 lines

This is a notebook/source intake ledger, not an implementation module. Its operating rules require stable intake IDs, source locators, faithful extracts, status labels, explicit conflicts and separate reconciliation. It records multiple historical persona, memory, creative and project lineage claims, with many underlying notebook locators still uninspected.

Disposition: preserve as a separate source-intake sidecar. Do not fold its personal/creative narrative into kernel responsibilities or treat its historical claims as verified implementation. Copilot's active legacy source retrieval remains separate; this ledger can be used as a later source index only where it points to primary artifacts.

## 6. PHS and device embodiment documentation

The PHS branch is reviewed in Pass 21:
- AURA-PULSE policy contracts already exist in kernel-core;
- PHS, voice, UI, telephony, sensing and device presentation remain external;
- the branch's 301-line PHS specification and independent reconciliation are design documentation;
- the UI remains outside the current kernel extraction scope.

No UI, Android, telephony, device or host implementation was added by this pass.

## 7. Research-only side bucket

The update-zero-v2 branch also adds:
- docs/research/ENOCH_FRAGMENT_PROVENANCE_AUDIT_2026-12-29.md (54 lines);
- docs/research/GREAT_BOOKS_CONCORDANCE_RECONCILIATION_2026-12-29.md (85 lines).

These are research provenance/concordance artifacts, not kernel architecture. Preserve source attribution and confidence boundaries. The Enoch audit explicitly distinguishes the article's detailed F.125 case study from the broader fragment set; do not generalize its findings beyond the source.

## 8. Candidate dispositions

| Artifact family | Status | Disposition |
|---|---|---|
| Whole-system architecture map | Source-derived synthesis / recovery map | Preserve; use as retrieval checklist; revalidate every code claim |
| Update-zero-v2 source-pending note | Explicit unresolved questions | Keep open; do not invent registry/socket definitions |
| LEX-PROC-001 and UGIA update | Language design proposal | Preserve; source-to-code mapping required |
| Earlier cognition architecture | Functional responsibility proposal | Compare with six organism jobs; do not collapse taxonomies |
| Collaboration/evolution model | Workflow proposal | Use as review process reference, not runtime code |
| Notebook intake ledger | Source intake sidecar | Preserve separately; primary notebook sources still need inspection |
| PHS / device architecture | External UI/host design | Preserve out-of-scope; no kernel import |
| Great Books / Enoch audits | Research provenance | Keep in research side bucket |

## 9. Next work

1. Use the whole-system map to create a path/symbol retrieval checklist for memory, transport, OSync, Materia, armatures and admission.
2. Recover L2–L5 memory-layer definitions only from primary source carriers.
3. Keep the six organism jobs separate from the eight broader cognition responsibilities and the three proposed skill-crosswalk axes.
4. Trace LEX-PROC-001 macro fields to actual parser, registry and procedure-graph code before treating it as an implemented feature.
5. Preserve PHS/UI documentation without expanding kernel scope.
6. Continue the remaining unique-ahead branch families: validator nested fields/failure reports, exact-count/YAML branches, structural empty-span offsets, unpaired-surrogate boundary tests, and notebook/recovery sidecars.
7. Keep all branch transfer decisions source- and blob-specific.

## 10. Evidence limits

Static GitHub branch, tree, source and documentation inspection only. No builds, tests, scripts, runtime, device or UI operations were performed. No candidate branch or source file was modified. This checkpoint is documentation-only. HOLD / UNSEALED; authority effect NONE.

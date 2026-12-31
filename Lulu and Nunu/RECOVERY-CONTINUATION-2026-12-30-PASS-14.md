# Leviathan Branch Recovery — Pass 14: Language, HUNTERS, Materia, and Host Deltas

**Date:** 2026-12-30  
**Disposition:** READ-ONLY / HOLD / UNSEALED  
**Authority effect:** NONE · **Source edits:** NONE · **Build/test execution:** NONE  
**Main baseline before this checkpoint:** refreshed from live GitHub during this pass (see checkpoint commit parent).

## 1. External research list saved

Pass 13 saved all 22 user-supplied GitHub URLs in:
`Lulu and Nunu/RECOVERY-CONTINUATION-2026-12-30-PASS-13-RESEARCH-TARGETS.md`

Pass 13 commit: `2c7cc608c75f1dee5b2feeff54424c3c4d0a4aa5`  
Verified blob: `6520fc444422fb6cfd97d9abbf9e322c592f9bab`

One supplied handle is preserved exactly as `matthieugrazianiI` because the source message concatenated it with the next URL. Verify spelling before external research; do not silently correct it.

## 2. New branch comparisons

| Branch | Ahead / behind main | File delta | Preliminary classification |
|---|---:|---|---|
| `fix/hunters-contracts-module-integration-2026-12-19` | 10 / 420 | HUNTERS module, settings inclusion, workflow, request models/tests | Candidate integration lineage; workflow conflicts with Windows activation branch |
| `feat/rune-metadata-dimensions-001-2026-12-29` | 19 / 71 | RuneCompositionClassification, StructuralCompositionGraph, rune graph revisions/tests | Distinct language metadata/graph lineage |
| `docs/recovery/materia-raven-repair-delta-2026-12-27` | 2 / 71 | Architecture evidence recovery delta | Documentation-only; preserves unresolved equipment geometry and Raven distinctions |
| `feat/windows-kmp-dual-build-foundation` | 4 / 695 | Kernel validation workflow | Build/CI-only candidate |
| `build/activate-windows-host` | 4 / 30 | Gradle CI/settings/windows-host changes; removes HUNTERS workflow | Build activation candidate with direct workflow conflict |
| `feat/explicit-rune-lexical-claims-pr153-2026-12-26` | 1 / 116 | Compare endpoint returned no file list | Requires direct tree/source inspection |
| `feat/language-unicode-source-snapshot-001` | 14 / 861 | RR-001 importer, registry reconciliation, manifests, fixtures | High-value historical language evidence pipeline |
| `feat/composition-graph-exact-surface-identity-2026-12-15` | 7 / 794 | RuneCompositionGraph and tests | Exact surface identity lineage |
| `feat/rune-exact-symbol-identity-2026-12-14` | 22 / 729 | NineRunes, GeometricProtocol, RuneAst, graph, immutability tests | Exact symbol and geometry ownership lineage |
| `feat/language-exact-surface-identity-main-2026-12-24` | 7 / 120 | CI/build continuity docs only in compare result | Mostly workflow/checkpoint delta |
| `fix/language-structural-graph-neutral-roles-001-2026-12-28` | 9 / 71 | Structural graph and rune graph/test changes | Related to metadata dimensions; not identical |
| `docs/hunters-unified-discovery-engine-2026-12-14` | 25 / 726 | HUNTERS contracts module and tests | Earlier HUNTERS lineage; source overlap with integration branch |
| `fix/kernel-brain-compile-errors` | 0 / 688 | No unique commits vs main | Historical ancestry; no unique commit delta |

Ahead/behind counts are commit-graph relationships, not merge-safety judgments. Compare endpoint file lists can omit detail for large or unusual histories; tree and source inspection remain necessary.

## 3. RR-001 historical source recovery

Branch: `feat/language-unicode-source-snapshot-001`

Source blobs inspected:
- `RR001HistoricalImporter.kt`: `d0e21313e438efb2f692d647dc12c01d7f5ca2cc`
- `RegistryReconciliation.kt`: `113cb9ceb4baf9d760ecfbec2ea9b917062474f3`

The importer reads compressed JSONL, preserves the raw record and captured fields, separates recorded Unicode notation from observed literal identity, creates source occurrence identifiers, and retains proposals separately from source records. Unsupported record kinds and malformed envelope fields fail rather than being silently normalized.

The reconciliation model:
- Preserves exact raw notation separately from parsed codepoints.
- Captures exact UTF-16 source identity, including supplementary scalars and malformed surrogate units.
- Represents provenance fields as nullable; missing provenance becomes a finding rather than fabricated data.
- Keeps source status/category/raw fields as source claims rather than coercing them into semantic enums.
- Models discrepancies including revision lineage gaps, glyph/codepoint mismatch, duplicate records/occurrences/codepoint/literal claims, malformed sequences, missing provenance, and unresolved proposals.
- Exposes `AuthorityEffect.NONE` in its model.

Assessment: valuable historical evidence intake and reconciliation capability, not a source of authority or a semantic correction engine. Inspect complete parser, validation, reconciliation algorithms, resource manifest, source SHA binding, and test fixtures before transfer. Confirm whether the compressed fixture and source artifact are present and whether the source SHA is independently verifiable.

## 4. Rune metadata and exact identity

Branch: `feat/rune-metadata-dimensions-001-2026-12-29`

Inspected:
- `RuneCompositionClassification.kt`: blob `335995510fd9c5ac82a021283206992b3e149729`
- `StructuralCompositionGraph.kt`: blob `4dbaa08825ca4726420cc260154a70e524540d4d`

The classification requires explicit provenance for DOCUMENTED_CLAIM, requires unresolved classifications to remain UNCLASSIFIED, and requires citation status to match classification status.

The structural graph is explicitly neutral: exact source text, UTF-16 spans, node kinds, ordered edges; no rune identity, lexical claim, epistemic status, geometry, or provenance interpretation. Its builder verifies source slices against AST nodes and requires the root span to cover the exact captured source. This is an additive structural projection, not a replacement for the recognition-bearing AST or RuneCompositionGraph.

Related exact-identity branch:
- `feat/rune-exact-symbol-identity-2026-12-14`
- `NineRunes.kt` blob `9303c01400c9d76fb7741d9f81d7420466c4cfa8`
- `GeometricProtocol.kt` blob `0570d03087cb17efc7b1adf20a17d44d96c04189`

The NineRunes source explicitly preserves case and script distinctions, including Cyrillic `Я` U+042F versus Latin `R` U+0052, and treats compound runes as first-class identities while retaining ordered constituents. The geometry source defines the 5×5 lattice, concrete primitive set, abstract primitive mapping, reflection/flip/rotation operations, and immutable snapshots.

Assessment: multiple complementary dimensions:
1. Exact observed symbol identity.
2. Epistemic/lexical claim and provenance.
3. AST recognition/decomposition.
4. Neutral structural projection.
5. Geometric interpretation and transforms.
Do not collapse these into one graph or one enum. Inspect all immutable ownership tests and round-trip properties. Preserve all exact Unicode.

## 5. HUNTERS integration conflict

Branches:
- `feat/hunters-provider-capability-contracts-001-2026-12-14`
- `fix/hunters-contracts-module-integration-2026-12-19`
- `docs/hunters-unified-discovery-engine-2026-12-14`
- `build/activate-windows-host`

The HUNTERS integration branch adds `hunters-contracts` to root Gradle settings, adds `DiscoveryFieldCode`, `DiscoveryRequest`, provider capability manifest, tests, and a dedicated workflow. The Windows activation branch modifies root settings/windows-host but removes `.github/workflows/hunters-contracts.yml`.

This is a concrete build/CI configuration conflict. Do not select one branch's settings/workflows wholesale. Diff the exact settings, workflows, module build files, and dependency constraints; determine whether both modules can coexist and whether workflow deletion is intentional.

Provider manifests are policy descriptors, not provider credentials, network clients, or proof of an executed request. Establish consumers and enforcement before treating them as effective controls.

## 6. Materia / Raven documentation delta

Branch: `docs/recovery/materia-raven-repair-delta-2026-12-27`  
Document blob: `81e7b617138c0717d777a758ffb2c40c6a438798`

The document explicitly preserves unresolved distinctions among:
- 16 physical sockets;
- 12 equipment positions;
- Magenta Pantheon Summon slot `07`;
- a separate 12 typed-socket Blade Slotting model;
- a four-category MateriaStasis contract extract;
- a separate 8+4+4 equipment allocation formulation.

No exact mapping between these models is established. Do not reconcile counts by assumption.

The document also preserves five Raven identities (HUGINN, MUNINN, THORIN, VALKRA, KORVUS), their observation envelope, and the invariant that recall by MUNINN does not create independent corroboration from an observation originally produced by HUGINN. It distinguishes Raven identities from Pantheon seats and Corvid tools. These are documentation-recovered claims; implementation and runtime wiring are not established by this document.

The document uses some legacy terminology that the user has since asked not to use in current architecture framing. Preserve source text when citing it, but do not adopt its outdated terminology in new architecture outputs.

## 7. Current recovery priorities

1. Complete RR-001 parser/reconciliation/test review and verify the exact historical source digest.
2. Inspect full RuneCompositionGraph/AST/geometry branch changes and immutability tests.
3. Reconcile HUNTERS module integration with Windows host build/workflow configuration without deleting either lineage.
4. Recover actual MateriaStasis implementation source and tests, not just documentation; preserve all slot geometry variants.
5. Trace Raven observation envelope to actual message transport, storage, retrieval, and consumer paths.
6. Continue host/platform and security branch sweeps.
7. Produce branch-family file-level delta register and candidate transfer queue.

## 8. Evidence limitations and constraints

- All work was static GitHub source/tree/commit inspection.
- No builds, tests, scripts, runtime operations, or device actions were executed.
- Branches were not merged, cherry-picked, rebased, or modified.
- Source files on candidate branches remain unchanged.
- Tests found in branch trees are not reported as passing.
- Commit comparison does not prove runtime reachability or merge compatibility.
- Preserve conceptual, architectural, and implementation lineage separately.
- HOLD / UNSEALED; authority effect NONE.

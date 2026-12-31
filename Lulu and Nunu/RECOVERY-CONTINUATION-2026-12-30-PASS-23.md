# Leviathan Branch Recovery — Pass 23: Quarantine Binding and Historical Registry Replay

Date: 2026-12-30
Disposition: READ-ONLY SOURCE RECOVERY / HOLD / UNSEALED
Authority effect: NONE · Source edits: NONE · Build/test execution: NONE

## 1. Current main quarantine implementation

Current main CognitiveBrainRuntime.kt blob: 0c6b0b419ebfb05c5fa1439bebe68b14efcbbc97.

The current main QuarantineRegistry is richer than the older reconciliation branch:
- stores QuarantineEntry values;
- records entry ID, payload digest, registry ID, authority effect, posture, receipt ID, nonce value and nonce epoch;
- has a strict bindReceiptProposal(proposal, receipt) path;
- checks proposal/receipt digest equality;
- requires nonblank proposal digest and receipt ID;
- requires active epoch nonce;
- refuses consumed nonce;
- requires an exact lowercase 64-hex SHA-256 receipt digest;
- records receipt and nonce lineage in the quarantine entry.

However, the public legacy quarantine(payloadDigest) method still creates a QuarantineEntry with LEGACY-NON-BINDING receipt and nonce values. isQuarantined accepts the entry based on payload digest, registry ID, authority effect and posture, not on receipt/nonce validity. Therefore the public legacy method can create a quarantine state without receipt-bound evidence. Quarantine is a refusal/hold mechanism, not permission, but the mutation entrypoint still needs an explicit caller/ownership boundary.

The legacy evaluateAdmission overload accepts a caller-supplied isQuarantined Boolean. When true it calls bindReceiptProposal(proposal, receipt), which enforces digest/nonce checks; it does not permit false to clear an existing authoritative quarantine. The overload also updates authoritative thermal state only for non-finite/freeze telemetry, not for a caller-supplied safe downgrade.

## 2. Assessment-to-quarantine gap

Current main DefaultMetaInstructPolicyGate.evaluateIngestionPipeline:
- obtains an EvidenceGrade from the corroborator;
- returns UNRESOLVED_QUARANTINE when the grade is CONTRADICTED;
- does not call QuarantineRegistry.quarantine or bindReceiptProposal in that path.

The branch fix/quarantine-assessment-subject-binding-001-2026-12-28 adds:
QuarantineRegistry.quarantine(assessment.targetPayloadDigest.value)
when CONTRADICTED.

But it does not require assessment.targetPayloadDigest == payload.payloadDigest. Its test deliberately supplies different digests and asserts that the assessment target is quarantined while the RawVisualPayload digest is not. It therefore routes the quarantine to the assessment's claimed target without proving that the assessment is bound to the input payload.

The branch also uses an older set-based quarantine registry, not the current rich QuarantineEntry record.

Disposition:
- Current main has receipt-bound quarantine registration available through a separate admission overload.
- Current main's contradicted ingestion verdict does not itself create a receipt-bound quarantine record.
- The branch's direct quarantine addition is not a valid subject-binding correction because it does not validate the target against the input payload or a verified receipt.
- Do not adopt the branch as a fix. Preserve the missing connection as an open contract gap.

Required future contract, not implemented here:
1. Bind the assessment's target digest to the exact immutable RawVisualPayload digest.
2. Reject assessment/payload mismatch before using the assessment result.
3. Require the relevant verification receipt and active nonce/epoch when recording a receipt-bound quarantine.
4. Preserve the complete QuarantineEntry provenance and authorityEffect NONE.
5. Ensure the admission path consults the same authoritative registry.
6. Ensure only an explicitly authorized internal boundary can create or release quarantine state.

## 3. Historical AVINYA registry replay document

Branch: docs/reconcile-avinya-source-discrepancies-2026-12-18
Document: docs/language/AVINYA_REGISTRY_REPLAY_2026-12-10.md
Blob: 275d1e102f23f4c9b1eac020aee6e8d3cb3bf0e9

This is a historical replay of three narrow validator/schema changes:
- DEC-001 guard collection shape reporting;
- root-only schema closure;
- unresolved-token collection shape reporting.

It explicitly preserves missing, null and wrong-type distinctions, retains unresolved source symbols and exact code points, and leaves nested extension points permissive in that specific schema slice.

The replay document records earlier exact source heads and CI runs:
- PR #39: run 47730438844; 13 tests; 0 failures/errors/skips.
- PR #43: run 47994202857; 14 tests; 0 failures/errors/skips.
- Combined replay code-bearing head 86da7853add22371ea86043c8ded33da43d19f4a: run 48607202145; validator 15 tests and language-core 20 tests, all 0 failures/errors/skips.
- Artifact ZIP SHA-256 values and embedded JUnit XML manifest hashes are recorded in the document.

These are historical exact-head CI claims recorded by the source document. They do not establish current main tests or current branch test status. The replay document says its combined branch was a draft integration and that exact-head CI evidence applied to a specific tested code head; subsequent documentation-only updates did not change the tested source.

## 4. Historical validator specification

Branch document: docs/language/MT-REG-VALIDATOR-001.md
Branch blob: 3ccac4863a4a3446171f47b6cb7d72f2f81e91cd.
Current main document at the same path: blob 18e6482a276c4c2a5146052403a8b9437112839b.

The branch document is longer and records:
- five validation passes: structural, Unicode, registry, semantic and constitutional;
- deterministic provenance-aware findings;
- source SHA-256 over exact UTF-8 YAML;
- 18 claimed counterpart mappings versus 15 supplied;
- slots 19–22 unresolved;
- separate 132 and 127 historical count arithmetic;
- unresolved Ò, ö and ó;
- exact-head validator and language-core CI evidence;
- root-only schema closure with nested known-field type shapes;
- no source mutation, normalization or invented mappings.

Current main's validator source is more advanced than the branch source, but the current main documentation contains only partial validator-suite evidence. Preserve the branch document as historical conformance evidence and compare its exact claims with current main source/test/CI records before updating the main specification.

## 5. Older source code in the reconciliation branch

Branch docs/reconcile-avinya-source-discrepancies-2026-12-18 contains:
- CognitiveBrainRuntime.kt blob 2cb29fda2c2f29bb13b2536734fac7ddc9097acb;
- RuneCompositionGraph.kt blob 0f4e7856c2cba90e70b5b846c8e1096026c4b8de;
- RegistryValidator.kt blob 663ccb40232976785e0dd1cad443bbb2d5538fe5.

These are older than current main:
- current main CognitiveBrainRuntime has receipt-bound QuarantineEntry and stronger current admission code;
- current main RuneCompositionGraph has UnicodeSequenceSnapshot and exact RuneSymbolIdentity binding;
- current main RegistryValidator has SchemaRegistry, exact BigDecimal handling, safe escape-sequence traversal and structured sourceRef/codepointHex finding fields.

No source transfer is needed from this older code snapshot. Keep the replay and validator documents as historical evidence, not as replacement implementation.

## 6. Branch classification

The docs/reconcile-avinya-source-discrepancies branch is a historical integration/replay branch. Its unique value is:
- exact CI evidence and artifact hashes for the validator replay;
- documentation of schema-shape reconciliation and unresolved registry findings;
- a historical source snapshot tying validator, language and kernel changes together.

Its older validator, rune graph and kernel code should not replace current main. The direct quarantine branch should not be accepted as a subject-binding fix.

## 7. Next actions

1. Audit every call to QuarantineRegistry.quarantine and bindReceiptProposal, including public/internal visibility and host exposure.
2. Connect contradicted assessments to receipt-bound quarantine only after exact payload/assessment digest equality.
3. Keep legacy non-binding quarantine distinct from receipt-bound quarantine, and decide whether the legacy entrypoint remains available.
4. Preserve the historical validator replay's exact-head CI evidence separately from current main conformance.
5. Compare current main validator docs with exact source/test/workflow evidence before claiming full conformance.
6. Continue remaining kernel/host, language and security branch review.

## 8. Evidence limits

All findings are static source/document/test/branch inspection. Historical CI counts and artifact hashes are quoted as recorded in the branch document, not rerun or independently re-downloaded in this pass. No builds, tests, scripts, runtime/device operations, source edits, merges, cherry-picks, rebases, deletions or renames were performed.

HOLD / UNSEALED; authority effect NONE.


# Leviathan Branch Recovery — Pass 23: Structural Graph and Collection Ownership

**Date:** 2026-12-30  
**Repository:** auraframefx-jpg/AURAMFRAME-Leviathan-  
**Current main at inspection:** bb85990c342a05fd67466fd122f2244ec063db03  
**Primary structural branch:** test/unpaired-low-surrogate-boundary-001-2026-12-28  
**Branch head:** a4581116644820cbf08331fb6f647ac58287ea27  
**Comparison:** 4 commits ahead / 113 behind main  
**Metadata branch:** feat/rune-metadata-dimensions-001-2026-12-29 (19 ahead / 113 behind)  
**Collection-ownership branch:** fix/unicode-codepoint-unit-invariants-2026-12-12 (21 ahead / 839 behind)  
**Disposition:** LANGUAGE SOURCE REVIEW / HOLD / UNSEALED  
**Authority effect:** NONE · **Source edits:** NONE · **Build/test execution:** NONE

## 1. StructuralCompositionGraph — missing implementation candidate

Current main does not contain:
- language-core/src/main/kotlin/dev/aurakai/language/ast/StructuralCompositionGraph.kt
- language-core/src/test/kotlin/dev/aurakai/language/ast/StructuralCompositionGraphTest.kt

Candidate branch source:
- StructuralCompositionGraph.kt blob 4dbaa08825ca4726420cc260154a70e524540d4d
- StructuralCompositionGraphTest.kt blob 1a7eff5efb3b7e365099e359e934de727bbffb23

The graph is a neutral ordered projection of an existing Rune AST:
- source snapshot;
- exact raw source slices;
- half-open UTF-16 spans;
- ROOT / SEGMENT / GROUP / APPLICATION structural roles;
- SEQUENCE / MEMBER / OPERAND ordered edges.

It deliberately excludes rune identity, lexical claim, epistemic status, geometry, semantic interpretation and provenance interpretation. Recognition and unresolved classification remain on the AST. This makes it complementary to current main's recognition-bearing RuneCompositionGraph, not a replacement.

Source invariants:
- root span must cover the exact captured source;
- every node slice must remain within source length;
- recognized rune and unresolved segment slices must match their exact source text;
- compound members must be contiguous, ordered, contained and reproduce the exact group source;
- operator operand span must be contained by the application span;
- expression and statement spans must match;
- graph node/edge collections are defensive unmodifiable snapshots.

Tests cover:
- ordered root sequence and compound members;
- unresolved segments retained only in the AST;
- Cyrillic Я U+042F versus Latin R U+0052;
- supplementary scalar plus malformed surrogate preservation;
- ordered operator operand edge;
- immutable graph collections;
- source/AST span mismatch rejection;
- empty operand at nonzero source offset in F();
- empty source with an empty root span.

The empty-operand case confirms that an empty range at UTF-16 offset 2 remains [2,2], not a zero-offset or normalized span.

### 1.1 Low-surrogate boundary test addition

The same branch modifies:
- language-core/src/test/kotlin/dev/aurakai/language/source/UnicodeSourceSnapshotTest.kt
- branch blob ffae27847c1fe99868a1d38c5c8cd4b9a6d6e87e
- current-main blob c72759b0ccad9c3bd32755a57eda485f6a9a3dc3

It adds a direct source-snapshot test for an unpaired low surrogate immediately preceding a valid supplementary pair. Current main's UnicodeSequenceSnapshot facade already has a corresponding low-surrogate adjacency test; the branch adds the direct source-unit-level assertion.

### 1.2 Duplicate branch lineage

Branch fix/structural-empty-span-offset-001-2026-12-28 is 3 ahead / 113 behind and carries the exact same StructuralCompositionGraph source and test blobs, but not the additional UnicodeSourceSnapshot test line. The unpaired-low-surrogate branch is the more complete candidate; do not treat the two as separate implementations.

## 2. RuneCompositionClassification — independent metadata dimension

Branch feat/rune-metadata-dimensions-001-2026-12-29 adds:
- language-core/src/main/kotlin/dev/aurakai/language/RuneCompositionClassification.kt
- blob 335995510fd9c5ac82a021283206992b3e149729
- test blob 95e85b69001d62be95f6eba60948bb42f9dcfe45

The model attaches a composition kind (ATOMIC / COMPOUND / UNCLASSIFIED) and epistemic status to exact RuneSymbolIdentity.

Invariants:
- DOCUMENTED_CLAIM requires an explicit source citation;
- UNRESOLVED must remain UNCLASSIFIED;
- citation status must match classification status.

The tests establish that composition classification and lexical claim can have different statuses for the same exact subject. This is a useful non-collapsing distinction.

Limit: the citation is checked for presence and matching status, but the classification model does not independently bind the citation's source excerpt to the exact subject identity or validate a cryptographic source digest. The model is metadata/contract, not an evidence verifier.

## 3. Duplicate neutral graph type inside the metadata branch

The metadata branch also changes:
- language-core/src/main/kotlin/dev/aurakai/language/ast/RuneCompositionGraph.kt
- blob 1626879b0bd90a14e4e634cc53792d12df7ae638

This version of RuneCompositionGraph is itself a neutral structural projection with only raw text, UTF-16 spans, structural node kinds and ordered edges. It excludes rune identity, lexical claims, unresolved status, geometry, semantic interpretation and provenance.

This creates a type-name collision with current main:
- current main RuneCompositionGraph is recognition-bearing and retains rune identity, exact surface identity and epistemic status;
- metadata branch RuneCompositionGraph is neutral and strips those fields;
- the same metadata branch also adds StructuralCompositionGraph with nearly the same neutral structure.

The branch therefore carries two near-duplicate neutral graph types while changing the meaning of the existing RuneCompositionGraph name. Do not merge this file wholesale or replace the current main graph.

Preferred preservation:
1. Keep current main RuneCompositionGraph as the recognition-bearing representation.
2. Keep StructuralCompositionGraph as the neutral projection candidate.
3. Keep RuneCompositionClassification as a separate metadata dimension.
4. Do not add the metadata branch's neutral RuneCompositionGraph under the existing name.
5. Compare the two neutral graph builders for any distinct invariants before deciding whether one is redundant.

## 4. Collection immutability and ownership candidate

Branch fix/unicode-codepoint-unit-invariants-2026-12-12:
- head from live branch census;
- 21 commits ahead / 839 behind main;
- source and test deltas include GeometricProtocol, NineRunes, UnicodeSequenceSnapshot, RuneAst, and collection ownership tests.

The most distinct current-main gap is in GeometricProtocol:
- current main blob df99dddb6d9503880cc0e2dc77a817c700888845;
- candidate branch blob 0570d03087cb17efc7b1adf20a17d44d96c04189.

Current main does not consistently defensively copy:
- 5×5 lattice point set;
- PlacedStroke.pointsCovered;
- ConstraintValidationResult.violatedConstraints and diagnosticMessages;
- LatticeGlyph.strokes and canonicalStrokes;
- canonicalNineRuneGlyphs map.

The candidate branch introduces immutable list/set/map snapshot helpers using defensive copies and unmodifiable wrappers, including nested values.

Candidate test:
- GeometryRuneCollectionImmutabilityTest.kt blob f85114741e75efad6a4061a38e5ce660b2201f9e

It tests:
- attempted mutation of the 25-point lattice atlas;
- mutation of covered-point sets;
- constructor-input mutation after creating constraint results;
- data-class copy arguments mutated after copying;
- LatticeGlyph stroke and canonical-stroke ownership;
- canonical rune glyph map and nested glyph collections;
- atomic constituent order;
- tokenizer result immutability;
- cipher artifact unresolved-portion and registry ownership.

Current main NineRunes and RuneAst already contain several defensive-copy improvements from this lineage:
- CipherArtifactRecord unresolved portions are copied;
- ProgramNode and CompoundRuneNode own unmodifiable list snapshots;
- AstCompositionResult, GeometryProjectionResult and AstPipelineResult own list/map snapshots.

Do not reapply the older RuneAst file wholesale. The current main AST source is newer and retains the Unicode source snapshot binding. The remaining high-value delta is GeometricProtocol collection ownership, explicit wrapping of the NineRunesAtlasRegistry list, and the associated mutation tests.

The candidate UnicodeSequenceSnapshot.kt blob cd87eabe87485a22a0bfeb666ae4e14c9be28af9 is an older duplicate scanner. Current main already uses UnicodeSourceSnapshot as the single scanner and UnicodeSequenceSnapshot as a compatibility facade. Do not restore the old scanner implementation.

## 5. Other language ownership branches are related snapshots

The following branches share identical GeometricProtocol / NineRunes / RuneAst source blobs with one another:
- language/ast-defensive-ownership-2026-12-20;
- language/ast-composition-projection-boundary-2026-12-19;
- language/composition-operator-operand-edges-2026-12-20.

The language/ordered-composition-graph-2026-12-18 branch shares the same geometry and NineRunes blobs but carries an older RuneAst snapshot. These are not independent implementations. Their code is older than current main in the AST/source-binding layer.

The feat/rune-exact-symbol-identity-2026-12-14 branch shares the candidate immutable GeometricProtocol blob but carries a separate NineRunes blob. Current main already preserves exact rune identity and script distinction. Review individual collection/identity deltas, not the whole source file.

## 6. Candidate dispositions

| Candidate | Status | Disposition |
|---|---|---|
| StructuralCompositionGraph | Implementation + tests on branch; absent from main | High-value complementary projection candidate |
| Empty-span and low-surrogate tests | Tests on branch | Candidate test additions; no execution in this pass |
| RuneCompositionClassification | Model + tests on branch | Preserve as separate metadata dimension; source-citation binding remains open |
| Neutral RuneCompositionGraph variant | Alternative structural implementation | Do not replace current main graph; duplicate with StructuralCompositionGraph |
| Geometric collection snapshots | Source + tests on branch; main has mutable collection exposure | High-priority defensive ownership candidate |
| Older RuneAst / UnicodeSequenceSnapshot variants | Historical source snapshots | Do not wholesale replace current main |

## 7. Next work

1. Review exact collection mutation paths in GeometricProtocol and adapt only the ownership fixes to current main's source.
2. Review all RuneCompositionGraph tests and exact-surface invariants against StructuralCompositionGraph.
3. Decide whether classification citations require explicit subject/digest binding.
4. Keep the neutral structural graph, recognition-bearing graph, and classification record as separate representations.
5. Continue remaining validator branch family review and the last unresolved host/platform candidates.

## 8. Evidence limits

Static GitHub source, test, branch and tree inspection only. No builds or tests were executed. No source or branch was modified. All branch test results remain unverified in this pass. This checkpoint is documentation-only. HOLD / UNSEALED; authority effect NONE.

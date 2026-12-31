# Leviathan Branch Recovery — Pass 26: RR-001 Historical Import and Provenance Verification

**Date:** 2026-12-30  
**Repository:** auraframefx-jpg/AURAMFRAME-Leviathan-  
**Current main at comparison:** 5c4f1d0af25c5662ee39bb20103e904b691391b0  
**Candidate branch:** feat/language-unicode-source-snapshot-001  
**Candidate head:** bae120fa68c54987a11927692e48bf2bb713b604  
**Comparison:** 14 commits ahead / 908 behind main  
**Related PR:** #37, closed and merged into a feature branch, not main  
**Disposition:** HISTORICAL SOURCE CAPTURE / VALIDATION GAP / HOLD / UNSEALED  
**Authority effect:** NONE · **Source edits:** NONE · **Build/test execution:** NONE

## 1. Scope and current-main status

The branch adds a read-only historical import and reconciliation pipeline under language-core:
- RR001HistoricalImporter;
- RegistryReconciliation;
- a compressed JSONL test resource;
- test-only evidence ledger writer;
- historical import manifest and source index;
- import/reconciliation tests;
- a Language Core Conformance workflow.

These files are not present on current main. UnicodeSourceSnapshot itself is already present on main; the unique delta is the RR-001 historical import/reconciliation layer and its fixtures/docs.

The candidate branch is divergent and should not be merged wholesale.

## 2. Source files and exact blobs

| Artifact | Path | Blob |
|---|---|---|
| Importer | language-core/src/main/kotlin/dev/aurakai/language/reconciliation/rr001/RR001HistoricalImporter.kt | d0e21313e438efb2f692d647dc12c01d7f5ca2cc |
| Reconciler | language-core/src/main/kotlin/dev/aurakai/language/reconciliation/rr001/RegistryReconciliation.kt | 113cb9ceb4baf9d760ecfbec2ea9b917062474f3 |
| Import test | language-core/src/test/kotlin/dev/aurakai/language/reconciliation/rr001/RR001HistoricalImportTest.kt | d73a62d873999363f88b4c7cb7a778170038e706 |
| Reconciliation test | language-core/src/test/kotlin/dev/aurakai/language/reconciliation/rr001/RegistryReconciliationTest.kt | 7b976bf7dd03dbb1411ebc4f9789604fd6fc35bf |
| Test-only ledger writer | language-core/src/test/kotlin/dev/aurakai/language/reconciliation/rr001/RR001EvidenceLedgerWriter.kt | present in test source only |
| Historical manifest | docs/language/RR-001-historical-import-manifest.json | d3732c7330a749b92a0baef0344fdd5599156388 |
| Source index | docs/language/RR-001-source-index.md | e2e9584bb0235b6c64a14ab0325dd0400b97ca76 |
| Import report | docs/language/RR-001-historical-import.md | 86b3460d2e4e73a41209ae46dda3046897cfc4c4 |
| CI workflow | .github/workflows/language-core-conformance.yml | 404dddd21892f67a2a1d8a7c63fd63abffaf1eab |

The binary resource is:
language-core/src/test/resources/rr001/historical-occurrences.jsonl.gz

Its manifest-declared compressed SHA-256 is ea504b534e9b59b0ca2f57b2c72ee936fab8d6e369b57894758df083263c4a29; the uncompressed JSONL SHA-256 is a18bd58b92d1f77ec742a11524c999824ad67c308d025abb2493fc2f01b893b2.

## 3. Captured data scope

The importer test reports 765 occurrences across nine independent sets:
- five historical snapshots: 122, 123, 124, 125 and 127 rows;
- appendix: 114 rows;
- Part XV: 10 rows;
- grammar conflicts: 3 rows;
- correction proposals: 17 rows.

The five snapshots remain independent; repeated IDs across snapshots are not deduplicated. The 17 correction proposals retain UNSPECIFIED_PENDING_REVIEW and no alternative is selected.

The imported occurrence envelope retains:
- kind;
- set/snapshot ID;
- claimed 1-based source line;
- ordinal within the set;
- record/proposal ID;
- exact raw source row string;
- captured source fields.

The importer keeps the raw captured obs field separate from observed literal identity. The lit field supplies observed identity; seq supplies recorded Unicode notation. This is a strong preservation rule.

The reconciliation output reports 499 discrepancies:
- 118 GLYPH_TO_CODEPOINT_MISMATCH;
- 180 DUPLICATE_CODEPOINT_CLAIM;
- 172 DUPLICATE_LITERAL_CLAIM;
- 12 UNRESOLVED_OPERATOR_OR_GLYPH;
- 17 UNRESOLVED_PROPOSAL_PENDING.

These are preserved source findings, not repaired or resolved by the importer.

## 4. Critical provenance integrity gap

The importer hardcodes:
- artifact ID RR-SRC-HIST-001;
- display name Pasted text.txt;
- source revision SHA-256 b8f116bd8d5249bc38563125b257f525bb4e308f0a762875338e1b51fd14591c.

It assigns this source reference to every imported occurrence but never hashes or verifies the supplied InputStream against:
- the original artifact SHA-256;
- the compressed fixture SHA-256;
- the uncompressed JSONL SHA-256.

The workflow step “Inspect historical capture field schema” runs gzip + jq to report occurrence kinds, counts, field keys and field types. It does not compare the resource bytes to the manifest hashes. The evidence manifest step hashes Gradle logs, JUnit XML and generated build evidence, not the input fixture.

Therefore:
- the source revision field is a hardcoded claim;
- the compressed/uncompressed fixture hashes are documented but not enforced;
- a modified or substituted fixture could still be labeled with the original artifact revision;
- the original 284,354-byte Pasted text.txt source artifact is not included in this branch, so its SHA cannot be independently rechecked from this branch alone.

The source index identifies two distinct uploaded artifacts sharing the display name Pasted text.txt:
- RR-SRC-HIST-001, SHA-256 b8f116bd..., 284,354 bytes / 8,398 logical lines;
- RR-SRC-SPEC-001, SHA-256 5a65faf..., 10,470 bytes / 177 lines.

Their shared display name must not collapse their identity. The importer only imports RR-SRC-HIST-001; it does not import RR-SRC-SPEC-001 or reconcile its separate 132-rune system-composition count.

## 5. Provenance completeness is not provenance authenticity

RegistryReconciliation computes provenance gaps by checking whether artifactId, artifactName, revision and sourceLocator are nonblank.

The manifest reports 765/765 provenance complete and zero provenance gaps. That is a valid report of field presence under the current validator contract. It does not mean:
- source artifact bytes were hashed;
- the revision matches the input bytes;
- source locators were independently checked;
- the source artifact's authorship or authenticity was established.

Keep two separate measurements:
1. PROVENANCE_FIELD_COMPLETENESS — required fields are populated.
2. PROVENANCE_INTEGRITY_VERIFICATION — artifact bytes and locator mapping are checked against a trusted manifest/source.

The first is implemented. The second is not established by this branch.

## 6. Importer parser and locator defects

### 6.1 Duplicate JSON keys silently overwrite

JsonValueParser.parseObject stores fields using result[key] = parseValue() without checking whether key already exists. Duplicate JSON keys silently replace earlier values. This contradicts the preservation goal and can conceal conflicting captured fields.

Required correction: reject duplicate object keys before inserting the value; add a regression fixture with repeated envelope and captured-field keys.

### 6.2 Integer narrowing can wrap

requiredInt casts a parsed Number to Int using toInt(). parseNumber returns Long. A value such as 4294967297 narrows to Int 1 and can pass the positive sourceLine/ordinal checks.

Required correction: use exact range-checked integer conversion; reject values outside Int range and any non-integer syntax.

### 6.3 Source line locator is not checked against physical JSONL line

The importer increments lineNumber for each JSONL line but does not compare the envelope's claimed sourceLine to lineNumber or validate the source index mapping. The line number is used only in error text. A row can claim a different source line and still be assigned a source locator from that claim.

Required correction: keep physical JSONL line separate from original artifact sourceLine; validate both against an explicit import manifest/locator table, or label sourceLine as an unverified source claim.

### 6.4 JSON parser is not fully strict

- parseNumber handles only optional minus and digits; it does not implement the full JSON number grammar.
- skipWhitespace uses general Unicode isWhitespace rather than the JSON whitespace set.
- duplicate keys are not rejected.
- InputStreamReader uses default UTF-8 decoder replacement behavior; malformed input bytes are not surfaced as strict decode errors.

The importer should either use a strict JSON parser with duplicate-key detection and strict UTF-8 decoding, or harden the custom parser and test its exact behavior.

## 7. Reconciliation model strengths and limits

Strengths:
- preserves exact raw source rows and captured field names;
- separates recorded Unicode notation from observed literal identity;
- uses UnicodeSourceSnapshot to retain supplementary scalars and malformed UTF-16;
- keeps status/category as source strings;
- defensively copies maps and lists at model boundaries;
- reports duplicate occurrence IDs and record IDs;
- distinguishes duplicate exact recorded codepoint sequence from duplicate literal claim;
- preserves unresolved proposals;
- emits AuthorityEffect.NONE;
- does not mutate or repair source rows.

Limits:
- countClaims is always empty in the importer; no declared count claims are reconciled by this import.
- the source index explicitly defers cross-snapshot lineage-gap evaluation and aggregate count reconciliation;
- no full multi-snapshot coverage proof distinguishes absent-from-snapshot from never-supplied;
- provenance completeness checks only field presence;
- no source byte digest or source locator authenticity check exists;
- no production evidence-ledger writer exists; RR001EvidenceLedgerWriter.kt is under src/test and writes build outputs only.

## 8. Historical CI and PR evidence

PR #37:
- title: [DRAFT] RR-001: historical source occurrence import;
- live state: CLOSED / MERGED;
- head branch: feat/rr001-historical-source-import-001;
- head at merge: 4474f7bcd63cc9ffe251589bf2289be45975a8bd;
- base branch: feat/language-registry-rr001-source-index-001;
- base SHA: b3545593d5a17cd0d9e55d3f48b8924e6af8ce7e;
- merged: 2026-12-17;
- it was merged into a feature branch, not main.

The branch feat/language-unicode-source-snapshot-001 currently points to bae120fa68c54987a11927692e48bf2bb713b604 and contains the same importer/reconciler blobs.

Verified historical workflow:
- Run 47687076382: https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/actions/runs/47687076382
- Workflow: Language Core Conformance
- Exact run head: 05ad6aac2680c6602a3cb77141e1568da7450d7f
- Status/conclusion: completed / success
- Job steps, including language-core tests and evidence upload: successful
- Manifest reports 39 tests, zero failures/errors/skips.

The run is a valid historical CI result for commit 05ad6aac. It is not a test run for PR merge head 4474f7b or current candidate branch head bae120f. Do not extend its verification status to later source heads without an exact-head run.

## 9. Transfer disposition

- Preserve the 765-row capture and nine independent sets as a valuable historical source intake.
- Preserve the 499 discrepancy findings without repair or promotion.
- Preserve the two Pasted text.txt artifact identities as distinct by SHA.
- Do not treat 765/765 provenance field completeness as authenticated provenance.
- Do not transfer importer as production-ready until source hash verification, duplicate-key rejection, exact integer validation, physical locator verification and strict decoding are addressed.
- Keep the evidence ledger writer in test tooling unless a separately reviewed production artifact-writing tool is designed.
- Add count claims and multi-snapshot lineage only from primary source evidence.
- Keep the RR-SRC-SPEC-001 132-count claim separate from the 127-row registry snapshot.

## 10. Next work

1. Design a verified source artifact wrapper that checks the original artifact SHA and compressed/uncompressed fixture hashes before import.
2. Reject duplicate JSON keys and out-of-range integers; add malformed parser tests.
3. Bind sourceLine claims to an explicit source-index locator table and separately record physical JSONL line numbers.
4. Distinguish provenance field completeness from byte-level provenance integrity.
5. Add tests for altered fixture bytes, duplicate keys, wrapped integer values, mismatched source lines and malformed UTF-8.
6. Reconcile the second source artifact RR-SRC-SPEC-001 separately; do not fold its 132-count into the historical registry row count.
7. Keep all RR-001 code and data on its candidate branch until reviewed; no source transfer in this pass.

## 11. Evidence limits

Static GitHub source, tree, PR, workflow, test and manifest inspection only. The historical workflow run was verified through GitHub metadata; no tests were executed locally. The original source artifact bytes were not present for independent rehash. No candidate source or branch was changed. Documentation-only checkpoint. HOLD / UNSEALED; authority effect NONE.

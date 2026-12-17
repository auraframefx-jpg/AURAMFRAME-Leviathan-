# RR-001 — Rune Registry Source Index

**Status:** DRAFT / NEEDS EVIDENCE  
**Authority effect:** NONE  
**Registry state:** HOLD / UNSEALED (DRAFT)  
**Scope:** Source occurrence indexing and read-only discrepancy reporting in `language-core`.

## 1. Source artifacts

The index distinguishes two uploaded text artifacts that share the display name `Pasted text.txt`. Their content hashes are different; they are not interchangeable.

| Artifact ID | Captured artifact | SHA-256 | Size | Use |
|---|---|---|---:|---|
| `RR-SRC-HIST-001` | Historical registry/reconciliation corpus | `b8f116bd8d5249bc38563125b257f525bb4e308f0a762875338e1b51fd14591c` | 284,354 bytes / 8,398 lines | Historical registry tables, detailed intake, Unicode audit, collision registers, correction proposals, later appendix |
| `RR-SRC-SPEC-001` | RR-001 contract and starter-ledger proposal | `5a65faf0060ec454218989db722a35fc782c0efdbb4ccfb641de353f7c99be57` | 10,470 bytes / 177 lines | Contract proposal and count claims including the separate 132-rune system count |

The artifact hashes identify the exact captured text versions. They do not authenticate authorship, Unicode correctness, or canonical status.

## 2. Historical snapshot index

The historical corpus contains five distinct tabular registry snapshots. Each is indexed independently. A later snapshot does not overwrite an earlier one.

| Snapshot ID | Source locator in RR-SRC-HIST-001 | Synthetic | Part XV | Grammar conflicts | Declared total |
|---|---:|---:|---:|---:|---:|
| `SNAP-122-SYN-109` | Lines 11–132 | 109 | 10 | 3 | 122 |
| `SNAP-123-SYN-110` | Lines 175–297 | 110 | 10 | 3 | 123 |
| `SNAP-124-SYN-111` | Lines 340–463 | 111 | 10 | 3 | 124 |
| `SNAP-125-SYN-112` | Lines 768–892 | 112 | 10 | 3 | 125 |
| `SNAP-127-SYN-114` | Lines 1866–1992 | 114 | 10 | 3 | 127 |

**Important correction to the submitted starter index:** the source corpus contains the 123-record snapshot through `SYN-RUNE-110`. It must not be omitted merely because the newer starter table listed 122, 124, 125, and 127.

The 125-record intake is explicitly described as 112 synthetic rows, 10 Part XV rows, and 3 grammar-conflict rows. Its captured source rows are at lines 768–892. The later 127-record table extends the synthetic range through `SYN-RUNE-114`; it is a separate snapshot.

## 3. Separate source sets and count claims

| Set ID | Source locator | Captured claim | Treatment |
|---|---|---|---|
| `APPX-A-SYN-114` | RR-SRC-HIST-001 lines 4698–4924 | Full 114-row synthetic ledger | Preserve without renumbering or deduplication |
| `APPX-PXV-010` | RR-SRC-HIST-001 lines 5655–5673 | 10 Part XV proposals | Preserve raw literals, sequences, and statuses |
| `APPX-CONF-GR-003` | RR-SRC-HIST-001 lines 5697–5701 | 3 grammar conflicts | Preserve conflicts as a separate set |
| `CORR-PENDING-017` | RR-SRC-HIST-001 lines 1604–1621 | 17 two-way correction proposals | All remain `UNSPECIFIED_PENDING_REVIEW`; no alternative is selected |
| `INTAKE-124-REF` | RR-SRC-HIST-001 line 722; corroborating snapshot at lines 340–463 | 124 submitted records | Preserve as a count claim and the separately indexed 124-row snapshot |
| `SYS-132-RUNES` | RR-SRC-SPEC-001 line 156 | 9 Core + 9 Directional/Workflow + 114 Synthetic = 132 | Keep distinct from the 127-record registry; it is a system-composition count, not a registry-row count |

The historical corpus also contains repeated copies of the 125- and 127-record summary tables. The source index chooses one explicit table occurrence per named snapshot above and retains the full source artifact by hash. Repeated copies are not treated as additional registry records.

## 4. Source-occurrence rules

1. An occurrence is identified by both `snapshotId` and `occurrenceId`; a stable `recordId` alone is not enough to identify a historical row.
2. `rawRecord` and captured field strings are preserved as received.
3. Recorded Unicode notation and observed literal identity are separate fields.
4. Status and category are raw source strings, not closed enums. New or unfamiliar status labels must survive import.
5. Incomplete provenance is represented as missing data and reported; it is never fabricated.
6. A missing row, a row absent from one snapshot, and a row never supplied are different claims. The current corpus does not justify inferring the third from the first two.
7. The three collision classes remain distinct: literal/code-point mismatch, code-point reuse, and literal reuse.
8. Correction proposals remain separate from source records and never mutate them.
9. Every model output has `authorityEffect = NONE`.

## 5. RR-001 contract corrections

The uploaded Kotlin sketch is a useful starting point, with these corrections applied in the implementation:

- `RegistryStatus` is not a closed enum. The raw source status is retained as `String`, including `SYNTHETIC_DRAFT`, `PROPOSAL / UNVERIFIED`, and future labels.
- `SourceArtifactRef` fields are nullable so incomplete provenance can be represented and reported honestly.
- `missingRecordFlag` and `neverSuppliedFlag` are not properties of a source row. Absence claims require their own coverage evidence and are not inferred by the validator.
- The report has no promotion counter or promotion operation.
- Collections crossing the snapshot boundary are defensively copied and exposed through unmodifiable wrappers.
- The validator compares exact recorded sequences with exact observed scalar sequences only when the recorded notation is unambiguously parsed. Multi-alternative notation is retained without forcing a false comparison.
- Duplicate code-point claims compare exact sequences, not every scalar contained in a multi-codepoint sequence. Duplicate literal claims are reported independently.

## 6. Validator coverage in this first implementation

Implemented checks:
- raw status preservation;
- recorded-versus-observed identity mismatch;
- duplicate record and occurrence IDs;
- exact-sequence code-point reuse;
- exact captured-literal reuse;
- malformed UTF-16 / invalid notation findings;
- unresolved and unverified source statuses;
- pending correction proposals;
- declared count versus indexed occurrence count;
- provenance completeness for record and proposal occurrences;
- defensive copying and `authorityEffect = NONE`.

Deferred until a multi-snapshot index is supplied:
- cross-snapshot lineage-gap evaluation;
- aggregate count reconciliation across all snapshot manifests;
- coverage assertions distinguishing absent-from-snapshot from never-supplied;
- importing every historical occurrence and all appendix records into a checked-in data resource.

These are deferred rather than guessed. The current implementation is a validator contract and conformance slice, not a claim that the complete registry corpus has already been imported.

## 7. Boundary

This package belongs to `language-core`. It must remain independent of `kernel-core`, Android, Firebase, Room, network clients, model SDKs, and runtime authority/admission APIs. It performs no execution, admission, verification receipt minting, state mutation, canonical promotion, or source repair.

**Disposition:** RR-001 implementation slice is DRAFT / NEEDS EVIDENCE until exact-head CI and source-index import reconciliation complete.

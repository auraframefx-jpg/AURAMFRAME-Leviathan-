# RR-001 — Historical Source Import (PR #37)

**Disposition:** DRAFT / VALIDATED — NON-AUTHORITATIVE  
**Authority effect:** NONE  
**Base:** PR #36 head `b3545593d5a17cd0d9e55d3f48b8924e6af8ce7e`  
**Branch:** `feat/rr001-historical-source-import-001`

## Scope of this staged source capture

This change captures 765 source-row occurrences from the historical registry artifact as a gzip-compressed JSONL test resource. Each occurrence retains its exact raw row, source artifact identity, source line locator, set identity, ordinal, and captured source fields. The five snapshots remain independent; repeated IDs across snapshots are not deduplicated.

The imported sets are:

| Set | Rows |
|---|---:|
| SNAP-122-SYN-109 | 122 |
| SNAP-123-SYN-110 | 123 |
| SNAP-124-SYN-111 | 124 |
| SNAP-125-SYN-112 | 125 |
| SNAP-127-SYN-114 | 127 |
| APPX-A-SYN-114 | 114 |
| APPX-PXV-010 | 10 |
| APPX-CONF-GR-003 | 3 |
| CORR-PENDING-017 | 17 |
| **Total occurrences** | **765** |

Correction proposal rows retain their recorded `UNSPECIFIED_PENDING_REVIEW` choice. The Part XV and grammar-conflict Markdown cells are captured as represented in the source; Markdown escapes are not silently decoded. The exact raw source row remains available to audit any extracted field.

## Source artifact count reconciliation

Historical artifact:

- SHA-256: `b8f116bd8d5249bc38563125b257f525bb4e308f0a762875338e1b51fd14591c`
- Byte length: `284354`
- LF newline delimiters: `8397`
- Logical lines from `splitlines()`: `8398`
- Final LF: absent

The difference is a terminal-newline accounting distinction, not a source edit. `wc -l` counts newline delimiters and therefore reports 8,397; the final unterminated text segment is a logical line, producing 8,398 logical lines. The underlying artifact is not modified. The earlier 8,398 documentation value is retained as the logical-line count, and 8,397 is recorded as the delimiter count.

## Dataset format

Resource: `language-core/src/test/resources/rr001/historical-occurrences.jsonl.gz`

The uncompressed payload is UTF-8 JSON Lines. Compact record keys are documented in `RR-001-historical-import-manifest.json`:

- `k`: occurrence kind
- `s`: independent set/snapshot ID
- `l`: 1-based source line
- `o`: ordinal within the set
- `i`: record/proposal ID
- `r`: exact raw source row
- `f`: captured fields

The resource is source evidence, not a canonical registry. Captured `auth` fields remain `NONE`; no authority is inferred from source text.

## Import execution and validation — non-authoritative

The read-only Kotlin importer and the existing `DefaultRegistryValidator` have now executed over all **765 captured occurrences** in **nine independent sets**. The import preserves the compact envelope locators, exact raw rows, and exact captured field names and values.

Field mapping is deliberately conservative:

- `lit` supplies the observed literal identity; `seq` supplies recorded Unicode notation.
- `obs` remains a separately retained captured field. It is not used to construct either identity.
- The validator recognizes `lit` while retaining the original key; no source field is renamed.
- Supplementary Unicode and malformed UTF-16 handling are covered by a dedicated regression test.
- All 17 proposals remain `UNSPECIFIED_PENDING_REVIEW`; no alternative is selected.

### CI verification

- Workflow run: [#47687076382](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/actions/runs/47687076382)
- Commit: `05ad6aac2680c6602a3cb77141e1568da7450d7f`
- JDK 21; Gradle 8.8
- Command: `./gradlew :language-core:test --no-daemon --stacktrace --console=plain`
- Exit code: `0`; `BUILD SUCCESSFUL`
- JUnit: **39 passed, 0 failed, 0 errors, 0 skipped**
- RR-001 import tests: **8 passed**
- Evidence artifact: `language-core-evidence-47687076382-1` (artifact ID `16003118402`)
- Artifact ZIP SHA-256: `47424f23f4a55fc07482e35838cad021264560c25f43fc2f34ebf4d62efb0697`
- Evidence index SHA-256: `90a67c64b1d59a6192fbd937a3b964f2be6ca30253471ccf2665a5aa5e2ee890`

### Per-set validator output

| Set | Records | Proposals | Discrepancies | Provenance complete |
|---|---:|---:|---:|---:|
| SNAP-122-SYN-109 | 122 | 0 | 77 | 122 / 122 |
| SNAP-123-SYN-110 | 123 | 0 | 78 | 123 / 123 |
| SNAP-124-SYN-111 | 124 | 0 | 79 | 124 / 124 |
| SNAP-125-SYN-112 | 125 | 0 | 79 | 125 / 125 |
| SNAP-127-SYN-114 | 127 | 0 | 79 | 127 / 127 |
| APPX-A-SYN-114 | 114 | 0 | 76 | 114 / 114 |
| APPX-PXV-010 | 10 | 0 | 12 | 10 / 10 |
| APPX-CONF-GR-003 | 3 | 0 | 2 | 3 / 3 |
| CORR-PENDING-017 | 0 | 17 | 17 | 17 / 17 |
| **Total** | **748** | **17** | **499** | **765 / 765** |

The 499 findings are preserved source discrepancies, not importer failures and not silently resolved:

| Finding kind | Count |
|---|---:|
| `GLYPH_TO_CODEPOINT_MISMATCH` | 118 |
| `DUPLICATE_CODEPOINT_CLAIM` | 180 |
| `DUPLICATE_LITERAL_CLAIM` | 172 |
| `UNRESOLVED_OPERATOR_OR_GLYPH` | 12 |
| `UNRESOLVED_PROPOSAL_PENDING` | 17 |

The provenance report records **zero provenance gaps**. Each discrepancy ledger and provenance report is SHA-256 hashed; the per-set hashes are recorded in the machine-readable evidence index and the validation section of the manifest. The CI artifact includes the reports, evidence index, JUnit XML, Gradle log, and aggregate SHA-256 list.

**Interpretation boundary:** this validates the historical import pipeline and its non-authoritative reports. It does not validate the source claims as canonical truth, resolve any discrepancy, repair Unicode, select proposals, or grant authority. PR #37 remains a draft.

## Constitutional holds

- `authority_effect: NONE`
- `HOLD-05 P0` unchanged
- `PR #6 — GATE-02` unchanged
- `Stage 3 — UNSEALED / HOLD` unchanged
- No kernel admission/receipt/nonce types, source repair, proposal selection, or canonical promotion
- PR #35 and PR #36 remain open drafts; PR #37 is stacked on PR #36, not `main`

The machine-readable manifest is the count/hash/locator authority for this staged capture.
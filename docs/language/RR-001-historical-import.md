# RR-001 — Historical Source Import (PR #37)

**Disposition:** DRAFT / NEEDS EVIDENCE  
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

## Validation state — intentionally not promoted

This staged capture does **not** claim that the Kotlin importer has executed, that `DefaultRegistryValidator` has processed the 765 occurrences, or that discrepancy/provenance ledgers have been generated. Those outputs remain pending. PR #37 stays **NEEDS EVIDENCE** until:

1. A dependency-free importer maps these records into the existing RR-001 occurrence/proposal contracts without normalization.
2. The existing RR-001 validator runs across each independent set.
3. Machine-readable discrepancy and provenance-completeness ledgers are emitted.
4. The exact test command, exit code, and test counts are recorded from a real run.

## Constitutional holds

- `authority_effect: NONE`
- `HOLD-05 P0` unchanged
- `PR #6 — GATE-02` unchanged
- `Stage 3 — UNSEALED / HOLD` unchanged
- No kernel admission/receipt/nonce types, source repair, proposal selection, or canonical promotion
- PR #35 and PR #36 remain open drafts; PR #37 is stacked on PR #36, not `main`

The machine-readable manifest is the count/hash/locator authority for this staged capture.
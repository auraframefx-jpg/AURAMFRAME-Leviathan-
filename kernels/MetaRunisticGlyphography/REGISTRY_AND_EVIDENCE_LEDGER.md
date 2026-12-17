# Rune Registry and Evidence Ledger

**Registry:** Rune Operator Registry v0.1  
**Registry state:** HOLD  
**Seal state:** UNSEALED  
**Document status:** DRAFT  
**Authority effect:** NONE

## 1. Registry inventory

The source corpus records 127 entries:

| Segment | Range | Count | Recorded state |
|---|---|---:|---|
| Synthetic records | SYN-RUNE-001 through SYN-RUNE-114 | 114 | SYNTHETIC_DRAFT |
| Part XV proposals / unresolved operators | OP-PXV-01 through OP-PXV-10 | 10 | PROPOSAL / unresolved as individually recorded |
| Grammar conflicts | CONF-GR-01 through CONF-GR-03 | 3 | CONFLICT |
| **Total** | | **127** | **HOLD / UNSEALED** |

This is a count of records, not unique symbols. A literal may occur in multiple records; a code point may occur in multiple records; a literal may conflict with its recorded code point. These conditions must remain visible. Preserve the original 114-row ledger without renumbering or deduplication.

### Record schema

At minimum, preserve:
- `operator_id`
- `literal` — exact captured inscription
- `unicode_sequence` — recorded code-point sequence
- `registry`
- `status`
- `authority_effect`

Retain additional per-record fields where present. Do not correct source fields during import.

## 2. Constitutional and registry guardrails

Every registry record carries `authority_effect: NONE`. No entry grants:
- Execution authority.
- Admission authority.
- Verification authority.
- Receipt-minting authority.
- Nonce issuance.
- State-mutation authority.

Governing distinctions:

```text
DATA ≠ AUTHORITY
DISCOVERY ≠ ADMISSION
VERIFICATION ≠ EXECUTION
```

The source-defined fracture/refusal rules include:
- **SF-01 — Semantic Invention Refusal:** do not fill unresolved arity, types, evaluation rules, or postconditions by invention.
- **SF-02 — Authority Escalation Refusal:** do not infer or mutate authority away from NONE.
- **SF-03 — Status & Registry Boundary Refusal:** do not promote synthetic/proposal/conflict records or cross namespace boundaries without explicit governance authorization.
- **SF-04 — Encoding & Normalization Drift Check:** preserve exact code point and UTF-8 sequence; do not normalize or case-fold into another identity.
- **NA-01 — Non-Aliasing & Homoglyph Isolation:** distinct code points, sequences, lookalikes, and namespaces remain distinct.

## 3. Pass 4 — individual record inspection

**Disposition:** HOLD / UNSEALED · inspection only  
**Scope:** evidence capture; no classification, promotion, or new family creation.

| Record | Literal | Unicode | Source-recovered role/status | Visual resonance (not project meaning) | Evidence status |
|---|---|---|---|---|---|
| SYN-RUNE-004 | ⛓ | U+26D3 | “Provenance Lineage Trace Token”; draft marker for tracking provenance links. Explicit warning: provenance is not proof, verification, or authority. | Chain / linkage | Specific recovered role |
| SYN-RUNE-036 | ⚕ | U+2695 | Designation “MEDICAL SYMBOL” in v1.20 update. That passage says no semantics or runtime behavior were invented for 034–036; a complete individual field record was not present in the inspected passage. | Medical / healing association | Designation recovered; semantics unresolved |
| SYN-RUNE-038 | ♻ | U+267B | Non-authoritative draft annotation slot. Exact code point and UTF-8 E2 99 BB preserved; synthetic namespace; SYNTHETIC_DRAFT; arity, input/output types, and postconditions unresolved; parameters NONE; authority_effect NONE. | Recycling / renewal association | Individual record recovered; semantics unassigned |
| SYN-RUNE-022 | ⛤ | U+26E4 | Pentagram designation in inspected source context; semantics unresolved. | Pentagram form | Visual/form only |
| SYN-RUNE-023 | ⛥ | U+26E5 | Right-handed interlaced pentagram designation in inspected source context; semantics unresolved. | Interlaced pentagram form | Visual/form only |
| SYN-RUNE-039 | ⚡ | U+26A1 | High-voltage/lightning designation noted in the inspection summary; no native project meaning established in the reviewed material. | Lightning / disruptive-energy association | Visual only; record context requires further source recovery |

### 3.1 SYN-RUNE-004

The inspected individual record names this a “Provenance Lineage Trace Token” and describes a draft visual marker for tracking provenance links. It warns against treating provenance as proof, verification, or authority.

This is a specific recovered role. It must not be reclassified as a Chaos or Healing rune merely because a chain can be associated with connection.

### 3.2 SYN-RUNE-036 — ⚕

The v1.20 registry update lists `SYN-RUNE-036 — ⚕ U+2695 — MEDICAL SYMBOL`. The same source passage states that no semantics or runtime behavior were invented for entries 034–036.

The medical visual identity is recovered; a native Healing definition, formal Healing series, operational behavior, arity, or architectural binding has not been established in the inspected passage.

### 3.3 SYN-RUNE-038 — ♻

The individual record is titled “Non-Authoritative Draft Annotation Slot.” It preserves:
- Literal: `♻`
- Unicode: `U+267B` — BLACK UNIVERSAL RECYCLING SYMBOL
- UTF-8: `E2 99 BB`
- Registry: `SYNTHETIC`, isolated from REG-02 and REG-04
- Status: `SYNTHETIC_DRAFT`
- Arity: `UNRESOLVED`
- Input/output types: `UNRESOLVED`
- Parameters: `NONE`
- Postconditions: `UNRESOLVED`
- Authority effect: `NONE`

Its visual association with recycling or renewal is not a source-assigned project meaning.

## 4. Inspection protocol (adopted)

For every remaining record, preserve these separate fields:

1. **Literal identity:** exact glyph and Unicode sequence.
2. **Source meaning:** only what the individual record states.
3. **Visual resonance:** external associations, explicitly marked as such.
4. **Architectural resonance:** possible relationships to Nine Runes, Elemental vocabulary, Kinetoglyphics, TEMPUS, CONCENTRATIO, and VOLUMA—never fixed by resemblance alone.
5. **Evidence status:** recovered, observed, inferred/candidate, unresolved, or conflicting.

No classifications, promotions, new rune families, or authority changes are authorized by this inspection.

## 5. Chaos and Healing — unresolved research questions

The current source review has not established:
- A native Chaos Rune or Healing Rune.
- A formal Chaos or Healing series.
- Any SYN-RUNE officially classified under either resonance.

The following remain visual or conceptual watchlist items only:
- `⚕` — medical visual association.
- `♻` — recycling / renewal visual association.
- `aЯG` and `aЯa` — existing Nine Runes source glosses remain unchanged; no Chaos/Healing classification is established by those glosses.
- Other candidates must be inspected individually before any relationship is proposed.

Do not treat the proposed disruption → reorganization → restoration → stabilization cycle as a recovered rule. It remains a hypothesis unless a source establishes it.

## 6. Provenance locators for inspected source passages

The following locators refer to the preserved Library source `05_LANGUAGE_CORPUS_FULL.txt` and are included to support trace-back; the repository document is a summary, not a replacement for the full source:
- SYN-RUNE-004 individual record: lines 1099–1120.
- SYN-RUNE-022 / SYN-RUNE-023 context: lines 2407–2430.
- SYN-RUNE-036 v1.20 update: lines 3687–3710.
- SYN-RUNE-038 individual record: lines 3819–3850.

The SYN-RUNE-039 designation still requires its own exact source passage to be recovered and attached.

## 7. Current disposition and next inspection order

1. Complete source-context recovery for SYN-RUNE-036 and SYN-RUNE-038; preserve missing fields as unresolved.
2. Continue through the remaining resonance watchlist.
3. Inspect the broader inventory sequentially.
4. Only after record-level inspection, compare original glyph sheets and visual sources.
5. Keep historical research (including *liðrúnar* and *bjargrúnar*) separate from native project classification.

**Standing rule:** Nothing becomes canonical merely because the association makes sense.

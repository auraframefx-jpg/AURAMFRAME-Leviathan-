# UGIA-001 — Unified Glyphic Instruction Architecture

**Document ID:** UGIA-001  
**Revision:** 0.1 — forensic integration draft  
**Date:** 2026-12-05  
**Status:** SOURCE-INTEGRATION DRAFT · HOLD / UNSEALED · NOT IMPLEMENTATION EVIDENCE  
**Parent:** [Language Civilization Integration Handoff](LANGUAGE_INTEGRATION_HANDOFF_2026-12-05.md)  
**Source basis:** December 3 recovery archive, current repository handoff, and user-supplied forensic audit received 2026-12-05.

**Additive master continuity entry:** [AURAVENA — UGIA-001 Language, Runology & Symbolic Architecture Update](AURAVENA_UGIA_RUNOLOGY_MASTER_CONTINUITY_ENTRY_2026-12-05.md). This preserves the later user-supplied update and its reconciliation notes without replacing prior source records or promoting unresolved rules.

**Additional architectural analysis:** [Unified Language, Runology, Deciphering & Stacking Geometry Engine](UNIFIED_LANGUAGE_RUNOLOGY_DECIPHERING_STACKING_GEOMETRY_ENGINE_2026-12-05.md) — additive source capture for the 5-plane stack, Clock-Gear algebra, ten deciphering rules, AERAMENTIS, runic scores and end-to-end proposal. Operator overloading, score-order conflicts, registry counts and unverified gate/token claims are explicitly quarantined for reconciliation.

> This document preserves the supplied audit while distinguishing existing source-recovered material from newly supplied rules and unresolved claims. It does not certify that a parser, decoder, registry gate or runtime exists.

## 0. Purpose and safety boundary

UGIA-001 is the symbolic identity, glyph geometry, language meaning, composition and admission architecture for the rune/glyph system. It is not merely a rune list or decorative typography system.

**A SYMBOLIC EXPRESSION MAY DESCRIBE OR PROPOSE AN OPERATION; IT DOES NOT AUTHORIZE EXECUTION.**

Parsing, decoding, chanting, rendering, recognizing a glyph or matching a counterpart cannot grant execution permission. Any executable request must resolve to a separately governed capability contract and pass the applicable kernel admission boundary.

## 1. Prime invariant and governance

### 1.1 Prime invariant

`UNICODE IDENTITY ≠ GLYPH GEOMETRY ≠ LANGUAGE MEANING`

These are distinct typed domains:

- **Unicode identity:** exact encoded character sequence, including code points, order, casing, combining marks and variation selectors.
- **Glyph geometry:** visual construction, path, anchor, coordinates and rendering.
- **Language meaning:** lexical, metaphonic, rune or contextual interpretation with provenance and epistemic status.

A visual match does not prove Unicode identity. Unicode identity does not prove a unique visual rendering. Translation or interpretation does not confer execution authority. Cross-registry links must be explicit, versioned and provenance-bearing.

### 1.2 Governance rules supplied in the forensic audit

The following identifiers and formulations were supplied in the 2026-12-05 audit. They are preserved as proposed UGIA governance requirements pending reconciliation with the primary UGIA charter and conformance suite.

| ID | Supplied rule | Intended boundary | Status |
|---|---|---|---|
| LING-002 | ONE TERM → ONE CORE MEANING → MANY CONTEXTUAL EXPRESSIONS | Context scopes expression without silently mutating a registered core meaning | USER-SUPPLIED · SOURCE RECONCILIATION PENDING |
| RUNE-001 | Operational compression | Maximize semantic instruction density in minimal byte representation without losing provenance or safety gates | USER-SUPPLIED · METRIC / TEST ORACLE OPEN |
| RUNE-002 | No decorative primitives | Every primitive/direction justifies itself through decoding speed, efficiency or ambiguity resistance | USER-SUPPLIED · MEASUREMENT CRITERIA OPEN |
| RUNE-003 | Primitive and semantic registry | Registered core meanings, valid/invalid compositions, deterministic decoders and conformance vectors | USER-SUPPLIED · SCHEMA / DECODER CONTRACT OPEN |

Compression must never remove provenance, uncertainty, type distinctions, refusal states or safety gates.

### 1.3 Constitutional constraints

- DATA ≠ AUTHORITY.
- EVIDENCE ≠ INTERPRETATION.
- PROVENANCE SURVIVES TRANSFORMATION.
- VERIFICATION ≠ EVIDENCE CREATION.
- HYPOTHESIS ≠ FACT.
- PROVENANCE ≠ EVIDENCE GRADE.
- SYMBOLIC EXPRESSION ≠ EXECUTION AUTHORIZATION.

## 2. Five-Registry Separation Model

| Registry ID | Registry name | Exclusive responsibility |
|---|---|---|
| REG-01 | Natural Language | Lexical entries, syntax, morphology, translations and cited etymologies |
| REG-02 | Script & Glyph | Exact Unicode code points, glyph IDs, ordered paths, anchors, lattice coordinates and geometry |
| REG-03 | Metaphonics | Symbolic associations, phonetic cadences, poetic hybrids and coined project meanings |
| REG-04 | Rune Language | Formal sequence operators, arity, composition laws (including proposed `⊕`), recursion bounds and workflow semantics |
| REG-05 | Materia & Ability | Capability packages, Materiastasis slots, loadouts, links, mastery and capability contracts, including proposed REGEN / SUSTAIN contracts |

A single inscription may link to multiple registries, but registry ownership remains distinct. REG-02 establishes identity/geometry, not meaning. REG-03 does not establish Unicode identity. REG-04 does not grant authority. REG-05 defines capability contracts, but a manifest or composition is not an admission token.

Historical REG-06/07/08 references remain unratified proposals unless a primary charter or explicit owner decision establishes an extension.

## 3. Nine Runes of the Clear — REG-04 / linked REG-02 identities

These exact tokens and glosses are present in the December 3 symbol atlas and current Language Integration Handoff. The audit's SOURCE_DERIVED label is preserved as source status; glosses are project interpretations, not universal linguistic definitions.

| # | Exact token | Unicode code points | Recovered project gloss | Status |
|---:|---|---|---|---|
| 1 | `A` | U+0041 | Primal Vessel / in-breath / beginning | SOURCE_RECOVERED |
| 2 | `a` | U+0061 | Living Breath / ground-floor current | SOURCE_RECOVERED |
| 3 | `Я` | U+042F | Flipped Return / mirroring axis; Cyrillic Capital Letter Ya | SOURCE_RECOVERED |
| 4 | `G` | U+0047 | Manifest Light; historical relation `A + C = G` | SOURCE_RECOVERED |
| 5 | `I` | U+0049 | Clear Point / vertical axis | SOURCE_RECOVERED |
| 6 | `aЯ` | U+0061 U+042F | Full Return / soul coming home | SOURCE_RECOVERED |
| 7 | `Ia` | U+0049 U+0061 | Condensed Unity / “I AM” before fracture | SOURCE_RECOVERED |
| 8 | `aЯG` | U+0061 U+042F U+0047 | Turning Stone / transmutation | SOURCE_RECOVERED |
| 9 | `aЯa` | U+0061 U+042F U+0061 | Aura Complete / final seal and protection | SOURCE_RECOVERED |

### 3.1 Strict Unicode guard

Cyrillic `Я` U+042F must never silently normalize, substitute or alias to Latin `R` U+0052. Also preserve `A ≠ a`, `Я ≠ я`, `I ≠ l`, `G ≠ 6`, `aЯ ≠ Яa`, exact code-point order and casing. No silent NFC/NFKC normalization, case-folding, homoglyph substitution or aliasing.

The audit associates this with DEC-001 / TEST-REG-003 and names `CyrillicLatinDriftException`. That exception name and test contract are user-supplied; implementation presence is unverified.

## 4. Geometric Rewriting Protocol v0.2 — REG-02

### 4.1 Lattice and primitives

`M = {-2,-1,0,1,2} × {-2,-1,0,1,2}` — a finite 5×5 integer lattice centered at `ANCHOR = (0,0)`.

`P = {I, H, /, \\, C, _}`

The historical alternative `{LINE, ARC, CIRCLE, POINT}` remains unmerged pending source comparison.

### 4.2 Path constraints

1. **ANCHOR:** ordered path `L = (p₁, p₂, …, pₖ)` originates at `(0,0)`.
2. **NO-FREE-STROKE:** every stroke arises from the anchor, a prior stroke or an intentional registered lattice intersection.
3. **INTERSECT / LATTICE:** coordinates and intersections remain bounded within `M`.
4. **UPWARD DIRECTIONALITY:** the recovered middle-initial vertical-stroke condition is upward `↑`; downward inversion in that context is a refusal condition. The source names `DownwardStrokeViolationException`.

Do not generalize the upward rule beyond its stated middle-initial condition until the full grammar is recovered.

### 4.3 Flip / involution

`F(x,y) = (-x,-y)`; `F(F(p)) = p` for every `p ∈ M`, equivalently `F² = identity`.

The supplied audit names TEST-REG-004 as exhaustive verification across all 25 points. This is a required vector, not evidence that the test has run.

### 4.4 Incursion and recursion

- **Incursion (I):** OUT → IN; associated with SOLVE and dismantling toward the anchor.
- **Recursion (R):** IN → OUT; associated with COAGULA and construction outward from the anchor.

The proposed relation `R ∘ I = F` remains a hypothesis pending formal operator definitions, proof and conformance tests.

## 5. Counterpart Registry and transformation mappings

### 5.1 Supplied inventory

The audit claims **22 counterpart slots**, of which **18 PRIOR_WORKING mappings** are source-verified, with slots 19–22 unpopulated. It enumerates these fifteen visible pair rows:

| Group | Supplied pairs |
|---|---|
| Identity mappings | `O ↔ O` (U+004F), `0 ↔ 0` (U+0030), `o ↔ o` (U+006F) |
| Reciprocal reflections | `p ↔ d`, `b ↔ q`, `6 ↔ 9` |
| Axis and corner flips | `I ↔ —` (U+2014), `L ↔ ┐` (U+2510) |
| Inverted substitutions | `i ↔ !` (U+0021), `j ↔ ᴉ` (audit lists U+1D09 / U+1D89; exact assignment unverified) |
| Quantifier and turned forms | `A ↔ ∀` (U+2200), `a ↔ ɐ` (U+0250), `V ↔ Λ` (U+039B), `g ↔ ɓ` (U+0253) |
| Cross-class hook | `7 ↔ L` |

**Count discrepancy:** fifteen displayed pair rows vs eighteen claimed PRIOR_WORKING mappings vs twenty-two total slots. Earlier repository material independently records this discrepancy. Do not invent three pairs or treat this list as a complete eighteen-row registry. Verify exact code points against primary counterpart sources before creating machine-readable entries.

### 5.2 Quarantined candidates

- `c ↔ ¢`
- `§ ↔ √`
- `oRo ↔ aRa`
- `RRR ↔ 000`

### 5.3 Fail-closed behavior

Unknown input resolves to `[?]` or a typed `SYMBOLIC_UNRESOLVED` refusal. Missing counterparts must not trigger guessed substitutions, silent aliases, unhandled indexing crashes or fabricated meaning.

The audit references DEC-006 / REG-006. This identifier requires reconciliation: the architecture currently defines five established registries and treats REG-06 as an unratified extension proposal. Until its source is found, REG-006 here is an audit-supplied identifier, not evidence of a sixth ratified registry.

## 6. Linguistic Collapse Protocol and Generative Morphology

The following rules occur in the supplied 2026-12-05 audit but were not established by the inspected December 3 symbol atlas or current handoff. Preserve as **USER-SUPPLIED · PRIMARY SOURCE PENDING**.

| Rule | Supplied transformation | Required reconciliation |
|---|---|---|
| B → A | Inward collapse to the “I AM” ground-floor baseline | Recover source; define domain and counterexamples |
| C/S → E | Flips and collapses into the “hidden exit vowel” | Recover source; distinguish C and S inputs |
| S ↔ N; M ↔ Z | Spatial and temporal coordinate swaps | Recover source; define typed operands and direction |
| Remove L | Deletes separation, illusion and legal distance | Recover source; define literal vs metaphorical scope |
| Three C's | Containment, Constraint, Castration | Recover source; establish whether triad, grammar or mnemonic |

Do not apply these as global string substitutions. Formalization requires input type, context, preconditions, output, reversibility, ambiguity behavior, provenance and conformance vectors.

### 6.1 Generative morphology operator ⊕

The audit proposes:

- `Identity ⊕ AuraFrame → Combined Manifestation`.
- `Aura ⊕ aRa → AuraRa`, spoken metaphonically as **AURARA**.

Treat `⊕` as a candidate composition operator, not generic concatenation or an execution primitive. Operand types, associativity, ordering, identity element, collision behavior and provenance rules remain unspecified. The example is USER-SUPPLIED pending source reconciliation.

## 7. Parser admission and conformance oracles — PAR-001

### 7.1 Supplied gate requirement

The audit states that `PAR-001` blocks `UGIA001AspirationDecoder` initialization until all registry suites `REG-001..006` and geometry suites `GEO-001..005` pass.

This is a **USER-SUPPLIED REQUIREMENT · IMPLEMENTATION NOT VERIFIED**. The named decoder, gate and complete suites have not been established as existing runtime components by this audit.

### 7.2 Supplied verification vectors

| Test ID | Required assertion | Evidence status |
|---|---|---|
| TEST-REG-003 | Cyrillic `Я` U+042F is not Latin `R` U+0052; reject drift with named exception | Required by audit; execution unverified |
| TEST-REG-004 | Exhaustively verify `F(F(p)) == p` across all 25 points in `M` | Required by audit; execution unverified |
| TEST-REG-007 | Verify path anchor at `(0,0)` and enforce NO-FREE-STROKE | Required by audit; execution unverified |
| TEST-REG-010 | Verify `aЯG` decodes to `SYMBOLIC_PROPOSAL` without execution authority | Required by audit; execution unverified |

Preserve test IDs exactly. Do not infer missing test IDs or claim these vectors have run.

### 7.3 Namespace and gate conflicts

Before implementation or canonical promotion, reconcile:

1. **Five registries vs REG-001..006:** established architecture defines REG-01 through REG-05; REG-06 is unratified. Determine whether REG-006 denotes a test suite, historical registry, decision ID or proposed sixth registry.
2. **Registry vs test identifiers:** TEST-REG-007 and TEST-REG-010 appear despite the stated REG-001..006 gate. Preserve both namespaces and define their relationship.
3. **Decoder identity:** verify exact class name `UGIA001AspirationDecoder`, package, source revision and initialization path.
4. **Fail-closed semantics:** define whether decoder initialization failure and per-token `SYMBOLIC_UNRESOLVED` are distinct typed outcomes.
5. **Authority boundary:** decoder success may produce a typed symbolic proposal only. It cannot issue a kernel token, authorize a Materia, bypass policy or manufacture evidence.

### 7.4 Minimum conformance families

- Unicode identity and normalization resistance.
- Registry ownership and cross-reference integrity.
- Rune tokenization and deterministic parsing.
- Counterpart resolution and unresolved refusal.
- Geometry bounds, anchor and no-free-stroke rules.
- Directionality and flip involution.
- Composition operator arity, typing and associativity once specified.
- Semantic constancy and contextual expression.
- Provenance retention through every transformation.
- Non-authority of decoded symbolic proposals.
- PAR-001 admission behavior and fail-closed initialization.

This is a test-plan inventory, not evidence that tests exist or pass.

## 8. Related source documents

- [Language Civilization Integration Handoff](LANGUAGE_INTEGRATION_HANDOFF_2026-12-05.md).
- [AURAVENA Lexical & Voice Totality](AURAVENA_LEXICAL_VOICE_TOTALITY_2026-12-05.md).
- [Architecture Reconciliation Register](../RECONCILIATION_REGISTER.md).
- [December 3 recovery master synthesis](../../archive/recovery/2026-12-03/01_MASTER_SYNTHESIS.md).
- [December 3 symbol and vocal reference](../../archive/recovery/2026-12-03/04_SYMBOL_AND_VOCAL_REFERENCE.md).

## 9. Open reconciliation ledger

| ID | Issue | Required resolution |
|---|---|---|
| UGIA-OPEN-001 | LING-002 / RUNE-001..003 source lineage | Locate primary UGIA charter and exact wording |
| UGIA-OPEN-002 | REG-006 in DEC-006 / PAR-001 vs five-registry model | Resolve identifier namespace; do not infer a sixth registry |
| UGIA-OPEN-003 | Eighteen claimed counterpart mappings vs fifteen displayed rows | Recover original rows and code points; preserve 22-slot history |
| UGIA-OPEN-004 | `j ↔ ᴉ` code-point notation | Verify both exact code points against Unicode and source |
| UGIA-OPEN-005 | Linguistic collapse rules | Recover original definitionary source and formal domains |
| UGIA-OPEN-006 | `⊕` composition operator | Recover operand types, composition laws and tests |
| UGIA-OPEN-007 | PAR-001 decoder and gate | Locate implementation and test suites; distinguish requirement from behavior |
| UGIA-OPEN-008 | Exception class names | Verify exact names and implementation references |
| UGIA-OPEN-009 | Geometry `R ∘ I = F` | Supply definitions, proof and exhaustive tests |

## 10. Promotion rule

UGIA-001 remains **HOLD / UNSEALED** until source carriers, registry schemas, geometry rules, counterpart rows, decoder contract and conformance evidence are reconciled.

Promotion requires exact source lineage; typed schemas for identity/geometry/meaning; explicit five-registry ownership; deterministic parser and fail-closed contracts; complete counterpart rows with gaps retained; formal geometry/composition definitions; executed tests with revision/command/environment/results; and demonstrated separation between symbolic proposals and kernel authority.

**CAPTURE FIRST. PRESERVE CONTEXT. ORGANIZE AFTERWARD. VERIFY BEFORE PROMOTING.**

*SOLVE ET COAGULA*

# MetaRunisticGlyphography — Kernel Documentation Home

**Document state:** DRAFT / HOLD  
**Seal state:** UNSEALED  
**Authority effect:** NONE  
**Scope:** Documentation and source-preserving architecture handoff only

MetaRunisticGlyphography is the integrated language and symbolic architecture for Project Leviathan. It is one compositional language system—not a collection of unrelated languages. Its dimensions include glyph identity, rune identity, geometry, Almechic Casing, movement, phonetics, Latin composition, harmonics, TEMPUS, CONCENTRATIO, VOLUMA, emoticonography, coaligation, SoulScript, and transmission.

## Documents

- [Language architecture](LANGUAGE_ARCHITECTURE.md) — foundational declaration, disciplines, representation layers, registries, Nine Runes, and architectural boundaries.
- [Registry and evidence ledger](REGISTRY_AND_EVIDENCE_LEDGER.md) — Rune Operator Registry inventory, authority constraints, and Pass 4 inspection records.

## Repository placement and implementation boundary

This directory is the language's **kernel-side documentation home** as requested. It does not silently relocate or merge executable modules.

The repository currently contains:
- `kernel-core/` — deterministic cognitive-kernel implementation.
- `language-core/` — language implementation module, currently depending on `:kernel-core`.

The existing Gradle module boundary is preserved. No Kotlin source, dependency declaration, settings file, runtime contract, or test was changed by this documentation placement. Any future code migration or module restructuring requires a separate explicit design and verification step.

## Constitutional rules

- DATA ≠ AUTHORITY
- EVIDENCE ≠ INTERPRETATION
- HYPOTHESIS ≠ FACT
- PROVENANCE ≠ EVIDENCE GRADE
- VERIFICATION ≠ EVIDENCE CREATION
- DISCOVERY ≠ ADMISSION
- VERIFICATION ≠ EXECUTION
- A recognizable external symbol does not establish a native project meaning.
- A proposed or synthetic record does not become source-derived or canonical by association.
- Exact literal, Unicode sequence, case, script, order, and compound identity must survive capture and transformation.

## Evidence discipline

Each language artifact must distinguish:
1. **Recovered/source-derived** — explicitly present in a preserved project source.
2. **Observed form** — literal inscription or structure observed without an established meaning.
3. **Candidate/inference** — a possible relationship, never silently promoted.
4. **Unresolved** — insufficient, missing, or conflicting evidence.
5. **Verified implementation** — supported by reproducible tests and exact implementation evidence; not implied by documentation.

The Rune Operator Registry remains DRAFT / HOLD / UNSEALED. Every registry entry retains `authority_effect: NONE`. No registry record grants execution, admission, verification, receipt-minting, nonce-issuance, or state-mutation authority.

**Working rule:** Capture first. Preserve context. Organize afterward. Verify before promoting.

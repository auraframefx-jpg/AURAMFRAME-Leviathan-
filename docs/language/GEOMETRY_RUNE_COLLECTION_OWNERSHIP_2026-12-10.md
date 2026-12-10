# Geometry and Nine Runes Collection Ownership — 2026-12-10

**Record:** LANG-IMMUTABLE-002  
**Base:** PR #55 exact head `ba401c33bcfb94cd25f1ec3fa604bc9972342004`  
**Branch:** `fix/language-core-geometric-rune-immutable-ownership-2026-12-10`  
**Status:** DRAFT / EXACT-HEAD CI PASS  
**Authority effect:** NONE

## 1. Scope

This is a narrow language-core follow-up to PR #55's AST ownership work. It closes mutable collection ownership leaks in the geometry and Nine Runes public surfaces without changing geometric rules, rune mappings, source text, or kernel behavior.

## 2. Geometry ownership

- `LatticePoint.ALL_5X5_POINTS` is an insertion-ordered unmodifiable snapshot.
- `PlacedStroke.pointsCovered` is an unmodifiable lazy snapshot.
- `ConstraintValidationResult` snapshots its violated-constraint set and diagnostic list at construction and through its explicit `copy` method. Value equality, hash code, toString, and destructuring components are preserved.
- `LatticeGlyph` snapshots caller-owned strokes and its canonical sorted stroke list. Its explicit `copy`, equality, hash code, toString, and destructuring components preserve the prior source-level value contract.
- `GeometricRewritingEngine.canonicalNineRuneGlyphs` is an unmodifiable insertion-ordered map; its glyph values now own their stroke collections.

## 3. Nine Runes ownership

- `NineRune.atomicConstituents()` returns an unmodifiable ordered list; compound identity and constituent order remain distinct.
- `NineRune.tokenize()` returns an unmodifiable token list while preserving exact token surfaces and UTF-16 start/end offsets. Supplementary code points and isolated surrogates remain handled by the existing tokenizer logic; no normalization or substitution is introduced.
- `CipherArtifactRecord` snapshots `unresolvedPortions` at construction and through `copy`. Its value equality, hash code, toString, and destructuring components are preserved.
- `NineRunesAtlasRegistry.cipherArtifacts` is an unmodifiable list, and its records own their unresolved portions.

## 4. Tests

`GeometryRuneCollectionImmutabilityTest` adds eight hostile-mutation tests covering:
- lattice point atlas and placed-stroke point sets;
- validation result constructor/copy inputs and engine-produced results;
- glyph stroke/canonical-stroke constructor/copy ownership;
- canonical glyph atlas map and nested glyph values;
- ordered atomic constituents and tokenizer result lists;
- cipher artifact record constructor/copy inputs and registry list ownership.

The tests assert both defensive input snapshots and mutation rejection on returned collections.

## 5. Boundaries

- No Android, Firebase, Room, network, model, UI, or agent dependencies.
- No kernel-core changes.
- No registry YAML or rune mapping changes.
- No Unicode normalization or unresolved-symbol promotion.
- PR #55 remains the prerequisite AST-ownership slice; this branch is stacked on its exact head.
- The graph and Unicode snapshot slices remain separate. No graph topology or snapshot encoding is changed here.

CI must validate the exact PR head and upload JUnit XML/hash evidence. No local build/test is claimed. This draft creates no authority, admission, execution, or canonicalization effect.


## 6. Exact-head CI evidence — 2026-12-10

The code-bearing head `c659234caca0acca75e3a1f02c4addf03b15fd12` passed [run 48611681522](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/actions/runs/48611681522) in generated merge checkout `f8333b7`, against PR #55 base `ba401c33bcfb94cd25f1ec3fa604bc9972342004`.

- `:language-core:test`: `BUILD SUCCESSFUL`, 6 actionable tasks; 47 tests, 0 failures/errors/skips. This includes 9 new hostile-mutation tests. Artifact ID `16434154944`; ZIP SHA-256 `3f25dc23eb7b4aafdc9c3ac656b8ed6f1556ad37aae4c2a7425040a5301a9d58`; all seven XML hashes match the embedded manifest.
- `:kernel-core:test`: `BUILD SUCCESSFUL`, 4 actionable tasks; 86 tests, 0 failures/errors/skips. Artifact ID `16437335687`; ZIP SHA-256 `95a7fb88fe54d40b0b151cd0e83d7f862735ec4f22fab62348a6704ae4e1a259`; ten XML reports were parsed and summed.

Both ZIP digests match GitHub artifact metadata and independently downloaded bytes. No local build/test is claimed. This is conformance evidence for the tested code-bearing head, not architectural ratification.

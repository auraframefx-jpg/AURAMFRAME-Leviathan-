# MT-REG-VALIDATOR-001 — MetaRunisticGlyphography Registry Validator

**Status:** PROPOSED · HOLD / UNSEALED  
**Authority effect:** NONE  
**Execution:** TESTED ON EXACT REVISION (see evidence below)  
**Conformance evidence:** PARTIAL · validator contract suite only  
**Scope:** language-tooling / registry validation; explicitly outside `kernel-core`.

## Purpose

Validate the seven-layer MetaRunisticGlyphography registry without mutating, normalizing, completing, or silently reconciling its source. The validator consumes YAML, checks it against JSON Schema Draft 2020-12, performs semantic and Unicode checks, and emits a deterministic provenance-aware report.

## Source artifacts

- Registry input: `registry/metarunistic-glyphography-1.1-draft.yaml`
- JSON Schema: `schema/mt-registry.schema.json`
- Kotlin implementation: `src/main/kotlin/dev/aurakai/language/registry/RegistryValidator.kt`
- Standalone build: `build.gradle.kts`

## Validation passes

1. **STRUCTURAL** — YAML parse, schema version, required fields, data types and JSON Schema.
2. **UNICODE** — literal code points, exact script/case distinctions and DEC-001 identity guards. Raw strings are never normalized.
3. **REGISTRY** — declared counts, actual membership, slot ranges, gallery cardinality and cross-references.
4. **SEMANTIC** — explicit epistemic status, unresolved token retention and semantic consistency. The validator reports; it does not infer missing meanings.
5. **CONSTITUTIONAL** — `authority_effect: NONE` and non-equivalence invariants.

## Finding contract

Each finding carries a stable ID, pass, severity, source path, observed value, expected condition, message, provenance reference and `authorityEffect = NONE`. Findings are sorted deterministically by pass then ID. The source SHA-256 is computed over the exact UTF-8 YAML text supplied to the validator.

Disposition:
- `ACCEPTED_FOR_REVIEW`: no findings; this is not canonical promotion.
- `ACCEPTED_WITH_FINDINGS`: warnings/informational findings remain.
- `REJECTED`: errors or blockers remain.

## Known source discrepancies — preserved, not repaired

- Counterpart registry declares 18 mappings; supplied YAML contains 15. This is an error finding, not permission to synthesize three entries.
- Quarantine slots `19..22` lack a complete indexing/capacity contract.
- Rune system arithmetic: 9 + 9 + 114 = 132.
- Draft v0.1 record arithmetic: 114 + 10 + 3 = 127. This is a separate historical count.
- `Ò`, `ö`, and `ó` remain unresolved; `ô` and `Ó` retain their supplied recovered associations.
- The combo rotation references `ENCHANTMENT_BURST` and `HARMONIC_ACCELERATION`; the validator checks those references against gallery records without rewriting names.
- AERAMENTIS is retained as literal invocation text. Text validation does not establish Latin grammatical correctness or execution semantics.

## Architecture boundary

This tool is deliberately not added to `language-core` or `kernel-core`. The existing `language-core` build declares a zero-external-dependency boundary and depends on `kernel-core`; this standalone tooling directory keeps YAML and JSON Schema libraries outside those modules.

The validator cannot:
- grant admission or authority;
- execute runes, spells, combos or invocations;
- promote unresolved symbols;
- create missing provenance;
- repair or rewrite the source registry;
- establish runtime behavior from schema conformance.

## Build integration

The standalone tool is registered as the Gradle subproject `:tools:mt-reg-validator` in the root `settings.gradle.kts`. It remains outside `kernel-core` and `language-core`.

Run from the repository root:

```bash
./gradlew :tools:mt-reg-validator:test --no-daemon --stacktrace
```

A GitHub Actions workflow is defined at `.github/workflows/mt-reg-validator.yml`.

Contract tests cover supplied-draft parsing, preserved discrepancy/provenance findings, Cyrillic `Я` versus Latin `R`, non-`NONE` authority rejection, unresolved-token retention, malformed YAML rejection, deterministic findings/digest, and authority-free report models.

## Exact-revision CI evidence

- Workflow: **MetaRunisticGlyphography Validator**
- Run: [47576728179](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/actions/runs/47576728179)
- Event: `pull_request`
- Tested PR head SHA: `7471a0f739c2d0d91f32274f09717ce216641e41`
- Job: `Kotlin registry validator contract tests`
- Job conclusion: **SUCCESS**
- The workflow executed `./gradlew :tools:mt-reg-validator:test --no-daemon --stacktrace`.

This is evidence only for the standalone validator contract-test job at the exact SHA above. It does not establish language-core conformance, application tests, canonical registry validity, semantic correctness, runtime behavior, or governance promotion. The run did not execute the eight Crucible checkpoints.


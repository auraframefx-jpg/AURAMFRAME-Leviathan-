# MT-REG-VALIDATOR-001 — MetaRunisticGlyphography Registry Validator

**Status:** PROPOSED · HOLD / UNSEALED  
**Authority effect:** NONE  
**Execution:** CI TESTS RUN; NO RUNTIME ACTION OR AUTHORIZATION  
**Conformance evidence:** EXACT-HEAD CI PASS (runs 48609082206 and 48610048386)  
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

A GitHub Actions workflow is defined at `.github/workflows/language-registry-conformance.yml` to run this exact module test task when the workflow is active on the base branch. The workflow definition itself is not execution evidence. It uploads validator and language-core JUnit XML plus SHA-256 manifests on success or failure.

Contract tests cover supplied-draft parsing, preserved discrepancy/provenance findings, Cyrillic `Я` versus Latin `R`, non-`NONE` authority rejection, unresolved-token retention, malformed YAML rejection, deterministic findings/digest, and authority-free report models.

A successful test run must be recorded against the exact commit and environment. Exact-head evidence for this revision is recorded below.

## Source-shape and nested-schema contract — 2026-12-10

- The registry root is closed: unknown properties directly under specification_registry are rejected.
- Known nested geometry, metaphonics, rune, casing, workflow, skill, and unresolved-record fields have explicit types and required shapes. Nested additionalProperties extension points remain open so unknown source annotations are retained rather than rejected.
- DEC-001 guard collection reports missing, null, object, string, number, boolean, and other non-array shapes at its exact source path. Guard entries are compared as literal strings; non-text values are not coerced.
- The unresolved/proposed-token collection reports the same shape distinctions. Each entry must be an object with a non-empty literal token and non-empty textual status. Malformed values are reported, never coerced into symbols or statuses.
- An unresolved warning is emitted only for a non-empty literal token whose explicit textual status begins with UNRESOLVED. Proposed/recovered statuses are preserved.
- The long-form reduction GRCHNMOILUBA is source-declared provisional and has no reduced output. The schema permits source plus either reduced output or status; it does not invent a reduction.
- The schema does not force the 18-declared / 15-listed counterpart discrepancy to reconcile. The separate 132 and 127 count declarations remain distinct.
- Per-record provenance remains absent from the supplied draft and continues to produce SEM-PROVENANCE-001. The validator does not fabricate provenance.

The schema validates known shapes while preserving source discrepancies and nested extensions. It does not normalize Unicode, assign lexical meaning, promote unresolved symbols, or grant authority.

## Exact-head CI evidence — 2026-12-10

- Commit: `2444042d1d63fec27e7fbad49bf6bd6845f83f30`
- Workflow: `48609082206`, Java 21 / Gradle.
- `:tools:mt-reg-validator:test`: 18 tests, 0 failures, 0 errors, 0 skipped.
- `:language-core:test`: 20 tests, 0 failures, 0 errors, 0 skipped after retrying a transient Maven Central HTTP 429 dependency-resolution failure. The retry used the same commit; no source change occurred between attempts.
- Both final raw job logs show BUILD SUCCESSFUL.
- Validator JUnit ZIP SHA-256: `4f16acbba13bd310772ab823efe6ecc76cbc881cd7c0a1486f1c92eae2e6a494`; one XML report and one internal manifest hash verified.
- Language-core retry JUnit ZIP SHA-256: `4071473443430d40162681a6c7a11f96f100df136c000b2a2111c84b5a92511f`; three XML reports and three internal manifest hashes verified.

These results verify the validator and language-core test tasks for the exact commit only. They do not establish canonical registry status, implementation completeness, or authority.


## Documentation-head CI follow-up — 2026-12-10

The validator contract document was updated after the code-bearing run. That documentation-updated head `1d88d4553e963cd81ddb8e7173e30ca43479c613` was exercised by workflow run `48610048386` in generated merge checkout `009ad21`:
- `:tools:mt-reg-validator:test`: 18 tests, 0 failures/errors/skips; artifact ZIP SHA-256 `12d68a37434d92b15be7159d52dbb3425aff14c979964b02344347084280ef55`; one XML manifest hash verified.
- `:language-core:test`: 20 tests, 0 failures/errors/skips; artifact ZIP SHA-256 `c0ad0f3c8668064784da7f48bbdaec65c75df6be4e54192606129af126e3081b`; three XML manifest hashes verified.

The latest AVINYA handoff-only note is later than this test run and changes no validator/schema/test/workflow source. CI test success is not canonical promotion, runtime authority, or proof of execution beyond the test tasks.

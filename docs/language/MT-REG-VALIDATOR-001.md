# MT-REG-VALIDATOR-001 — MetaRunisticGlyphography Registry Validator

**Status:** PROPOSED · HOLD / UNSEALED  
**Authority effect:** NONE  
**Execution:** NOT YET RUN ON THIS REVISION  
**Conformance evidence:** NEEDS EVIDENCE  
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

A GitHub Actions workflow is defined at `.github/workflows/mt-reg-validator.yml` to run this exact module test task when the workflow is active on the base branch. The workflow definition itself is not execution evidence.

Contract tests cover supplied-draft parsing, preserved discrepancy/provenance findings, Cyrillic `Я` versus Latin `R`, non-`NONE` authority rejection, unresolved-token retention, malformed YAML rejection, deterministic findings/digest, and authority-free report models.

A successful test run must be recorded against the exact commit and environment. No Gradle execution has yet been observed for this revision.

## Shape and schema refinement — 2026-12-10

This remediation is based on the PR #33 language/registry integration head and is deliberately stacked on that integration branch.

- DEC-001 guard collection shape now produces a dedicated Unicode finding for missing, null, object, string, number, boolean, or other non-array values. Exact guard strings are compared only as text; no scalar coercion is used.
- The unresolved/proposed-token collection now produces a semantic shape finding for missing or non-array values.
- Each unresolved-token record must be an object with a non-empty literal token string and non-empty textual epistemic status. Malformed records are reported by shape; they are not coerced into symbols or statuses.
- A warning with ID prefix SEM-UNRESOLVED is emitted only when both literal token and textual status are present and the status explicitly begins with UNRESOLVED. Proposed and recovered statuses are not rewritten into unresolved status.
- The Draft 2020-12 schema now types known geometry, metaphonics, rune, casing, workflow, skill, and unresolved-record fields. Nested extension points remain open through additionalProperties: true; unknown source fields are not silently rejected.
- The schema deliberately does not require verified_mappings_count to equal the number of mappings. The source discrepancy (18 declared mappings versus 15 listed) remains a semantic finding. The 9 + 9 + 114 = 132 system count and the separate 127-record operator note are likewise retained as distinct source declarations.
- Per-record provenance remains absent in the supplied draft and continues to produce SEM-PROVENANCE-001. The validator does not fabricate provenance fields.

**Current validation status:** implementation and contract tests updated on the stacked branch; exact-head GitHub Actions evidence is pending. No local build or test execution is claimed. Authority effect remains NONE; status remains HOLD / UNSEALED.

## First exact-head CI result and source-preserving correction

Run 48606734376 was bound to the prior branch head d237a9b33ee5787c790cbff6992fd8eb69b87c44. The language-core job succeeded; the registry-validator job completed 12 tests with one failure in knownExtensionFieldsRemainAllowedWhileKnownFieldsAreTyped.

The failure exposed a schema overconstraint in the provisional long-form reduction GRCHNMOILUBA: the source contains a source string and status "provisional", but intentionally has no reduced output. Requiring every reduction record to contain reduced would reject the source's unresolved state and pressure an invented result.

The schema now requires source plus either reduced or status. This retains a provisional record without manufacturing a reduction. A focused test asserts that the record remains schema-valid and that the per-record provenance warning remains present.

The workflow now uploads validator and language-core JUnit XML with if: always(), so subsequent successful or failed runs preserve test-level evidence. The next exact-head run is pending.

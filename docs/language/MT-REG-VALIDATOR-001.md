# MT-REG-VALIDATOR-001 — MetaRunisticGlyphography Registry Validator

**Status:** PROPOSED · HOLD / UNSEALED  
**Authority effect:** NONE  
**Execution:** Historical GitHub Actions execution observed; current-head verification pending  
**Conformance evidence:** Historical predecessor evidence only; updated validator behavior requires fresh exact-head CI  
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

## Verification plan

Run from this directory:

```bash
gradle test
```

A successful test run must be recorded against the exact commit and environment. Historical evidence (not current-head proof): workflow `47581301852` (`MetaRunisticGlyphography Validator`) completed successfully on 2026-12-05 for PR #31 predecessor head `266f20696a3a5d78bef969ce875a8f2f62f7ace0`. The job ran `:tools:mt-reg-validator:test` with Java 21 and Gradle 8.8 and reported `BUILD SUCCESSFUL`. The run predates the unresolved-token reporting repair now present on PR #30 head `5062765e477a739cab0e49855a4cd25f774b9373`; it does not verify that repair. Current PR #30 head has no associated completed workflow result. No local build or test execution is claimed.


## Evidence ledger — 2026-12-06

- **Integrated validation:** PR #33 head `2db546d23647aec43b771271615e060dda93f01d`, workflow run [47628743551](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/actions/runs/47628743551), generated merge commit `3a3ec9a` (merge of that head into `ce55de180007656c91f76af585fd01a3e554817d`). Both independent jobs succeeded: `:tools:mt-reg-validator:test` (4 actionable tasks) and `:language-core:test` (6 actionable tasks), Java 21 / Gradle 8.8. Raw job logs confirm both `BUILD SUCCESSFUL`.
- The PR #33 tested validator source and test contain the unresolved-token finding implementation and explicit assertions for `Ò`, `ö`, and `ó`, including warning severity and `authorityEffect = NONE`. This is integrated-merge-context evidence, not isolated PR #30 head evidence.
- The run returned no downloadable artifacts. JUnit XML files and per-test totals were therefore not independently reconciled for this run.
- PR #30 current source head at the time of this evidence entry was `5062765e477a739cab0e49855a4cd25f774b9373`; its documentation-only evidence update is tracked separately. Do not describe the PR #33 run as a run on PR #30's head.


- **Updated unresolved-status assertion:** PR #33 head `b0241fb144bba057a34a3b2dc25987493848f7d2`, workflow run [47629609668](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/actions/runs/47629609668), generated merge commit `cd7e4c8` into main `ce55de180007656c91f76af585fd01a3e554817d`. Both `:tools:mt-reg-validator:test` (4 actionable tasks) and `:language-core:test` (6 actionable tasks) succeeded on Java 21 / Gradle 8.8. The validator regression asserts the exact unresolved token set, retained `UNRESOLVED` status, warning severity, and no authority effect. Raw logs confirm both `BUILD SUCCESSFUL`; no downloadable JUnit artifacts were produced, so per-test XML totals are unavailable.
- PR #30's current branch head after this handoff update is tracked by the Git commit that appends this ledger; its validator source remains blob `7520149dcb0af6c8d53cfe44ee09deefa6cb03f1`. PR #31 has the same validator source blob and an expanded deterministic/source-location test, but its current head has no new associated workflow run.

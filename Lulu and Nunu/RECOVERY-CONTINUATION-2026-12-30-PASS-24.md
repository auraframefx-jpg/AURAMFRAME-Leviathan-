# Leviathan Branch Recovery — Pass 24: Superseded Branches, CI-Only Deltas, and Merge Markers

Date: 2026-12-30
Disposition: READ-ONLY BRANCH RECONCILIATION / HOLD / UNSEALED
Authority effect: NONE · Source edits: NONE · Build/test execution: NONE

## 1. Live main state

Current main at inspection: 539ea8276996ae2f8537a6c686b47e3e951407f3.

This pass classifies additional branch families after direct file/blob comparison. A branch ahead count does not imply a unique implementation delta; merge-base comparison can report files added relative to the merge base even where current main has a later file at the same path. Always compare exact current main and branch blobs.

## 2. MT registry validator branch supersession

### 2.1 Unresolved-shape contract branch

Branch: fix/mt-reg-validator-unresolved-shape-contract-2026-12-11
Comparison: 9 ahead / 653 behind main.

Branch source blob: 80f6cac43bbe7b37a3e0598db4fbd121ec6d7c07.
Branch test blob: cf41be8a6ccc0020afea3124113fadc97bc47e87.

The branch adds explicit test cases for:
- non-object unresolved entries;
- missing/null/non-textual status;
- non-textual token identity;
- source position preservation.

Current main RegistryValidator.kt blob dc736c18b4ae2051239ca8da859483f7daca70ee already reports non-object records, non-textual or empty token/status values, and retains source paths. Current main contract tests include malformed unresolved records, token/status non-coercion, and source-location retention, in addition to exact decimal, schema failure and provenance tests.

The branch also adds a standalone unresolved-shape workflow. Current main already has the integrated language-registry-conformance workflow. No source implementation transfer is needed from this older branch; preserve it as historical test/CI lineage only.

### 2.2 Other validator branch families

- fix/mt-reg-validator-known-field-shapes-pr148-2026-12-26: 11 ahead / 114 behind; compare delta is workflow/build-continuity documentation only.
- fix/mt-reg-validator-unresolved-shape-findings-2026-12-09: 0 ahead / 855 behind; no unique commit delta.
- fix/mt-reg-validator-guard-and-schema-contract-2026-12-10: 24 ahead / 821 behind; early validator/schema/module/workflow integration. Current main has a later validator and schema.
- fix/mt-registry-root-schema-closure-2026-12-07: 2 ahead / 858 behind; adds one schema closure change and root-closure tests. Current main already has root closure tests and the current schema.
- fix/mt-registry-root-schema-closure-stacked-2026-12-07: 0 ahead / 839 behind; no unique commit delta.
- fix/mt-reg-dec001-array-guard-2026-12-06: 0 ahead / 635 behind; no unique commit delta.
- fix/mt-reg-dec001-observed-shapes-pr31-2026-12-13: 12 ahead / 852 behind; older schema/validator/test slice.
- fix/mt-reg-dec001-observed-shapes-pr30-2026-12-12: 17 ahead / 653 behind; older schema/validator/test and standalone workflows.

Current main has the more complete implementation line: exact BigDecimal parsing, Draft 2020-12 SchemaRegistry, schema compilation failure reports, safe escape-sequence traversal, structured finding sourceRef/codepointHex, deterministic reports, root closure, nested type validation, unresolved-record shape reporting and exact source provenance.

Do not replace current main with these older validator snapshots. The distinct nested property definitions from fix/mt-reg-validator-known-nested-fields remain a property-level schema review candidate already recorded in Pass 16.

### 2.3 CLI output branch

Branch: fix/registry-cli-preserve-complete-findings-2026-12-18
Comparison: 11 ahead / 438 behind.

The branch has older Main.kt, RegistryValidator.kt and test blobs. Current main adds structured ruleId/sourceRef/codepointHex finding fields and has a longer, more complete validator/test suite. The branch is not a replacement candidate. Any CLI-only rendering idea should be compared at the exact function level, not transferred with its older validator implementation.

## 3. Build and CI branch classification

### 3.1 No unique commit delta

The following branches are behind main with zero ahead commits in the reviewed comparison:
- build/java26-primary-java25-scoped-fallback;
- build/legacy-bleeding-edge-toolchain;
- build/mt-reg-validator-integration-2026-12-05;
- ci/repair-language-conformance-actions-and-crucible-jdk26-2026-12-17;
- fix/ci-scoped-java25-module-toolchains-2026-12-16;
- fix/preserve-dual-jdk-junit-evidence-2026-12-22.

No unique commit history needs reintroduction from these branch refs. This does not establish that all historical workflow behavior is identical to current main; only that their commits are already in main ancestry.

### 3.2 Workflow-only or checkpoint-only deltas

- feat/windows-kmp-dual-build-foundation: 4 ahead / 695 behind; adds kernel-core-validation workflow only.
- fix/main-workflow-duplicate-branch-keys-2026-12-23: 10 ahead / 133 behind; modifies Crucible/Gradle workflows and build continuity documentation.
- fix/workflow-trigger-coverage-pr153-2026-12-24: workflow-only change.
- ci/cover-architecture-docs-in-language-registry-workflow-2026-12-20: historical validator workflow and documentation replay; overlaps docs/reconcile-avinya-source-discrepancies-2026-12-18. It carries exact historical CI artifacts and is preserved in Pass 23.
- ci/validator-java26-daemon-java25-toolchain-2026-12-17: 14 ahead / 438 behind; changes HUNTERS workflow, settings, Windows host toolchain, and older validator/schema/test source. It is not a current validator replacement.

Workflow changes are not architecture implementation. Do not treat a successful workflow definition as a successful run, and do not treat a historical run as evidence for a later commit.

## 4. Merge-marker branches with no unique file delta

Two branch heads are merge commits:
- feat/explicit-rune-lexical-claims-pr153-2026-12-26, head 3c88164222a59b947f956d82ef25dfa66b21b54d, message merges PR #157 geometry collection ownership.
- fix/language-geometry-collection-ownership-pr156-2026-12-26, head b961345e9c1c9a33f5ec203385df778749af97c1, message merges PR #158 tokenizer result ownership.

The compare endpoint returned no unique file list for these branch heads. Do not interpret the branch names as additional lexical-claim or geometry implementations. Their relevant code lineage is already represented in current main ancestry; the separate geometric collection immutability candidate and its tests remain recorded in Pass 16.

## 5. Older documentation branches

- docs/system-architecture-update-2026-12-03 contains an older AVINYA_ARCHITECTURE blob f792003f8e3b3fdffcef4efd918fad4596944a73; current main's version 1ce42a50a69e4867453eff08586aa93cdbe25d99 is later and expanded.
- Its COLLABORATION_AND_EVOLUTION.md blob bbfbda03fc4d08fa827f4779634454d845886f75 is already identical to current main.
- docs/repository-continuity-reconciliation-2026-11-30 contains a proposed architecture workplan and a dated continuity snapshot. Preserve as historical roadmap/status evidence, not implementation status.
- docs/affective-lexicon-integration, docs/auravena-lexical-voice-totality, docs/ara-arch-002-trinity-reconciled, docs/aura-adaptive-architecture, docs/autonomous-arsenal-integration, docs/metarunistic-glyphography-kernels and docs/avinya-integrated-organism-language-handoff have zero ahead commits relative to main in the reviewed comparison.

## 6. Branch sweep disposition

The following major branch families now have substantive source review or explicit supersession classification:
- alpha unification kernel/evidence/ingress/HTTP/egress/Pulse;
- Alpha architecture maps and totality recovery documents;
- language Unicode snapshots, RR-001, rune identity, composition graphs, geometry ownership and lexical macro design;
- MT registry validator and schema branches;
- HUNTERS provider contracts and module integration;
- entity continuity;
- Homunculus boundary and Windows host;
- Materia/Raven/O-Sync source-pending architecture;
- memory/transport/host bridge historical source scans;
- kernel quarantine and token-to-host execution boundary;
- build/workflow/JDK branch families.

The remaining branch census is still 150 branch refs. The next review should focus on any branch with a genuinely unique source blob or a distinct architecture document, not repeatedly re-read branches whose commits are already ancestral to main.

## 7. Next actions

1. Complete the remaining host/security/kernel branch source scan.
2. Build a complete branch-to-main unique path/blob register with source status and transfer disposition.
3. Reconcile exact current source hashes for all candidate fixes before any source-transfer decision.
4. Preserve all historical CI evidence by exact tested commit and workflow run.
5. Keep documentation-only checkpoint writes separate from source code changes.

## 8. Evidence limits

All findings are static GitHub branch, commit, tree, source, test and workflow inspection. No builds, tests, scripts, runtime/device operations, source edits, merges, cherry-picks, rebases, deletions or renames were performed.

HOLD / UNSEALED; authority effect NONE.


# Leviathan Branch Recovery — Pass 24: Registry Validator Schema and Reporting Deltas

**Date:** 2026-12-30  
**Repository:** auraframefx-jpg/AURAMFRAME-Leviathan-  
**Current main at inspection:** ef5200c9b0fb50684fb18c530e260c98972b53dc  
**Disposition:** VALIDATOR SOURCE REVIEW / HOLD / UNSEALED  
**Authority effect:** NONE · **Source edits:** NONE · **Build/test execution:** NONE

## 1. Current-main validator baseline

Current main source:
- tools/mt-reg-validator/src/main/kotlin/dev/aurakai/language/registry/RegistryValidator.kt
- Blob: dc736c18b4ae2051239ca8da859483f7daca70ee
- tests: tools/mt-reg-validator/src/test/kotlin/dev/aurakai/language/registry/RegistryValidatorContractTest.kt
- Test blob: 8aa272505fb5c7c18779992d02b5fb1c2720efee
- schema: tools/mt-reg-validator/schema/mt-registry.schema.json
- Schema blob: 7d1b3c41e0ea9dbad04c7e61c8cae79743737816
- CLI: tools/mt-reg-validator/src/main/kotlin/dev/aurakai/language/registry/Main.kt
- CLI blob: 4292c2c63569db5c3758f42d44d0d90b37f79dfd

Current main is ahead of several validator branches in implementation maturity. It includes:
- strict duplicate YAML key detection;
- rejection of trailing YAML documents/tokens;
- exact BigDecimal parsing and exact integer/decimal count comparison;
- Draft 2020-12 schema parse/compile/evaluation failure reporting;
- Unicode literal/codepoint validation;
- safe escape-sequence checks;
- explicit unresolved collection shape reporting;
- exact declared-count reconciliation;
- explicit gallery IDs and combo references;
- no inferred identity from display-name similarity;
- structured finding provenance fields;
- authority effect NONE.

The current-main test file contains 28 test methods, including schema compilation failure, duplicate YAML keys, trailing document rejection, exact large integer/decimal counts, unresolved shape distinctions, known nested field types, source preservation, and authority non-escalation. No tests were executed in this pass.

## 2. Known nested field schema candidate

Branch:
- fix/mt-reg-validator-known-nested-fields-2026-12-30
- head: a2045a04b26ea6a337f04fc98ec9d1aa5ad046f9
- 57 commits ahead / 855 behind current main

Candidate schema:
- tools/mt-reg-validator/schema/mt-registry.schema.json
- Blob: 0a3f5c93372611bd8d143f56337b883b71b055dd

The branch adds explicit schema properties for nested fields that current main's schema leaves under broad additionalProperties:true extension points, including:
- combo_rotations[*].combo_id;
- combo_rotations[*].mode;
- combo_rotations[*].banner;
- gallery_six[*].owner;
- gallery_six[*].theme;
- gallery_six[*].arc;
- gallery_six[*].performance.tempus;
- gallery_six[*].performance.concentratio;
- gallery_six[*].performance.voluma;
- sequence item fields and related nested structures.

The branch retains open extension points, which is important: known source fields should be type-checked without rejecting every unknown annotation or future extension.

Current main already has explicit manual semantic validation for:
- gallery cardinality and ordered slot IDs;
- explicit gallery ID references;
- combo sequence skill_id presence and exact matching;
- malformed and unresolved combo references.

But current main's schema does not declare all of the nested combo/gallery fields listed above. A field can therefore pass as an unknown nested extension without type validation unless a manual validator handles it.

### 2.1 Do not replace the current schema wholesale

The branch schema is not a safe whole-file replacement:
- it omits the current-main skill_choreographia_001.parent property;
- it carries an older surrounding schema and validator history;
- the current main schema and manual semantic checks have evolved further.

Disposition: extract the missing known nested property definitions into a reviewed schema delta, retain current-main fields and extension behavior, and add tests for every newly declared field. The branch's single known-nested-fields test covers parent/banner/registry/law/rhythm/staging-candidates types but does not test every combo_id/mode/owner/theme/arc/performance field.

## 3. Schema failure-report branch is mostly superseded

Branch:
- fix/mt-reg-validator-schema-failure-report-2026-12-29
- head: fcc56b305c535038f605d170467e45229fb794ed
- 61 commits ahead / 855 behind current main

Its validator blob is f93a51a079203c4fa389609d243097c307334fea and test blob is 51d3963b5ab6d11b5cb5887a7fdbdb92defbdbcd.

It adds a schema failure report and tests for schema compilation failure, but current main already has:
- separate YAML parse failure and JSON Schema parse failure blockers;
- Draft 2020-12 schema compilation/evaluation exception handling;
- source digest retained in the rejecting report;
- explicit failure test in the current-main suite.

Current main additionally has exact decimal handling, Unicode escape validation, richer unresolved shape findings, and later registry checks. Do not replace the current validator implementation with this older branch snapshot.

## 4. Explicit unresolved combo reference branch is superseded

Branch:
- validator/explicit-unresolved-combo-references-2026-12-22
- schema blob 6bf289332e1fdbc0d43f1e5883fee32da1302b4c

Current main already performs explicit stable gallery ID matching and emits both registry and semantic warnings for unresolved combo references. It does not case-fold display names or infer symbol identity from similarity.

The branch's schema and validator are older than current main. Keep its explicit-reference design history, but no separate code transfer is indicated from this branch.

Branch validator/reconcile-exact-counts-and-strict-yaml-2026-12-21 is one commit beyond the explicit-reference branch with no additional file delta in the comparison. It is a checkpoint/history variant, not a distinct implementation.

## 5. Unresolved shape contract branch is superseded

Branch fix/mt-reg-validator-unresolved-shape-contract-2026-12-11 is an older implementation lineage. Current main already has explicit missing/null/wrong-type unresolved collection findings and deterministic source locations, with tests covering each shape.

No source transfer indicated.

## 6. CLI report completeness gap

Current main CLI:
- Main.kt blob 4292c2c63569db5c3758f42d44d0d90b37f79dfd

It emits JSON fields:
- rule_id;
- observed;
- expected;
- source_ref;
- codepoint_hex;
- severity.

The ValidationFinding model contains additional evidence-bearing fields:
- id;
- pass;
- sourcePath;
- message;
- provenanceRef;
- authorityEffect.

These fields are not included in the current CLI JSON envelope.

Candidate branch:
- fix/registry-cli-preserve-complete-findings-2026-12-18
- head: 7410f04dc761873c2380b82455339a10ed71eafb
- 11 commits ahead / 472 behind current main
- Main.kt blob d1af59f3cf18a0a34311daa2fc4c04d4e45943f2

Its renderFinding function emits id, pass, sourcePath, message, observed, expected, provenanceRef and authorityEffect, but omits sourceRef and codepointHex and changes the output from structured JSON to a text line.

Neither renderer preserves the full model. Recommended design is to keep structured JSON and emit every ValidationFinding field, preserving both provenance references and Unicode codepoint detail. Add CLI-level tests asserting all fields survive serialization; do not transplant the old Main.kt wholesale.

## 7. Validator branch lineage summary

| Branch | Ahead / behind main | Disposition |
|---|---:|---|
| fix/mt-reg-validator-known-nested-fields-2026-12-30 | 57 / 855 | Narrow schema property candidate; retain current schema fields and open extensions |
| fix/mt-reg-validator-schema-failure-report-2026-12-29 | 61 / 855 | Failure-report behavior superseded by current main |
| fix/registry-cli-preserve-complete-findings-2026-12-18 | 11 / 472 | Output completeness pattern; needs full JSON field preservation |
| validator/explicit-unresolved-combo-references-2026-12-22 | 0? branch history overlaps current main; schema blob older | Behavior already in current main |
| validator/reconcile-exact-counts-and-strict-yaml-2026-12-21 | one commit beyond explicit-reference branch, no file delta | Checkpoint/history only |
| fix/mt-reg-validator-unresolved-shape-contract-2026-12-11 | older branch | Behavior/tests already present in current main |

Counts are commit graph facts and can move as documentation checkpoints land. Exact branch head and blob SHAs above are the inspected source evidence.

## 8. Next work

1. Diff the nested schema properties and merge only missing known field definitions into a candidate patch; preserve current-main parent and extension fields.
2. Add schema tests for combo_id, mode, banner, owner, theme, arc and each performance dimension, including wrong-type and missing-required cases.
3. Preserve source extension behavior and test that unknown annotations remain accepted where intended.
4. Expand current CLI JSON envelope to include every ValidationFinding field; add serialization tests.
5. Keep current main validator code; do not replace it with the older schema-failure or unresolved-shape branch snapshots.
6. Continue remaining branch families, then produce a final branch-to-main transfer register.

## 9. Evidence limits

Static GitHub source/schema/test/branch inspection only. No builds or tests were executed. No source, schema, CLI, branch or workflow was modified. This checkpoint is documentation-only. HOLD / UNSEALED; authority effect NONE.

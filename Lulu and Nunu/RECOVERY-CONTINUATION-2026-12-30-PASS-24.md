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

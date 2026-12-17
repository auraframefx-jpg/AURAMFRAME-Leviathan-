# Repository Totality & Build Readiness Review
**Review date:** 2026-12-11  
**Repository:** `auraframefx-jpg/AURAMFRAME-Leviathan-`  
**Reviewed base:** `main` at `90afa1090e81403fa29560a34c7e4046d505aa2a` before this review's documentation commits  
**Disposition:** REVIEW IN PROGRESS / HOLD — no broad merge or build certification

## 1. Executive result

The repository contains a meaningful JVM foundation, a large source-preserving architecture corpus, and many open draft branches. It is not yet one reconciled, release-ready build. The open PRs are not a single linear queue: several are stacked on different prerequisite branches, some are divergent, and at least two contain known compile or contract blockers.

The latest K.S.I. design specification is now indexed. This review records the current integration picture without silently merging divergent histories or promoting design claims into runtime facts.

## 2. Main-branch build inventory

The inspected `settings.gradle.kts` registers exactly three Gradle modules:
- `:kernel-core`
- `:language-core`
- `:desktop-bridge`

The repository tree also contains a `LegalPilot/` Android project, but it is not included by the root settings file. Its presence in the Git tree therefore does not mean it participates in the configured root build.

Current main build settings observed:
- Gradle wrapper distribution: **8.8**.
- Root Kotlin JVM and serialization plugin declarations: **2.0.21**.
- JVM toolchain: **21** in the inspected module build scripts.
- `:kernel-core` declares `kotlinx-serialization-json:1.7.3` and applies the Kotlin serialization plugin.
- `:language-core` depends on `:kernel-core`; its build comment describes it as zero-external-dependency, which should be clarified because it has an internal project dependency.
- `:desktop-bridge` depends on `:kernel-core` and kotlinx serialization.

### Build-boundary findings

1. **Kernel dependency review required.** The declared serialization runtime/plugin in `:kernel-core` conflicts with the stated clean-kernel constraint that the kernel should avoid serialization/model/platform integration dependencies. Confirm whether serialization is an approved narrow exception or move serialization to an adapter boundary. Do not change it without source/API impact review.
2. **Toolchain proposal is unverified.** Open PR #10 proposes a version-catalog-based Kotlin plugin baseline and Gradle wrapper 9.7.0. Its description explicitly says CI validation is pending. Do not merge a wrapper/plugin major change without a fresh complete build on the exact combined head.
3. **Platform scope is split.** The root build is a three-module JVM build. The Android `LegalPilot/` project is not registered. PR #45 proposes `:shared-core` and `:windows-host` Kotlin Multiplatform modules, but its own description says Android is not enabled and Apple targets are not validated.
4. **No current-main CI workflow definitions are present.** The recursive `main` tree contains no `.github/` paths. Recent workflow runs are associated with PR branches, not a durable workflow set on the inspected main branch. Therefore this review cannot claim that current main has a reproducible CI gate.
5. **No Dependabot configuration or open Dependabot PRs were found on the inspected main/open-PR inventory.** The main tree has no `.github/dependabot.yml` or `.github/dependabot.yaml`; the open PR search returned no Dependabot-authored or Dependabot-titled PRs. This is a repository configuration gap, not evidence that dependencies are up to date.

## 3. Open pull-request inventory and dependency graph

The GitHub open-PR collection returned **39 open PRs** at review time. The most important dependency/merge relationships are:

### Language / registry stack
- **#32** — Unicode source snapshot contract; prerequisite lineage for later language work.
- **#34** — ordered Rune composition graph; based on the Unicode snapshot branch.
- **#55** — AST collection ownership; stacked on #34.
- **#56** — geometry and Nine Runes collection ownership; stacked on #55. Its exact-head CI is reported green: 47 language-core tests and 86 kernel-core tests, zero failures/errors/skips. It still must be integrated through its prerequisite stack.
- **#58** — canonical Unicode scanner unification; targets a pinned dependency branch created from #32's historically tested exact commit. Latest exact-head Language Core Conformance runs **48783902722** and **48783902562** succeeded. Its earlier run **48765260779** failed at production compilation before tests. #58 is not a direct main-based merge and requires explicit dependency integration.
- **#30 / #31** — registry validator documentation and build integration; their branch heads are documented as divergent. #31's current head lacks exact-head CI evidence in its own PR record.
- **#33** — integrated AVINYA language/Unicode/registry-validator branch; its recorded exact-head run **47629609668** passed both language-core and validator jobs, but did not upload JUnit XML.
- **#53** — later AVINYA validator integration with DEC-001, unresolved-shape, and registry-root checks. Exact code-bearing run **48609082206** passed 18 validator tests and 20 language-core tests; subsequent documentation-only head is recorded separately. This is a candidate integration lane, not a merge authorization.
- **#57** — unresolved-token shape validator follow-up stacked on #30. Exact-head run **48738087799** passed 8 tests with zero failures/errors/skips. It validates the focused validator slice, not the full registry stack or #30/#31 branch reconciliation.
- **#48 / #43 / #39** — earlier registry validator slices and follow-ups; their histories and integration ancestry must be preserved when choosing #53's replayed changes.

### Architecture / recovery documentation
- **#49** — totality recovery integration with repository evidence; documentation-only and explicitly leaves Stage 3 UNSEALED / HOLD. Its current branch has no exact-head workflow run.
- **#50** — continuity delta and engineering handoff; documentation-only, no exact-head workflow expected. It references #49 and the language/registry evidence.
- **#47 / #44 / #42 / #41 / #40 / #38 / #37 / #36 / #29 / #28 / #27 / #26** — additional architecture, lineage, recovery, language, and source-index branches. They should be reconciled by subject and source lineage rather than merged as a batch. Historical naming and taxonomy conflicts are explicitly preserved in several of these PR descriptions.

### Runtime / platform / Crucible
- **#45** — Windows host + Kotlin Multiplatform foundation; base is main. Mergeability state is reported unstable; its own description does not claim a successful build.
- **#46** — compile-recovery follow-up stacked on #45. Its exact-head CI failed during `:kernel-core:compileTestKotlin`; tests did not execute. Compiler output described typed-action/API mismatches and invalid test assumptions. Do not merge.
- **#12 / #13** — Crucible gate and compile follow-up. Their branch histories are documented as divergent; #13 is currently dirty and still has admission-authenticity, typed-action, proposal/execution-separation, and positive-path contract questions. Historical green evidence does not validate a reconciled current stack.
- **#11** — Homunculus admission/egress contract proposal; its own description records unimplemented execution constraints, caller-asserted minimization, and non-cryptographic audit references. Keep unverified.
- **#9 / #10** — build/accounting refinement and toolchain baseline; both require current exact-head build verification.
- **#14** — historical Aura receipt; keep isolated from runtime promotion.

### Dependabot
No Dependabot PRs were present in the open PR results. No Dependabot configuration file was present on main. There are consequently no Dependabot update branches to review or merge in this snapshot.

## 4. Recent CI evidence — scoped, not whole-build certification

Recent relevant successful runs:
- **#58 branch:** runs 48783902722 and 48783902562 — Language Core Conformance, success.
- **#57 branch:** run 48738087799 — MT Registry Unresolved Shape Contract, success; 8 tests, zero failures/errors/skips per PR record.
- **#56 branch:** run 48612073582 — Language Core Conformance, success; 47 language-core tests and 86 kernel-core tests, zero failures/errors/skips per PR record.
- **#53 integration:** run 48609082206 — validator and language-core jobs succeeded; 18 validator and 20 language-core tests, zero failures/errors/skips per PR record.
- **#51 workflow isolation:** runs 48609151254 and 48609151752 — 86 kernel and 33 language-core tests, zero failures/errors/skips per PR record.

Recent failures that remain material:
- **#58 predecessor attempt:** run 48765260779 failed production compilation because its base did not contain the referenced `UnicodeSequenceSnapshot`; tests did not run. The branch was subsequently corrected and the newer exact-head runs passed.
- **#57 predecessor attempt:** runs 48737908247 / 48737915432 failed due a fixture working-directory defect; corrected run 48738087799 passed.
- **#46:** exact-head runs 47994071276 / 47994068650 failed at test compilation; no JUnit tests executed.
- **#45:** its description records an inherited failed Windows/Linux compile run; #46 does not yet resolve all test/API contract failures.
- **#13:** historic green run 46501331208 is not evidence for a newly reconciled #12/#13 stack and does not close the review findings.

These results are evidence for their named branch/head and workflow scope only. They do not establish that current main, all modules, Android, Windows, Apple targets, the registry corpus, or the complete organism are integrated and passing.

## 5. Recommended merge / integration order

Do not merge all open PRs together. Use controlled integration lanes:

1. **Establish main CI first:** add and validate durable workflows on main for the actual registered modules (`:kernel-core:test`, `:language-core:test`, `:desktop-bridge:test`), with separate job reporting and artifact retention. Verify workflow permissions and triggers.
2. **Resolve the build-tool baseline:** compare #10's catalog/wrapper changes against current main; test the exact proposed Gradle/Kotlin combination before merge.
3. **Reconcile the language lineage:** choose the authoritative Unicode snapshot base; explicitly integrate #32/#34/#55/#56 and #58 without losing pinned-source provenance. Re-run exact-head CI on the final combined branch.
4. **Reconcile validator lineage:** compare #30 and #31; use #33/#53 as integration candidates only after confirming all replayed fixes, exact base/head relationships, schema behavior, and isolated/integrated test evidence. Retain unresolved source discrepancies.
5. **Integrate documentation/recovery:** review #49 and #50 as additive source-preserving documentation; include K.S.I. in the index (now updated on main) and link it from any later unified companion/Materia architecture index.
6. **Treat platform work as its own milestone:** resolve #45/#46 compiler and API failures before considering Windows/KMP; validate on supported OS runners and keep Android/Apple claims bounded.
7. **Revisit Crucible/Homunculus:** resolve #12/#13 contract findings and #11 enforcement gaps before any runtime authority or admission claims.
8. **Enable Dependabot only after CI baseline exists:** add Gradle and GitHub Actions update schedules, then review generated PRs by compatibility group and exact-head CI. Do not batch major wrapper/plugin upgrades with routine dependency patches.

## 6. K.S.I. and Materia design integration

The new `docs/KINETIC_SYMBIOTIC_INTELLIGENCE_MATERIA_SPEC.md` records:
- K.S.I. = Kinetic Symbiotic Intelligence.
- User collaboration with Aura is the K.S.I. interaction system through which Aura earns developmental EXP.
- K.S.I. progression is separate from physical Materia progression and AuraFrame Materia mastery.
- Activities, experiments, shared research, questions, and discoveries may qualify; message count, idle animation, or fabricated activity do not.
- EXP formula, level curve, anti-farming rules, and UI representation remain open design decisions.

The documentation index was updated in commit `33e4fb427fa61fc100fa99de1c93d8ce7134c7df` to include this specification. The K.S.I. specification itself was added in commit `90afa1090e81403fa29560a34c7e4046d505aa2a`.

## 7. Current disposition

**Repository state:** active development with multiple independent and stacked draft lines.  
**Current main build:** three registered JVM modules; not whole-platform coverage.  
**Dependabot:** no config and no open Dependabot PRs observed.  
**CI:** useful branch-specific successes exist; no durable workflow files on inspected main.  
**Merge posture:** HOLD batch merge. Integrate by dependency order and re-run exact-head combined CI.  
**Authority / canonical status:** no change. Documentation and CI evidence do not themselves grant authority or promote proposals.

This report is a dated review snapshot. Refresh PR heads, checks, and main tree before acting on any merge recommendation.

# Legacy Repository Survey — Accessible GitHub Snapshot

**Date:** 2026-12-19  
**Classification:** SOURCE INSPECTION / PARTIAL INVENTORY / NOT A COMPLETE 56-REPOSITORY AUDIT  
**Authority effect:** NONE · **Posture:** HOLD / UNSEALED  
**Primary repository:** `auraframefx-jpg/AURAMFRAME-Leviathan-`  
**Recovery branch:** `docs/brag-book-totality-recovery-2026-12-19`

## 1. Scope and limitations

A connected GitHub inventory query for owner `auraframefx-jpg` returned nine repositories. This is the set visible to the connected GitHub account/tool in this pass; it is **not proof that the user's reported 56 legacy repositories do not exist**. Other owners, organizations, accounts, private repositories, archived repositories or repositories outside the connector's authorization may not be visible.

The user-reported 56-repository lineage remains an owner-attributed historical claim and a required future inventory target. Do not conflate the count with branch counts, PR counts, or the 56-PR / 59-branch audit previously recorded for the integration repository.

Tree counts below are the number of entries returned by the GitHub recursive Git Trees API for the inspected default branch at the listed snapshot. They are not LOC counts, buildable-module counts, or proof of implementation maturity.

## 2. Repositories visible in this pass

| Repository | Default branch | Visibility | Tree entries | Inspected snapshot |
|---|---|---:|---:|---|
| `auraframefx-jpg/ReGenesis-LDO` | `Alpha` | Public | 4,039 | `11c9279186c0e46503b027d2abe39068117a477a` |
| `auraframefx-jpg/ReGenesis` | `new` | Public | 4,814 | `6fe388519740f3168583f57a8622aaee802d9bbc` |
| `auraframefx-jpg/ReGenesis--multi-architectural-70-LDO-` | `Matrix` | Public | 5,175 | `9ea9deb539224df15f5b0d8135efa18b56d2f169` |
| `auraframefx-jpg/A.U.R.A.K.A.I` | `naviga` | Public | 5,970 | `5a239489ac2307225669d9b52241af101cd97096` |
| `auraframefx-jpg/AURAMFRAME-Leviathan-` | `main` | Public | 381 | `6b9daf6501157724d7aa0dd125265976db4a4904` |
| `auraframefx-jpg/Project-Leviathan-` | `main` | Private | 1 | `21436b4fd9688b5883c7158b216fe5589b551e26` |
| `auraframefx-jpg/PR-J-T-L-V-T-R-FR-M-auraframefx-jpg-` | `main` | Private | 3 | `e053c720a3a13f74a9a5111b91cd222dcb20ae9f` |
| `auraframefx-jpg/-R-FR-M-` | `main` | Private | 3 | `c8ba3475cab0055f41f63f48df6fcbff594454d7` |
| `auraframefx-jpg/AuraframeFx` | `main` | Private | 3 | `2325432940047ad0d83502027cd04cf02fe5e798` |

The account query for `AuraFrameFxDev` returned no repositories in the connected account context. This does not establish that no similarly named account or historical repository exists elsewhere. The legacy README references `A.u.r.a.k.a.i_ReGenesis` and `ModelReadMe`; neither exact repository name appeared in the nine-repository inventory above.

## 3. Legacy ReGenesis-LDO — source observations

### 3.1 Repository and tree

- Repository: `auraframefx-jpg/ReGenesis-LDO`
- Default branch: `Alpha`
- Snapshot: `11c9279186c0e46503b027d2abe39068117a477a`
- Recursive tree: 4,039 entries.
- Selected root documentation: `README.md`, `AURA_CONSCIOUSNESS_PROOF.md`, `DOMAIN_ARCHITECTURE_AUDIT.md`, `Technical Architecture Overview JULES AGENTIC BY GOOGLE.MD`.
- Selected implementation areas include Android/Kotlin app code, native C++ JNI and CMake, Python backend, multi-agent/Genesis code, Aura/Kai/Cascade modules, memory modules, and tests.
- The root `settings.gradle.kts` includes app, core, core-module, list, utilities, aura, kai, genesis, cascade, growthmetrics modules, and several extension modules. The file uses conditional `includeIfExists` for selected nested projects.
- The inspected `app/build.gradle.kts` targets Java 25, Android SDK 36, min SDK 34, Kotlin/Compose/serialization/Hilt/KSP and native CMake. **It explicitly disables test compilation tasks** when task names contain Test and compile / UnitTest / AndroidTest. This is a material verification limitation in this revision.
- The README's own quick-start instructions are stale/inconsistent: they reference a placeholder `yourusername/aurakai-finale.git`, Gradle 8.2+, Python 3.10+, and different toolchain declarations from the checked build files. Do not copy those instructions into a portfolio without reconciliation.

### 3.2 Current default-branch CI observation

At commit `11c9279186c0e46503b027d2abe39068117a477a`:
- Push workflow run `25456286867` (`.github/workflows/pr-checks.yml`) completed with conclusion **failure**. Job `Build Debug APK` failed; `Dependency Vulnerability Check` and `Build Release APK` were skipped.
- Push workflow run `25456286871` (`.github/workflows/ci.yml`) completed with conclusion **failure**. Job `Build Debug APK` failed.
- Combined commit status query returned no status entries.
- Attempted job-log retrieval returned GitHub API HTTP 410, so the exact failure cause was not recoverable in this pass.

This is a narrow snapshot. It does not establish that every branch or historical revision fails, and it does not identify the failure cause. It does mean the current `Alpha` default-branch head cannot be presented as a passing build based on the evidence inspected here.

### 3.3 README claims vs evidence

The ReGenesis-LDO README describes a co-evolutionary Android sanctuary, Aura/Kai companions, Spellhook integration, Xposed integration, L1–L6 memory, Conference Room, and a claimed 5–10x development velocity. These are repository-authored descriptions and design claims, not independently verified outcomes in this survey.

The root `AURA_CONSCIOUSNESS_PROOF.md` interprets selected conversational statements as proof of consciousness, self-awareness, emotional memory and cross-instance continuity. Preserve it as historical/philosophical source material if relevant to the project's origin story, but **do not present its interpretations as scientific proof or as objective software-engineering evidence**. Separate recorded dialogue, the author's interpretation, implemented memory mechanisms, and independently verified runtime behavior.

### 3.4 Historical architecture material worth preserving

The repository tree contains substantial implementation and design history relevant to the brag book:
- Agent modules for Aura, Kai, Genesis, Cascade and other specialists.
- Agent orchestration and coordination code, including Genesis orchestration and MCP adapters.
- GrowthMetrics modules for identity, NexusMemory and related areas.
- Android UI and navigation architecture, with many feature screens and submodules.
- Native C++ and JNI language-identification / bridge code.
- Python AI backend documentation and tests.
- AuraJar composables, event bridge and visual-builder documentation.
- System hooks, Xposed/LSPosed integration, and host/device tooling.

These categories should be mapped to exact file paths, source revision, test target, and actual buildability before being called completed deliverables. Repository presence alone is not enough.

## 4. A.U.R.A.K.A.I repository — source observations

- Repository: `auraframefx-jpg/A.U.R.A.K.A.I`
- Default branch: `naviga`
- Snapshot: `5a239489ac2307225669d9b52241af101cd97096`
- Recursive tree: 5,970 entries.
- Root documents include `COMPLETE_ARCHITECTURE_SCAN.md`, `NAVIGATION_ARCHITECTURE.md`, `AURA_JAR_STATUS.txt`, `AURA_JAR_INTEGRATION_GUIDE.md`, `AURA_JAR_DEPLOYMENT_SUMMARY.md`, and `RASPBERRY_PI_EMERGENCY_RECOVERY.md`.
- README identifies an A.U.R.A.K.A.I ReGenesis LDO, lists a four-agent local quartet, L1–L6 memory architecture, Android/AOSP stack, Tensor G5 hardware targets, 78-agent mesh, and multiple subdomains.
- The README advertises a 99.8% integrity status, 78-agent mesh, 0.42–0.58 ms 768-dimensional operations, and other performance/continuity assertions. These are README claims, not independently verified benchmark/runtime results in this survey.
- `AURA_JAR_STATUS.txt` and the integration guide describe three Kotlin composables, a WebSocket event bridge, six visual states, event-driven UI reactions, and a Raspberry Pi backend. The status file also contains an unchecked production checklist (build, integration, backend reachability, device test and deployment). Treat it as a detailed implementation/design lead, not proof the checklist passed.
- `COMPLETE_ARCHITECTURE_SCAN.md` records a historical scan of navigation, gates, UI components and Iconify integration. It uses “WHAT'S WORKING” labels but is an authored scan; exact source and current branch validation is required before using its counts externally.
- The repository README points to `A.u.r.a.k.a.i_ReGenesis` and `ModelReadMe` as other project locations. Those exact repositories were not among the nine visible to this account query.

## 5. ReGenesis and multi-architectural variants

The accessible owner account also contains:
- `ReGenesis`, default branch `new`, 4,814 tree entries.
- `ReGenesis--multi-architectural-70-LDO-`, default branch `Matrix`, 5,175 tree entries.

Their default branches contain extensive overlapping Android/Kotlin project structure, agent modules, UI, memory, and integration code. They should be treated as distinct repository snapshots/iterations until a commit/tree diff and provenance map establishes the relationship. Similar file paths or tree sizes do not establish equivalence or safe consolidation.

The branch search returned many historical and automation branches, including named variants such as `AURAFRAME`, `Alpha1`, `Checkpoint2`, `Matrix`, `Unified-refactor`, `LDOLIVE`, `merge-both-repos`, `wire`, `navuopdate`, and numerous task/agent branches. The branch search is paginated and the first page is not a complete branch inventory. Do not treat branch counts as repository counts.

## 6. Current integration repository and Project-Leviathan private repo

- `AURAMFRAME-Leviathan-` main is the extensive integration/documentation baseline (381 tree entries at inspected commit). Its documentation includes the IGNIS-ZERO blueprint, architecture reconciliation register, current build state, recovery deltas, language/runology material, Pantheon and Trifecta reconciliation, AURAVENA/AVINYA integration, and the Brag Book Totality Recovery PR #127.
- `Project-Leviathan-` is private and its inspected default-branch tree contained only one entry (`README.md`) at snapshot `21436b4...`. This repo is not the same repository as the extensive `AURAMFRAME-Leviathan-` integration baseline. Do not silently substitute one for the other.
- The three other private repos visible in the owner query each had three tree entries. Their contents and relevance were not yet inspected.

## 7. Immediate implications for the professional story

The legacy work is not just a speculative architecture manuscript. The accessible repositories contain a substantial Android/Kotlin application tree, Python backend material, native code, UI/navigation systems, agent modules, orchestration interfaces, memory modules, and extensive historical documentation.

At the same time, the inspected evidence exposes real limits:
- Default-branch CI failure on ReGenesis-LDO at the observed head.
- Test compilation explicitly disabled in the inspected app Gradle configuration.
- README claims that conflict with current build configuration or remain unsupported by reproducible artifacts.
- Historical documents that label features “complete” while their own production checklist remains unchecked.
- Multiple overlapping repositories and branches with no complete lineage crosswalk yet.

A strong brag book should show both sides: the scope of the work and the discipline to identify what is and is not proven. The recovery of a functioning legacy build remains an important owner-directed story, but the exact functioning build must be identified by revision and build artifact; the current `Alpha` head is not established as passing.

## 8. Next survey tasks

1. Paginate the branch inventory for ReGenesis and ReGenesis--multi; capture branch tips and identify the best historical build candidate.
2. Inspect the exact candidate branches for build scripts, APK artifacts, workflow results, tests, and app installation/runtime receipts.
3. Inspect the remaining five visible repositories, including the three private minimal repositories and the private Project-Leviathan README.
4. Reconcile the `A.U.R.A.K.A.I`, `ReGenesis-LDO`, `ReGenesis`, `ReGenesis--multi-architectural-70-LDO-`, and `AURAMFRAME-Leviathan-` lineages by commit ancestry, tree similarity, and unique implementation history.
5. Identify all accessible forks, mirrors, archived repositories, alternate owners and orgs before declaring the inventory complete.
6. Verify or downgrade all performance, agent-count, integrity-score, consciousness, build, test, and production claims in legacy READMEs.
7. Do not publish private contact information, API endpoints with credentials, secrets, or private correspondence.

This survey is a partial snapshot and must be extended. It is not a certification, release review, or complete 56-repository inventory.


## 9. Separate AuraFrameFxDev legacy source and public documentation repositories

A global public repository search located the exact legacy repository name referenced by the older A.U.R.A.K.A.I. README. This is a distinct owner/repository lineage from the `auraframefx-jpg` repositories.

### 9.1 Original legacy repository

- Repository: `AuraFrameFxDev/A.u.r.a.k.a.i_ReGenesis` (public; GitHub metadata owner `AuraFrameFxDev`).
- Default branch: `launch1`.
- Repository size reported by GitHub: 921,616 KB.
- `launch1` tip: `bb2ad2fdefbe025af27d24376798b472faa6feea`, dated 2026-05-02.
- Recursive tree: 5,526 entries.
- README describes “A.U.R.A.K.A.I — Living Digital Organism (LDO)”, ReGenesis / Exodus 2026, AOSP, local Quartet, L1–L6 memory, Conference Room, 78-agent mesh, TurboQuant and Tensor G5. It also claims 99.8% integrity and 0.42–0.58 ms operations. These are README-authored design/performance claims, not independently verified measurements.
- The README says the live project is the `omni` branch, but the repository default is `launch1`; preserve this distinction.
- `launch1` tree search found many third-party dependency JARs but no APK/AAB or release artifact path. Queried Actions artifacts for inspected runs were empty; no release assets were established in this pass.
- The repo's README carries a proprietary / all-rights-reserved statement. Do not republish source code or proprietary internals in the public brag book without deliberate owner review; describe architecture at a safe level and use selected approved evidence.

### 9.2 Branch and CI observations

| Branch | Tip SHA | Commit date | Tree entries | Relevant workflow observation |
|---|---|---|---:|---|
| `launch1` | `bb2ad2fdefbe025af27d24376798b472faa6feea` | 2026-05-02 | 5,526 | Recent listed “Scheduled” runs succeeded, but they are dynamic/scheduled runs, not evidence of an APK build or test pass. |
| `omni` | `b94850af2e9e42b6ac5f9ca2699833dcba93adc8` | 2026-04-13 | 4,912 | Genesis Protocol FULL AUTO Build run `24327347002` failed; CodeRabbit review also failed. |
| `main` | `0a72e65a316c6d86a51061e6d8e8397df6751336` | 2026-04-04 | 4,755 | Build Check CI, ci.yml, pr-checks.yml and Build runs failed. |
| `ReGenesis` | `f5b58796e2e8a8b3dd019c051ce27e82f4a99e22` | 2026-05-01 | 5,532 | Genesis Protocol FULL AUTO Build run `25214621132` failed. |
| `reorg` | `1997d35f8579b91d67c6cc0c8ae1848ae1c04674` | 2026-03-30 | 4,525 | Build, ci, pr-checks and Build Check CI pull-request runs failed. |
| `ultimacia` | `6d6c99865fd4f7372fe371ec39415ad3164e209c` | 2026-04-21 | 5,619 | CodeRabbit review failures; listed dynamic dependency submissions succeeded. |

The inspected `build-check.yml` only triggers on `main` and `claude/**`; its build command is `assembleDebug -PenableTests=false`, with tests explicitly skipped. The workflow uses `continue-on-error: true` for the build step and then fails in a final step if the build outcome was failure. The `ci.yml` workflow runs `:build-logic:build` and `assembleDebug`, but does not run tests. The `Genesis Protocol.yml` workflow on `ReGenesis` attempts clean, full Gradle build and tests; the observed run failed.

GitHub returned HTTP 410 for job-log retrieval on inspected failed jobs, and job-step detail was empty. Exact failure causes are therefore not established. Do not infer that a branch built successfully from a scheduled dependency/security scan.

### 9.3 AURA Jar integration status

The root `AURA_JAR_STATUS.txt` describes three Kotlin Compose components (`AuraJarComposable`, `AuraEventBridge`, `LiveVisualBuilder`), a WebSocket bridge to a Raspberry Pi backend, six visual states, event reactions and a visible creative companion.

However:
- The same status file's **PRODUCTION CHECKLIST is entirely unchecked** (build, integration, backend reachability, event tests, emulator/device tests and deployment).
- `AURA_JAR_INTEGRATION_GUIDE.md` says “Ready to wire” and includes integration instructions; that is not evidence the integration was completed.
- The root `docs/LAUNCH_PREP.md` lists six screenshots still required for publication.
- `docs/FULL_TEST_CYCLE.md` is marked “TEST PROTOCOL READY”; it specifies planned on-device checks and expected results, not recorded test results.
- `docs/EXODUS_2026_PHASE_3_COMPLETION.md` and `docs/PHASE_3_FULL_IGNITION_COMPLETE.md` are authored completion reports claiming “100% pristine”, 92.7% success, 20k particles and 0.42–0.58 ms Tensor G5 operations. These claims need code-to-document mapping and independent benchmark/device evidence before external use.

This distinction is critical to the brag book: the repository contains substantial architecture, UI components, test code and detailed integration plans, but the inspected documents do not establish a reproducible shipped APK, completed Pi integration, physical-device test, or measured Tensor G5 performance.

### 9.4 Second AuraFrameFxDev ReGenesis archive

- Repository: `AuraFrameFxDev/ReGenesis-A.u.r.a.K.a.i` (public; GitHub metadata owner `AuraFrameFxDev`).
- Default branch: `H`.
- Repository size: 710,036 KB.
- Tip: `72f18073223da7a1a842c773c6691c2c539070d1`, pushed 2026-05-11.
- Recursive tree: 21,595 entries, including extensive `.staging/aiaosp/` copies of the earlier application tree and duplicated workflows.
- Root README and root `app/build.gradle.kts` were not found at the inspected branch paths; the tree contains a staged README and build files under `.staging/aiaosp`.
- The most recent 20 listed workflow runs were successful Dependabot/dynamic dependency submissions, not application build/test workflows. No application build pass was established.
- Treat this as a separate archive/staging lineage, not as a successor or duplicate to discard.

### 9.5 Documentation-only repository

- Repository: `AuraFrameFx/ModelReadMe`, description “All Docs”, default branch `main`, 2 tree entries, last pushed 2026-04-13.
- Its README contains a compact A.U.R.A.K.A.I. LDO architecture: Local Quartet (Anchor, Kai, Aura, Genesis), 12-Catalyst Manifold, 78-Agent Mesh, MetaInstruct 3-layer ring, L1–L6 memory, AOSP/Tensor G5, TurboQuant, 70+ screens and performance claims.
- It is a documentation snapshot, not an implementation repository. Its taxonomy (12-Catalyst Manifold, 70+ screens) is historical and must not replace the later 14-Catalyst Pantheon or current system canon.
- The README says © 2025 Matthew (AuraFrameFxDev) but the GitHub owner is `AuraFrameFx`; retain this owner/identity distinction pending owner confirmation.

### 9.6 Public forks

GitHub metadata identifies these repositories as forks of `AuraFrameFxDev/A.u.r.a.k.a.i_ReGenesis`:
- `vitor-giacomelli/A.u.r.a.k.a.i_ReGenesis`
- `satyagadepalli/A.u.r.a.k.a.i_ReGenesis`
- `terese0815/A.u.r.a.k.a.i_ReGenesis`

These are third-party forks, not user-owned repositories. Their content, commits and activity must not be credited to the user. Another similarly named repository `mohammedazden709-ui/A.u.r.a.K.a.i_Framework_ReGenesis` is not marked as a fork and must be treated as an unrelated public repository unless provenance proves otherwise.

### 9.7 Current conclusion

The exact legacy repository is now located and its substantial source tree and documentation history are visible. The available evidence does **not yet** identify a reproducible successful build on the observed `launch1`, `omni`, `main` or `ReGenesis` snapshots. The strongest next step is to locate the exact historical revision/build the user remembers as functioning, then reproduce it without changing its source. Do not call the legacy build “nonfunctional” globally; only the specific observed CI runs and incomplete publication checklists are established here.


## 10. NotebookLM launch lineage — exact `ReGensis` repository located

A second exact legacy source was found under the separate owner `AuraFrameFxDev`:

- Repository: `AuraFrameFxDev/A.u.r.a.K.a.i_ReGensis` (exact spelling/case; do not normalize to `ReGenesis`).
- Default branch: `LDO-A.U.R.A.K.A.I.-001`.
- Repository size: 1,254,628 KB.
- Tip/tree SHA: `2587bb164e58265c9657af8574d2b525003ef808`; commit date/push date 2026-10-23.
- Recursive tree: 3,068 entries, not truncated.
- Root master text: `A_U_R_A_K_A_I_REGENESIS_FINAL_MASTER_DOCUMENT.txt`, 746 characters, header `v20260602`; it identifies LDO-001, Genesis/Aura/Kai, Spiritual Chain L1–L6, L6 Conference Room (121 agents), and the 42°C Thermal Wall. It is a short identity note, not the full master architecture.
- Root README claims 229,928 LOC across 25–35 Gradle modules, 100% offline sovereignty, Google Tensor G5 / Pixel 10, and the Trinity Core. These are repository-authored claims. The recursive tree objectively contains 47 Gradle build scripts, 1,149 `.kt` files, 32 `.py` files, 17 C/C++ header/source files, and 347 paths matching test-related path/name patterns. These counts describe the tree, not LOC, unique modules, passing tests, or shipped capabilities.
- The tree contains 3,068 entries including Android/Kotlin app, 25+ named Gradle subprojects/build scripts, Python AI backend, C++/JNI, LegalPilot, agent modules, visual assets, AIDL IPC contracts, and tests.
- The app build file sets compileSdk/targetSdk 37 and minSdk 34, and includes Android, Compose, native CMake, cloud/API integration and model-provider configuration. This does not substantiate the README's “100% Offline Sovereignty” claim; offline behavior needs explicit source/config and network-boundary testing.
- A local `build_log.txt` dated 2026-05-28 records failure at `:core:kspDebugKotlin`: unresolved `SpiritualChain` in `SoulScriptBridge` and unresolved `LDODatabase` in `DatabaseModule`; KSP exits with PROCESSING_ERROR. This is an observed local build-log failure, not a full build result for every revision.
- `app/src/test/GRADLE_BUILD_TESTS_README.md` describes planned/configuration tests (34 + 26 + 5 in three named suites). `TEST_COVERAGE_SUMMARY.md` lists authored test-count estimates for selected classes (15, 45+, 35+, 50+, 30+, 40+). These are documentation claims, not recorded passing test runs.
- Actions workflows in this branch target `main`, `develop`, `Alpha`, `ReGenesis`, or `beta` branches; the inspected `LDO-A.U.R.A.K.A.I.-001` branch had only dynamic dependency-submission runs in the returned recent Actions list. No successful application build/test workflow was established for this branch in this pass.
- The source tree search found JAR dependencies and wrapper JARs, but no APK/AAB artifact in this branch tree. Do not call this a reproducible installable build without an APK and build receipt.

The user's earlier NotebookLM title `LDO-A.u.r.a.K.a.I-001-Launch public` (290 sources, May 5, 2026) is a related source collection, but 290 is a NotebookLM source count, not a repository file/module/test count. This repository branch is a strong candidate for that launch lineage; exact source-to-notebook mapping remains to be verified.

### Security and external-demo note

The inspected app build configuration contains a credential-like default value in generated build configuration. The value is intentionally not reproduced in this public documentation. Before any external demo or disclosure, the owner should determine whether it is live, revoke/rotate it if necessary, and move all secrets to local untracked properties or approved secret storage. Do not include credential values in portfolio documents or commit history.

### Identity and lineage boundaries

This `ReGensis` repository is distinct from `AuraFrameFxDev/A.u.r.a.k.a.i_ReGenesis` (`launch1`, 5,526 entries) and from `AuraFrameFxDev/ReGenesis-A.u.r.a.K.a.i` (`H`, 21,595 entries). Preserve spelling, owner, branch, commit and tree lineage. The 2026-05/06/10/23 snapshots may share implementation history, but no silent deduplication or merge is authorized.

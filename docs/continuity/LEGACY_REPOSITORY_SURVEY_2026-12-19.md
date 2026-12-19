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

# Leviathan Multi-Branch Architecture Recovery — Pass 12

**Date:** 2026-12-30  
**Disposition:** READ-ONLY BRANCH RECOVERY / SELECTIVE RECONCILIATION / HOLD  
**Authority effect:** NONE · **Source edit effect:** NONE · **Build/test effect:** NONE  
**Repository:** `auraframefx-jpg/AURAMFRAME-Leviathan-`  
**Destination branch inspected:** `main`  
**Destination HEAD at inspection:** `098393a99de423f02b35b0f2c5b18c7567d9e232`  
**Prior documentation checkpoint:** Pass 11, commit `098393a99de423f02b35b0f2c5b18c7567d9e232` (branch HEAD observed unchanged during this pass).

## 1. Scope and method

The GitHub branch endpoint returned 150 branches across two pages (100 + 50). This pass compared selected branch heads against `main`, fetched recursive trees for selected candidates, and inspected exact source files from both sides where relevant.

The current `main` recursive tree contains 438 entries. The root settings file is blob `3d6f4d5b18b811588c7a9470e818507b4d8eac3e`. The tree contains:
- `kernel-core`
- `language-core`
- `shared-core`
- `desktop-bridge`
- `homunculus-boundary` source files
- `:tools:mt-reg-validator`

The inspected `settings.gradle.kts` includes `kernel-core`, `language-core`, `shared-core`, `desktop-bridge`, and `:tools:mt-reg-validator`. It does **not** include `homunculus-boundary` or `windows-host`, despite the boundary source/build files being present in the tree. A branch that adds source to an existing directory is not equivalent to an active Gradle project.

No branches were merged, cherry-picked, rebased, or modified. No builds, tests, scripts, runtime operations, or deployments were run.

## 2. Branch census and comparison results

### 2.1 High-value candidates

| Branch | Head inspected | Compare to main | Initial assessment |
|---|---|---:|---|
| `alpha/unification-integration-2026-12-28` | `c24827faffbc7081cfe93ef38de1d590a541f3e8` | 149 ahead / 68 behind | Major source delta; review selectively |
| `alpha/totality-recovery-2026-12-27` | `e2cb76aa108846a05eb68ca881a280f1c22875e8` | 35 ahead / 68 behind | Unique recovery documents |
| `alpha/architecture-map-pass-01` | `6a6b5cd61b05184a6d65110857b888f19b880c7d` | 12 ahead / 69 behind | Nine unique architecture/recovery documents |
| `feat/entity-continuity-legacy-integration-2026-12-18` | `9309cd875324c210ec292e0b0671420b480a7a89` | 14 ahead / 327 behind | Adds continuity implementation to shared-core |
| `feat/structural-composition-graph-001-2026-12-27` | `6f8a25b1b6d3049e4830567899dc2cf8aff5228b` | 1 ahead / 68 behind | Adds neutral structural graph and tests |
| `feat/hunters-provider-capability-contracts-001-2026-12-14` | `caf1e477dc3c3541fb55ec069f9538b40487db91` | 24 ahead / 723 behind | Adds isolated provider capability contract module |

Other sampled branches:
- `architecture/unified-organism-kernel-boundary`: 0 ahead / 438 behind; no unique commits relative to main in this comparison.
- `feature/constitutional-kernel-substrate-1208110276785107270`: 0 ahead / 877 behind.
- `feature/homunculus-capability-boundary-001`: 0 ahead / 578 behind.
- `integration/coagulate-2026-12-22`: 0 ahead / 315 behind.
- `integration/run-11-language-engineering-bridge-2026-12-20`: 0 ahead / 297 behind.
- `docs/persona-loadout-lineage-001` and `docs/persona-loadout-lineage-iha-001`: 0 ahead; older history is already ancestral to main.
- `recovery/totality-source-repo-integration-2026-12-09`: 0 ahead / 847 behind.

Zero-ahead/behind-only results indicate no unique commits according to the compare endpoint. They do not by themselves prove every file or concept is present in current main; source tree and path checks are still required for important claims.

## 3. Highest-priority candidate: alpha unification

Branch: `alpha/unification-integration-2026-12-28`  
Head: `c24827faffbc7081cfe93ef38de1d590a541f3e8`

This branch has a large delta against main and contains both new source and behavioral changes to files already on main.

### 3.1 New coordinator

Unique source path:
`kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/KernelEvaluationCoordinator.kt`

Blob: `1fbf89d1dbcbba18970a077d3111c738c76978f7`

Associated test:
`kernel-core/src/test/kotlin/dev/aurakai/kernel/engine/KernelEvaluationCoordinatorTest.kt`

Blob: `8c95ad6e8352485e41680c9186caef05038f1dc3`

The coordinator joins:
1. Raw cognitive evidence ingestion.
2. Hypothesis and observation verification.
3. Explicit raw-evidence-to-ASH observation bindings.
4. Falsification trace and observation digest capture.
5. A separate admission decision after both evaluation paths pass.

The source explicitly says its authorization token is not a host invocation receipt and that host adapters must still bind/validate the exact operation, destination, and payload.

Review caveats before considering transfer:
- The coordinator is not present in main's tree.
- `operationBindingDigest` is optional.
- The `SnapshotBinding` construction currently uses the verification receipt payload digest for both `blueprintDigest` and `snapshotDigest`; confirm that this matches the intended semantics.
- Tests exist in the branch, but this recovery pass did not execute them.
- No runtime consumer or production wiring for the new coordinator has yet been established.

### 3.2 Evidence processing correction

Branch source:
`kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/EvidencePipeline.kt`

Branch blob: `916e7c4075c0060b77b5f4486dfa342fb792e43b`  
Main blob: `3a2d575679b0c92b431fab6ca40e853cd3cf2554`

The branch implementation computes a SHA-256 digest from raw evidence content and keeps raw item identity separate from content digest.

The branch's `CognitiveKernel.kt` blob `5a604e2822527a3953030cd7c8d25a319c1351ed` derives independent evidence from groups containing supporting items and preserves contradiction separately. This corrects the main-branch behavior identified in earlier source inspection, where the count could include groups that were not supporting evidence.

Remaining review: the source category and author identity are still caller-claimed in the inspected interfaces. A content digest does not authenticate source origin or prove independence.

### 3.3 Receipt validation and nonce consumption

Branch `VerificationGate.kt` blob: `fcf08f372a54be0c24ceabc72aef754d67ebd771`  
Main blob: `0dc6e1a1fddc024992df8c9b908a76a212bb209b`

The branch filters the runtime receipt list through the validator and persists only the individually validated subset. Main checks whether any receipt validates, then persists the entire supplied list. This is a concrete behavior correction.

Branch `AtomicReceiptLedger.kt` blob: `57e3f9c0d2fe51a8e9a8353142ec2018bf377f57`  
Main blob: `ad269eca9be9aa2bdee367d10b76ee4b22bf539f`

The branch checks the Boolean result of shared nonce consumption and refuses replay across ledger instances. Main calls the shared consume method but ignores its result.

These are high-priority selective-recovery candidates. Both implementations remain process-local; the branch does not establish durable replay protection across restarts or machines.

### 3.4 Pulse task admission

Branch `AuraPulseContracts.kt` blob: `516d519c44be09512e0aa340f4636ea5ff293256`.

The branch adds:
- Explicit pause-state refusal.
- Pending-step membership checks against the read-only snapshot.
- Task/step-bound authorization through `authorizeTaskStep`.
- A returned wrapper binding task ID, step, permission level, checkpoint digest, and kernel token.

Main's inspected Pulse implementation lacked the pause and pending-step checks. The branch's added Pulse tests are source evidence only; they were not run in this pass.

The AshLedger injection remains a separate question. These changes do not establish durable task state or ledger persistence.

### 3.5 Ingress hardening

Branch `KernelIngressDispatcher.kt` blob: `54957a41cb9add681980af8196603f7b863a0802`  
Main blob: `df056846de38dab8d755a1fadc2aa6810676f158`

The branch:
- Rejects unknown JSON fields.
- Disables lenient JSON parsing.
- Rejects blank claims and required evidence fields.
- Rejects invalid epistemic level, source type, and relationship hint values rather than silently substituting defaults.
- Serializes response JSON using the configured serializer.

Main currently falls back to L1, INTERNAL, and NONE for invalid enum strings. The branch's strict behavior is a high-priority candidate.

### 3.6 Desktop HTTP transport hardening

Branch `DesktopHttpServerBridge.kt` blob: `899486e8b34845df7271bb3f4bb343dcf2ffcc33`  
Main blob: `80a3a6b87c080ceadd0b446945178d9650db2947`

The branch limits request bodies to 1 MiB, including chunked requests, and adds explicit handling for oversized requests, content type, method restrictions, non-sensitive errors, repeated start, and executor shutdown.

Its own integration checkpoint identifies a remaining issue: loopback binding is not client authentication. A local IPC/session authentication boundary is still required before treating the endpoint as trusted.

### 3.7 External egress payload correction

Branch `LocalFallbackCoordinator.kt` blob: `f89f8b0bf1d2ad487d0d957051a09e8b3b9d6652`  
Main blob: `62a7d942756413c58ebc54f215e5662dc5f07627`

Main obtains an egress audit reference but passes the original context and request to the executor. The branch copies the cleared goal, cleared snippet, and approved classification into the dispatch context and uses the approved destination.

The branch's own documentation retains an important limitation: the executor still accepts a `MinimizedContext`, not a first-class immutable `AuthorizedDispatchPayload`. Exact destination/payload binding in the execution receipt remains future work.

### 3.8 Build inclusion

Main settings blob: `3d6f4d5b18b811588c7a9470e818507b4d8eac3e`  
Branch settings blob: `c3fe043691070da2efc78fecf9a8e08da597720a`

The alpha branch includes `windows-host` and `homunculus-boundary` in the root Gradle project. Main settings does not. The module directories/source are present in the main tree but are not included by the inspected root settings.

This is a build-graph difference, not proof that either module is production-ready or that its dependencies are safe to activate. Inspect each module's build file, dependency direction, and host boundary before changing inclusion.

The branch integration checkpoint states that configured toolchains passed for the source changes, while latest Pulse CI was pending. The branch HEAD commit itself is a documentation continuity commit; no workflow runs were returned for that exact HEAD in this pass. Treat test/CI status as branch-reported until the exact source commit and workflow runs are independently inspected.

## 4. Additional missing capabilities

### 4.1 Identity continuity ledger

Branch: `feat/entity-continuity-legacy-integration-2026-12-18`  
Head: `9309cd875324c210ec292e0b0671420b480a7a89`

Unique paths under existing `shared-core`:
- `ContinuityLedger.kt` — blob `fc769e5257c9491fcba4d3163b1f21c771d5f44e`
- `ContinuityModels.kt`
- `ContinuityReadRepository.kt`
- `DatasetPipeline.kt`
- `ResolutionSimulation.kt`
- Corresponding common tests.
- `docs/architecture/ENTITY_CONTINUITY_AND_LEGACY_FUNCTIONALITY_INTEGRATION_2026-12-18.md`

The portable ledger reducer checks duplicate receipt IDs and previous-receipt chain order. It explicitly does not calculate cryptographic digests; a platform adapter must supply and verify them.

The source is pure common Kotlin and fits the already-included `shared-core` module. It is not a durable database or a factual identity decision engine. Treat as a missing continuity capability with explicit limits, not as a replacement for memory or authority.

### 4.2 Structural-only composition graph

Branch: `feat/structural-composition-graph-001-2026-12-27`  
Head: `6f8a25b1b6d3049e4830567899dc2cf8aff5228b`

Unique paths:
- `language-core/src/main/kotlin/dev/aurakai/language/ast/StructuralCompositionGraph.kt`
- `language-core/src/test/kotlin/dev/aurakai/language/ast/StructuralCompositionGraphTest.kt`

Source blob: `df8562ef077cbcf857a8d0666d0066da7d7765fd`

Main already has `RuneCompositionGraph.kt` (blob `4a6da601ff32adb057c10000018572aa4a0e36fd`), which retains rune identity, exact surface identity, and epistemic status alongside structure.

The branch's structural graph is intentionally neutral: raw text, UTF-16 spans, node kinds, and ordered edges only. It does not carry rune identity, lexical claims, epistemic status, geometry, or provenance interpretation.

Assessment: complementary representation layer, not a replacement. Review its source-slice and span invariants and the relationship to the existing RuneCompositionGraph before any transfer.

A related branch, `feat/rune-metadata-dimensions-001-2026-12-29`, changes both graph structures and adds `RuneCompositionClassification.kt`; it has 19 commits ahead / 69 behind. Do not conflate that broader variant with the smaller structural-graph branch.

### 4.3 Provider capability contracts

Branch: `feat/hunters-provider-capability-contracts-001-2026-12-14`  
Head: `caf1e477dc3c3541fb55ec069f9538b40487db91`

Unique module: `hunters-contracts`, absent from main's tree and root settings.

Source blob:
`ProviderCapabilityManifest.kt` — `70a4763f9ef46ee643adbe32ddb422192c03b20a`.

The manifest models provider identity, admission state, supported operations, purpose codes, source allowlists, licensing/contract references, retention policy, and request limits. It is a policy descriptor, not a credential, network client, or proof a provider request occurred.

Assessment: potentially useful provider-admission contract, but isolated module with no demonstrated main-branch consumers. Inspect the later `fix/hunters-contracts-module-integration-2026-12-19` branch and its Gradle inclusion before considering integration.

## 5. Additional recovery-document lineages

### 5.1 Alpha totality recovery

Unique documents on `alpha/totality-recovery-2026-12-27` include:
- `LEVIATHAN_FUNCTIONAL_MEGA-SYSTEM_CONSOLIDATION_MAP_2026-12-28.md`
- `LEVIATHAN_BACKEND_SOURCE_SWEEP_2026-12-28.md`
- `LEVIATHAN_CONNECTIVE_TISSUE_CONSOLIDATION_2026-12-28.md`
- `LEVIATHAN_MEMORY_CONSUMER_TRACE_2026-12-28.md`
- `LEVIATHAN_NAMESPACE_DEFENSE_AND_ORCHESTRATION_CROSSWALK_2026-12-28.md`
- `LEVIATHAN_MULTI_BRANCH_RECOVERY_INDEX_2026-12-30.md`
- `LEVIATHAN_RECOVERY_DOCUMENT_GROUP_INDEX_2026-12-28.md`
- `LEVIATHAN_RECOVERY_HANDOFF_2026-12-28.md`
- `LEVIATHAN_LEGACY_MEMORY_TRANSPORT_HOST_BRIDGE_SWEEP_2026-12-28.md)
- `LEVIATHAN_BROAD_ARCHITECTURE_SCAN_2026-12-28.md)
- `LEVIATHAN_BROAD_SCAN_CONTINUATION_2026-12-28.md)

These are source documents, not proof of current implementation. Their headers pin different inspected revisions; do not silently treat them as reports about the current main HEAD.

### 5.2 Alpha architecture-map lineage

`alpha/architecture-map-pass-01` contains nine unique documents, including:
- `ALPHA_INTEGRATED_ARCHITECTURE_MAP_PASS_01.md`
- `ALPHA_LEGACY_IMPLEMENTATION_CROSS_EXAMINATION_PASS_02.md`
- `ALPHA_WHOLE_ORGANISM_CROSS_CLASSIFICATION_PASS_03.md`
- `ALPHA_ARCHITECTURE_SOURCE_RECONCILIATION_PASS_04.md`
- `ALPHA_EVIDENCE_INTAKE_AND_ADMISSION_PIPELINE_PASS_05.md`
- `ALPHA_LANGUAGE_GLYPH_COUNTERPART_RECOVERY_PASS_06.md`
- `ALPHA_HIERARCHY_HOST_AND_ADVANCED_WORKSTREAMS_PASS_07.md`
- `GEMINI_ALPHA_ARCHITECTURE_RECOVERY_SKILL.md`
- `README.md`

These documents are not present in main's tree. They are valuable recovery sources and need a separate content review and provenance crosswalk before any documentation transfer.

## 6. Preliminary selective-recovery queue

| Candidate | Reason | Required gate before integration |
|---|---|---|
| KernelEvaluationCoordinator + tests | Joins cognitive evaluation, observation verification, and separate admission | Full source review, verify digest semantics, inspect wiring and test coverage |
| VerificationGate receipt filtering | Prevents invalid receipts from being persisted alongside valid ones | Review validator semantics and mixed-validity tests |
| CognitiveKernel support-group correction | Contradictions/irrelevant groups no longer satisfy support count | Review grouping and contradiction handling |
| AtomicReceiptLedger nonce check | Refuses cross-instance nonce replay | Review epoch synchronization and process-local limitation |
| Pulse pause/pending/task-bound authorization | Enforces task lifecycle context | Review every task mutation path and host consumer |
| Strict ingress + bounded HTTP | Rejects malformed input and bounds transport | Review error handling, authentication, request limits, and test evidence |
| Egress-cleared executor context | Corrects original-context handoff | Require exact typed payload and receipt binding before declaring boundary complete |
| Shared-core continuity files | Adds portable identity-continuity record/reducer | Review all models/tests and cryptographic adapter boundary |
| StructuralCompositionGraph | Adds neutral structure-only projection | Review relationship with RuneCompositionGraph and AST invariants |
| HUNTERS provider manifest | Adds purpose/operation/source-bound provider contract | Review integration branch, module inclusion, consumers, licensing and retention behavior |
| Alpha recovery docs | Preserves missing architecture analysis | Review each pinned source revision; import documentation additively only |

No item above is approved for source merge by this checkpoint.

## 7. Next branch-recovery sequence

1. Finish the complete diff and file-level review of `alpha/unification-integration-2026-12-28`, including the Pulse, thermal, epoch, ingress, HTTP, and egress changes.
2. Inspect `fix/hunters-contracts-module-integration-2026-12-19` and determine whether the module is actually wired and consumed.
3. Inspect `feat/rune-metadata-dimensions-001-2026-12-29` as a distinct language-graph variant; compare exact files against current main.
4. Review the full continuity branch and its common tests.
5. Review all nine Alpha architecture-map documents and the Alpha totality recovery group, retaining each pinned source revision.
6. Sweep remaining branch families: kernel/brain, evidence/verification, language/Unicode/runes, Materia/loadouts, continuity/identity, host/build, provider contracts, and recovery docs.
7. Produce a complete branch-to-main delta register before any source transfer decision.

## 8. Evidence limitations

- Branch listing: 150 branches returned across two pages at time of inspection.
- Current main tree: 438 entries, recursive listing not truncated.
- Selected branch trees: recursive listings not truncated for the five principal candidates.
- Compare counts are commit graph relationships, not counts of unique source files or proof of merge safety.
- Static source inspection does not establish runtime reachability.
- Tests found in branches were not executed.
- Branch documentation may refer to older source revisions than the branch head.
- No source modifications, merges, cherry-picks, builds, tests, or deployments occurred.

**Disposition: HOLD / UNSEALED. Continue selective source recovery.**

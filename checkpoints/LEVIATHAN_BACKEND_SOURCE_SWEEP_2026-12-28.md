# Backend Source Sweep — Evidence, Routing, Admission, Host Boundaries

**Date:** 2026-12-28  
**Disposition:** ACTIVE RECOVERY / SOURCE-INSPECTED / IMPLEMENTATION HOLD  
**Inspected revision:** `d8cfb560c963e5442879d0e5d15c5ec3168aea0f`  
**Scope:** backend-only; no UI surfaces or presentation code.  
**Authority effect:** NONE · **Source edit effect:** NONE · **Test/build effect:** NONE

This is an additive source-level sweep of the target repository. It deepens the connective-tissue consolidation checkpoint with direct inspection of evidence processing, routing, admission, privacy/egress, desktop ingress, build inclusion, and test coverage.

## 1. Highest-priority findings

### SWP-001 — Evidence resolution has two divergent implementations

Source:
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/EvidencePipeline.kt`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/CognitiveKernel.kt`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/RelationshipClassifier.kt`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/IndependenceResolver.kt`

Observed:
- `EvidencePipeline.processEvidence()` computes relationship, independence group, weight, and a placeholder provenance value (`raw.id`).
- `CognitiveKernel.ingest()` separately repeats relationship classification, independence grouping, weight derivation, and digest generation (SHA-256 over raw content).
- The two paths therefore do not produce equivalent evidence records.
- `CognitiveKernel` computes `supporting` representatives but does not use that collection to derive `hasIndependentEvidence`.
- Instead, `hasIndependentEvidence` is set from `groupedRepresentatives.size >= 2`, which counts all relationship classes, including CONTRADICTS, IRRELEVANT, and UNRESOLVED.
- The classifier is currently content-marker-based (substring checks such as “implemented”, “missing”, “contradicts”), not a semantic or source-grounded assessment.
- The independence resolver groups all internally claimed sources together, external audits by author ID, and config sources by author ID. The source category is caller-claimed; it does not independently authenticate origin. The source type is caller-claimed; this code does not independently authenticate it.
- The input `relationshipHint` is accepted by the DSL but not consumed by the inspected classifier.
- The `RawEvidenceItem.timestampMs` and several DSL defaults use wall-clock time.

Consolidation target:
- One evidence-processing pipeline and one resolved-evidence contract.
- Provenance digest is derived from a deterministic byte representation and source identity, not a placeholder ID.
- Relationship assessment carries method, assessor, evidence references, uncertainty, and challenge outcome.
- Independence is based on source lineage and dependency relationships, not a user-supplied type or author string alone.
- Only independently supported evidence can satisfy support thresholds; contradictions and unresolved evidence remain distinct and cannot count as support.
- Hints remain untrusted hints, not assessment results.

### SWP-002 — Verification gate persists unvalidated receipts when any receipt validates

Source:
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/VerificationGate.kt`
- `kernel-core/src/test/kotlin/dev/aurakai/kernel/engine/VerificationGateTest.kt`

Observed:
- `verifiedL4` is true when `any { validator.validateL4(it) }` succeeds.
- Once true, the gate iterates over the entire supplied runtime-receipt list and saves every receipt, not only receipts that individually validated.
- The existing test proves that no receipts are saved when falsification fails, but does not test a mixed list containing one valid and one invalid receipt.
- `verifiedL5` is also an any-valid boolean; the aggregate boolean does not preserve which individual causal receipts passed.
- `PersistenceDisposition.COMMIT` is documented in `EpistemicModels.kt` as “authorized live runtime authority (L4+)”, but the gate returns COMMIT for L1_DOCUMENTED and L2_CORROBORATED when the independent-evidence boolean is true. This is a state-semantics mismatch requiring explicit resolution.

Consolidation target:
- Validate each receipt individually; persist only the exact validated set.
- Preserve validation results and receipt-to-claim/snapshot binding.
- Separate evidence persistence from authority/admission semantics.
- Use distinct outcomes for documented/corroborated evidence and any runtime-authority state; never let a label or persistence flag imply execution permission.

### SWP-003 — Egress-approved payload is not the payload sent to the executor

Source:
- `homunculus-boundary/src/main/kotlin/dev/aurakai/homunculus/privacy/PrivacyAndEgress.kt`
- `homunculus-boundary/src/main/kotlin/dev/aurakai/homunculus/router/LocalFallbackCoordinator.kt`

Observed:
- `EgressFilter.review()` returns an `AuthorizedDispatchPayload` containing destination, classification, minimized goal/snippet, and audit reference.
- In `LocalFallbackCoordinator.attempt()`, the cleared payload is reduced to its audit reference.
- The executor is then invoked with the original `MinimizedContext`, not the `AuthorizedDispatchPayload`.
- The executor signature does not receive the approved destination or the egress-cleared payload.
- The current tests verify that an egress audit reference exists and that a public snippet is stripped in the filter, but they do not assert the exact payload received by the executor.

Consolidation target:
- The only external-dispatch executor contract accepts the exact `AuthorizedDispatchPayload` produced by the filter.
- Destination, payload digest, classification, grant, and audit receipt are bound together.
- It must be impossible for an executor to receive the unfiltered source context through an alternate parameter.
- Add tests asserting exact executor input and proving the original context is never passed to external providers.

### SWP-004 — Desktop ingress silently converts malformed fields into trusted defaults

Source:
- `desktop-bridge/src/main/kotlin/dev/aurakai/desktop/bridge/KernelIngressDispatcher.kt`
- `desktop-bridge/src/main/kotlin/dev/aurakai/desktop/bridge/DesktopHttpServerBridge.kt`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/dsl/KernelDsl.kt`

Observed:
- Unknown target levels silently become L1_DOCUMENTED.
- Unknown source types silently become INTERNAL.
- Unknown relationship hints silently become NONE.
- The payload includes `falsificationSurvived` and `challengeLog`, but the dispatcher does not pass these fields into the kernel DSL; the DSL builder also retains private default values and does not expose a controlled challenge-result input.
- The response JSON is manually interpolated rather than serialized through a JSON serializer.
- The HTTP bridge reads the complete request body without an explicit byte limit.
- It has no authentication or caller identity binding; binding to loopback alone does not authenticate local callers.
- It does not enforce a content-type contract.
- It catches exceptions and returns message text to the caller.
- JSON parsing is lenient and ignores unknown keys.

Consolidation target:
- Strict versioned schema and explicit rejection of unknown enum values, malformed IDs, oversized payloads, and unsupported content types.
- Source identity and caller identity are separate authenticated fields.
- Challenge/falsification evidence is a typed, provenance-bound result, never a caller-controlled Boolean.
- Use structured serialization for responses and safe error codes without leaking internal exception details.
- Add request authentication/authorization, rate limits, bounded body sizes, and explicit lifecycle handling.
- Loopback transport is a locality restriction, not a permission boundary.

### SWP-005 — Routing catalog is not an active scheduler

Source:
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/router/CapabilityRouter.kt`
- `kernel-core/src/test/kotlin/dev/aurakai/kernel/router/CapabilityRouterTest.kt`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/domain/PantheonCatalog.kt`
- `language-core/src/main/kotlin/dev/aurakai/language/OsyncPantheonLoadouts.kt`

Observed:
- `CapabilityRouter` filters a static map and returns all matching node IDs.
- It does not acquire leases, enforce active concurrency, track task lifecycle, dispatch work, cancel, retry, apply deadlines, or reconcile branch outcomes.
- The routing test only verifies one minimal node selection.
- The catalog's `maxActiveNodes <= 3` check constrains a preset's declared value; it does not enforce a runtime three-node sliding window.
- Presets and roster definitions are declarative profiles, not proof that providers are live, connected, or executable.
- The current catalog contains seven presets; the supplied map's five named presets are a subset, not the entire target registry.
- The roster is source data, not an authority principal registry for host operations.

Consolidation target:
- Keep one capability catalog and one scheduler/lease coordinator.
- Treat loadouts as declarative scheduling profiles that resolve to capabilities and constraints.
- Enforce concurrency in the runtime scheduler with observable leases, fairness, timeout, cancellation, and release-on-failure semantics.
- Do not confuse provider matching with successful dispatch or admission.

## 2. Additional source findings

### SWP-006 — The nonce and receipt ledger is process-local and not a durable atomic transaction

Source:
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/verification/AtomicReceiptLedger.kt`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/verification/Stage3Models.kt`

Observed:
- The ledger stores consumed receipts/nonces in in-memory ConcurrentHashMaps and a process-local AtomicLong.
- The nonce companion also maintains a separate process-local consumed set.
- The ledger calls `EpochNonce.consume()` but ignores its Boolean result.
- `EpochNonce.generate()` mixes timestamp and `System.nanoTime()`; it is not a deterministic pure-kernel operation.
- Default ledger timestamps use `System.currentTimeMillis()`.
- `SnapshotBinding` copies observation digests into an unmodifiable secondary property, but the primary constructor property `observationDigests` still references the caller's original list.
- The implementation therefore does not establish durable exactly-once behavior across restart or multiple processes.

Consolidation target:
- Keep pure nonce/receipt validation rules in the kernel.
- Put durable atomic consumption behind an outer transactional ledger interface.
- Make replay state crash-consistent and multi-process safe.
- Deep-copy all constructor inputs and expose only immutable views.
- Distinguish deterministic logical time from host wall-clock capture time.

### SWP-007 — Capability permission contract is useful but does not enforce all declared constraints

Source:
- `homunculus-boundary/src/main/kotlin/dev/aurakai/homunculus/authorization/Authorization.kt`
- `homunculus-boundary/src/main/kotlin/dev/aurakai/homunculus/contracts/CapabilityContracts.kt`

Observed:
- Admission checks capability identity, maturity, risk, grant presence, purpose, expiry, destination, scopes, and risk ceiling.
- Tier 3 uses request-bound confirmation; tier 4 is denied.
- The contract declares `maxInvocations`, `timeoutMillis`, and `requireOwnedHardwareVerification`.
- The inspected coordinator does not enforce invocation counts, execution timeouts, or owned-hardware verification.
- Permission-source values other than NONE are treated as active grants by the evaluator; source-specific proof/validation is not present in this evaluator.
- Capability maturity and descriptor digest are declared, but the evaluator does not validate the digest against a registered implementation artifact.

Consolidation target:
- One policy/admission contract, with source-specific grant verification.
- Enforce invocation budget, deadline/timeout, hardware ownership evidence, locality, data classification, and target binding at the adapter boundary.
- A descriptor is a claim about a capability until implementation identity and current status are independently checked.

### SWP-008 — Module inclusion and source boundaries are not aligned

Source:
- `settings.gradle.kts`
- `kernel-core/build.gradle.kts`
- `homunculus-boundary/build.gradle.kts`
- `desktop-bridge/build.gradle.kts`
- `shared-core/build.gradle.kts`
- `gradle/libs.versions.toml`

Observed:
- Root settings include `kernel-core`, `language-core`, `shared-core`, `desktop-bridge`, and the registry validator.
- `homunculus-boundary` exists in the repository but is not included in root settings. Its sources/tests are not thereby part of the root build.
- `kernel-core` is Kotlin/JVM with JVM 21 target, not KMP commonMain in this inspected branch.
- `shared-core` is KMP with commonMain, but its inspected commonMain contains only a descriptive runtime-host metadata contract.
- The root build selects Java toolchain 27 by default, while several modules explicitly compile to JVM 21. Toolchain and bytecode target must be treated separately and reconciled.
- Serialization is used in `desktop-bridge`, not declared in the inspected kernel-core build file.
- The version catalog contains many Android, root/hooking, cloud, AI, and UI dependencies; their declaration alone does not prove use or kernel leakage.

Consolidation target:
- Explicitly choose module inclusion and ownership before treating a module as integrated.
- Separate toolchain runtime from target bytecode level and pin reproducible build environments.
- Keep the pure kernel dependency graph minimal; verify it from resolved dependency reports, not just source declarations.
- Treat unreferenced modules as source candidates, not active runtime components.

### SWP-009 — Current evidence classification is not yet source authentication

Source:
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/IndependenceResolver.kt`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/RelationshipClassifier.kt`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/domain/EpistemicModels.kt`

Observed:
- Evidence source class is caller-supplied enum data.
- Independence grouping relies on source type and author ID strings.
- Relationship classification relies on simple content marker matching.
- The pipeline does not independently establish repository origin, revision, blob identity, retrieval timestamp, license, or content digest.
- A provenance hash over content alone is not a complete source identity.

Consolidation target:
- Intake adapters establish source identity and retrieval facts.
- Evidence records preserve source URI/path, repository, revision, blob/object identity, content digest, capture time, license, and extraction method.
- Classification and source authentication are separate operations.
- An evidence record's claimed source type cannot authenticate itself.

## 3. Test coverage map and missing gates

Existing tests provide useful starting coverage for:
- internal-source grouping;
- one contradiction marker;
- basic capability matching;
- authorization scope/purpose/destination/expiry/risk checks;
- fallback grant checks;
- classification ceilings;
- one desktop HTTP evaluation path;
- failed falsification blocking persistence.

Not established by the inspected tests:
- mixed valid/invalid receipt persistence;
- evidence support count excluding contradiction/unresolved/irrelevant records;
- relationship-hint tampering and unknown source-type rejection;
- source-authentication and independence-lineage spoofing;
- exact egress payload reaching the executor;
- request size limits and malformed JSON response safety;
- host ingress authentication;
- challenge result integrity;
- invocation limits, timeout enforcement, owned-hardware proof;
- scheduler leases, concurrency ceiling, fairness, cancellation, retry, and release after exception;
- durable receipt/nonce replay prevention after process restart;
- snapshot list aliasing/TOCTOU mutation;
- actual module inclusion and dependency isolation.

Tests have been inspected as source artifacts only. No test command, Gradle build, or runtime process was executed in this sweep.

## 4. Consolidated functional ownership

The inspected components converge on these shared responsibilities:

| Unified responsibility | Existing source contributions | Required convergence |
|---|---|---|
| Evidence intake and source identity | ingress DTOs, raw evidence, source snapshots | authenticated source envelope |
| Evidence resolution | evidence pipeline, classifier, independence resolver, cognitive ingest | one deterministic evidence resolver |
| Verification and receipts | verification engine, verification gate, receipt validators | per-receipt validation and typed verification result |
| Capability discovery | capability router, roster/loadout registries | one capability catalog |
| Scheduling and routing | static router, loadout constraints, host dispatch | one bounded scheduler and lease coordinator |
| Authorization/admission | kernel admission, host admission evaluator | policy evaluation + scoped admission token, with no duplicated authority |
| Privacy/egress | minimization contract, egress filter, fallback coordinator | exact approved payload passed to executor |
| Host ingress | HTTP bridge, JSON dispatcher, Windows adapter | authenticated, bounded, versioned host adapter |
| Replay protection | receipt ledger, epoch nonce | durable transactional replay store outside pure core |
| Build/module boundary | root Gradle settings, module scripts | explicit active-module graph and verified dependency constraints |

## 5. Immediate next sweep order

1. Trace the full proposal → verification receipt → admission token → host executor call chain and reconcile duplicate admission implementations.
2. Inspect all receipt validators, snapshot registries, epoch management, and quarantine call sites.
3. Inspect host ingress, desktop bridge, fallback adapters, and every actual executor invocation.
4. Recover memory providers, DI registrations, and persistence consumers from all source repositories and PRs; distinguish active target code from legacy candidates.
5. Recover orchestration and branch coordination implementations from historical branches and PRs; do not infer the three-node lease scheduler from preset metadata.
6. Inspect language/structural composition changes separately as a specialized capability provider; keep UI out of scope.
7. Inspect all security/thermal/defensive adapters and their data lineage.
8. Build a cross-repository source-to-target matrix before proposing any code movement.

## 6. Evidence boundary

This sweep directly inspected the listed target-repository files at the pinned revision. It did not inspect every legacy repository, every PR diff, every historical branch, or every Library notebook attachment. It did not modify source code, execute tests, run Gradle, or verify runtime behavior.

**Result:** nine additional source-grounded findings, an explicit unified responsibility map, and a prioritized next sweep. The connective system remains a target architecture, not a completed implementation.


## 7. Pull-request and historical test-status correction

The supplied map describes PR #6 as still open/unmerged. Live GitHub metadata shows that **PR #6 was merged into `main` on 2026-11-09**, merge commit `6b8fe16a5393d43dfc6ba8907290d3c61a04787e`. It is not an open PR.

The merged PR included the initial standing-protocol/recovery documents, kernel hardening work, the first desktop bridge, language foundation, and the AURA-PULSE specification/contracts. Its merge status does not mean every gate was permanently closed or every design claim is currently implemented.

The repository's `docs/CONTINUED_WORK_AND_CHECKPOINTS.md` records later historical checkpoints as:
- Phase 2 remediation marked complete, with a reported 69/69 kernel test result.
- Phase 3/4 desktop foundation and language work marked complete, with a reported 84/84 test result.
- AURA-PULSE contracts and integration marked complete, with a reported 90/90 result.
- A later provenance/desktop bridge checkpoint marked complete, with a reported 91/91 result.

These are **historical document-reported results**, not tests executed in this sweep. The current source at the pinned revision must be assessed independently. In particular, current task-step admission gaps, process-local replay storage, receipt-persistence behavior, egress payload forwarding, and ingress validation defects documented in this checkpoint remain visible in the inspected source.

The current repository also contains `AuraPulseContracts.kt`, `PulseTaskContext`, `PulsePermissionLevel`, `PulseAdmissionDecision`, and `AuraPulseGate` inside `kernel-core`. This is an existing kernel-side task/permission gate. It is **not** the same thing as the proposed shared `PULSE` transport envelope. Keep those responsibilities separate when consolidating:
- task/permission policy and step admission;
- shared event/message transport and routing;
- verification receipt;
- execution admission token;
- host-side pre-execution revalidation.

PR #33 and the structural-language stack (#164–168) remain separate open work at the inspected time. Their code must be evaluated at exact head revisions and integrated as a coherent capability rather than merged by title or branch order alone.

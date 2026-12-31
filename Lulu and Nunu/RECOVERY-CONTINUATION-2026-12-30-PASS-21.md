# Leviathan Branch Recovery — Pass 21: Homunculus Boundary Contract and Dispatch Review

Date: 2026-12-30
Disposition: READ-ONLY SOURCE RECOVERY / HOLD / UNSEALED
Authority effect: NONE · Source edits: NONE · Build/test execution: NONE

## 1. Current main and module state

Current main at inspection: 7c7341477005395ede35aeefcc6436891e8934bf.

The following source files exist on main:
- homunculus-boundary/README.md — blob 747c67190c2f59bffee0ed797755bc5ba69dc4a3
- homunculus-boundary/build.gradle.kts — blob 3e0ad5a3cc6a1349faf60da8e248d1a6979b6396
- CapabilityContracts.kt — blob 9405ba0d565cb0a199afbaf10a4b82bf55e99a2b
- Authorization.kt — blob b291a382c66b0ff019f4fcbb311acbd08d601637
- PrivacyAndEgress.kt — blob 92571b1f350b3c9a886d1e3abace09fdccf7286e
- LocalFallbackCoordinator.kt — blob 62a7d942756413c58ebc54f215e5662dc5f07627
- BoundaryContractsTest.kt — blob 6f7c1bf6bdb6047a2f467eef0228861e804eaa25
- LocalFallbackCoordinatorTest.kt — blob 6e0794fe1c003be40962746fdf482b3899135f7d

The module is pure Kotlin/JVM, has no Android dependencies, and does not itself make network calls. It is not included in current root settings.gradle.kts, so its source/tests are not part of the normal root Gradle project graph.

The alpha/unification-integration-2026-12-28 branch includes homunculus-boundary in settings and changes LocalFallbackCoordinator. The fix/register-existing-windows-host-project branch contains the module files but focuses on windows-host and hunters-contracts registration. Do not select an entire settings file from any branch without reconciling all module and workflow dependencies.

## 2. Declared contract model

CapabilityContracts.kt defines:
- ActionRiskTier TIER_0 through TIER_4;
- ExecutionLocality LOCAL_ON_DEVICE / LOCAL_LAN_OWNED / EXTERNAL_NETWORK;
- MaturityState HYPOTHESIZED / PROTOTYPED / DEMONSTRATED / INTEGRATED / RETIRED;
- DataClassification PUBLIC_GENERIC through RAW_SCREEN_SENSITIVE;
- CapabilityDescriptor;
- CapabilityRequest;
- CapabilityProvenance;
- CapabilityResult.

Authorization.kt defines:
- PermissionSource;
- ExecutionConstraints;
- AuthorizationContract;
- AdmissionDecision;
- ConfirmationVerifier;
- AdmissionEvaluator.

PrivacyAndEgress.kt defines:
- RawObservation;
- MinimizedContext;
- AuthorizedDispatchPayload;
- EgressDecision;
- EgressFilter.

LocalFallbackCoordinator.kt defines a primary attempt and a separately authorized local fallback attempt.

The README explicitly limits the module: it produces typed decisions, not execution authority; MinimizedContext is a declaration, not proof of redaction; confirmation must come from a trusted verifier; audit references are correlation identifiers, not cryptographic receipts; and this layer does not implement persistence or Android perception.

## 3. AdmissionEvaluator: checks present

AdmissionEvaluator currently checks:
- descriptor/request capability identity;
- capability maturity;
- unconditional Tier 4 refusal;
- presence of a non-NONE permission source;
- authorization capability identity;
- exact purpose match;
- grant expiry;
- exact destination match;
- requested scopes are within granted scopes;
- requested risk does not exceed grant ceiling;
- requested risk does not understate declared capability risk;
- Tier 3 requires request-bound confirmation.

The default ConfirmationVerifier denies confirmation. This is fail-closed by default.

## 4. Declared constraints without enforcement

ExecutionConstraints declares:
- maxInvocations;
- timeoutMillis;
- requireOwnedHardwareVerification.

Repository code search found these identifiers only in the data-class declaration. No enforcement call sites were found in the current module.

Therefore these are currently descriptive fields, not enforced runtime constraints. Do not claim invocation caps, timeouts, or owned-hardware verification are active merely because the fields exist.

Other contract gaps:
- CapabilityDescriptor.sourceDigest is required to be nonblank but is not verified against a capability manifest or source artifact.
- CapabilityDescriptor.knownLimitations and CapabilityRequest.requestedScope are caller-provided collections without defensive snapshots.
- AuthorizationContract.allowedScopes is also caller-provided and retained directly.
- The evaluator does not bind a capability descriptor to a verified manifest or prove that the permission source is authentic.
- The contract has no execution-locality field, so the grant does not explicitly pin locality independently of descriptor locality.
- No request freshness check is applied to CapabilityRequest.createdAt.
- PermissionSource values other than NONE are accepted; the source does not establish a separate proof path for SYSTEM_POLICY or PLATFORM_PERMISSION.

## 5. Raw observation and egress limitations

RawObservation is only a data class. No redaction or minimization implementation was found in this module.

MinimizedContext requires a nonblank goal and a nonnegative redactionsApplied count, but:
- it does not prove any redaction occurred;
- it does not inspect sanitizedGoal or sanitizedSnippet for sensitive material;
- it does not bind the observation ID to a validated raw observation;
- it trusts the caller-supplied classification.

EgressFilter checks:
- external locality;
- refusal of RAW_SCREEN_SENSITIVE;
- descriptor classification ceiling;
- authorization classification ceiling;
- snippet stripping when the grant is PUBLIC_GENERIC.

It creates AuthorizedDispatchPayload with destination, classification, sanitized goal/snippet and an egress audit reference.

The egress filter does not itself prove that MinimizedContext is actually minimized. This is explicitly acknowledged in the README.

## 6. Current main dispatch bug: cleared payload is not consumed

Main LocalFallbackCoordinator.kt calls EgressFilter.review. When the result is Cleared, it stores only egressAuditReference. It then invokes the executor with the original MinimizedContext, not the AuthorizedDispatchPayload.

Therefore the actual destination and minimized fields in the cleared payload are not the values passed as a typed object to the executor. This breaks the intended review-to-dispatch binding.

Alpha-unification branch LocalFallbackCoordinator.kt blob f89f8b0bf1d2ad487d0d957051a09e8b3b9d6652 copies the reviewed goal, snippet, classification and approved destination into a dispatch context/request. This closes the specific original-context forwarding gap.

Residual: the executor still accepts MinimizedContext, not AuthorizedDispatchPayload. The reviewed payload is copied into a context shape; it is not passed as an immutable first-class authorized dispatch object. The destination/payload binding remains a partial correction.

## 7. Current main fallback coordinator correctness issues

### 7.1 Admitted but unconfigured primary executor

In attempt(), after admission and egress review, the coordinator does:

- invokes executor if non-null;
- otherwise returns text saying execution handler is not configured;
- wraps the result in DispatchAttempt.Succeeded;
- sets CapabilityResult.succeeded = executor != null.

dispatch() returns immediately whenever the attempt is DispatchAttempt.Succeeded, without checking CapabilityResult.succeeded.

Thus an admitted primary capability with no executor produces DispatchAttempt.Succeeded containing CapabilityResult.succeeded=false and prevents the local fallback from being attempted. This is a control-flow/result-state mismatch. Existing tests configure a primary executor and do not cover this case.

### 7.2 Fallback provenance on successful fallback

When a fallback succeeds, the coordinator copies provenance with fallbackTriggered=true and primary attempt audit/block details. It does not set fallbackAttempted=true, leaving the default false even though the fallback handler ran.

The denied fallback path sets fallbackAttempted based on whether a fallback capability was supplied. The success and denial paths therefore report fallbackAttempted inconsistently.

### 7.3 Fallback is a second request, but result is still only local metadata

The coordinator correctly requires a separate local fallback descriptor and authorization contract and refuses LAN/external fallback targets. However, provenance is generated as a deterministic request/time string, not a cryptographic receipt. It is not durable and does not prove an external effect occurred.

## 8. Test coverage and limits

Source tests cover:
- risk tiers and Tier 3 confirmation;
- Tier 4 refusal;
- identity/purpose/expiry/destination/scope mismatch;
- maturity refusal;
- egress classification and raw-sensitive refusal;
- public-generic snippet stripping;
- local versus external egress review;
- primary success and fallback suppression;
- locally authorized fallback after primary block;
- fallback without grant;
- fallback risk ceiling;
- fallback locality;
- fallback purpose/destination binding;
- fallback classification ceiling.

Tests do not currently cover:
- unused ExecutionConstraints enforcement;
- missing primary executor with configured fallback;
- fallbackAttempted on successful fallback;
- caller mutation of collection-bearing contracts;
- a false or fabricated redactionsApplied count;
- sourceObservationId/request binding;
- executor receiving the exact AuthorizedDispatchPayload;
- destination mutation between egress review and dispatch;
- exception/timeout behavior;
- durable invocation counting or provenance.

No tests were run in this recovery pass. Existing test source is not a passing test result.

## 9. Windows host scope and UI exclusion

The current main windows-host tree contains:
- build.gradle.kts;
- src/main/.../windows/Main.kt;
- src/test/.../WindowsHostAdapterTest.kt.

It does not contain a separate production Windows executor/host runtime. Main.kt is a Swing presentation entrypoint. The WindowsRuntimeAdapter lives in desktop-bridge and is a thin OS/runtime descriptor adapter.

UI/presentation remains outside the current functional recovery scope. Activating windows-host would mainly register the presentation wrapper; it does not close the kernel-to-host execution gap. Keep windows-host deferred while reviewing the non-UI host boundary.

## 10. Transfer classification

Homunculus boundary is a real source implementation of admission/egress contracts and a fallback coordinator, but:
- its root build inclusion is absent;
- several declared constraints are not enforced;
- it trusts caller-declared minimized context;
- the cleared payload is not passed as a typed object to the executor;
- fallback result/provenance states contain inconsistencies;
- there is no persistence or host perception pipeline.

Classify as IMPLEMENTED SOURCE / BUILD-EXCLUDED / PARTIALLY ENFORCED / TESTS PRESENT BUT NOT RUN.

Do not treat it as a complete host safety or execution boundary. It is a useful candidate to harden and integrate only after its contracts are reviewed.

## 11. Next actions

1. Decide the typed executor boundary: executor should receive the exact immutable AuthorizedDispatchPayload, not a second MinimizedContext.
2. Add explicit enforcement paths for maxInvocations, timeoutMillis and hardware verification or remove those fields from claims of active control.
3. Bind raw observation → minimization receipt → context → request → authorization → egress payload → execution receipt.
4. Correct primary no-executor handling and fallback provenance flags.
5. Add defensive snapshots to all collection-bearing contract models.
6. Establish cryptographic/durable audit and invocation providers if these records are to support cross-process verification.
7. Keep windows-host UI out of current functional integration; inspect platform adapters separately.
8. Reconcile root settings and test workflow only after module contract review.

## 12. Evidence limits

All findings are static GitHub source/test/tree inspection. No builds, tests, scripts, runtime/device operations, source edits, merges, cherry-picks, rebases, deletions or renames were performed.

HOLD / UNSEALED; authority effect NONE.


# Leviathan Branch Recovery — Pass 21: AURA-PULSE Policy and PHS Boundary

**Date:** 2026-12-30  
**Repository:** auraframefx-jpg/AURAMFRAME-Leviathan-  
**Current main at inspection:** e09c0948f881658b81c5de53dc743365370996de  
**PHS documentation branch:** docs/phs-aura-device-embodiment  
**PHS branch head:** [see live branch ref]  
**PHS branch comparison:** 5 commits ahead / 912 behind main; 3 documentation files  
**Kernel candidate:** alpha/unification-integration-2026-12-28  
**Kernel candidate comparison:** 149 ahead / 108 behind main  
**Disposition:** POLICY SOURCE REVIEW / UI PRESERVED OUT-OF-SCOPE / HOLD / UNSEALED  
**Authority effect:** NONE · **Source edits:** NONE · **Build/test execution:** NONE

## 1. Corrected architecture boundary

The PHS/AURA-PULSE documentation branch contains a useful independent reconciliation. It corrects the over-broad claim that AURA-PULSE is entirely external.

Current main contains a pure Kotlin AURA-PULSE policy/admission implementation in kernel-core. The human-facing presence experience, voice/audio, sensing, Android notification delivery, PHS presentation, telephony and device integrations remain external host concerns.

This matches the current recovery scope:
- retain and review the policy contracts in kernel-core;
- preserve PHS and device/UI documentation as architecture source;
- keep UI, Android, telephony and device implementation out of the current kernel consolidation.

## 2. Current-main AURA-PULSE implementation

Source:
- kernel-core/src/main/kotlin/dev/aurakai/kernel/pulse/AuraPulseContracts.kt
- Blob: 43eafb238695ed31e1b87c13d5756c570e1f2650
- Test: kernel-core/src/test/kotlin/dev/aurakai/kernel/pulse/AuraPulseIntegrationTest.kt
- Test blob: 35b2216650436acfc89b92400945003c3399a189

Current main implements:
- AttentionState: ACTIVE, SELECTIVE, QUIET.
- Six permission tiers L0–L5.
- PulseTaskContext with completed/pending steps, maximum permitted tier, isPaused, isRevoked and checkpoint digest.
- PulseAdmissionDecision: autonomous, requires confirmation, refused.
- AuraPulseGate with task registry, failed-procedure registry, step policy, and kernel admission bridge.
- executeAdmittedProposal calls ExecutionAdmissionGate.authorize and returns AuthorizedActionToken only on an Authorized decision.

### 2.1 Current-main policy gaps

The current-main evaluateStepAdmission checks:
- task exists;
- task is not revoked;
- procedure is not in the failed-procedure set;
- required tier is below L4 and within the task maximum, otherwise it returns RequiresUserConfirmation.

It does not check:
- isPaused;
- whether stepName is actually present in pendingStepsReadOnly.

The data model contains isPaused and a read-only pending snapshot, but those fields are not enforced by this method.

More importantly, evaluateStepAdmission and executeAdmittedProposal are separate entry points. executeAdmittedProposal accepts only a TriggerProposal and VerificationReceipt; it has no task ID, step name, permission tier, or task-policy decision. A caller can reach kernel admission through this method without proving that the task-step policy previously returned ProceedAutonomous. The task-level policy and kernel token are therefore not bound together on current main.

The current task context also exposes the original caller-provided completedSteps/pendingSteps lists. It creates read-only copies, but hasPendingWork reads the original pendingSteps list. Task state and its read-only snapshots can disagree if a caller mutates a retained list reference.

The AshLedger dependency is injected into AuraPulseGate but not referenced by the implementation. Task state and failed-procedure blacklist are process-local ConcurrentHashMaps/sets; durable task continuity and historical failure retrieval are not established by this file.

### 2.2 Current-main tests

The current-main test file contains six test methods:
- AP-005-01 resume unfinished objective;
- AP-005-02 block known failed procedure;
- AP-005-05 routine autonomous work;
- AP-005-06 consequential work requires confirmation;
- AP-005-11 permission revocation;
- AP-005-12 kernel token binding/replay.

The test suite does not cover all sixteen acceptance scenarios in the AURA-PULSE specification. In particular, no current-main test was found for pause refusal, pending-step membership, task-bound operation digest, resource-unavailable checkpoint behavior, conflict preservation, or the PHS notification cases.

## 3. Alpha-unification AURA-PULSE correction candidate

Branch source:
- kernel-core/src/main/kotlin/dev/aurakai/kernel/pulse/AuraPulseContracts.kt
- Blob: 516d519c44be09512e0aa340f4636ea5ff293256
- Test: kernel-core/src/test/kotlin/dev/aurakai/kernel/pulse/AuraPulseIntegrationTest.kt
- Test blob: be20f5b4fe59aa0196ee8fd802088aad9e46120a

The branch:
1. synchronizes task registration, failed-procedure updates, step evaluation and task authorization;
2. refuses paused tasks;
3. requires the step to exist in the immutable pending-step snapshot;
4. adds PulseAuthorizedAction and a typed task authorization result;
5. adds authorizeTaskStep, joining task-step policy with KernelEvaluationCoordinator admission;
6. computes an operationBindingDigest from task ID, objective, step, action, permission level, maximum tier, pause/revocation state, checkpoint digest, completed steps and pending steps;
7. checks that the returned kernel token carries the same operationBindingDigest;
8. returns task ID, step, permission, checkpoint digest, operation digest and kernel token together.

The branch adds three tests beyond the six current-main tests:
- paused task refuses a pending step;
- non-pending step is refused;
- paused task cannot obtain a kernel authorization token;
- plus a task-step policy/coordinator binding test (the branch suite contains nine tests total).

This is a meaningful source-level correction candidate. It is not merged into main. PR #170 remains OPEN / DRAFT and targets alpha/totality-recovery, not main. Exact-head verification must remain SHA-specific.

### 3.1 Remaining alpha limitations

- L4/L5 still return RequiresUserConfirmation without a visible confirmation-proof input or follow-on method in this AURA-PULSE API. No token is issued by authorizeTaskStep for those cases. A separately bound user-confirmation receipt/contract remains necessary.
- The AshLedger constructor property remains unused in the inspected file. Failed procedures remain process-local rather than read from durable ledger evidence.
- The task registry remains process-local.
- PulseTaskContext still exposes original list properties alongside read-only snapshots. The alpha admission path uses the snapshots, but public mutable aliases remain available to other consumers.
- A task-bound token still does not prove host execution or independently verified outcome.

## 4. PHS and AURA-PULSE documentation branch

Branch: docs/phs-aura-device-embodiment  
Current comparison against main: 5 commits ahead / 912 behind; three documentation files.

### 4.1 AURA-PULSE specification

- docs/AURA_PULSE_SPECIFICATION.md
- Blob: 657c4368c5319373c3dbe32d64ebf12b0b419dd4

The v1.3 document:
- distinguishes kernel policy contracts from external presence/voice/sensing/notification/device adapters;
- defines six permission levels and user-confirmation boundaries;
- defines conversational patience, barge-in and quiet/presence states;
- assigns notification relevance/grouping/priority to AURA-PULSE policy and rendering to PHS;
- distinguishes completion from verification;
- records acceptance tests for continuity, failed procedures, contradictions, authorization, revocation, resource-unavailable recovery and notification acknowledgement.

Its proposed PulseNotificationPayload and host contracts are not current repository types. The document explicitly says they must be reconciled against AuthorizedActionToken, AdmissionDecision, VerificationReceipt and existing desktop IPC before implementation. Do not add a parallel token or notification authority model.

### 4.2 PHS personal hub specification

- docs/PHS_PERSONAL_HUB_SYSTEM_SPECIFICATION.md
- Blob: c3a5d9086b2d462aaab9b4cf160115b230889347

This is a 301-line proposed presentation/device interface architecture. It describes panels, status, operations, party/identity, Materia, finance, device tools, notifications, floating interface, event/state models, permissions and acceptance criteria.

It explicitly places PHS outside kernel-core and says UI state, notification, device capability and external services must not become kernel runtime dependencies.

Disposition: preserve and index; UI and device presentation remain out of current kernel transfer scope. The document is design handoff, not evidence that PHS or its adapters are implemented.

### 4.3 Independent reconciliation

- docs/PR22_PHS_AURAPULSE_INDEPENDENT_RECONCILIATION.md
- Blob: b3bad910f623f0367f4d6ab8975516cfdabd4ca3

This 180-line source-based reconciliation is particularly useful because it:
- corrects the mistaken statement that AURA-PULSE is wholly external;
- confirms the existing kernel policy surface;
- separates policy from PHS rendering;
- rejects an unverified parallel admission token;
- keeps host-side token validation immediately before side effects;
- records unresolved identity and module-topology claims as unverified;
- distinguishes reasoning, admission, execution and independent verification.

It also contains historical names and disputed identity mappings. Preserve those in source provenance only; do not use them to assign current functional ownership or rename subsystems.

## 5. Candidate disposition

| Capability | Current main | Alpha candidate | Status |
|---|---|---|---|
| Six-tier permission model | Implemented | Retained | Existing source |
| Task revocation check | Implemented | Retained | Existing source |
| Pause refusal | Field only; not enforced | Enforced | Candidate correction |
| Pending-step membership | Snapshot exists; not enforced | Enforced | Candidate correction |
| Task-policy + kernel admission binding | Separate methods | Unified authorizeTaskStep | High-priority candidate |
| Operation-bound token | Not present in Pulse path | Added | Candidate correction |
| L4/L5 confirmation proof | Decision/prompt only | Still incomplete | Open |
| Durable task/failure state | AshLedger dependency unused | Still unused | Open |
| PHS presentation | Design docs only | Not kernel | Preserve out-of-scope |

## 6. Next work

1. Review Pulse task confirmation proof and revocation semantics before considering the alpha candidate complete.
2. Trace AshLedger consumers and determine why the Pulse dependency is currently unused.
3. Define durable task-state ownership outside kernel-core if needed; keep kernel task admission deterministic.
4. Review the full sixteen AURA-PULSE acceptance cases and map each to a test or explicitly mark unimplemented.
5. Preserve PHS as external UI/host architecture; do not import presentation modules into kernel.
6. Continue branch census and inspect remaining unique code deltas in validator, structural graph, Unicode and host branches.

## 7. Evidence limits

Static GitHub source, branch, documentation and test-file inspection only. No builds, tests, runtime, device, UI or host operations were performed. The test files were not executed in this pass. No source or candidate branch was changed. Documentation checkpoint only. HOLD / UNSEALED; authority effect NONE.

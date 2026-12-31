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

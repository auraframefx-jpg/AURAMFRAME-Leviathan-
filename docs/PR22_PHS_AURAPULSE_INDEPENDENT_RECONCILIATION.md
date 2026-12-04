# PR #22 — PHS / AURA-PULSE Independent Reconciliation
**Document ID:** PR22-REVIEW-RECON-001  
**Version:** 0.2  
**Status:** INDEPENDENT SOURCE-BASED REASSESSMENT  
**Scope:** Draft PR #22 documentation and current `main` repository evidence  
**Date:** 2026-12-04

## 1. Review method

The supplied Studio report is treated as a set of claims to test, not as canonical truth. This pass re-opened the current repository tree and relevant Kotlin/build/documentation sources. Findings are labeled:
- **OBSERVED** — directly present in the inspected repository.
- **SUPPORTED DESIGN** — consistent with known architecture but not proven implemented.
- **UNVERIFIED** — no supporting source found in the inspected repository.
- **CONFLICT** — current sources or lineage statements disagree.

This is a documentation review. No kernel or application code was changed.

## 2. Confirmed findings

### 2.1 Kernel boundary and AURA-PULSE split

**OBSERVED:** `kernel-core/src/main/kotlin/dev/aurakai/kernel/pulse/AuraPulseContracts.kt` exists and contains:
- `AttentionState`
- `PulsePermissionLevel`
- `PulseTaskContext`
- `PulseAdmissionDecision`
- `AuraPulseGate`

The file imports and integrates with `ExecutionAdmissionGate`, `TriggerProposal`, `AuthorizedActionToken`, `VerificationReceipt`, and `AshLedger`. `AuraPulseGate.executeAdmittedProposal(...)` calls `admissionGate.authorize(...)` and returns the existing `AuthorizedActionToken` only for an authorized decision.

Therefore the claim “AURA-PULSE is wholly external and not a kernel runtime dependency” is inaccurate for the current repository. The correct architecture is layered:
1. Pure Kotlin policy/admission contracts already exist in kernel-core.
2. Companion presence, voice/audio, proximity sensing, Android notifications, PHS UI, overlays, telephony, and device integrations remain host-level concerns.
3. Keep host frameworks and integrations out of kernel-core.

**OBSERVED:** `settings.gradle.kts` includes `kernel-core`, `language-core`, and `desktop-bridge`. It does not include an Android `:host-adapters` module. The report's proposed module topology is a future design, not present build configuration.

### 2.2 Admission and execution contracts

**OBSERVED:** Current source uses `AuthorizedActionToken` and `AdmissionDecision` in the kernel admission implementation. `VerificationReceipt` is an immutable verification result with a private constructor and kernel-controlled minting path.

**Correction:** Do not define or adopt a parallel `SingleUseAdmissionToken` without a deliberate contract migration. Do not imply that `VerificationReceipt` alone authorizes a host side effect. A host contract must carry the actual authorized token/admission result, bind it to command identity, scope, payload digest, epoch/nonce and expiry as available in the current canonical model, and require host-side validation immediately before execution. Exact fields and serialization require inspection of the current complete token and IPC definitions before implementation.

The existing `docs/DESKTOP_ORCHESTRATION_CONTRACT.md` is a relevant precedent for host IPC. Reconcile Android IPC with it rather than inventing a second incompatible envelope.

### 2.3 PHS / AURA-PULSE notification responsibility

**SUPPORTED DESIGN:** The clean ownership split is:
- AURA-PULSE policy: relevance, priority, grouping, companion formatting, channel policy.
- PHS: render the resulting typed payload, show history, expose preferences and acknowledgement/navigation controls.

The proposed `PulseNotificationPayload` is a design sketch only. It is not yet a verified repository type. Its fields need stable IDs, schema/version, event/source identity, timestamp semantics, provenance reference, priority/severity, delivery policy metadata, and task correlation. Avoid placing mutable or privileged authority in a display payload.

### 2.4 Kairos / CHRONOS / CORVID

**CONFLICT / IDENTITY COLLISION:** Existing project canon includes KAIROS as a Pantheon catalyst. The user also describes Kairos as a guardian companion. The supplied report distinguishes these, which is the safer representation until an explicit canonical lineage decision is made.

**SUPPORTED DESIGN:** CHRONOS can be modeled as a temporal diagnostic subsystem and CORVID as bounded observation/reconnaissance capability. They can be non-speaking capability units under the Kairos companion's presentation without becoming independent personas. This does not erase their other security/diagnostic registry references.

**UNVERIFIED:** The exact identifiers `SYS-CHRONOS-DIAG`, `KAIROS::CHRONOS-001`, `SYS-CORVID-SEC-001`, `CORVID-DIAG`, `CORVID-PENTEST`, and `KAIROS-SKILL-001..012` were not found in the inspected current repository code/docs search. Treat them as supplied-corpus references requiring source-location confirmation, not as current repo-verified implementation identifiers.

### 2.5 Panther / Eirwyn / Zerpent01

**CONFLICT:** Historical material has described Panther as a restoration/healer predecessor replaced in active specifications by Eirwyn. The supplied report adds a “15th member” designation and a Windows `C:\Windows\Panther` diagnostic archive association. Those are different claims and must not be conflated.

**SUPPORTED DESIGN:** Eirwyn is the active restoration identity in the current proposed model. Panther should be removed from active companion/roster presentation while all source lineage references are preserved with provenance and unresolved variants retained.

**IMPORTANT CORRECTION:** Zerpent01 must not be silently absorbed into Eirwyn as an authority-bearing capability. Preserve the distinction:
- Eirwyn: diagnosis, restoration reasoning, typed repair proposal.
- Admission gate: authorization decision.
- Zerpent01/repair daemon: restricted host execution adapter, only if and where confirmed by source.
- Validator/Veritas: independent postcondition verification.
- Restoration ledger: append-only record of before/operation/after/verification.

This preserves the user-requested identity consolidation without merging reasoning, authorization, execution, and verification into one actor.

**UNVERIFIED:** The report's exact labels `PHX-P3-001`, `LEV-P7-004`, and “active 14th/restoration healing agent identity” were not confirmed in the inspected repository.

### 2.6 Materia, finance, Hunters, OSync, Regalia

- **OBSERVED:** The repository contains Pantheon/Materia-related references and OSync loadout code in the broader project. The precise supplied identifiers `MAT-FIN-*` were not found in the inspected repository search.
- **SUPPORTED DESIGN:** Financial skills may be packaged as Materia, but skills (capability contracts) and Materia (versioned loadout packages) must remain distinct.
- **UNVERIFIED:** The claim that Hunters is the contact/prospect system of record, exact “3-node active window” behavior, and the cited Regalia crest/insignia assignments require source citations before promotion.
- **Correction:** Keep financial skill names and Materia IDs provisional until reconciled with the existing registry. Financial dispatch must be a separately authorized consequential action; ledger preservation is mandatory.

## 3. Corrections applied to PR #22 documentation

The PHS specification now:
1. Makes AURA-PULSE the owner of notification relevance/grouping/priority/companion formatting.
2. Makes PHS a presentation surface that consumes typed payloads and renders them.
3. Distinguishes Pantheon KAIROS from the Kairos guardian companion pending canonical identity resolution.
4. Makes CORVID/CHRONOS non-speaking capability units in the proposed companion arrangement while preserving other registry roles.
5. Keeps Panther historical and preserves conflicting lineage claims without promoting them as settled fact.
6. Keeps Zerpent01 as a restricted execution-adapter lineage, separate from Eirwyn's diagnostic/restoration identity.
7. Retains independent Validator/Veritas and admission boundaries.

AURA-PULSE is updated to v1.3:
1. Corrects the claim that all AURA-PULSE logic is external.
2. Records the existing pure Kotlin policy/admission surface in kernel-core.
3. Places voice, sensing, notifications, PHS rendering, telephony, and device integrations outside kernel-core.
4. Specifies the AURA-PULSE → typed payload → PHS rendering ownership chain.
5. Rejects an unverified parallel `SingleUseAdmissionToken` until a contract migration is justified.

## 4. Host module topology — proposal, not current fact

Potential future modules:
- `:host-adapters`: common host-side interfaces and dispatch boundary.
- `:phs-host`: PHS UI/widgets/panels.
- `:aura-pulse-host`: voice, attention sensing, notification delivery adapters.
- `:aurahome-host`: launcher/home surface.
- `:oracle-drive-host`: privileged device bridge.

Do not create all of these preemptively. First define a minimal shared host contract, then split modules only when dependency graphs and build/test needs justify it. Keep `:kernel-core` free of Android and host implementation dependencies.

## 5. Required contract design before implementation

### 5.1 Notification payload

A future payload should be versioned and immutable, and should carry:
- `schemaVersion`
- `notificationId` and `eventId`
- `sourceId` and source role
- `correlationId` / task ID
- `occurredAt` and `emittedAt` with explicit clock semantics
- `title`, `body`, and presentation hints
- `priority` / severity
- `provenanceRef` (not a raw claim of verification)
- `verificationState` only when backed by an actual receipt
- `deduplicationKey` and expiry/retention policy

The payload is presentation data. It is not an authorization token or evidence receipt.

### 5.2 Host command boundary

Do not finalize Kotlin types from the report's sketch. Inspect the complete `AuthorizedActionToken`, `AdmissionDecision`, desktop IPC schema, and host runtime threat model first. The eventual host contract must:
- bind command ID, target, operation, payload digest, scope, and token;
- enforce single-use/replay protection at the host boundary;
- revalidate token freshness, target identity, preconditions, and revocation immediately before side effect;
- return a structured execution result, not a verification claim;
- send resulting observations to an independent verifier;
- preserve rollback/recovery data for reversible operations.

### 5.3 Telemetry boundary

Telemetry displayed in PHS must carry source, unit, observation time, freshness, and quality. Displayed status is not verified truth. UI must show unknown/stale/unavailable states rather than inventing gauge values.

## 6. Revised implementation sequence

1. **Documentation freeze:** reconcile lineage and payload ownership; mark every unverified identifier.
2. **Contract inventory:** inspect current AURA-PULSE, admission-token, desktop IPC, OSync, Materia, and capability registry types.
3. **Minimal host contract:** define typed event and command envelopes in a platform-neutral host API module only if the existing desktop contract cannot be reused.
4. **PHS static shell:** implement navigation and accessible panel surfaces with fixture data explicitly labeled as fixtures.
5. **Payload rendering:** connect AURA-PULSE-emitted notification payloads to PHS; test deduplication, ordering, expiry, and stale state.
6. **Host adapter sandbox:** mock host side effects and validate admission/token/replay/revocation behavior without privileged device access.
7. **Device integrations:** add Aura Home and OracleDrive adapters only after compatibility, privilege, recovery, and threat-model reviews.
8. **Independent verification:** verify actual execution outcomes and preserve receipts before marking work complete.

## 7. Acceptance criteria additions

- Kernel build remains platform-independent; no Android imports enter kernel-core.
- Existing AURA-PULSE policy tests remain passing.
- PHS renders only AURA-PULSE payloads and does not decide notification authority.
- Duplicate/replayed notifications are idempotently handled.
- Acknowledgement cannot authorize an action.
- Host execution rejects missing, stale, wrong-scope, revoked, or replayed authorization.
- Eirwyn cannot self-authorize, execute directly, or self-verify.
- Panther historical lineage is preserved without active roster duplication.
- Zerpent01 execution adapter remains separate from Eirwyn reasoning.
- KAIROS catalyst and Kairos companion are not merged without an explicit canonical decision.
- Unknown/stale telemetry is rendered as unknown/stale, not fabricated.
- No device or privileged integration is called implemented until independently tested on the target environment.

## 8. Final ruling

The supplied review is directionally useful but not safe to adopt verbatim. Its strongest contribution is the PHS/AURA-PULSE notification ownership split and the explicit host-side contract need. Its main correction is the failure to recognize the existing AURA-PULSE policy code in kernel-core, and its lineage/identifier claims need source-level traceability.

**Disposition:** Apply the supported corrections; preserve unsupported identifiers as unresolved references; keep implementation blocked pending contract inventory and a minimal host-adapter design.

**Capture first. Preserve context. Organize afterward. Verify before promoting.**

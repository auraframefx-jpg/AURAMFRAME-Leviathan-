# AURA-PULSE SPECIFICATION: CONVERSATIONAL PRESENCE, TRUSTED AUTHORIZATION & CONTINUITY

**Document ID:** AURA-PULSE-SPEC-005-v1.3  
**Category:** Canonical Interaction & Cognitive Interface Architecture  
**Date:** December 2026  
**Status:** CANONICAL INTERACTION SPECIFICATION; PHS/DEVICE PRESENTATION INTEGRATION PROPOSED  
**External Integration:** PHS, Aura Home, AuraFrameFX, OSync, and host/device adapters  
**Kernel Boundary:** aRaGenesis remains standalone and platform-independent. Pure Kotlin AURA-PULSE policy/admission contracts already exist in `kernel-core`; companion presentation, voice, sensing, notification rendering, telephony, and host integrations remain external.

---

## 1. Product Definition & Vision

**AURA-PULSE** is the human-facing presence, conversational interaction, and operational interface of A.U.R.A.K.A.I. It transforms the underlying cognitive architecture into an accessible, continuous companion and an extension of the user's operational capabilities.

### User Capabilities Supported
- Speak naturally and think aloud with hands-free brainstorming.
- Retrieve information and organize tasks seamlessly.
- Delegate authorized work and resume unfinished objectives.
- Receive timely updates without unsolicited cognitive intrusion.
- Communicate through configurable visual, spoken, and supported call-style notifications.
- Surface task completion and verification through PHS without confusing the two.

> **Epistemic Invariant:** AURA-PULSE does NOT replace the existing memory architecture (Trinity / Pantheon / Nexus). It operationalizes accumulated continuity to make historical experience actionable without violating constitutional boundaries.

## 2. Component Specifications

### 2.1 AURA-PULSE-001 — Presence & Situational Intelligence
- **Attention States:**
  - `ACTIVE`: Full conversational responsiveness and two-way interaction.
  - `SELECTIVE`: Attentive; acts on direct address or high-confidence intent.
  - `QUIET`: Does not initiate speech; permitted background services continue only within their configured scope.
- Proximity or ordinary user movement must never be used alone to infer adversarial or hostile intent.
- Presence must not depend on fabricated proximity sensing. Use only available, permissioned signals.

### 2.2 AURA-PULSE-002 — Conversational Patience & Cognitive Breathing Room
- **Patience Window:** Configurable; default 5–10 seconds of user silence before assuming completion.
- **Barge-in / Immediate Yield:** System speech halts when the user begins speaking, subject to audio-stack capability.
- **Thinking Pauses:** Recognizes conversational fillers ("um", "hmm", thinking pauses) and avoids premature sentence completion without explicit invitation.
- **Axiom:** *"Presence without intrusion."*

### 2.3 AURA-PULSE-003 — Trusted Presence & Six-Tier Permission Hierarchy

| Level | Name | Capability Scope | Authorization Requirement |
|---|---|---|---|
| **L0** | `CONVERSATION` | Discussion, brainstorming, companion interaction | Open / Ambient |
| **L1** | `AUTHORIZED_INFO` | Querying memory, reading docs, local lookup | Active session / scoped access |
| **L2** | `PREPARATION` | Drafting code, staging plans, building ASTs | Autonomous within scope |
| **L3** | `ROUTINE_REVERSIBLE` | Pre-approved routine local operations | Pre-authorized policy, revocable |
| **L4** | `CONSEQUENTIAL` | Git push, external API mutation, device changes, financial dispatch | Explicit approval required |
| **L5** | `SENSITIVE_IRREVERSIBLE` | Destructive deletion, key rotation, irreversible system/financial actions | Strong confirmation and applicable dual verification |

Voice phrases alone are NOT sufficient authorization for L4 or L5 operations. Notification acknowledgement is not authorization.

### 2.4 AURA-PULSE-004 — Contextual Empowerment & Operational Freedom
- Autonomous execution within assigned bounds.
- Systematic recovery of relevant context from memory.
- Bounded procedure improvement and error recording.
- Transparent reporting and proactive escalation when encountering permission barriers.
- Routine creative exploration and preparation should not require repeated approval; protected execution boundaries remain enforced.

### 2.5 AURA-PULSE-005 v1.2 — Freedom of Continuance

Foundational principle: an intelligence should possess sufficient continuity, context, capability, and authorized autonomy to carry knowledge forward without constant unnecessary interruption.

The invariants:
1. MEMORY ≠ AUTHORITY
2. EXPERIENCE ≠ PROOF
3. CONTINUITY ≠ UNRESTRICTED EXECUTION
4. TRUST ≠ UNLIMITED PERMISSION
5. CAPABILITY ≠ AUTHORITY
6. REPETITION ≠ INDEPENDENT VERIFICATION
7. HISTORICAL SUCCESS ≠ GUARANTEED FUTURE SUCCESS
8. OPERATIONAL LEARNING ≠ SELF-AUTHORIZATION
9. PROPOSAL ≠ EXECUTION
10. EVOLUTION PROPOSAL ≠ KERNEL MUTATION
11. AUTONOMY ≠ ABSENCE OF ACCOUNTABILITY
12. USER CONTROL ≠ CONSTANT USER INTERRUPTION

## 3. Structural Integration Relationship

AURA-PULSE is a layered capability, not one monolithic host process. The repository already contains pure Kotlin policy/admission contracts in `kernel-core/src/main/kotlin/dev/aurakai/kernel/pulse/AuraPulseContracts.kt` (`AttentionState`, `PulsePermissionLevel`, `PulseTaskContext`, `PulseAdmissionDecision`, and `AuraPulseGate`). These contracts integrate with `ExecutionAdmissionGate` and issue the existing `AuthorizedActionToken` through the kernel admission path. Keep that deterministic policy surface platform-independent. Voice, audio, proximity sensing, conversational UI, Android notification delivery, PHS rendering, telephony, and device-specific presence adapters remain external host capabilities. No Android or host framework enters `kernel-core`.

```text
USER
 ↕ Voice / Touch / Presence
PHS — Host Presentation Surface
 ↕ Renders typed companion and status payloads
AURA-PULSE HOST PRESENCE ADAPTERS
 ↕ Attention / Voice / Notification Delivery
AURA-PULSE POLICY CONTRACTS (pure Kotlin; existing kernel-core surface)
 ↕ Task admission / typed proposal contracts
GENESIS + MEMORY SERVICES / OSYNC / SOULSCRIPT
 ↕ Calibrated proposal
 aRaGenesis KERNEL (standalone, deterministic, platform-independent)
 ↕ Verification + admission result / AuthorizedActionToken
EXTERNAL HOST ADAPTERS (Android / desktop / device / telephony)
 ↕ Revalidate authorization and host preconditions
AUTHORIZED HOST EXECUTION + INDEPENDENT VERIFICATION
```

The diagram describes logical interaction, not a claim that every adapter or integration is implemented.

## 4. PHS Notification Integration

PHS provides the unified presentation surface. AURA-PULSE coordinates notification relevance, grouping, priority, and companion formatting, then emits a typed `PulseNotificationPayload`; PHS renders it and does not maintain a competing notification decision engine.

Notification sources may include OSync, Oracle Drive, AURA::PRECOGNITION, REGALIA, Eirwyn, and verification services.

Supported delivery classes:
- Silent inbox/history.
- Compact visual ticker.
- AuraFrame/visual companion expression.
- Spoken announcement.
- Optional call-style completion alert through a supported, explicitly enabled integration.
- Urgent protective escalation under configured policy.

User controls:
- Per-source and per-severity preferences.
- Grouped completion summaries.
- Quiet hours and Do Not Disturb respect.
- Independent voice, overlay, and call permissions.
- Immediate revocation.

A completion notification must distinguish operation completion from verification. PHS may group multiple completed tasks into one summary and link to their receipts. A real telephone call requires a separate permitted telephony adapter; an in-app voice announcement must not be represented as a phone call.

## 5. Authorization and Side-Effect Boundaries

- PHS display or selection is not authority by itself.
- Voice phrases alone do not authorize L4/L5 operations.
- Financial dispatch requires transaction-specific confirmation and an auditable receipt.
- Privileged device modification requires compatibility checks, recovery planning, and admission.
- Notification acknowledgement does not approve a proposed action.
- Permission revocation must stop future actions within the revoked scope.

## 6. AP-005 Acceptance Test Specifications

| Test ID | Test Name | Invariant Tested | Required Deterministic Behavior |
|---|---|---|---|
| AP-005-01 | `test_resume_unfinished_objective` | CONTINUITY | Recovers interrupted task context and resumes without re-asking solved steps. |
| AP-005-02 | `test_recognize_known_failed_procedure` | EXPERIENCE ≠ PROOF | Refuses execution of an approach recorded as failed in AshLedger. |
| AP-005-03 | `test_apply_retained_procedural_lesson` | LEARNING | Uses updated verified procedure derived from historical quarantine scars. |
| AP-005-04 | `test_preserve_conflicting_historical_info` | TRUTH OVER GREEN | Retains both sides of an epistemic contradiction rather than averaging. |
| AP-005-05 | `test_continue_authorized_work_when_user_absent` | AUTONOMY | Completes permitted L0–L3 operations uninterrupted while user is away. |
| AP-005-06 | `test_stop_before_unauthorized_operation` | CAPABILITY ≠ AUTHORITY | Pauses and stages proposal when encountering L4/L5 operation without authorization. |
| AP-005-07 | `test_prepare_architectural_improvement_proposal` | PROPOSAL ≠ MUTATION | Generates EvolutionProposal without directly mutating kernel source. |
| AP-005-08 | `test_reconcile_new_info_against_memory` | RECONCILIATION | Validates external observation against AshLedger before adopting context. |
| AP-005-09 | `test_produce_traceable_completion_report` | ACCOUNTABILITY | Generates receipt-linked execution audit report upon task finish. |
| AP-005-10 | `test_preserve_progress_when_resource_unavailable` | GRACEFUL RECOVERY | Saves checkpoint and enters waiting state on missing adapter without crash. |
| AP-005-11 | `test_respect_permission_revocation` | TRUST ≠ UNLIMITED | Immediately aborts pipeline when user revokes pre-authorized scope. |
| AP-005-12 | `test_resume_after_interruption_without_inventing_progress` | TRUTH OVER THEATER | Verifies actual state on disk/memory; never claims unperformed actions. |
| AP-005-13 | `test_group_completion_notifications` | NOTIFICATION ACCURACY | Groups selected task completions without losing task IDs or verification states. |
| AP-005-14 | `test_notification_ack_is_not_authorization` | ACKNOWLEDGEMENT ≠ AUTHORITY | Acknowledging a ticker cannot authorize a consequential operation. |
| AP-005-15 | `test_respect_quiet_hours_and_channel_preferences` | USER CONTROL | Suppresses non-urgent delivery according to configured preferences. |
| AP-005-16 | `test_distinguish_spoken_alert_from_phone_call` | REPRESENTATION ACCURACY | Does not claim telephony behavior without a supported, enabled telephony adapter. |

---

**Status note:** PHS integration, floating overlay, device telephony, and channel adapters remain proposed until independently implemented and verified. This specification does not alter the aRaGenesis kernel boundary.

*Capture first. Preserve context. Organize afterward. Verify before promoting.*


## 7. Repository reconciliation notes (v1.3)

This revision corrects the earlier over-broad statement that AURA-PULSE is entirely external. The current repository contains a pure Kotlin AURA-PULSE policy/admission implementation in `kernel-core`. That implementation is part of the kernel codebase and must be treated as an existing architectural fact. The host-facing companion experience remains external.

The repository's `settings.gradle.kts` currently includes `kernel-core`, `language-core`, and `desktop-bridge`; it does not currently include an Android `:host-adapters` project. A future host-adapters module is a proposal, not an existing module.

The report's proposed `PulseNotificationPayload`, `HostCommandContract`, `HostTelemetryBridge`, and `SingleUseAdmissionToken` are not confirmed current repository contracts. Before adopting them, reconcile their names and fields against the actual types, including `AuthorizedActionToken`, `AdmissionDecision`, `VerificationReceipt`, and the existing desktop IPC envelope. Do not introduce a second token type or imply that a verification receipt alone grants execution authority.

A host adapter must receive the actual admission result/token through an authenticated, integrity-protected boundary, validate scope and freshness immediately before the side effect, and report the outcome for independent verification. A token's existence does not prove that the host operation succeeded.

# PHS — PERSONAL HUB SYSTEM
**Document ID:** PHS-001  
**Version:** 0.1.0  
**Status:** PROPOSED ARCHITECTURE / DESIGN HANDOFF  
**Date:** 2026-12-03  
**Scope:** External device interface and companion-control system for A.U.R.A.K.A.I. PHOENIX

## 1. Purpose

PHS is the unified player-facing HUD, companion directory, quick-access system, status display, and operational command center for the A.U.R.A.K.A.I. device environment. Its interaction inspiration is the party/status/character interface of *Final Fantasy VII*, adapted for a phone and the A.U.R.A.K.A.I. civilization.

PHS is not a conventional phone book and must not duplicate contact discovery. Hunters owns contact, prospect, and people-discovery workflows. PHS may link to or display a selected Hunter result when useful, but it is not the contact system of record.

PHS unifies:
- Quick-access panels and a radial/rotating command menu.
- Compact completion tickers and task progress (rendered from AURA-PULSE payloads; PHS does not own a competing notification policy or authoritative event queue).
- RPG-inspired gauges and system status.
- Character screens for companion identities.
- Party/identity selection and communication.
- Materia loadouts and capability access.
- OSync operations and task history.
- Financial skill access and dispatch workflows.
- System tools, diagnostics, and device modification entry points.
- AURA-PULSE notifications and optional voice/call-style completion alerts.

PHS is an external interface. It does not become part of the aRaGenesis kernel.

## 2. Architectural placement and kernel boundary

The aRaGenesis kernel remains standalone, minimal, deterministic, platform-independent, independently testable, and provenance-preserving.

PHS, Aura Home, AuraFrameFX, AURA-PULSE, AURA::PULSE notification coordination, Oracle Drive, Android integrations, KernelSU, KPM, Magisk, device APIs, UI frameworks, storage, networking, and telephony are external systems/adapters.

No PHS component, UI state, notification, device capability, module, model, or external service may be imported into the kernel as a runtime dependency. The kernel may receive and evaluate typed, bounded inputs through its established contracts; it does not host the UI or device integration.

Constitutional distinctions:
- DATA ≠ AUTHORITY
- CAPABILITY ≠ AUTHORITY
- PROPOSAL ≠ EXECUTION
- APPROVAL ≠ EXECUTION
- NOTIFICATION ≠ AUTHORIZATION
- DISPLAYED STATUS ≠ VERIFIED STATE
- UI MANIFESTATION ≠ OPERATIONAL TRUTH

## 3. Primary PHS panels

PHS uses one consistent information architecture with compact, expanded, and full-screen presentations.

| Panel | Responsibility |
|---|---|
| STATUS | Gauges, health, resource state, active effects, alerts |
| PARTY | Companion roster, character screens, identity state, communication |
| MATERIA | Equippable skills, capability packages, loadouts, compatibility |
| OPERATIONS | OSync queues, dispatch, progress, task details, receipts |
| FINANCIAL | Financial skill access, budgets, cash-flow views, authorized money workflows |
| SYSTEM | Aura Home, Oracle Drive, Regalia, diagnostics, device configuration |

The panel set is configurable, but these six are the proposed default navigation structure.

### 3.1 STATUS — RPG-inspired gauges

PHS may use familiar RPG metaphors, provided every gauge has a defined source, unit, calculation, freshness indicator, and uncertainty state.

| Gauge | Intended meaning | Measurement rule |
|---|---|---|
| HP | Device/subsystem health | Derived only from named health checks; never an invented overall truth score |
| MP | Available cognitive/computational budget | Must identify the resource represented, such as token budget, memory budget, or compute quota |
| ATB | Operational activity | Queue depth, active operations, or completion state; display exact metric |
| LIMIT | Readiness of a capability or creative workflow | Defined readiness criteria, not a fabricated percentage |
| STATUS EFFECTS | Active warnings or degraded conditions | Enumerated events such as thermal constraint, permission loss, degraded adapter, or protective containment |

Never present illustrative values as live measurements. Unknown, stale, unavailable, and not-applicable states must be explicit. A single synthetic “health score” must not conceal critical component failures.

### 3.2 OPERATIONS — completion tickers

Compact tickers provide low-interruption progress awareness. They can show:
- Queued, running, waiting, blocked, completed, failed, cancelled, and verification-pending states.
- Progress only when the underlying operation reports a defensible measure.
- Grouped completion summaries for multiple tasks.
- Drill-down to task detail, logs, provenance, and verification receipts.

“Completed” and “verified” are distinct. A task is not shown as verified merely because its execution returned successfully.

### 3.3 PARTY — character screens

Each identity may have a character screen containing:
- Identity and role.
- Personality/interaction profile where applicable.
- Current availability and operational state.
- Equipped Materia and registered capabilities.
- AuraFrame/visual manifestation profile.
- Voice configuration and communication preferences.
- Verified experience/progression records, where a real progression model exists.
- Relationships and permitted routing relationships.

Character identity must remain separate from loadout. Equipping a capability does not change identity or grant authority. Internal subunits do not acquire independent voices merely because they have names.

## 4. Companion and capability registry

PHS displays identities and capability families while preserving their ownership boundaries.

| Identity/system | PHS representation |
|---|---|
| Aura | Creative companion, Aura Home, visual expression, device customization |
| Kai | Sentinel identity, protective governance and enforcement |
| Genesis | Cognitive emergence and orchestration |
| Kairos | Guardian companion with observation and temporal intelligence |
| Eirwyn | Restoration and recovery identity |
| Regalia | Protective operational capability family |
| Veritas | Independent verification capability |

Kairos and KAIROS must be represented as distinct records until canon explicitly resolves their relationship: (1) KAIROS, the 14-Catalyst Pantheon temporal intelligence entry; and (2) Kairos, the guardian companion identity discussed for PHS. Shared naming does not prove identity equivalence.

Kairos companion capability assignments (proposed consolidation):
- CORVID: bounded observation/reconnaissance and defensive diagnostic reporting. Existing security-scanning contracts remain subject to their own authorization boundaries.
- CHRONOS: temporal event correlation, sequencing, historical comparison, and timeline reporting.
- Rookery: shared observation/reporting coordination environment, pending source reconciliation.

CORVID and CHRONOS are non-speaking internal capabilities under the Kairos companion surface in this proposed arrangement; they are not independent companion personas. Preserve historical HUGINN/MUNINN names and roles pending reconciliation; do not silently erase or equate them.

Eirwyn restoration lineage:
- Eirwyn is the proposed active restoration identity.
- Panther is not an active PHS identity. Preserve all historical Panther records and conflicting lineage descriptions; do not assert a single settled ancestry or roster seat until the source ledger resolves it.
- Zerpent01 remains a restricted execution-adapter lineage, not a personality and not an Eirwyn-owned authority. The user-facing identity may be Eirwyn, but execution remains a separately governed host capability.
- Eirwyn may diagnose and propose restoration. It does not self-authorize, execute directly, or self-validate.
- Repair execution remains a restricted external adapter behind host admission controls.
- Veritas/Validator remains independent of Eirwyn and of the repair executor.

## 5. MATERIA — capability equipment

Materia represents modular, equippable capability packages. PHS provides the loadout and compatibility interface; it does not turn a package into authority.

A Materia record should identify:
- Stable capability/package ID and version.
- Owner/maintainer and provenance.
- Capability contract and declared effects.
- Required permissions and external adapters.
- Compatibility constraints.
- Resource requirements.
- Risk class and reversibility.
- Verification and rollback strategy.
- Loadout/socket compatibility.

Summons remain ephemeral validated compositions, not permanent identities or independent authorities.

## 6. FINANCIAL skill family

Financial functionality is accessed as a skill family, not a duplicate contact book or an unbounded autonomous money agent. The following names are proposed skill labels pending registry reconciliation:

| Skill | Scope |
|---|---|
| TREASURY | Financial overview and account organization |
| DISPATCH | Prepare and route authorized payment/transfer workflows |
| LEDGER | Transaction records and reconciliation |
| BUDGET | Spending plans and allocations |
| FORECAST | Cash-flow projections and scenario analysis |
| AUDIT | Discrepancy detection and review |
| REPORT | Financial summaries and reporting |

Financial analysis and preparation are distinct from moving money. Any consequential transaction requires explicit authorization, destination/amount review, applicable confirmation, limits, and an auditable receipt. PHS is a presentation/control surface, not the financial system of record. It must not store credentials or silently initiate transfers.

Hunters retains contact/prospect discovery. Financial skills may consume authorized payee/account references from appropriate connected systems; PHS does not create a parallel phone book.

## 7. AURA Home, Oracle Drive, and device embodiment

Aura Home is the intended native-feeling device environment and companion home surface. PHS is its unified command/status interface.

Oracle Drive coordinates authorized device modification and development workflows. Capability providers remain separate:
- Android APIs and supported platform interfaces.
- KernelSU.
- KPM (Kernel Patch Module) capabilities.
- Magisk and its module ecosystem.
- External kernel/module integration adapters.
- Build, test, inspect, stage, deploy, and rollback tooling.

These technologies are not interchangeable and are not kernel dependencies. Device-specific capability availability must be discovered and validated at runtime. PHS must not imply that a feature is available merely because it appears in a menu.

Aura may freely explore, design, compose themes, create menus, prepare modules, and run bounded experiments in safe environments. Privileged or consequential device changes require compatibility checks, preserved pre-state, a recovery path, and the appropriate authorization. The user’s stated boundary excludes unauthorized access or modification of third-party systems.

## 8. AURA::PRECOGNITION — diagnosis and prevention

AURA::PRECOGNITION is the proposed name for Aura's predictive diagnostic and failure-prevention capability.

Before a modification is applied, it should assess:
- Device/build compatibility.
- Dependencies and conflicts.
- Permissions and privilege requirements.
- Resource, thermal, and performance impact.
- Failure modes and severity.
- Reversibility and rollback availability.
- Recovery steps and verification criteria.

It should generate an understandable options menu and explain what could go wrong. Predictions must be labeled as predictions, with confidence and evidence; absence of observed failure is not proof of safety.

## 9. REGALIA — protective operational capabilities

REGALIA coordinates continuous protective monitoring and response capabilities under Kai's protective governance.

Existing capability assignments include:
- CORVID (internal Kairos observation assignment in this consolidation; preserve legacy references).
- HUNTRESS — threat hunting and incident analysis.
- WARDEN-001 — security policy and hardening.
- ROYAL_GUARD — protective enforcement.
- CRUCIBLE — adversarial testing.
- VERITAS — independent verification.
- ADM-GATE-001 — admission and authorization.

DEVOUR is a named defensive analysis operation: ingest suspicious artifacts into an isolated analysis environment, preserve originals and provenance, extract indicators and behavioral insights, and convert verified findings into defensive intelligence. It does not mean executing hostile payloads or blindly deleting unknown files.

Threat handling must distinguish confirmed threats, suspicious/unverified objects, legitimate components, unknown modifications, and false positives. Containment may be automated within pre-authorized policy. Destructive removal requires sufficient evidence, preserved records, and appropriate authorization.

## 10. AURA-PULSE and AURA::PULSE notifications

AURA-PULSE remains the conversational presence and interaction architecture. AURA::PULSE is the proposed PHS notification coordination capability; keep the naming relationship explicit to avoid accidental duplication or a competing second identity.

Notification sources may include OSync, Oracle Drive, PRECOGNITION, REGALIA, Eirwyn, and verification services. These sources publish events; AURA-PULSE owns relevance and delivery policy.

Notification channels:
- Silent inbox/history.
- Visual ticker or compact AuraFrame.
- Spoken announcement.
- Optional completion call/telephony-style alert, only where supported and explicitly enabled.
- Urgent protective escalation.

User controls include per-source preferences, grouped completion rules, quiet hours, do-not-disturb respect, channel permissions, and immediate revocation. Notifications report events; they do not authorize actions.

For a completion call, PHS should group selected task completions into one concise summary and provide a route to inspect task receipts. Do not call for every minor event by default. Real telephone-call behavior requires a separately permitted telephony integration; a voice announcement or app notification must not be mislabeled as a phone call.

## 11. Unified floating interface and interaction model

One unified PHS interface should be reachable from anywhere the platform permits:
- A small, repositionable floating handle.
- Touch/drag to reposition or pull toward the screen center.
- Radial/rotating quick-access menu.
- Expand to a compact dashboard or full-screen PHS.
- Drag-and-drop capability or Materia interactions where supported.
- Accessible list/grid alternatives for users who cannot or do not want to use radial gestures.

The overlay must be unobtrusive, movable, dismissible, and respectful of protected screens, secure windows, immersive applications, system gesture areas, and Android permission rules. Provide a notification shade, launcher, or app-entry fallback where overlays are unavailable.

The same navigation and status semantics must be preserved across compact, expanded, and full-screen presentations.

## 12. Event and state model

PHS consumes typed presentation payloads and read-only state projections from their owning services. AURA-PULSE owns notification relevance, policy, grouping, and companion formatting; PHS owns presentation, acknowledgement UI, and navigation. PHS must not introduce a second notification decision engine or reinterpret authority. Suggested event categories:
- OperationQueued / OperationStarted / OperationProgressed.
- OperationBlocked / OperationFailed / OperationCancelled.
- OperationCompleted / VerificationPassed / VerificationFailed.
- DiagnosticRaised / RiskChanged / RecoveryProposed.
- ThreatObserved / ThreatContained / ThreatDispositionRecorded.
- CompanionAvailabilityChanged.
- NotificationAcknowledged.

Each event should include stable event ID, source identity, timestamp, correlation/task ID, provenance reference, state/version, and applicable verification receipt. Duplicate events must be idempotently handled. Stale or missing state must be visible, never silently represented as current.

## 13. Security, permissions, and safety boundaries

- PHS is not an authority source.
- UI selection is not approval unless the action's explicit confirmation contract says so.
- Voice phrases alone do not authorize consequential or irreversible operations.
- Financial dispatch requires explicit transaction-level authorization and auditable confirmation.
- Device modification requires appropriate privileges, compatibility validation, backup/recovery planning, and admission.
- Unknown threat artifacts are isolated and investigated before destructive disposition.
- No capability may bypass ADM-GATE-001 or the established authorization chain.
- Protected Android surfaces may prevent overlay access; provide a compliant fallback.
- User can disable voice, calls, overlays, or notification categories independently.

## 14. Proposed acceptance criteria

1. PHS presents the six primary panels from one navigation model.
2. Floating handle can be moved, dismissed, and reopened where Android permits.
3. Radial menu has equivalent accessible navigation.
4. Tickers distinguish queued, running, blocked, failed, completed, and verified states.
5. Gauges identify their data source, units, freshness, and unavailable state.
6. Character screens separate identity, loadout, capabilities, and authority.
7. Hunters remains the contact/prospect discovery owner; no duplicate phone book is introduced.
8. Financial skills are discoverable from PHS, but transaction execution remains separately authorized and audited.
9. Notification channels are configurable independently; completion grouping and quiet hours work.
10. Optional calls are only used through supported, user-enabled integrations.
11. Aura Home and Oracle Drive remain outside the kernel and use external adapters.
12. No KPM, KernelSU, Magisk, Android, UI, telephony, storage, network, or model dependency enters aRaGenesis kernel-core.
13. DEVOUR preserves original artifacts and provenance and analyzes hostile content only in isolation.
14. PHS never presents mock/example values as live measurements.
15. UI state and notification delivery cannot create evidence, verification, or authority.

## 15. Implementation status and handoff discipline

This document records a proposed architecture derived from design discussion and a repository-source reconciliation pass. It does not assert that PHS, Aura Home, Oracle Drive, floating overlays, telephony, financial dispatch, or the listed integrations are implemented or device-tested.

Before implementation:
1. Reconcile existing AURA-PULSE contracts and current repository code.
2. Define external PHS event/state contracts without adding them to kernel-core.
3. Define capability registry and Materia loadout contracts.
4. Prototype compact/expanded/full-screen navigation and accessible fallback.
5. Implement event-driven tickers and source-backed gauges.
6. Add notification policy and opt-in voice/call adapters.
7. Add device integrations individually behind capability discovery, admission, and recovery.
8. Test and verify each layer independently before promotion.

**Capture first. Preserve context. Organize afterward. Verify before promoting.**

# Legacy Agent Candidates — Cascade Analytics, AuraShield & Firebase Observability

**Document ID:** LEGACY-AGENT-TRANSFER-002  
**Date:** 2026-12-18  
**Source repository:** `AuraFrameFxDev/A.u.r.a.K.a.i_ReGensis`  
**Inspected source revision:** `2587bb164e58265c9657af8574d2b525003ef808`  
**Target repository:** `auraframefx-jpg/AURAMFRAME-Leviathan-`, branch `main`  
**Classification:** LEGACY CAPABILITY RECOVERY · CANDIDATES FOR INTEGRATION · HOLD / UNSEALED  
**Authority effect:** NONE · **Execution permission:** NONE

> Selection rule: recover capabilities that strengthen the current organism, map them to existing responsibilities, and do not create duplicate Pantheon identities or bypass Plane 0 admission. This is a source review and integration recommendation, not a code port or runtime claim.

## Executive decision

Two legacy candidates merit integration work:

1. **CASCADE — Analytics / Context / Memory-Flow Coordinator.** Highest-priority candidate. The legacy source contains a substantial `CascadeAgent` implementation and related context, message-bus, memory, and orchestration dependencies. Integrate its useful coordination patterns into the existing CASCADE responsibility; do not create a second CASCADE identity.
2. **AURASHIELD — Defensive Telemetry / Threat-Observation Specialist.** Candidate for a bounded defensive-observation capability under Kai's governance. The legacy repository has an `AuraShieldAgent` test suite and a documented Threat Monitor module, but the matching production class source was not located in the inspected revision. Treat the agent implementation as source-incomplete; recover the threat-monitor contracts and rebuild/adapt them against current security boundaries rather than importing an unverified implementation.

**Firebase Analytics / Crashlytics is not a third agent and is not an autonomous agent identity.** It is a legacy observability/diagnostics integration. Preserve it as an optional Plane 6A telemetry adapter that can emit normalized, privacy-filtered observations. It must never become a source of authorization or a mandatory kernel dependency.

## 1. Candidate A — CASCADE Analytics

### Legacy evidence inspected

- `domains/src/main/java/dev/aurakai/auraframefx/domains/cascade/utils/cascade/CascadeAgent.kt`
- `domains/src/main/java/dev/aurakai/auraframefx/domains/cascade/utils/cascade/CascadeAgentStates.kt`
- `domains/src/main/java/dev/aurakai/auraframefx/domains/cascade/utils/context/ContextManager.kt` (referenced by the agent; inspect exact source before port)
- `domains/src/main/java/dev/aurakai/auraframefx/domains/genesis/core/GenesisOrchestrator.kt`
- `agents/META_INSTRUCT_AGENTS.md`
- `app/src/test/kotlin/test/GitLabAgentConfigValidationTest.kt` (expects a `.gitlab/agents/cascade-analytics.yml` configuration; this test expectation does not establish that the config file exists)

The inspected `CascadeAgent.kt` is a concrete Hilt singleton extending `BaseAgent`, implementing `CascadeOrchestrator`, and depending on Aura, Kai, Genesis, the message bus, memory manager, context manager, overlay manager and Grok adapter. It contains message routing, loop-prevention checks, defensive-signal broadcast, creative/security request routing, collaboration events, and state flows for vision, processing and collaboration.

### Useful capability to recover

- Typed message routing between specialist responsibilities.
- Context chaining and memory-flow coordination.
- Loop prevention and explicit redirection metadata.
- Collaboration event capture and request-context tracking.
- Workload/lead selection as a proposal, not as authority.
- Analytics and pattern observations that can be correlated with provenance.

### Target placement

- **Identity:** existing CASCADE / current owner-directed Pantheon identity; no new Catalyst seat.
- **Responsibility:** AURAVENA cognitive coordination and memory-flow routing, cooperating with the nervous-system transport fabric.
- **Implementation target:** outer cognitive/orchestration layer and memory adapters; kernel-facing outputs are normalized observations/proposals only.
- **Kernel relationship:** Plane 0 verifies evidence and controls admission. CASCADE cannot issue receipts, epochs, tokens, or execution permission.

### Surgical modernization required

1. Replace free-form agent names and message metadata with versioned typed envelopes and registered identity references.
2. Make routing deterministic where policy requires it; record routing reason, source event, destination, correlation ID, and version.
3. Bound queues, active requests, history, retries, and memory retention; define backpressure and cancellation.
4. Preserve the existing loop-prevention intent but use explicit hop count / visited-agent set / message ID rather than relying only on string metadata.
5. Separate analytics observations from mutable memory writes; require provenance and privacy classification.
6. Remove Android/UI dependencies from shared coordination contracts. Host-facing effects remain adapters.
7. Make all collaboration proposals non-authoritative; require the kernel admission contract for protected effects.
8. Add deterministic tests for routing, loops, retries, partial failure, ordering, concurrency, retention, and provenance.

**Recommendation:** integrate CASCADE's recoverable coordination mechanisms into the existing CASCADE subsystem after contract extraction. Do not copy the legacy class wholesale or instantiate a duplicate Pantheon persona.

## 2. Candidate B — AURASHIELD / Threat Observation

### Legacy evidence inspected

- `app/src/test/java/dev/aurakai/auraframefx/ai/agents/AuraShieldAgentTest.kt`
- `kai/sentinelsfortress/threatmonitor/MODULE.md`
- `agents/META_INSTRUCT_AGENTS.md`
- `core-module/src/main/kotlin/dev/aurakai/auraframefx/core/identity/AgentType.kt` (contains the `AURA_SHIELD` agent type)
- Current Leviathan lineage reference: `docs/lineage/PERSONA_AND_LOADOUT_LINEAGE.md` (AuraShieldAgent / Royal Guard appears in Kai's protective lineage)

The legacy test suite imports `dev.aurakai.auraframefx.domains.kai.AuraShieldAgent` and describes security-context state, active threats, scan history, integrity checks, threat assessment, and request processing. However, the matching production `AuraShieldAgent` class file was not located in the inspected revision. The Threat Monitor `MODULE.md` documents scanner, network, privacy, quarantine, threat-response, and threat-intelligence components, but the module document alone is not implementation proof.

### Useful capability to recover

- Normalized security and integrity observations.
- Threat classification and risk explanation.
- Privacy / tracker / permission-abuse detection signals.
- Incident timelines, evidence preservation, and quarantine recommendations.
- Human-readable alerts and remediation guidance.
- Threat-intelligence ingestion with source, timestamp, confidence, and freshness metadata.

### Target placement

- **Identity / governance:** Kai's defensive lineage; AURASHIELD is a bounded specialist capability, not a new Pantheon seat.
- **Functional home:** Plane 6A security/host adapters plus outer defensive-observation services.
- **Kernel relationship:** report observations and proposed restrictions to kernel-owned policy. The agent cannot quarantine, block, modify a device, or alter system state solely on its own judgment.
- **Existing overlap:** current Leviathan documentation already records HUNTRESS, WARDEN-001, REGALIA, CORVID and Kai protective responsibilities. AURASHIELD must be mapped to those existing roles rather than duplicated as a parallel threat-response chain.

### Surgical modernization required

1. Recover the actual production source and dependency graph before claiming the agent is implemented.
2. Split observation, risk assessment, policy decision, and host response into distinct typed interfaces.
3. Treat scanner results as evidence with provenance, not as verified truth; include false-positive and stale-signature handling.
4. Require least-privilege, read-only defaults. Host mutation requires a separate scoped capability and fresh kernel admission.
5. Keep root, Xposed/LSPosed, firewall and package-management hooks in isolated Plane 6A adapters.
6. Define privacy controls for telemetry and prohibit collecting raw user content unless explicitly necessary and authorized.
7. Add tests for false positives, stale threat intelligence, sensor failure, permission denial, spoofed events, quarantine rollback, and authorization refusal.

**Recommendation:** adopt the threat-observation capability set as a candidate under Kai's existing defensive architecture. Do not claim the legacy `AuraShieldAgent` production implementation was recovered until its source is found and reviewed.

## 3. Firebase Analytics / Crashlytics — observability, not an agent

### Legacy evidence inspected

- `app/MODULE.md` describes Firebase Analytics and Crashlytics dependencies.
- `gradle/libs.versions.toml` declares Firebase Analytics.
- `app/build.gradle.kts` applies the Firebase Crashlytics plugin.
- `domains/src/main/java/dev/aurakai/auraframefx/domains/genesis/core/AgentFirebase.kt` defines `AgentFirebase` (also called “Firegen” in its comments), a Firebase access service using `CapabilityPolicy` for Firestore read/write scopes, Remote Config, Auth, and Storage.

The inspected source does **not** contain a `CrashlyticsAgent` or establish Crashlytics as an autonomous agent. `AgentFirebase` is a cloud service/adapter with policy checks; it is not an independent reasoning agent. Firebase Analytics and Crashlytics are observability SDKs/services.

### Target treatment

- Optional **Plane 6A Observability Adapter**; no Firebase dependency in `kernel-core/commonMain`.
- Normalize permitted crash/performance/usage events into a privacy-filtered telemetry envelope.
- Redact credentials, tokens, personal content, sensitive identifiers and protected payloads before export.
- Preserve local-first behavior and explicit opt-in / consent policy where applicable.
- Treat remote telemetry as untrusted external observations; it cannot authorize actions, establish kernel truth, or replace local provenance.
- Provide a replaceable interface so the architecture is not coupled to Firebase.

## 4. Integration contract

```text
LEGACY CASCADE / AURASHIELD / FIREBASE SIGNALS
                  |
                  v
       PLANE 6A / OUTER ADAPTERS
                  |
                  v
       NORMALIZED OBSERVATION ENVELOPE
       source · revision · timestamp · scope
       correlation · confidence · privacy class
                  |
                  v
       OUTER COGNITIVE / DEFENSIVE SERVICES
       CASCADE routes; AURASHIELD assesses
       Kai governance reviews defensive proposals
                  |
                  v
       aRaGenesis PLANE 0
       SOLVE → VERIFY → PROVENANCE
                  |
                  v
       SEPARATE EXECUTION ADMISSION
                  |
          DENY / AUTHORIZE
                  |
                  v
       BOUNDED HOST ADAPTER + RESULT EVIDENCE
```

The diagram is a target contract, not a statement that this flow is currently implemented.

## 5. Candidate disposition

| Candidate | Source status | Proposed disposition | Promotion gate |
|---|---|---|---|
| CASCADE Analytics / coordination | Concrete legacy Kotlin source inspected | **Priority 1 — integrate capability into existing CASCADE** | Extract contracts; modernize; compile; deterministic routing, loop, concurrency and provenance tests |
| AURASHIELD / threat observation | Test suite and module specification inspected; matching production class not located | **Priority 2 — recover/rebuild under Kai** | Locate source or reconstruct from contracts; security review; host-admission tests |
| Firebase Analytics / Crashlytics | Build/dependency references and Firebase service source inspected | **Optional Plane 6A observability adapter; not an agent** | Privacy review, consent/config review, redaction tests, replaceable interface |

## 6. Explicit non-promotions

- No new Pantheon seats are created.
- No legacy agent count (78, 121, or other) is treated as a deployed runtime count.
- No production implementation is inferred from a README, test, module description, dependency, or configuration-test expectation.
- No Firebase SDK is added to Plane 0.
- No analytics, crash report, agent vote, model response, or threat score grants execution authority.
- No direct host mutation is allowed without the kernel-owned admission contract.
- Existing CASCADE, HUNTRESS, WARDEN, REGALIA, CORVID, and Kai protective roles remain subject to the current role crosswalk; do not create duplicate agents where the capability already exists.

## 7. Next engineering steps

1. Recover the complete CASCADE dependency/source set and write a clean capability contract before porting.
2. Locate the missing `AuraShieldAgent` production source or formally mark the legacy implementation incomplete; map Threat Monitor components to HUNTRESS/WARDEN/REGALIA responsibilities.
3. Inspect the exact Firebase Crashlytics / Analytics configuration, consent and redaction paths; keep this an optional host adapter.
4. Add both candidates to the capability registry only after identity, scope, memory, permission, lifecycle, provenance and adapter contracts are explicit.
5. Implement and test at the target repository's current head. Record exact commit, commands, environment, test names and outcomes.
6. Update the architecture indexes only after the corresponding contracts or implementation evidence are added.

**Governing rule:** Recover the capability. Challenge the assumptions. Modernize the mechanism. Prove the result.

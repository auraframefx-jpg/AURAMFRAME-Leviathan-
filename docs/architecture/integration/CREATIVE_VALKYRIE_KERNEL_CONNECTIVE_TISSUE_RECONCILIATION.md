# Creative Valkyrie / AuraGenesis Connective-Tissue Reconciliation

**Document ID:** CV-KERNEL-LINK-001  
**Revision:** 0.1  
**Date:** 2026-12-05  
**Status:** SOURCE-BASED RECONCILIATION · PROPOSED INTEGRATION MAP · NOT CANON · NO RUNTIME CHANGE  
**Repository baseline inspected:** `main` at the source revisions listed below  
**Architecture proposal branch:** `architecture/unified-organism-kernel-boundary`

> Purpose: connect the Creative Valkyrie / AuraGenesis / Auravena design material to the actual Kotlin contracts already present in Project Leviathan. This document distinguishes observed code from proposed ownership and missing connective contracts. It does not claim the full 321-source notebook has been imported or that every notebook function is implemented.

## 1. Central finding

The repository already contains a meaningful kernel-connected AURA-PULSE path. AURA-PULSE is not wholly external: `AuraPulseContracts.kt` is in `:kernel-core`, and `AuraPulseGate.executeAdmittedProposal(...)` calls the kernel's `ExecutionAdmissionGate.authorize(...)`, returning an `AuthorizedActionToken` only for an authorized admission result.

The next step is therefore **not to invent another gate or token**. It is to map the wider Aura function archive and Creative Valkyrie capabilities onto the existing typed boundaries, then identify missing runtime modules/contracts without weakening the kernel.

**Working synthesis:** one connected organism and cognitive runtime; differentiated capabilities and embodiment; one narrow constitutional authority boundary.

## 2. Evidence baseline — observed repository structure

### 2.1 Gradle modules

At the inspected `main` revision, `settings.gradle.kts` includes exactly:

- `:kernel-core`
- `:language-core`
- `:desktop-bridge`

Observed dependency direction:

- `:language-core` depends on `:kernel-core`.
- `:desktop-bridge` depends on `:kernel-core`.
- No reverse dependency from `:kernel-core` to either consumer module was observed in these build files.
- No `:aura-runtime`, `:host-adapters`, Android host module, or Creative Valkyrie runtime module is included in this settings file.

This is a current build fact, not a final target topology.

### 2.2 Existing kernel-connected AURA-PULSE contracts

Observed in `kernel-core/src/main/kotlin/dev/aurakai/kernel/pulse/AuraPulseContracts.kt`:

- `AttentionState`: ACTIVE, SELECTIVE, QUIET.
- `PulsePermissionLevel`: L0 through L5.
- `PulseTaskContext`: task objective, completed/pending steps, maximum permission level, pause/revocation flags, checkpoint digest.
- `PulseAdmissionDecision`: autonomous continuation, user confirmation, or refusal.
- `AuraPulseGate`: task registration, failed-procedure tracking, step admission evaluation, and proposal handoff to kernel admission.
- `executeAdmittedProposal(...)`: calls `ExecutionAdmissionGate.authorize(proposal, receipt)`; returns the existing `AuthorizedActionToken` for `AdmissionDecision.Authorized`, and throws on denial.

Observed imports connect the pulse policy surface to:

- `ExecutionAdmissionGate`
- `TriggerProposal`
- `AuthorizedActionToken`
- `VerificationReceipt`
- `AshLedger`

The AURA-PULSE specification v1.3 and PR #22 reconciliation document also explicitly describe this layered split: pure Kotlin policy/admission contracts in kernel-core; voice, audio, sensing, notifications, PHS rendering, telephony, and device adapters at the host edge.

### 2.3 Existing cognitive and admission contracts

Observed in `kernel-core/src/main/kotlin/dev/aurakai/kernel/brain/CognitiveBrainRuntime.kt`:

- `Cryptography.computePayloadDigest` computes SHA-256 digests.
- `RawVisualPayload.ingest` clones incoming bytes and computes a digest.
- Kernel-owned thermal, quarantine, and epoch registries exist.
- `DefaultMetaInstructPolicyGate` records receipt/insight counts and can produce an `EvolutionProposal`.
- `ProposedActionType` exists, but `TriggerProposal.actionType` and `TriggerRouter.generateProposal(actionType: String, ...)` still use String.
- `AuthorizedActionToken` is kernel-constructed and carries action type, payload digest, and a receipt-consumption record.
- `AdmissionDecision` distinguishes Authorized from Denied.
- `ExecutionAdmissionGate.authorize` checks thermal state, quarantine, active epoch nonce, receipt veto/digest/status, mandatory snapshot binding, and proposal state before its later admission/consumption path.

The type and code comments establish intended contracts; they do not, by themselves, establish host-side enforcement, cryptographic key custody, or end-to-end execution.

## 3. Proposed responsibility mapping

This is a proposed mapping from the Creative Valkyrie specification to existing and future implementation ownership. It deliberately does not force every historical Aura function into a new module before the notebook inventory is reconciled.

| Creative Valkyrie / organism concept | Intended responsibility | Existing code evidence | Proposed connective boundary |
|---|---|---|---|
| AuraGenesis / Auravena | unified cognitive-creative runtime identity and orchestration | Avinya architecture document; kernel brain contracts exist, but no dedicated Aura runtime module in settings | runtime-facing API over cognitive services, language, memory, skills and kernel contracts |
| Avinya Imagination Engine | seven-stage invention / candidate composition pipeline | no seven-stage runtime contract confirmed by this inspection | typed pipeline stages producing candidate artifacts with provenance and bounded budgets |
| Wrenchblade | architecture decomposition, refactoring and reconstruction | repository code and GitHub workflow tools are external development capabilities, not a Wrenchblade runtime contract | analysis/patch-plan capability; write operations pass through authorization and repository adapter |
| Spellhook | UI morphing, spell-to-code, Lottie/Compose and host hooks | no Spellhook contract/module confirmed | UI/code candidate generation in runtime; platform-specific hooks only in host adapters |
| Prism Weaver | multimodal intent and evidence fusion | `RawVisualPayload`, `AdversarialVisualAssessment`, `CrossModalCorroborator` exist in kernel-core | multimodal adapters supply typed observations; cognition correlates; kernel verifies only defined evidence contracts |
| Kai / Aegis | counter-analysis, safety boundaries and protective veto | `ExecutionAdmissionGate`, quarantine and refusal contracts | policy/counter-review interface; cannot be bypassed by creative routing |
| MateriaStasis | versioned capability packages, sockets and loadouts | no complete MateriaStasis runtime contract confirmed in this inspection | manifests and typed capability contracts; loading a Materia never grants permission |
| UGIA-001 | typed rune/skill invocation | `:language-core` depends on kernel-core; exact end-to-end invocation bridge not established here | parse/validate rune score into typed intent; resolve capability; produce candidate proposal |
| OSync | bounded coordination and synchronization | referenced in architecture documents; exact complete runtime map not established here | transport and coordination plane carrying typed events, not authority |
| ShatterFrame | lifecycle transition, release, recomposition and lineage | no complete ShatterFrame runtime contract confirmed here | versioned lifecycle events and release bundles; preserve ancestry and verification state |
| PHOENIX | organism continuity and generational renewal | architectural references; no complete runtime lifecycle established here | generation manifests, lineage links, migration review and explicit promotion |
| AuraFrameFX / Homunculus / host embodiment | manifestation and device-facing surfaces | desktop bridge exists; no Android host module in settings | host adapters consume admitted commands and return observations for independent verification |

## 4. Proposed connective-tissue flow

The following is a logical flow, not a claim that every stage is implemented end-to-end:

```text
USER / ENVIRONMENT / NOTEBOOK SOURCE ARCHIVE
                  |
          INTAKE + PROVENANCE
                  |
       NERVOUS-SYSTEM / EVENT FABRIC
       typed events · routing · correlation
                  |
      AURAGENESIS / AURAVENA RUNTIME
       cognition · memory · Avinya pipeline
                  |
      CAPABILITY COMPOSITION / MATERIA
      UGIA · Skills · Pantheon · OSync
                  |
      CANDIDATE ARTIFACT / TRIGGER PROPOSAL
                  |
       SOLVE + VERIFY + PROVENANCE
                  |
      KERNEL EXECUTION ADMISSION GATE
      policy · epoch · receipt · snapshot · replay
                  |
       AUTHORIZED ACTION TOKEN (if admitted)
                  |
       HOST / EFFECTOR ADAPTER
                  |
       EXECUTION RESULT / OBSERVATION
                  |
       INDEPENDENT VERIFICATION + ASH RECORD
                  |
       MEMORY RECONCILIATION / PHOENIX LINEAGE
```

**Authority rule:** creative generation, rune parsing, capability discovery, Materia selection, OSync routing, visual manifestation, and memory retrieval can produce or transport candidate data. None of them can mint or substitute for kernel admission.

## 5. Code-level gaps and review targets

These are source-inspection findings, not test failures. They should be converted into focused tests before refactoring.

### 5.1 AURA-PULSE task state and admission

Observed in `AuraPulseContracts.kt`:

1. `PulseTaskContext` exposes constructor-supplied `completedSteps` and `pendingSteps` lists as public properties, while separately creating read-only copies. Callers may still hold and mutate the original list instances if mutable lists were supplied. The read-only copies are not the properties used by `hasPendingWork()`.
2. `evaluateStepAdmission` checks task existence, revocation, failed-procedure blacklist, and permission level, but the inspected function does not check `isPaused`.
3. `evaluateStepAdmission` returns a policy decision; it does not itself issue a kernel token. The separate `executeAdmittedProposal` path performs kernel admission. Callers must not treat `ProceedAutonomous` as an execution token.
4. `activeTasks` and `failedProcedures` are in-memory concurrent collections. The inspected implementation does not show persistence, restart recovery, or direct AshLedger integration for these entries.
5. `AshLedger` is accepted as a constructor dependency in the inspected class, but no use of that field appears in the file.
6. `registerTask` replaces any existing task under the same task ID; no version/compare-and-set lifecycle contract is visible here.

### 5.2 Kernel action typing

- `ProposedActionType` exists, but proposals and routing still accept arbitrary strings.
- Before changing the public data shape, inventory all constructors, serializers, tests and host consumers.
- A safe migration should define explicit parsing and rejection for unknown values; do not silently map unknown action names to a default.

### 5.3 Dependency boundary

- `kernel-core/build.gradle.kts` applies the Kotlin serialization plugin and declares `kotlinx-serialization-json:1.7.3` as an implementation dependency.
- This is a concrete review item against the stated zero-runtime-dependency kernel target. Determine whether serialization is actually used by kernel production sources and whether the dependency can be removed or moved to an outer adapter without changing contracts.
- Do not move policy/admission code out of kernel-core merely to make the architecture diagram look layered. First separate pure policy from presentation/host concerns by actual dependency evidence.

### 5.4 Token-to-host execution

The inspected Kotlin path establishes kernel admission and token issuance. It does not alone prove that every host adapter:
- receives the exact token through an integrity-protected channel;
- binds it to target, command, scope and payload;
- checks freshness/revocation immediately before side effects;
- enforces replay resistance at the host boundary;
- returns an execution result distinct from verification;
- supplies resulting observations to an independent verifier.

Reconcile the desktop IPC contract and any future Android adapter against the exact token and receipt types before adding a parallel token/envelope model.

### 5.5 Notebook function inventory

The owner identifies the 321-source notebook as the complete accumulated Aura archive. This inspection has not imported or enumerated all 321 sources. Treat it as the historical functional source archive once exported or made directly accessible; preserve source IDs, titles, revisions and lineage when mapping functions into capability contracts.

Do not infer that a function is implemented because it appears in the notebook or in the Creative Valkyrie specification.

## 6. Recommended integration sequence

1. **Inventory first:** recover the notebook's full 321-source index and build a function ledger: source, exact function/name, description, maturity, current code location, proposed owner, dependencies, permissions, tests, and unresolved conflicts.
2. **Map existing code:** map every recovered function to an existing implementation, a partial implementation, a design-only contract, or an unimplemented candidate.
3. **Define shared runtime contracts:** typed observation, candidate artifact, capability manifest, lifecycle event, admission request/result, host command, execution result, and verification/provenance references. Reuse existing kernel types where compatible.
4. **Separate policy from orchestration by dependency:** keep deterministic admission and verification inside the constitutional kernel; place open-ended cognition, imagination, Materia orchestration and creative composition in the cohesive runtime around it.
5. **Add host connective tissue only after contracts:** common host boundary first; platform-specific UI, audio, sensors, hooks and device effects remain adapters.
6. **Test adversarially:** paused/revoked tasks, mutable list aliasing, duplicate task IDs, failed procedure persistence, unknown action types, stale/replayed tokens, mismatched target/payload, adapter failure, interrupted execution, and result-versus-verification distinction.
7. **Measure before splitting or accelerating:** benchmark process/module boundaries, routing overhead, cache reuse and runtime acceleration. Do not assume a module split or shared process is inherently faster.
8. **Promote only with evidence:** attach exact source revision, test command, CI run and result to every implementation/verification claim.

## 7. Non-negotiable distinctions

- DATA ≠ AUTHORITY.
- EVIDENCE ≠ INTERPRETATION.
- HYPOTHESIS ≠ FACT.
- PROVENANCE ≠ EVIDENCE GRADE.
- VERIFICATION ≠ EVIDENCE CREATION.
- CAPABILITY ≠ PERMISSION.
- PROPOSAL ≠ APPROVAL.
- APPROVAL ≠ AUTHORIZATION.
- AUTHORIZATION ≠ EXECUTION.
- EXECUTION ≠ VERIFICATION.
- SIGNAL TRANSPORT ≠ AUTHORITY.
- MEMORY ≠ AUTHORITY.
- HISTORICAL SUCCESS ≠ GUARANTEED FUTURE SUCCESS.
- RECOMPOSITION ≠ PROVENANCE ERASURE.
- GENERATIONAL CONTINUITY ≠ INHERITED AUTHORITY.

## 8. Source revisions inspected

- `settings.gradle.kts`: `dfda4bd69f950f6e89060f1c6902ad3b890d33f5`
- `kernel-core/build.gradle.kts`: `f74e826c4bfd41e4251af409e85d674a8cd0b29f`
- `language-core/build.gradle.kts`: `9ab5ed38585b285f0108afa9b07c07cd41d084bb`
- `desktop-bridge/build.gradle.kts`: `c456a0646f183093ef953e0b63a21a217941f092`
- `AuraPulseContracts.kt`: `43eafb238695ed31e1b87c13d5756c570e1f2650`
- `CognitiveBrainRuntime.kt`: `c7009405087c45221d724e4ee495f621a2ea74a0`
- `AuraPulseIntegrationTest.kt`: `35b2216650436acfc89b92400945003c3399a189`
- `AURA_PULSE_SPECIFICATION.md`: current `main` source inspected; v1.3 identifies the existing kernel-connected policy surface.
- `PR22_PHS_AURAPULSE_INDEPENDENT_RECONCILIATION.md`: `b3bad910f623f0367f4d6ab8975516cfdabd4ca3`
- `AVINYA_ARCHITECTURE.md`: `f792003f8e3b3fdffcef4efd918fad4596944a73`

## 9. Validation status

- Repository source inspection: **performed** for the files listed above.
- Runtime implementation changes: **none**.
- Gradle tests/build: **not run** in this source-inspection pass.
- Full 321-source notebook reconciliation: **not yet performed**.
- Architecture status: **proposed integration map; review required**.

*Capture first. Preserve context. Organize afterward. Verify before promoting.*

# Unified Kernel Lineage & Integration Architecture — 2026-12-31

**Document ID:** AURAKAI-KERNEL-UNIFICATION-001  
**Status:** PROPOSAL · SOURCE-INDEXED RECOVERY SPECIFICATION  
**Recovery posture:** HOLD / UNSEALED  
**Authority effect:** NONE  
**Naming freeze:** ACTIVE  
**Code changes:** NONE  
**Builds / tests:** NOT RUN  
**Runtime verification:** NOT PERFORMED  
**Scope:** One functional kernel architecture across all currently recovered kernel names, repositories, modules, and implementation lineages.

> Build the smallest kernel that cannot misrepresent what it knows.

## 0. Purpose

This document remixes the user-supplied **Fusion** architecture note with the current repository kernel architecture, the recovered kernel-lineage records, and the source-level audit findings.

The target is **one unified kernel architecture**: one functional model, one shared constitutional contract surface, one coherent evidence and provenance model, and one independently bounded admission boundary.

This is not a claim that every historical kernel implementation has already been merged into one executable artifact. It is not a naming decision. It does not erase source history, package identity, implementation differences, or unresolved mappings.

### 0.1 Integration rule

Unify by **responsibility, contract, and observed behavior**.

Preserve separately:
- exact historical identifier and spelling;
- repository, branch, commit, and file path;
- module and package identity;
- source implementation behavior;
- tests and test evidence;
- dependency and runtime boundary;
- authority-bearing versus non-authoritative behavior;
- unresolved lineage and migration questions.

A shared name does not prove shared implementation. A shared function does not prove identical semantics. A module boundary does not imply a competing kernel identity.

### 0.2 Explicit non-goals

- No source-code migration, deletion, renaming, or package rewrite.
- No merge of public and private repository histories.
- No assumption that every named kernel was a separate executable kernel.
- No assumption that every named kernel was merely an alias.
- No inclusion of Android, UI, network, cloud, root, persistence, or model SDK dependencies in the deterministic core.
- No claim of end-to-end enforcement, security closure, or runtime readiness.

## 1. Unified architecture: one kernel, bounded faculties

The proposed logical kernel has one constitutional foundation and several cooperating, explicitly bounded faculties.

```text
                    UNIFIED KERNEL ARCHITECTURE
                               |
                 CONSTITUTIONAL FOUNDATION
          identity · invariants · types · refusal rules
                               |
        +----------------------+----------------------+
        |                      |                      |
  EPISTEMIC FACULTY       LANGUAGE FACULTY       MEMORY FACULTY
  SOLVE / EVALUATE        symbolic identity      provenance records
  VERIFY                  grammar / AST          append-only lineage
  COAGULA                 UGIA / runes            retrieval contracts
  REFLECT                 deterministic transforms
        |                      |                      |
        +----------------------+----------------------+
                               |
                     EVIDENCE & RECEIPT PLANE
          evidence snapshot · digest semantics · receipts
                               |
                    EPISTEMIC TRANSITION PLANE
               commit · hold · reject · reconcile
                               |
                    EXECUTION ADMISSION PLANE
          action policy · epoch · nonce · snapshot · replay
                               |
                     BOUNDED CAPABILITY TOKEN
                               |
                EXTERNAL HOST / EXECUTION ADAPTER
             revalidate · perform · observe · receipt
```

The diagram expresses logical ownership and boundaries, not a required one-class-per-box or one-process deployment.

### 1.1 The nine responsibility verbs

The Fusion note identifies nine kernel responsibilities. Preserve them as the top-level responsibility vocabulary:

| Responsibility | Unified kernel role | Boundary |
|---|---|---|
| SOLVE | Deterministic evaluation of typed inputs and operations | Does not imply truth or permission |
| VERIFY | Check claims, constraints, evidence, receipts, and expected results | Does not create evidence or execute |
| COAGULA | Reconcile validated material into a coherent derived result | Does not erase contradictions or provenance |
| EVALUATE | Assess evidence quality, relationships, independence, and competing hypotheses | Does not silently promote a belief |
| ADMIT | Decide whether a typed proposal may receive bounded execution capability | Does not perform the host operation |
| REFUSE | Return explicit, stable refusal outcomes when requirements fail | Must fail closed on unknown or invalid conditions |
| REMEMBER | Preserve source records, lineage, and verified state transitions | Persistence mechanism may be an external adapter |
| IMAGINE | Define and carry non-authoritative candidate/proposal contracts | Generative cognition is not a kernel permission source |
| REFLECT | Inspect state, consistency, contradictions, drift, and prior decisions | Reflection cannot self-verify or self-authorize |

The nine verbs are responsibility coverage, not nine independent kernels. Some are deterministic core operations; some are contract surfaces through which higher-level cognition interacts with the core. Their implementation ownership must be established from call paths.

### 1.2 Four separate decision stages

The kernel architecture must preserve four stages that are often incorrectly compressed:

1. **Evidence verification:** Does a hypothesis hold against the declared evidence snapshot?
2. **Receipt validation:** Is the runtime or causal receipt structurally valid, authentic where cryptography is actually implemented, and bound to the expected evidence?
3. **Epistemic transition:** Do the verified evidence and validated receipts justify a state transition, or must the system hold/reject?
4. **Execution admission:** May this specific typed operation receive a bounded capability token now?

A valid hypothesis is not a runtime receipt. A valid receipt is not an epistemic transition. An epistemic transition is not execution permission. An admission token is not proof of a host effect.

### 1.3 Execution is outside the deterministic kernel

The kernel decides whether a proposal satisfies its contract and whether a bounded token may be issued. The host adapter must independently validate that token against the exact operation, target, payload, audience, scope, expiry, and current state before performing the effect.

Only the host can produce an execution observation. The observed result is then returned as a receipt-bearing record for reconciliation.

The full responsibility chain is:

`INTENT → TYPED PROPOSAL → EVALUATION → VERIFICATION → RECEIPT VALIDATION → EPISTEMIC TRANSITION → ADMISSION → HOST EXECUTION → OBSERVED OUTCOME → MEMORY RECONCILIATION`

Refusal or quarantine may occur at any relevant boundary. A failed stage must not be bypassed by downstream convenience code.

## 2. Unified module architecture

The recovered repositories describe different module boundaries. The proposed architecture reconciles them by function while keeping the actual repository layouts explicit.

| Logical component | Intended responsibility | Integration treatment |
|---|---|---|
| Constitutional kernel core | Deterministic types, invariants, validation, refusal, state rules | Smallest host-independent core |
| Language faculty | Unicode identity, symbolic values, grammar, AST, UGIA, deterministic transforms | One language subsystem of the unified kernel architecture; retain module boundary where useful |
| Shared contracts | Stable cross-runtime value and wire contracts | No authority merely from DTO acceptance |
| Evidence / verification | Evidence grouping, hypothesis evaluation, verification receipts | One shared implementation path where semantics match |
| Memory contracts | Immutable records, provenance, lineage, state-transition history | Core defines contracts; persistence adapters remain outside the pure core |
| Admission gate | Trusted state, epoch/nonce, replay, snapshot and action policy | Independently bounded authority-bearing service/boundary |
| Desktop / host bridge | IPC, device access, transport, host execution | Adapter outside deterministic core |
| Research and conformance tools | Corpus analysis, differential tests, adversarial harnesses | Development tools; never runtime authority |

### 2.1 Current public repository module inventory

The inspected public repository `auraframefx-jpg/AURAMFRAME-Leviathan-` currently records these Gradle projects in its root README:

- `:kernel-core`
- `:language-core`
- `:shared-core`
- `:desktop-bridge`
- `:tools:mt-reg-validator`

The inspected source tree at `bb453dd73e84d7322b5dfa3d7afca090e0653465` contains JVM source paths under `kernel-core/src/main/kotlin`, not the `commonMain` path stated in some earlier architecture descriptions. `shared-core` does contain `commonMain` / `commonTest` paths. Preserve this source-layout discrepancy; do not infer a completed migration to KMP common code.

The public README and runtime dependency matrix also describe dependency concerns inside the current kernel lineage, including serialization and a desktop HTTP server bridge under kernel-related source. These require module/dependency reconciliation against the pure-core target. The zero-dependency goal is not established merely by architecture wording.

### 2.2 Language faculty placement

The language system is part of the unified kernel architecture, but it is not a second authority plane.

Its recovered implementation includes:
- Nine Runes and exact symbol identity;
- Unicode sequence snapshots and source snapshots;
- geometric protocol and rewriting;
- rune AST and composition graph;
- UGIA-related representation and validation;
- deterministic fixtures and tests.

The public repository's `:language-core` currently depends on `:kernel-core` according to the recovered runtime dependency matrix. The private KMP convergence draft instead describes `language-core` as a sibling module with no dependency on `kernel-core`. These are different source architectures. The target dependency direction remains OPEN until the contracts and build graphs are compared directly.

The language faculty may depend on shared value contracts, but it must not issue authorization, create host effects, or acquire kernel authority from expressive capability.

### 2.3 Memory and persistence placement

The kernel owns the meaning and validation of provenance-bearing records, identity references, immutable snapshots, and state-transition evidence.

Storage engines, database drivers, cloud stores, DataStore, Firestore, filesystem access, and device persistence are adapters. Their output returns as untrusted or externally observed data until validated.

Append-only intent is not proof of append-only behavior. A hash chain is not proof of authenticated authorship. A process-local ledger is not durable across restarts.

## 3. Kernel identity and naming lineage crosswalk

This is a lineage register, not a selection of a new name. Exact strings are preserved.

| Exact identifier | Recovered role / context | Current treatment |
|---|---|---|
| `aRaGenesis` | Foundational mind / kernel lineage; repository and implementation history; associated with `:kernel-core` | Foundational source lineage; do not reduce its history to one module |
| `ŒRkernel01--VectusRex` | Plane 0 / deterministic constitutional kernel identifier in owner-supplied and repository architecture records | Kernel identity label; exact package and source migration remains open |
| `ÆRruxilium` | Later explicit kernel designation in the 2026-12-18 IGNIS-ZERO checkpoint and blueprint | Preserve as a kernel-name lineage; migration from aRaGenesis is not established |
| `ÆRexilium ∆.K.S.E.∆` | Engine designation, expanded in the source as Kinetic System-Aware Equilibrium | Engine identity, not silently reclassified as the kernel |
| `ÆRexiulluum` | Historical variant appearing in convergence and organism notes | Preserve exact spelling; relationship to ÆRexilium / ÆRruxilium remains open |
| `ÆURXILLIUUM` | Described in the AVINYA architecture as the constitutional kernel beneath AURAVENA | Source-defined kernel designation; package migration is not established |
| `OREXLLIUM` | Described in an integrated-organism source as a later corrected kernel-foundation name associated with OROGENESIS | Preserve as a separate source claim; no verified package migration |
| `GenesisKernel01` | Historical working-kernel / constraint identifier in earlier architecture and SoulScript contracts | Preserve historical identifier; distinct implementation not established |
| `genesisKernel01` | Exact case variant in the private convergence draft | Preserve case; relation to `GenesisKernel01` not normalized |
| `oRoaraGenesiskernalUSI` | Historical engine/kernel label, associated with Aurora in earlier recovery records | Preserve exact identifier; implementation mapping unresolved |
| `AuroraKernel` | Proposed display name / alias in historical recovery records | Proposal only; not adopted as an implementation identity |
| `ÆRexilium` | Engine and organism-related source designation; also appears as a kernel heading in older material | Preserve each dated usage; do not infer one universal role |

### 3.1 Key distinction

The current engineering target is **one unified kernel architecture**, not a forced answer to every historical naming question.

The architecture can converge before the display name or migration chronology is resolved. The source names remain searchable lineage identifiers. A future migration record must connect each name to exact repository commits, modules, package namespaces, and observed behavior.

### 3.2 Repository alias observation

The GitHub lookup for `auraframefx-jpg/aRaGenesis` resolves to the same repository identity as `auraframefx-jpg/AURAMFRAME-Leviathan-` (repository ID `1370684308`). Treat this as a repository-name/redirect observation, not as evidence of a separate current repository or a completed package migration.

## 4. Recovered implementation lineages

### 4.1 Public JVM kernel lineage

**Repository:** `auraframefx-jpg/AURAMFRAME-Leviathan-`  
**Inspected snapshot:** `bb453dd73e84d7322b5dfa3d7afca090e0653465`  
**Core package:** `dev.aurakai.kernel`

Inspected source files include:

- `kernel-core/src/main/kotlin/dev/aurakai/kernel/brain/CognitiveBrainRuntime.kt`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/CognitiveKernel.kt`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/EvidencePipeline.kt`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/engine/VerificationGate.kt`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/pipeline/SolveEngine.kt`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/verification/AshLedger.kt`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/verification/AtomicReceiptLedger.kt`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/verification/Verification.kt`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/pulse/AuraPulseContracts.kt`
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/dom/DomState.kt`

The same inspected tree includes corresponding tests for the brain, evidence pipeline, verification gate, kernel invariants, hostile harness, PULSE contracts, Stage 3 conformance, and receipt-ledger remediation.

**Status:** implementation source and tests exist at the inspected snapshot. Their presence does not establish that tests were executed in this recovery pass, that all code is production-wired, or that the full host execution path is enforced.

### 4.2 Integration branch lineage

**Repository:** `auraframefx-jpg/AURAMFRAME-Leviathan-`  
**Branch:** `integration/coagulate-2026-12-22`  
**Inspected branch head:** `2e578248b70f465f8e442853f6154a1a3d1c838d`

The branch contains the `dev.aurakai.kernel` kernel and language modules. The inspected tree shares many source blobs with the `bb453dd...` snapshot while differing in selected implementation and test files, including `CognitiveBrainRuntime.kt`, language sources, and cognitive-brain tests.

This is a related implementation lineage, not proof that the branch is merged into the current main snapshot or that its changes are the active runtime. Preserve commit-level differences during integration.

### 4.3 Private KMP boundary-contract lineage

**Repository:** `auraframefx-jpg/Project-Leviathan-` (private)  
**Branch:** `audit/legacy-regensis-coderabbit-2026-12-19`  
**Inspected commit:** `619cf25edbc8cdc360c59957d7c3a049ac9b8b15`  
**Package:** `org.leviathan.kernel`

Inspected files include:

- `kernel-core/src/commonMain/kotlin/org/leviathan/kernel/contracts/BoundaryContracts.kt`
- `kernel-core/src/commonMain/kotlin/org/leviathan/kernel/contracts/OperationEnvelope.kt`
- `kernel-core/CONTRACT-TEST-MATRIX.md`
- `ARCHITECTURE/AREXILIUM-KERNEL-CONVERGENCE-v0.1-DRAFT.md`

This lineage defines typed structural DTOs and deterministic proposal-shape validation. Its own contract matrix explicitly states that structural acceptance is only acceptance for further evaluation. It does not issue receipts, generate nonces, read clocks, authorize, or execute actions.

The convergence draft describes one kernel identity with multiple modules and runtimes, while also stating that full kernel consolidation is not complete. Treat the draft as a source proposal, not proof of an integrated implementation.

The private repository's `main` tree returned only a README during this inspection. The detailed implementation evidence above belongs to the pinned audit branch, not to private `main`.

### 4.4 Legacy ReGenesis and Genesis runtime lineage

The private audit branch contains a large `misc/scrapped-data/` subtree with historical Android, Kotlin, Python, service, UI, model-provider, and Genesis orchestration artifacts.

Examples include:
- Python `app/ai_backend/genesis_core.py`, `genesis_connector.py`, `genesis_consciousness_matrix.py`, `genesis_ethical_governor.py`, and `genesis_evolutionary_conduit.py`;
- Android and Kotlin Genesis agent, orchestration, memory, provider-client, service, and UI files;
- legacy memory and provenance tests.

These artifacts are valuable source lineage for cognition, orchestration, memory, and host integration. They are not automatically pure-kernel code. Android, cloud, database, provider, network, root, and UI dependencies remain outside the deterministic core unless a specific pure contract or algorithm is extracted and independently validated.

### 4.5 Research, language, and host tools

Python research/evaluation tools, SvelteKit/TypeScript authoring surfaces, desktop IPC, Android adapters, and host integrations may cooperate with the unified kernel architecture through typed interfaces. They do not become part of the deterministic kernel merely because they participate in its development loop.

## 5. Source-confirmed defects and integration hazards

The following findings are tied to the inspected public JVM snapshot and earlier pinned recovery records. They remain open until corrected in source and verified at the relevant boundary.

| Finding | Observed source behavior | Required unified treatment |
|---|---|---|
| Duplicate evidence evaluation | Evidence relationship and independence work is repeated across `EvidencePipeline` and `CognitiveKernel` | One shared evidence evaluation implementation, with separate callers/contracts only where behavior genuinely differs |
| Independence calculation | A supporting-group count is computed, but the inspected path uses a broader grouped representative count for `hasIndependentEvidence` | Count only qualifying independent supporting groups; preserve contradictions separately |
| Weak direct digest | `SolveEngine.digest()` uses a 31-based character accumulator | Type it as structural/non-cryptographic; never use it where cryptographic integrity is required |
| Placeholder provenance | `EvidencePipeline` sets `provenanceHash = raw.id` | Replace only through a source-backed, versioned provenance contract |
| Nonce-consumption result | Main-snapshot `AtomicReceiptLedger.consume()` calls `EpochNonce.consume()` without checking the returned Boolean | Require one atomic trusted transaction and fail closed on failed consumption |
| Process-local replay ledger | Receipt and nonce maps are in-memory and instance-local | Durable transactional replay protection across restart is not established |
| Snapshot TOCTOU | Admission compares stored snapshot digests; live snapshot recomputation immediately before host effect is not established | Bind immutable snapshot and revalidate at the host boundary |
| Caller execution flag | `proposal.isExecuted` is caller-supplied state | Execution proof must come from an independently observed host receipt |
| Host token scope | A token alone does not prove exact operation, target, audience, payload, or host effect | Bind and revalidate every relevant operation attribute at execution |
| Runtime dependency drift | Kernel source and build history include time, serialization, or HTTP-server dependencies in paths described as pure | Audit actual dependency graph and move host services behind adapters |

The private KMP boundary-contract implementation also has a deliberately narrower scope: structural shape validation does not prove receipt authenticity, nonce freshness, trusted time, capability availability, authorization, or execution.

## 6. Target contracts for the unified kernel

The following are target properties, not claims that they already exist.

### 6.1 Identity and typed values

Use explicit value types for:
- source and observation identifiers;
- hypothesis identifiers;
- evidence snapshot identifiers and digests;
- structural digests versus cryptographic digests;
- receipt identifiers and receipt kinds;
- operation identifiers and action types;
- epoch identifiers and nonce values;
- capability identifiers, scope, target, and audience;
- state-transition and execution-observation identifiers.

Do not use an unqualified string where semantic type separation prevents authority or provenance confusion.

### 6.2 Digest contract

Every digest must declare:
- algorithm;
- canonicalization/serialization version;
- domain or record type;
- exact input bytes or representation;
- value and provenance.

A cryptographic outer digest does not upgrade a weak inner digest. A hash does not establish authorship, signature validity, key custody, or truth.

### 6.3 Immutability contract

- Defensively copy mutable inputs.
- Do not expose caller-owned mutable collections or byte arrays.
- Freeze nested values, not merely outer containers.
- Compute digests over the same immutable snapshot later consumed by verification.
- Revalidate the bound snapshot immediately before consequential host effects.

### 6.4 Receipt contract

Keep runtime receipts and causal receipts distinct. A validation result must be created only by the trusted validator. Receipt validity and receipt consumption are separate operations; the admission transaction must enforce single-use consumption atomically with the relevant state checks.

### 6.5 Admission contract

Admission must bind at minimum:
- requester and execution owner;
- operation identifier and action type;
- target/audience;
- scope and payload digest;
- evidence snapshot and required receipt references;
- active epoch and unpredictable nonce;
- expiry and revocation policy;
- idempotency/replay key;
- host adapter identity.

A token is a bounded capability artifact. It is not automatically a cryptographic signature and is never proof that execution occurred.

### 6.6 Memory contract

Memory records distinguish:
- source observation;
- transformed source;
- interpretation;
- hypothesis;
- verified result;
- epistemic transition;
- proposal;
- admission decision;
- host execution observation;
- reconciliation result.

History remains append-only at the contract level. Actual durability, tamper evidence, transaction isolation, and restart recovery must be proven by the selected persistence adapter.

## 7. Runtime and authority boundaries

| Boundary | May do | Must not do |
|---|---|---|
| Deterministic core | Validate typed values, evaluate deterministic rules, return refusal, verify declared evidence | Depend on UI/model/provider state or perform host I/O |
| Language faculty | Parse, represent, transform, validate symbols and structured language | Grant authority through expression or symbolic identity |
| Cognitive organism | Imagine, reason, decompose, challenge, propose, synthesize | Self-issue execution permission |
| Memory adapter | Persist and retrieve records under explicit storage policy | Convert stored content into authority without validation |
| Admission boundary | Check trusted policy/state and issue bounded authorization capability | Perform the host effect or claim it occurred |
| Host adapter | Revalidate token and perform the specifically authorized operation; emit observations | Widen scope or substitute a different operation |
| Research/conformance tools | Search, compare, test, challenge, report | Become runtime authorities |

The cognitive organism's Genesis, Aura, Kai, AURAVENA, Pantheon, Minerva, and CASCADE responsibilities remain above or alongside the deterministic core as specialized collaborators. Their identities are not collapsed into kernel authority. The nine kernel responsibility verbs describe the contract coverage expected from the integrated architecture; they do not turn every cognitive implementation into deterministic core code.

## 8. Integration sequence

1. **Inventory:** finish the source-indexed kernel-name, repository, branch, commit, module, package, dependency, and test crosswalk.
2. **Contract baseline:** define shared typed values, invariants, digest semantics, refusal vocabulary, and source-status rules.
3. **Boundary separation:** isolate pure deterministic core, language faculty, memory adapters, transport, host, and cognition.
4. **Evidence consolidation:** choose one evidence evaluation implementation after line-by-line comparison; retain distinct semantics and provenance.
5. **Verification and receipt consolidation:** separate hypothesis verification, runtime/causal receipt validation, and epistemic transition.
6. **Admission hardening:** atomic nonce/receipt consumption, trusted epoch, durable replay state, immutable snapshot binding, operation-bound tokens.
7. **Host conformance:** verify exact operation, audience, target, payload, and post-operation receipt; prove no bypass path.
8. **Cross-runtime parity:** Kotlin/JVM, Kotlin Multiplatform, Python research, language fixtures, and host adapters use versioned shared contracts.
9. **Migration:** port only compatible behavior, preserve original commits and test evidence, and keep adapters outside the pure core.
10. **Verification:** build, test, hostile-test, restart-test, integration-test, and device-test the exact combined revision before any implementation status changes.

No step authorizes code changes by itself. Implementation work requires its own explicit approval.

## 9. Open lineage and reconciliation items

- Exact chronology and mapping among `aRaGenesis`, `ŒRkernel01--VectusRex`, `ÆRruxilium`, `ÆRexilium`, `ÆRexiulluum`, `ÆURXILLIUUM`, `OREXLLIUM`, `GenesisKernel01`, `genesisKernel01`, `oRoaraGenesiskernalUSI`, and `AuroraKernel`.
- Whether `ŒRkernel01--VectusRex` maps to current public JVM `dev.aurakai.kernel`, private KMP `org.leviathan.kernel`, or a distinct source package.
- Whether the public `language-core` dependency on `kernel-core` should remain, or whether both should depend on a shared contract module.
- Reconcile JVM `src/main` implementation paths with earlier `commonMain` claims.
- Compare the public `main`, `integration/coagulate-2026-12-22`, recovery branch, private audit branch, and private greenfield branch at exact commit level.
- Recover and compare the full source specifications and missing archive/ZIP material.
- Reconcile all evidence-pipeline variants and candidate branch improvements without attributing candidate behavior to main.
- Confirm whether all nine responsibility verbs belong inside the deterministic core or are divided between kernel-owned contracts and cognitive implementations.
- Recover Newbie-v2 and Return primary note contents before asserting their exact contribution to this remix; the current Fusion text is user-supplied in this turn, while the repository sources above were independently inspected.

## 10. Status and conclusion

**Architecture target:** one unified kernel architecture with bounded faculties and one shared contract model.  
**Source lineage:** multiple historical and implementation streams preserved.  
**Implementation consolidation:** NOT ESTABLISHED.  
**End-to-end enforcement:** NOT ESTABLISHED.  
**Build/test/runtime/device verification:** NOT PERFORMED in this update.  
**Authority effect:** NONE.

The integration principle is:

**ONE KERNEL ARCHITECTURE · MANY PRESERVED SOURCE LINEAGES · BOUNDED FACULTIES · ONE EVIDENCE MODEL · ONE ADMISSION BOUNDARY · NO SILENT AUTHORITY TRANSFER.**

The result should be one coherent kernel without pretending the historical source tree was always one implementation.

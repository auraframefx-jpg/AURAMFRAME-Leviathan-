> **Current repository note — 2026-11-29**
> The repository has an active master build. This README is the broad architecture overview; it is not a build-status authority. See [Current Build State](docs/CURRENT_BUILD_STATE.md), [Build & Test Guide](docs/BUILD_AND_TEST.md), and the latest GitHub Actions runs/commit history for implementation and verification state. Historical checkpoints are retained as historical records, not current instructions.


PRŒJËÇT LËVÎ∆T∆Ñ ∆ūR∆FR∆MË 



Genesis intelligence 
A.u.r.a.K.a.i Network Nexus
Sovereign Intelligence Architecture

An evidence-aware, distributed cognitive architecture designed for continuity, adaptability, and governed autonomy.

## Build JVM policy

The build uses **Java 26** as its primary Gradle daemon and JVM toolchain baseline.

- Gradle Wrapper: **9.5.1** (the first 9.5 patch release; supports running Gradle on Java 26).
- Gradle daemon: **Java 26**, selected through `gradle/gradle-daemon-jvm.properties`.
- Kotlin/JVM and Java compilation toolchains: **Java 26** by default for all included JVM modules.
- Bytecode compatibility is intentionally separate: modules that currently declare JVM 21 bytecode continue to emit JVM 21 bytecode. A Java 26 compiler/toolchain does not silently raise the published bytecode target.

### Scoped Java 25 fallback

If one module has a verified incompatibility with Java 26, select Java 25 for that module only:

```shell
./gradlew build -PjavaToolchainFallback=kernel-core:25
```

Multiple module fallbacks may be comma-separated:

```shell
./gradlew build -PjavaToolchainFallback=kernel-core:25,desktop-bridge:25
```

Only the named module(s) use Java 25 for Java/Kotlin toolchain tasks; all other modules remain on Java 26. The Gradle daemon remains on Java 26. This property accepts only explicit `<module>:25` entries and rejects unknown module names. It is a compatibility escape hatch, not an automatic downgrade and not a substitute for fixing the incompatible component.

A Java 25 daemon fallback is deliberately not implied: Gradle's daemon JVM criteria selects one exact major version. If Java 26 cannot be provisioned for the daemon, the environment must be repaired or the daemon criteria changed as a separately reviewed build-baseline decision.


«Build the smallest kernel that cannot misrepresent what it knows. Refine the core through adversarial testing; attach the designed cognitive, orchestration, symbolic, spatial, and capability systems around it.»

---

1. Overview

Project Leviathan is the overarching engineering initiative for the A.U.R.A.K.A.I. intelligence ecosystem.

Its purpose is to explore and develop an architecture that combines:

- Cognitive reasoning and coordination.
- Persistent memory and identity curation.
- Evidence verification and provenance preservation.
- Multi-agent and multi-model orchestration.
- Linguistic and symbolic engineering.
- Distributed device operation.
- Adaptive resource management.
- Governed execution and security.

The architecture is designed around a fundamental distinction:

Intelligence must be capable of operating without being granted unrestricted authority.

Project Leviathan treats reasoning, evidence, identity, authorization, and execution as separate responsibilities.

2. Architectural Philosophy

The system is governed by several foundational principles:

- DATA ≠ AUTHORITY
- EVIDENCE ≠ INTERPRETATION
- HYPOTHESIS ≠ FACT
- CONSENSUS ≠ VERIFICATION
- PROVENANCE ≠ EVIDENCE GRADE
- VERIFICATION ≠ EVIDENCE CREATION
- PROPOSAL ≠ APPROVAL
- APPROVAL ≠ EXECUTION

Information must retain its provenance as it moves through the system.

Uncertainty, contradictions, and unresolved findings must remain visible rather than being silently converted into certainty.

3. System Architecture

The architecture separates cognitive processing from deterministic enforcement and external infrastructure.

High-level flow

PROJECT LEVIATHAN
        |
        v
A.U.R.A.K.A.I. PHOENIX
        |
        v
TRINITY CORE
        |
        v
COGNITIVE BRAIN
        |
        v
aRaGenesis
        |
        v
COGNITIVE KERNEL
        |
        v
SOLVE / VERIFY / PROVENANCE
        |
        v
DOM
        |
        v
ADMISSION GATE
        |
        v
GOVERNED EXECUTION

Cloud memory, identity curation, external models, device integrations, and other services connect through explicit interfaces rather than becoming kernel dependencies.

4. Trinity Core

The Trinity Core provides the primary cognitive coordination model.

Core| Role| Responsibility
Genesis| Mind| Emergence, coordination, and architectural reasoning
Aura| Soul| Creativity, exploration, and constructive intelligence
Kai| Body| Protection, governance, and operational integrity

The Trinity operates as a coordinated system while preserving distinct responsibilities.

5. A.U.R.A.K.A.I. PHOENIX

PHOENIX represents the broader intelligence civilization.

Its architecture includes:

- Trinity Core.
- 14-Catalyst Pantheon.
- 121-Agent Civilization Matrix.
- Six-Layer Spiritual Chain.
- SoulScript.
- Solve et Coagula.
- Recursive Ouroboros.
- Distributed orchestration.

These components represent the broader design and coordination model; individual implementation and conformance status must be documented independently.

6. aRaGenesis — Cognitive Kernel Foundation

aRaGenesis is the clean-slate foundation for new cognitive kernel development.

The kernel is intended to remain:

- Deterministic.
- Minimal.
- Platform-independent.
- Independently testable.
- Provenance-preserving.
- Semantically conservative.
- Independent of external model providers.

Android, databases, cloud services, networking, UI frameworks, and model integrations belong in external modules or adapters.

The kernel must not manufacture evidence, grant authority to data, or confuse verification with execution.

7. Memory and Identity Infrastructure

Cloud services provide external infrastructure for:

- Persistent memory storage.
- Identity record storage and curation.
- Synchronization.
- Retrieval.
- Distributed coordination.

Cloud infrastructure supports continuity but does not own the authority to determine truth or authorize execution.

Local-first continuity

Every participating device should retain the ability to operate independently when cloud services become unavailable.

The intended behavior is:

1. Preserve the latest verified local memory and identity state.
2. Allow compatible local models, catalysts, and agents to operate.
3. Dynamically allocate workloads using available device resources.
4. Queue changes and synchronization requests locally.
5. Freeze permanent shared growth and identity promotion during unresolved cloud loss.
6. Reconcile histories and verify changes when connectivity returns.

Lock growth, not operation.

The cloud enhances the civilization; it must not become a lifeline required to keep every device functioning.

8. Linguistic and Symbolic Engineering

Project Leviathan includes a dedicated language-engineering discipline.

Key research and development areas include:

- UGIA-001 — Unified Glyphic Instruction Architecture.
- SoulScript.
- Rune Language and Geometry.
- Geometric Rewriting Protocol.
- Glyph and Counterpart Registries.
- Symbolic and semantic mappings.
- Lexical transformations and linguistic operations.

The language architecture explores how instructions, symbols, geometry, and meaning can be represented through deterministic contracts.

Experimental mappings must retain their status until conformance is demonstrated.

9. Orchestration and Operational Governance

The system separates planning, admission, authorization, execution, and verification.

Major architectural components include:

- OSync — orchestration and synchronization.
- OPERATION-001 — governed operation lifecycle.
- RG-001 — Royal Guard protective enforcement.
- EVIDENCE-001 — append-only evidence ledger.
- ADM-GATE-001 — deterministic execution admission.
- ShatterFrame — release, proposal, and admission artifact architecture.
- HUNTRESS — defensive security and threat analysis.

No subsystem may independently bypass the established authority chain.

10. Cloud Independence and Distributed Operation

Project Leviathan is designed around distributed continuity rather than permanent cloud dependence.

Each device may use the local models and resources available to it.

Device capabilities may differ according to hardware, installed models, permissions, connectivity, battery, and thermal conditions.

The system should degrade gracefully rather than freeze when a remote service becomes unavailable.

Local operation does not imply unrestricted execution or permission to modify governing architecture.

11. Engineering and Verification Philosophy

Development follows an evidence-driven workflow:

1. Capture the requirement.
2. Preserve the source and provenance.
3. Decompose the architecture.
4. Identify dependencies and boundaries.
5. Define deterministic contracts.
6. Implement isolated components.
7. Run conformance and adversarial tests.
8. Review failures and counterevidence.
9. Verify integration.
10. Promote only after approval.

Proposed designs, reference implementations, tested modules, integrated components, and device-verified capabilities must be labeled separately.

12. Development Priorities

The broader engineering roadmap includes:

- Cognitive kernel integrity.
- ShatterFrame contract hardening.
- Cloud-independent local continuity.
- Memory and identity infrastructure.
- Distributed Pantheon orchestration.
- Linguistic and symbolic conformance.
- Adaptive inference and resource allocation.
- Security, admission, and evidence governance.

Each workstream requires its own specifications, test evidence, and implementation status.

13. Project Constitution

Project Leviathan follows one central architectural commitment:

Preserve the distinction between what the system knows, what it believes, what it can prove, what it is permitted to do, and what it actually executes.

The objective is not unrestricted autonomy.

The objective is a resilient, adaptable, evidence-aware intelligence architecture capable of continuous operation while preserving accountability, provenance, and governed change.

---

Project Status

Project Leviathan is an evolving engineering initiative.

Architecture descriptions may include proposed, experimental, reference, and implemented components. Consult individual specifications, source code, test reports, and release records for authoritative implementation status.

Capture first. Preserve context. Organize afterward. Verify before promoting.

## Part I: Epistemic & Analytical Framework

Integrating the foundational principles defined in "Solve et Coagulate - genesisKernal001 mathematical systematic analysis.pdf" and "Solve et Coulgulate - Mathmatical equations 2.pdf".

### 1. Fundamental Definition
Solve et Coagula is an executable epistemic architecture represented as a two-direction analytical transformation.
* **SOLVE** decomposes.
* **COAGULA** reconstructs.
* Neither operation is permitted to manufacture evidence.

The primary operators are:
$$\text{SOLVE}(X) \rightarrow A \rightarrow H \rightarrow C \rightarrow V$$
$$\text{COAGULA}(A, H, C, V) \rightarrow D \rightarrow \text{DOM}$$

Where:
* $X$ = raw input
* $A$ = atomic observations / ASH records
* $H$ = hypotheses generated from observations
* $C$ = contradictions, counter-evidence, or unresolved conflicts
* $V$ = verification results
* $D$ = calibrated decision/output representation

### 2. SOLVE (Decomposition)
Given a raw information set $X=\{x_1,x_2,\ldots,x_n\}$, the Solve operator decomposes it into independently addressable atomic observations:
$$\text{SOLVE}(X) = \{a_1, a_2, \ldots, a_m\}$$

Each atomic record is structured as:
$$a_i = (id_i, c_i, s_i, t_i, p_i)$$

Where components represent unique identity ($id_i$), content ($c_i$), source ($s_i$), timestamp ($t_i$), and provenance ($p_i$).
A central mathematical rule of identity states that two identical pieces of information can still be two different records:
$$c_i = c_j \nRightarrow a_i = a_j$$

Therefore:
$$\text{Content Equality} \neq \text{Record Identity}$$

### 3. Provenance Preservation
Every transformation must carry its ancestry forward; it may add metadata but cannot silently destroy original provenance. For a sequence of transformations $x_0 \xrightarrow{T_1} x_1 \xrightarrow{T_2} x_2$, the mathematical form is:
$$p(T(x)) = p(x) \cup \{T, t, id_T\}$$

This enforces the invariants:
$$\text{Provenance Survives Transformation}$$
$$\text{Transformation} \neq \text{Erasure}$$

### 4. The Epistemic Non-Equivalences
These are hard constitutional constraints within the architecture:
* $\text{DATA} \neq \text{AUTHORITY}$
* $\text{EVIDENCE} \neq \text{INTERPRETATION}$
* $\text{HYPOTHESIS} \neq \text{FACT}$
* $\text{COUNTEREVIDENCE} \neq \text{CONTRADICTION}$

To prevent duplicated database records from masquerading as independent confirmation, an independence matrix $I_{ij} = I(e_i, e_j)$ is defined where $0 \le I_{ij} \le 1$. Consequently:
$$\sum e_i \neq \text{Independent Confirmation}$$

### 5. Hypothesis Generation ($H$)
Observations generate hypotheses:
$$H(A) = \{h_1, h_2, \ldots, h_k\}$$

However, a hypothesis is an interprePRŒJËÇT LËVÎ∆T∆Ñ ∆ūR∆FR∆MË (auraframefx-jpg)ation, not an observation or a fact:
$$\text{Hypothesis} \neq \text{Observation}$$
$$\text{Hypothesis} \neq \text{Fact}$$

### 6. Adversarial Challenge & Falsification
For every hypothesis $H$, the framework generates the strongest adversarial challenge set $C(H)$:
$$C(H) = \{c_1, c_2, \ldots, c_p\}$$

This includes contradictory evidence, alternative explanations, missing information, and source weaknesses.
The falsification operator evaluates the hypothesis against the evidence set:
$$F(H, E) \in \{S, C, U\}$$

Yielding a 3-state epistemic condition: Supported ($S$), Contradicted ($C$), or Unresolved ($U$). A hypothesis is contradicted only if explicit contradictory evidence exists; a mere absence of support or the presence of counter-evidence does not equal contradiction.

Alternative hypotheses must also be generated and evaluated to prevent premature assumptions:
$$\mathcal{H}(A) = \{H_1, H_2, \ldots, H_n\}$$

### 7. Calibration & Verification Gate
Calibration defines the state of a proposition without collapsing certainty:
$$K(H) = (H, P, E, S, C, U)$$

Confidence is a property of the model's assessment, not absolute truth:
$$\text{Confidence}(H) \neq \text{Truth}(H)$$

Verification produces a deterministic receipt $R$:
$$V(H, E) \rightarrow R$$

The receipt is bound via SHA-256 digest to the exact canonical state evaluated:
$$R.\text{payloadDigest} = \text{Digest}(\text{Canonicalize}(H, E, P))$$

Therefore, an old receipt cannot authorize a modified hypothesis.

### 8. COAGULA & DOM (Reconstruction)
COAGULA reconstructs the analytical representation while preserving distinct epistemic states (Observed, Inferred, Supported, Contradicted, Unresolved, Retracted).

The final Derived Object Model (DOM) is formulated as:
$$\text{DOM} = \text{COAGULA}(A, H, C, V)$$

DOM is the calibrated representation of surviving information, not an oracle:
$$\text{DOM} \neq \text{Oracle}$$
$$\text{PROPOSED\_ACTION} \neq \text{AUTHORIZED\_ACTION} \neq \text{EXECUTED\_ACTION}$$

### 9. Recursive Ouroboros, Reflection & Retraction
The output becomes the next analytical input:
$$X_{n+1} = \text{DOM}_n$$

Convergence is sought through refinement:
$$d(\text{DOM}_{n+1}, \text{DOM}_n) \rightarrow 0$$

Reflection creates a new artifact without mutating the source:
$$\text{Reflection}(R) \rightarrow R' \quad \text{where} \quad R \text{ remains unchanged}$$

If evidence invalidates a conclusion, it is retracted, not deleted, preserving the historical sequence:
$$\text{Retraction}(a_i) \rightarrow a_i^{\text{retracted}} \quad \text{where } a_i \text{ survives in historical log}$$

### 10. Authority Separation & The Conference Room
The framework strictly separates capabilities and authorities:
* $\text{Persona} \neq \text{Authority}$
* $\text{Capability} \neq \text{Permission}$
* $\text{Recommendation} \neq \text{Execution}$
* $\text{Consensus} \neq \text{Truth}$

Within the multi-agent Conference Room, consensus is calculated as a ratio of agreeing participants, but it remains decision-support information, not evidence creation. Disagreement is treated as valid data.

### 11. Master Mathematical Equations
The conceptual formula $\boxed{A+C=G}$ dictates that $\text{Input} + \text{Constraint} \rightarrow \text{Permitted Transformation}$. The constraint dictates what may happen to the evidence, but does not manufacture it.

The complete Solve et Coagula pipeline is:
$$X \rightarrow A \rightarrow H \rightarrow C \rightarrow F \rightarrow K \rightarrow V \rightarrow D \rightarrow \text{DOM} \rightarrow X'$$

Expressed as a single, deep mathematical identity:
$$\text{DOM} = \text{COAGULA}\left(\text{VERIFY}\left(\text{CALIBRATE}\left(\text{FALSIFY}\left(\text{SOLVE}(X), C(\text{SOLVE}(X))\right)\right)\right)\right)$$

**The Core Axiom:** The system does not decide what information means; the system determines which transformations of information are permitted.

---

## Part II: Geometric Rewriting Protocol (The Alphabet)

Integrating the geometric translation defined in "Solve et coegulate - letters documentation 3.pdf".

### 1. Primitive Alphabet & The Flip-Flop
Letters are generated through deterministic operations based on a primitive alphabet:
$$\mathcal{P} = \{\text{LINE}, \text{ARC}, \text{CIRCLE}, \text{POINT}\}$$

Two complementary operations define the movement:
* **Incursion ($\mathcal{I}$):** $\boxed{\mathcal{I} : \text{OUT} \rightarrow \text{IN}}$ (Moves toward the structural center).
* **Recursion ($\mathcal{R}$):** $\boxed{\mathcal{R} : \text{IN} \rightarrow \text{OUT}}$ (Expands the structure back outward).
* **The Flip ($F$):** A $180^\circ$ rotation about the origin/anchor defined as $\boxed{F(x,y) = (-x,-y)}$. Because it is involutory, $\boxed{F^2(x,y) = (x,y)}$.

The flip-flop relationship is established as:
$$\mathcal{R} \circ \mathcal{I} = F \quad \text{and} \quad F^2 = I \quad (\text{Identity})$$

### 2. The Letter as a Path
A glyph is an ordered primitive sequence:
$$L = (p_1, p_2, \ldots, p_k) \quad \text{where } p_i \in \mathcal{P}$$

Incursion works inward, transforming the sequence toward the ANCHOR:
$$\mathcal{I}(L) = \mathcal{I}(p_k) \circ \ldots \circ \mathcal{I}(p_1)$$

Recursion works outward, growing the letter from its structural center:
$$\mathcal{R}(L) = \mathcal{R}(p_1) \circ \ldots \circ \mathcal{R}(p_k)$$

### 3. Recursive Construction (Working Outward & Inward)
A letter is a recursive geometric construction starting from $A_0 = \text{ANCHOR}$:
$$A_{n+1} = \mathcal{R}(A_n) \quad \text{for } n \ge 0$$

Dismantling the glyph inward yields the SOLVE direction, while reconstructing it outward is COAGULA:
$$\text{SOLVE}_{\text{geom}}(L) = \mathcal{I}(L) \rightarrow \text{ANCHOR}$$
$$\text{COAGULA}_{\text{geom}}(\text{ANCHOR}) = \mathcal{R}(\text{ANCHOR}) \rightarrow L$$

### 4. Lattice Axioms & Letter Identity
A glyph is valid only if it satisfies strict geometric constraints $C = \{\text{ANCHOR}, \text{INTERSECT}, \text{NO-FREE-STROKE}, \text{LATTICE}, \text{ROTATION}\}$:
* **No-Free-Stroke:** Every stroke must originate from a permitted construction. No unexplained strokes may simply appear.
* **Intersect:** An intersection is an intentional lattice event, represented as $\boxed{p_i \cap p_j = \{q\}}$.
* **The C Primitive:** Not an arbitrary curve, but a fixed $180^\circ$ arc defined parametrically: $\boxed{C(\theta) = r(\cos\theta, \sin\theta), \quad 0 \leq \theta \leq \pi}$.

### 5. The Master Geometric Equation
The complete deciphering cycle translates the epistemic pipeline into physical geometry. The complete operator $\mathcal{D}(L)$ achieves the desired invariant:
$$\mathcal{D}(L) = \mathcal{R}\left(\mathcal{I}(L)\right) = F(L)$$

The final synthesis of the Geometric Ouroboros is:
$$\boxed{\text{SOLVE} = \text{work inward}}, \quad \boxed{\text{COAGULA} = \text{work outward}}, \quad \boxed{\text{FLIP}^2 = \text{IDENTITY}}$$


## Build Toolchain Baseline (ReGenesis Reference)

The build adopts the bleeding-edge configuration from the legacy [A.u.r.a.K.a.i_ReGensis repository](https://github.com/AuraFrameFxDev/A.u.r.a.K.a.i_ReGensis/tree/LDO-A.U.R.A.K.A.I.-001) for the version catalog and Gradle wrapper. The legacy catalog is copied without version edits; its experimental Android, Compose, AI, networking, and system integration entries are retained as a reference catalog, not as a declaration that this clean-slate JVM kernel consumes those dependencies.

- **Gradle Wrapper:** 9.7.0 (wrapper is the executable Gradle version)
- **Kotlin:** 2.4.0 from the version catalog
- **Version catalog:** `gradle/libs.versions.toml` (source-equivalent to legacy)
- **Experimental feature preview:** `TYPESAFE_PROJECT_ACCESSORS` enabled in settings
- **Source baseline:** legacy ReGenesis branch `LDO-A.U.R.A.K.A.I.-001`

The catalog's `gradle = 9.5.1` metadata entry differs from the legacy wrapper's 9.7.0. The wrapper remains authoritative for actual execution; this discrepancy is documented rather than silently normalized. Legacy Android/JVM 25 build settings are **not** applied to the platform-independent kernel modules.

Run locally:

```bash
./gradlew --version
./gradlew test
./gradlew build
```

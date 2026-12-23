# Less-Than-Like-Minded Systems Architecture — IP-Safe Diagrams

**Source:** 14-page Library candidate package, inspected 2026-12-19  
**Status:** RECOVERED CONCEPTUAL DIAGRAMS / DRAFT / NOT RUNTIME TOPOLOGY  
**Authority effect:** NONE

These diagrams restore the two Mermaid source blocks from the candidate package. They are explanatory architecture patterns, not claims that all depicted gates, ledgers, agents, contracts, or adapters are deployed or integrated. Render and visually review before external use.

## 1. Reciprocal Data Exchange & Provenance Sequence

~~~mermaid
sequenceDiagram
    autonumber
    participant A as Agent / Domain A
    participant GA as Admission Gate A
    participant X as Exchange Contract
    participant GB as Admission Gate B
    participant B as Agent / Domain B
    participant P as Provenance Ledger
    participant V as Independent Verifier

    A->>GA: Request exchange + identity + capability scope
    GA->>GA: Authenticate source; evaluate admission policy
    alt Admission rejected
        GA-->>A: Reject / quarantine with reason
    else Admission accepted
        GA->>X: Propose schema + version + constraints
        X->>GB: Validate reciprocal contract
        GB->>B: Present bounded exchange request
        B-->>GB: Accept / counter-propose / reject
        GB-->>X: Contract decision
        X-->>GA: Negotiated schema and limits
        A->>P: Record source payload hash, origin, timestamp, schema
        A->>X: Send payload under agreed contract
        X->>GB: Deliver payload + provenance envelope
        GB->>P: Record receipt and integrity check
        GB->>B: Deliver admitted representation
        B->>B: Transform within declared scope
        B->>P: Record transform ID, version, inputs, outputs, lineage
        B->>V: Submit claim + evidence references
        V->>V: Independently verify against declared criteria
        alt Verification fails or remains unresolved
            V-->>B: Reject / unresolved / request evidence
            B->>P: Record failure state; preserve original lineage
        else Verification passes
            V-->>B: Verification receipt (bounded scope)
            B->>P: Record receipt; do not elevate beyond tested scope
            B-->>A: Reciprocal response + result + provenance reference
            A->>V: Validate returned result and provenance
            V-->>A: Accept / reject / quarantine
        end
    end
~~~

**Reading notes:** Both participants validate the exchange. The provenance ledger records source and transformation lineage. A verifier returns a bounded receipt; it does not create evidence or grant execution authority. A successful exchange does not imply that all claims are true or that either participant is globally trusted.

## 2. Less-Than-Like-Minded Multi-Agent Topology

~~~mermaid
flowchart TD
    SRC[Heterogeneous sources and agents] --> ING[Ingress boundary]
    ING --> ID[Identity and source assessment]
    ID --> ADM{Admission Gate}
    ADM -->|Denied| Q[Quarantine / rejection record]
    ADM -->|Admitted| SC[Schema and contract validation]
    SC -->|Invalid or incompatible| ISO[Isolate interface / request renegotiation]
    SC -->|Valid| CAP{Capability and policy gate}
    CAP -->|Not authorized| DENY[No execution; record denial]
    CAP -->|Authorized, bounded scope| ORCH[Orchestrator / task decomposition]

    ORCH --> A1[Agent A: domain specialist]
    ORCH --> A2[Agent B: independent perspective]
    ORCH --> A3[Agent C: verifier / challenger]

    A1 --> EV[Evidence and provenance envelope]
    A2 --> EV
    EV --> CHK[Independent verification loop]
    A3 --> CHK
    CHK --> DEC{Verification state}
    DEC -->|Pass within stated scope| AUTH{Separate authorization gate}
    DEC -->|Fail| FAIL[Fail closed / isolate result]
    DEC -->|Unknown or conflicting| HOLD[Hold / request evidence / human review]

    AUTH -->|Not authorized| DENY
    AUTH -->|Authorized| EXEC[Bounded execution]
    EXEC --> AUD[Append-only decision and provenance record]
    FAIL --> AUD
    HOLD --> AUD
    DENY --> AUD
    Q --> AUD
    ISO --> AUD

    AUD --> FB[Controlled feedback and learning proposal]
    FB -.->|Proposal only; no automatic policy mutation| ORCH
~~~

**Reading notes:** Agents may disagree and still contribute useful independent evidence. Verification is separate from authorization. A failed or unresolved path is contained. Feedback can propose changes, but it cannot silently mutate governing policy.

## 3. Conceptual interface and evidence envelope

A conceptual exchange envelope should carry, at minimum:

- source/participant identifier and declared role;
- message and correlation identifiers;
- schema identifier and version;
- original payload reference or immutable capture;
- transformation identifiers and ordered lineage;
- integrity metadata (for example, hashes) where appropriate;
- claim/evidence references kept distinct;
- requested capability and scope;
- admission, verification, authorization, and execution states;
- timestamps and relevant policy/version references.

## 4. IP and safety boundary

The original addendum intentionally omits source code, keys, credentials, internal endpoints, proprietary schemas, customer data, and sensitive deployment details. It is a conceptual architecture explanation, not a flight-control design, aerospace certification artifact, or claim of deployment in a safety-critical environment.

**Core boundary:** verification is not authorization; authorization is not execution; feedback is proposal-only.

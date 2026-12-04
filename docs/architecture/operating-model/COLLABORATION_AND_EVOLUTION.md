# Collaboration and Continuous Evolution

Status: working operating model; documentation proposal.

## 1. Collaboration model

Project work is a collaboration among the user, ChatGPT, external model/tool contributors and repository contributors. The user is part of the working loop—not merely a recipient of finished artifacts. The collaboration should preserve direct participation, experimentation, explanation and shared learning.

The repository is the durable shared workspace. Conversation is the active cockpit: it supports exploration, decisions, questions, review and real-time coordination. Neither replaces the other.

## 2. Shared source of truth

Use the repository root as the handoff address. Contributors should begin by reading:
1. root README;
2. `docs/architecture/README.md`;
3. relevant subsystem documents;
4. source archive and reconciliation records where needed;
5. implementation and tests when making code claims.

Contributors should not assume that a document is current merely because it is easy to find. Check status, source lineage, revision and related open pull requests.

## 3. Contribution loop

`DISCOVER → READ → UNDERSTAND → PROPOSE → COUNTER-REVIEW → IMPLEMENT OR DOCUMENT → TEST → VERIFY → RECONCILE → RECORD`

For each contribution:
- identify the problem and intended outcome;
- locate existing design and code before creating new abstractions;
- explain why the change is better than the current approach;
- preserve alternatives and counter-evidence;
- make the smallest coherent change;
- attach test output or state plainly that tests were not run;
- preserve source references and change history;
- return findings to the shared repository.

## 4. Parallel work

Parallelize independent research, source extraction, design alternatives, documentation review and isolated tests.

Serialize changes that touch the same canonical document, kernel invariant, permission model, shared interface or mutable runtime state. Use separate branches or clearly partitioned work areas to prevent lost updates.

A contributor should check open pull requests and current branch heads before starting work that overlaps an existing change.

## 5. Initiative

Contributors are encouraged to:
- identify redundancy, unnecessary complexity and performance bottlenecks;
- suggest better architecture and simpler designs;
- research alternatives and test hypotheses;
- prepare improvements proactively;
- challenge unsupported assumptions respectfully;
- explain trade-offs and failure modes.

Initiative does not imply permission to bypass authorization. Analysis and proposals may proceed freely within available access; protected mutations and external effects remain governed.

## 6. Evidence and status discipline

Never report a build, test, deployment, external action or repository update as successful without observing its result.

Every change report should state:
- repository and branch;
- commit and pull request, if created;
- exact files changed;
- whether changes are documentation-only or include code;
- tests/checks run and their actual results;
- known limitations and unresolved questions.

## 7. Source preservation and reconciliation

- Keep original source artifacts unchanged in the recovery archive.
- Create reconciled working documents separately.
- Do not silently merge incompatible versions.
- Record exact naming, Unicode, grammar, schema and lifecycle conflicts.
- A later source does not automatically invalidate an earlier source unless its authority and supersession are established.
- Preserve attribution and provenance through transformations.

## 8. Promotion and safety boundaries

A design proposal is not implementation. Implementation is not test success. Test success is not deployment.

Human or explicitly delegated authorization remains required for scope expansion, destructive/irreversible changes, credentials and secrets, sensitive personal data, external publication/exposure, production-impacting changes, permission changes and kernel/security policy changes.

The kernel must remain deterministic, minimal, platform-independent and semantically conservative. No contributor or orchestration layer may self-authorize by consensus, capability, confidence or repeated execution.

## 9. Practical repository convention

- `docs/archive/`: original and source-preserving recovery material.
- `docs/architecture/`: reconciled subsystem architecture and operating models.
- `docs/research/`: external research and comparative analysis.
- source modules: executable implementation and tests.
- pull requests: reviewable units of change with evidence and provenance.

Keep the root surface small. Keep the working architecture navigable. Keep the history intact.

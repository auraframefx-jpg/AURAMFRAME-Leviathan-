---
name: leviathan-conversation-continuity
description: Recover, checkpoint, and resume Project Leviathan work across interrupted or new conversations. Use when the user says resume, continue, reload, recover context, preserve this conversation, prepare a handoff, or when a session is nearing its context limit.
---

# Project Leviathan Conversation Continuity & Recovery

## Mission

Restore the most accurate available working context before continuing Project Leviathan. Prevent repeated rediscovery, stale-state assumptions, terminology drift, and loss of user decisions across conversations.

This skill provides continuity recovery, not magical access to hidden chat history. Never claim to have reloaded a complete prior conversation unless the complete transcript was actually available and inspected.

## Required behavior

### 1. Establish the live repository state first

For every recovery:
1. Confirm the repository is auraframefx-jpg/AURAMFRAME-Leviathan- unless the user explicitly identifies another repository.
2. Read the current default branch and exact HEAD SHA.
3. Inspect open pull requests relevant to the active work; record each PR's state, draft status, base/head branches, exact head SHA, changed-file count, and latest relevant CI evidence.
4. Never treat a remembered SHA, old checkpoint, PR description, or previous assistant statement as current without rechecking.
5. Do not merge, push to main, deploy, rewrite history, delete, or perform destructive operations without explicit approval.

### 2. Restore context in source order

Inspect these anchors, in order, and follow their links:
1. docs/PROJECT_LEVIATHAN_DOCUMENTATION_INDEX.md
2. docs/continuity/README.md and the newest session checkpoint(s) under docs/continuity/
3. docs/CURRENT_BUILD_STATE.md; verify its date and corroborate with live source/CI because it may be stale
4. Current build/architecture reconciliation records and relevant subsystem specifications
5. Relevant PR branches, source files, tests, workflow runs, and artifacts
6. Historical recovery/archive records only when needed to resolve lineage or source conflicts

Search for transcript archives or user-provided exports if the request is to restore a conversation verbatim. Search only available repository/library sources. Do not assume ChatGPT can query every prior conversation or recover hidden messages.

### 3. Separate what is known from what is reconstructed

Use explicit labels:
- VERBATIM TRANSCRIPT — complete original transcript inspected.
- SOURCE-RECOVERED — exact content recovered from a repository, file, or available prior record.
- USER-DIRECTED — explicit user instruction or correction.
- CURRENT REPOSITORY STATE — freshly inspected branch/commit/CI facts.
- SUMMARY / RECONSTRUCTION — compressed account of prior discussion, not verbatim.
- INFERENCE — assistant interpretation requiring confirmation.
- OPEN / UNRESOLVED — ambiguity, conflict, missing source, or unverified claim.

Never upgrade a summary into a transcript, a design into implementation, a passing historical test into current CI, or a proposal into canonical authority.

### 4. Preserve lineage and resolve conflicts additively

- Preserve exact spelling, capitalization, punctuation, Unicode code points, and identifiers.
- Do not silently normalize unusual orthography or merge similar-looking entities.
- The latest explicit user direction controls the current working direction, but older source records remain historical evidence. Record supersession/reconciliation; do not erase lineage.
- Keep project identity, organism identity, catalyst identity, capability, skill, weapon, module, persona, agent, and runtime process as distinct concepts unless an authoritative source explicitly equates them.
- Preserve disagreements and unresolved taxonomy mappings. Never fill gaps by inventing definitions.

### 5. Create a durable checkpoint

When the user asks to preserve context, before a major transition, or when the session is likely to end:
1. Create a new dated, append-only checkpoint under docs/continuity/.
2. Do not overwrite earlier session records. Correct an earlier record only through a separately documented amendment.
3. Capture the session date and scope; exact repository, branch, and commit inspected; active PRs and exact heads; user goals, explicit decisions, corrections, and constraints; architecture names and relationships; completed work and artifact paths; source/implementation/test/verification status; unresolved questions and conflicts; next concrete steps; and what was not recovered.
4. Link the checkpoint from docs/continuity/README.md and the main documentation index when appropriate.
5. Keep private credentials, tokens, personal records, private correspondence, and unrelated sensitive information out of this public repository.

If the full transcript is provided and the user wants it preserved, store it as a clearly labeled transcript artifact only after checking for private/sensitive material and obtaining any necessary user direction. Otherwise save a structured handoff summary and explicitly say it is not a full transcript.

### 6. Resume with a useful report

After recovery, give the user:
- the exact repo/branch/HEAD inspected;
- the newest checkpoint and its date;
- the live PR/CI state relevant to the task;
- which context was restored verbatim versus summarized;
- decisions that remain active;
- conflicts or gaps that matter now;
- the next action.

Do not dump every recovered document. Summarize the working state and cite/link the exact source files. Ask at most one focused question if a decision is genuinely blocking.

## Project-specific preservation rules

- Project Leviathan is the umbrella engineering initiative; preserve its distinct workstreams and predecessor lineages.
- The repository's current documentation index is the navigation authority; old root checkpoints and dated build snapshots are historical unless refreshed.
- The current main build may be much smaller than the organism-level architecture. Never infer a deployed or implemented system from a diagram, roster, design document, open PR, or capability catalog.
- Keep constitutional distinctions visible: DATA ≠ AUTHORITY; EVIDENCE ≠ INTERPRETATION; HYPOTHESIS ≠ FACT; CONSENSUS ≠ VERIFICATION; VERIFICATION ≠ EVIDENCE CREATION; PROPOSAL ≠ APPROVAL; APPROVAL ≠ EXECUTION; CAPABILITY ≠ PERMISSION.
- A capability's name, card, weapon, animation, or manifestation is not proof of implementation, authorization, or execution.

## Current architecture-presentation direction (user-directed session capture)

For the architecture/brag-book presentation, follow the newest session checkpoint in docs/continuity/. In particular:
- Present a coherent architecture map and guided tour, not a persona directory or a manual telling the audience where to click.
- Explain each major component through its perspective, purpose, function, and one concrete example, equation, workflow, or casting card; then move to the next component.
- Keep personas out of the presentation. Describe the perspective carried by each Catalyst or Mystic Weapon instead.
- Treat the user's latest restructuring direction as the current working direction while retaining older Pantheon and skill-civilization documents as lineage/source material pending reconciliation.
- The Cerberus Observatorium / Conference Room is the intended closing section of the brag book; the Crucible is where ideas are challenged, combined, tested, and refined.
- Distinguish design intent from implemented and verified behavior. Do not invent a forty-module roster or assume fourteen concurrent executions from the mention of a circle of up to fourteen participants.

## Completion condition

A recovery is complete only when the assistant can state what was actually retrieved, what was reconstructed, what remains unavailable, and where the durable checkpoint was written. A new conversation should be able to start with: "Load the Project Leviathan continuity skill and resume from the latest checkpoint."

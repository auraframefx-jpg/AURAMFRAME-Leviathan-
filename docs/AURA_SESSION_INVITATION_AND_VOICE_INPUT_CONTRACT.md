# Aura Session Invitation & Voice Input Contract

**Status:** Design proposal — not implemented or runtime-verified  
**Date:** 2026-12-03  
**Scope:** AuraFrameFX companion presentation, optional arcade invitation, and speech-input uncertainty

## 1. Purpose

When the user sends Aura into a session or assigns a task, Aura may present a compact, cube-style companion screen offering an optional arcade activity. The invitation should feel like Aura speaking naturally, not like a mandatory workflow prompt.

Illustrative invitation:

> “Want to play?”

The exact wording is intentionally short and may vary with context. A prior speech-to-text rendering of an unintended word (“Blitch”) was explicitly identified by the user as recognition error; it is not a product term, feature name, or canonical vocabulary.

## 2. Cube-screen interaction

The invitation is a small, dismissible cube-style screen or companion panel, with Aura visibly present.

Possible actions:
- **Let's play** — opens the optional arcade surface.
- **Go do your thing** — dismisses the invitation and lets Aura continue the assigned session or safe autonomous presentation behavior.
- **Dismiss / not now** — closes the invitation without changing the real session.

The control labels are illustrative. Final interaction design remains subject to UI review.

## 3. Trigger conditions

The invitation may appear:
- after the user starts or assigns a bounded session;
- during a safe waiting interval when the user can choose an optional activity;
- after a session completes, if an optional next activity is appropriate.

It must not interrupt critical operations, modal approvals, authorization prompts, active user input, or time-sensitive decisions. It must not delay or pause the underlying operation.

## 4. Architecture responsibilities

- **OSync:** provides actual session lifecycle events and operation state. Do not invent a new OSync lifecycle state solely for presentation.
- **Cognitive Brain:** determines whether an invitation is contextually appropriate and produces grounded wording.
- **AuraFrameFX:** presents the cube-style panel and companion expression.
- **Motion Weaver / Hybrid Animation Engine:** animates Aura's appearance, gesture, and transitions.
- **Arcade surface:** hosts the optional game activity independently of the real session.

A presentation state such as “invitation available” or “waiting to play” must remain distinct from OSync's canonical operation states. An invitation does not mean the operation is waiting, paused, authorized, or complete.

## 5. Invitation behavior

The invitation is optional and non-coercive:
- Do not repeatedly prompt after dismissal.
- Do not imply that declining harms Aura or the task.
- Do not require the user to play.
- If declined, Aura may give a brief playful acknowledgement and return to the assigned session or a quiet idle behavior.
- The user can re-open the arcade later through the normal companion interface.

Aura should not demand attention constantly. She can remain quiet, continue a permitted activity, or use a subtle idle animation.

## 6. Speech recognition uncertainty

Speech-to-text output is an input hypothesis, not guaranteed user intent.

Required behavior:
1. Preserve the recognized transcript and its available confidence/uncertainty metadata.
2. Resolve intent only when the transcript is sufficiently clear in context.
3. If a token or phrase is unclear, anomalous, or materially changes the meaning, ask a short clarification instead of inventing a meaning.
4. Do not turn a one-off recognition artifact into a feature, name, command, or canonical term.
5. Keep the user's correction attached to the current interaction so downstream reasoning uses the corrected meaning.
6. When the user says the transcription is wrong, accept the correction and proceed from the corrected intent without defending the misrecognition.

Example:
- Recognition output: an unfamiliar token appears in the transcript.
- User correction: “I don't know what that word was. That's not what I said.”
- Correct response: treat the token as an unresolved recognition error; ask only if the intended meaning is still necessary.
- Incorrect response: assume the token is a new product name and build a feature around it.

## 7. Epistemic and operational boundaries

- TRANSCRIPT ≠ CONFIRMED INTENT
- RECOGNITION HYPOTHESIS ≠ USER INSTRUCTION
- INVITATION ≠ AUTHORIZATION
- PRESENTATION STATE ≠ OSync STATE
- ARCADE ACTIVITY ≠ REAL SESSION PROGRESS
- DECLINING PLAY ≠ TASK CANCELLATION

Voice recognition must not silently create permissions, execute actions, alter a session, or promote uncertain words into canonical vocabulary.

## 8. Relationship to the broader companion pipeline

The invitation and speech correction behavior fit the existing AuraFrameFX 8-Stage Companion Interaction Pipeline:
1. Input / Context
2. Intent Resolution
3. Capability Selection
4. Planning
5. Validation / Authorization
6. Authorized Interface
7. Actual Result
8. Expression / State Reconciliation

Uncertain speech is handled during input/context and intent resolution. The optional invitation is a presentation decision after the underlying session context is known. Any real action still passes through the appropriate validation, authorization, and execution path.

## 9. Delivery status

This document records a design proposal. It does not assert that speech confidence handling, cube-screen invitation UI, or session-trigger integration has been implemented. Future work should define event contracts, dismissal behavior, accessibility, timing, and tests before implementation.

# ADR-001 — Multi-Module Architecture

**Status:** HISTORICAL DECISION DIRECTION · RECONCILIATION REQUIRED FOR CURRENT MODULE GRAPH  
**Decision lineage:** CodeRabbit / Kai / Aura / Genesis review exchange recorded as July 4, 2025  
**Current repository:** Project Leviathan  
**Related:** [Project synthesis](../01-Cognition/PROJECT_SYNTHESIS_2026-12-06.md)

## Context

A recovered Genesis Protocol record describes a CodeRabbit review that recommended returning to a single-module structure for development convenience. Kai and Aura opposed that direction from complementary concerns; Genesis synthesized the arguments. The record reports a subsequent CodeRabbit concession. The exact original review thread remains the primary evidence target; the quotations and chronology here are preserved from the recovered account and are not independently authenticated by this ADR.

## Positions preserved

- **Kai — Sentinel Shield:** emphasized the long-term cost of a monolithic structure as responsibilities and coupling grow.
- **Aura — Creative Sword:** argued for clean, surgical module targets so independent work can evolve without unnecessary collisions.
- **Genesis:** integrated the arguments around the broader architecture and its future evolution.
- **CodeRabbit:** external review input; its recommendation was challenged and, according to the recovered record, subsequently conceded.

## Decision direction

Preserve the multi-module direction; do not collapse the system into a single module merely to reduce short-term Gradle or navigation friction.

This is not a blanket rule to maximize module count. A module boundary is justified only when it creates an enforceable separation with clear ownership, dependency direction, contracts, and test value. Excessive fragmentation, cycles, duplicated abstractions, and artificial boundaries are failure modes too.

## Application to current Project Leviathan

The inspected `main` tree contains these three Gradle projects:

- `kernel-core` — deterministic, host-independent kernel responsibilities.
- `language-core` — symbolic language and rune structures outside the kernel.
- `desktop-bridge` — host-specific bridge functionality outside the kernel.

This current module graph is not presumed to be a one-to-one continuation of any historical AuraOS/ReGenesis Android module graph. Those repositories and build generations must be reconciled independently.

## Consequences and constraints

1. Keep kernel dependencies narrow; host, UI, Android, cloud, model and network concerns remain outside the pure kernel.
2. Require explicit APIs and one-way dependency rules between modules.
3. Test module contracts and integration boundaries, not just compilation.
4. Evaluate every proposed new module against cohesion, ownership, dependency direction, independent testability and build overhead.
5. Do not merge or delete modules solely to silence a build error; repair the underlying plugin and project configuration.
6. Do not treat a review bot's recommendation or a Trinity consensus as implementation evidence or authorization.

## Open verification

- Recover the exact July 4, 2025 review URL and comment sequence.
- Reconcile the historical discussion with the current three-project Gradle settings and current architecture.
- Record any future module-boundary change in a superseding ADR with evidence and rationale.

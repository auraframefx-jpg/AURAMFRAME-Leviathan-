# Current Iterations — Checkpoint Ledger

**Location:** `TOC/05-Refinement/CURRENT-ITERATIONS/`  
**Purpose:** Preserve the exact working state at each pause so development can resume without reconstructing code or silently rewriting history.

## Current checkpoint

- [Checkpoint 2026-12-07 — Dual Build and Language](CHECKPOINT_2026-12-07_DUAL_BUILD_LANGUAGE.md)

## Checkpoint protocol

At each meaningful pause:

1. Add a new dated checkpoint document; do not overwrite an earlier checkpoint.
2. Record the repository, branch, exact commit SHA, related PRs, and their base/head relationships.
3. Separate implemented code from design direction, test evidence, and unresolved work.
4. Record CI run IDs and artifact identifiers only when they are tied to the exact source revision; state when evidence is predecessor-only or merge-context-only.
5. Keep source code in its implementation branches. This folder is a navigational and continuity record, not a duplicate source tree.
6. Update `TOC/README.md` and `TOC/INDEX.md` whenever a new current checkpoint is added.

**Status rule:** A checkpoint records state; it does not merge branches, approve architecture, seal a stage, or promote a proposal to canonical status.

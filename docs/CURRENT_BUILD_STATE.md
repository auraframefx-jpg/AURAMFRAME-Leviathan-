# Current Build State

**Updated:** 2026-11-29  
**Repository:** `auraframefx-jpg/AURAMFRAME-Leviathan-`  
**Baseline branch:** `main`  
**Refinement branch:** `recovery/refinement-2026-11-29`

## Status language

This document is a living map—not a claim that every subsystem is production-ready.

- **In repository:** source or specification is present in the inspected branch.
- **Implemented:** concrete source exists.
- **Tested (reported):** a historical checkpoint records a test run; that result has not been rerun in this session.
- **Verified now:** only when a fresh test/build result or independent inspection is attached to this update.
- **Design / reference:** documentation, contracts, prototypes, or research without confirmed integrated implementation.
- **Unknown:** the source evidence is insufficient.

## Active repository structure (main inspected 2026-11-29)

| Area | Location | Scope |
|---|---|---|
| Constitutional kernel | `kernel-core/` | Kotlin/JVM cognitive, epistemic, verification, admission and domain contracts |
| Rune/language engine | `language-core/` | Rune representation, geometric protocol, AST/parser and Pantheon loadouts |
| Desktop adapter | `desktop-bridge/` | Host-side HTTP bridge; adapter remains outside kernel |
| Desktop client | `tools/desktop_kernel_client.py` | Python IPC client |
| LegalPilot sample host | `LegalPilot/` | Example application/UI and domain features |
| Architecture/specs | `docs/` | Contracts, audit reports, specs and research |
| Root contracts | `SOULSCRIPT_BRAIN_RUN_CONTRACTS.md` | Brain/runtime contract document |

## Build modules

The inspected `settings.gradle.kts` includes only `kernel-core`, `language-core`, and `desktop-bridge`. `LegalPilot/` is a sample host/source tree, not an included Gradle project in this branch. Root Gradle build and test tasks therefore do not compile or test LegalPilot; validate it separately using its own build configuration, if present.

## Historical test evidence (not rerun in this update)

The November 5 checkpoint reports **91/91 tests passed** across kernel-core, language-core, and desktop-bridge. This is retained as historical evidence only; it is not a claim about the current main commit or this refinement branch. Run the commands in [Build & Test](BUILD_AND_TEST.md) and record the output before promoting a status to Verified now.

## Constitutional boundaries

- Data, evidence, hypotheses, authority, admission, and execution are distinct.
- Verification does not create evidence.
- Provenance must survive transformation.
- Proposals do not execute themselves.
- Consensus and telemetry do not grant authority.
- The kernel stays deterministic and host-independent; platform services remain adapters.
- Experimental rune mappings remain experimental until conformance is demonstrated.

## Current refinement delta

This branch adds an idempotency guard to verified-insight receipt accounting. Both public recording entry points share the receipt identity set so repeated calls for the same receipt cannot inflate the evolution-proposal threshold. A regression test is added. This patch is pending CI/build verification.

## Next refinement priorities

1. Run the full Gradle test suite on this branch and review any failures.
2. Audit receipt counting and evolution threshold semantics against all call sites.
3. Reconcile old checkpoint claims with current source and CI history.
4. Update subsystem status only with source and test evidence.
5. Continue implementation in small reviewable changes; do not merge automatically.

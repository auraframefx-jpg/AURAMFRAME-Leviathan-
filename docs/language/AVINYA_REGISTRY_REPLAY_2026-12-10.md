# AVINYA Registry Integration Replay — 2026-12-10

**Record:** AVINYA-REGISTRY-REPLAY-001  
**Base:** PR #33 exact head `b0241fb144bba057a34a3b2dc25987493848f7d2`  
**Branch:** `integration/avin-ya-registry-shape-dec001-2026-12-10`  
**Status:** DRAFT INTEGRATION / EXACT-HEAD CI PENDING  
**Authority effect:** NONE

## 1. Purpose

This branch replays three narrow validator/schema improvements onto the existing AVINYA language-registry integration lineage without retargeting or rewriting PR #30/#31 history:

- PR #39: distinguish missing, explicit null and wrong-type DEC-001 guard collections.
- PR #43: close unknown properties at the `specification_registry` root only; leave nested registry sections permissive.
- PR #48: report missing, null and wrong-type unresolved-token collection shapes without inventing, normalizing or discarding symbols.

The branch is based on PR #33 because it already registers `:tools:mt-reg-validator` and contains the language/registry integration workflow. PR #30 and #31 remain divergent; this replay does not reconcile their histories.

## 2. Source lineage and prior validation

| Source | Exact source head | Prior evidence |
|---|---|---|
| PR #33 integration | `b0241fb144bba057a34a3b2dc25987493848f7d2` | Run `47629609668` passed both jobs, but uploaded no JUnit XML |
| PR #39 DEC-001 shape | `dc9630952af00d486308c98e034fe9abf0e8dda9` | Run `47730438844`: 13 tests, 0 failures/errors/skips; artifact ZIP SHA-256 `711d39a85a863f1c309d03c03ea36dd74fc353d648e4ceb2a653b2fd3ed37f21` |
| PR #43 root schema closure | `fe5a5e690074b30693540d12aa4002aa5836939f` | Run `47994202857`: 14 tests, 0 failures/errors/skips; artifact ZIP SHA-256 `dcc43aa355d9c303641fd1293c9055384de617c728475c75fe137cf00a5d469f` |
| PR #48 unresolved collection shape | `064f881a4ef15a3546be52eba231f02ed66bbd3f` | No exact-head workflow; its narrow source/test change is replayed here and must be validated on this branch |

The PR #39 and PR #43 artifact ZIPs and embedded XML manifests were independently downloaded and hash-checked during this review. Their prior counts are not a substitute for the new combined branch's own run.

## 3. Combined behavior

- DEC-001 guard array: reports `missing`, `null`, or `type=...` distinctly at its exact source path.
- Unresolved-token collection: reports `missing`, `null`, `object`, `string`, `number`, `boolean`, or `wrong-type` as `SEM-UNRESOLVED-SHAPE-001`.
- Existing unresolved entries remain findings with their original source tokens and explicit statuses. Tests retain exact code points for `Ò` (U+00D2), `ö` (U+00F6), and `ó` (U+00F3).
- Unknown properties are rejected at the `specification_registry` root. Nested `additionalProperties` behavior remains unchanged in this slice.
- The supplied YAML is not rewritten. The existing counterpart-count discrepancy, historical count distinctions, per-record provenance gaps and unresolved symbols remain source findings.
- All findings retain `authority_effect: NONE`.

## 4. CI evidence improvements

The existing PR #33 workflow did not upload JUnit artifacts. This replay adds per-job JUnit XML artifacts and SHA-256 manifests for both `:tools:mt-reg-validator:test` and `:language-core:test`. Exact-head CI must be inspected after completion; no local build or test is claimed.

## 5. Governance

This is a documentation/code-validation integration branch only. It does not promote the registry, normalize Unicode, infer mappings, repair source discrepancies, fabricate provenance, authorize execution, or seal Stage 3. PR #30/#31 remain unmerged and divergent. Draft/HOLD; authority effect NONE.

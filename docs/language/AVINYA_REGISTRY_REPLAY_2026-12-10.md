# AVINYA Registry Integration Replay — 2026-12-10

**Record:** AVINYA-REGISTRY-REPLAY-001  
**Base:** PR #33 exact head `b0241fb144bba057a34a3b2dc25987493848f7d2`  
**Branch:** `integration/avin-ya-registry-shape-dec001-2026-12-10`  
**Status:** DRAFT INTEGRATION / LATEST EXACT-HEAD CI SUCCESS / HOLD  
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


## 6. Exact-head CI evidence — 2026-12-10

The code-bearing branch head `86da7853add22371ea86043c8ded33da43d19f4a` is associated with successful workflow run [48607202145](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/actions/runs/48607202145). Both jobs checked out generated PR merge commit `4249085`, merging the exact code-bearing head into PR #33 base `b0241fb144bba057a34a3b2dc25987493848f7d2`.

| Job | Gradle result | JUnit result | Artifact ZIP SHA-256 |
|---|---|---|---|
| MT registry validator | `BUILD SUCCESSFUL`, 4 actionable tasks | 15 tests; 0 failures/errors/skips | `bc84f3305bac6721b49f24020adf95f25aea814624f40b9e4f4ce6c472422be2` |
| language-core | `BUILD SUCCESSFUL`, 6 actionable tasks | 20 tests; 0 failures/errors/skips | `d0da93adbfb9183391e6b197820078f297cdd9b19edaf5ec6b52df6e9c84c23b` |

Both ZIP digests match GitHub artifact metadata and independently downloaded bytes.

- Validator artifact ID: `16434331251`; embedded XML SHA-256 `5a3c112b001fff729138c9a6ce8dd20cd4dad4b528a150ef12cf6f70aea0b1ce` matches `junit-sha256.txt`.
- Language artifact ID: `16434301339`; three XML reports total 20 tests (5 + 10 + 5), all zero failures/errors/skips. Each extracted XML hash matches its embedded manifest.

Gradle's console output does not print aggregate test counts; the totals above come from parsed JUnit XML. The workflow used generated merge-context execution, not a detached branch-only checkout.

This Markdown evidence update is subsequent to the tested code-bearing commit. It changes no validator, schema, test or workflow source. Do not claim run `48607202145` executed a later documentation-only head.


## 7. Documentation-only exact-head follow-up — 2026-12-10

The branch's documentation update at head `1d88d4553e963cd81ddb8e7173e30ca43479c613` was also exercised by [run 48610048386](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/actions/runs/48610048386), in generated merge checkout `009ad21` against PR #33 base `b0241fb144bba057a34a3b2dc25987493848f7d2`.

- Registry validator: `BUILD SUCCESSFUL`, 4 actionable tasks; 18 tests, 0 failures/errors/skips. Artifact ID `16434363162`; ZIP SHA-256 `12d68a37434d92b15be7159d52dbb3425aff14c979964b02344347084280ef55`; XML SHA-256 `5473f282710d44a8f449dc6977bc0e6d9aa9fba06c88dfe287376c7d4ad4aec0` matches the embedded manifest.
- Language core: `BUILD SUCCESSFUL`, 6 actionable tasks; 20 tests, 0 failures/errors/skips. Artifact ID `16433269770`; ZIP SHA-256 `c0ad0f3c8668064784da7f48bbdaec65c75df6be4e54192606129af126e3081b`; all three XML hashes match the embedded manifest.

Both ZIP hashes match GitHub artifact metadata and independently downloaded bytes. This run validates the documentation-updated head; it does not change the code-bearing implementation already tested at `2444042d1d63fec27e7fbad49bf6bd6845f83f30`. The earlier statement that the workflow path filter would skip the documentation-only change was incorrect: the changed validator document is included in the workflow path filter, so CI ran again.


## 8. Latest exact-head validation — 2026-12-10

The current code-and-documentation branch head `894572c560ede25723364f7ed140a290bcc22574` passed [run 48610613784](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/actions/runs/48610613784) in generated merge checkout `07949f6`, against PR #33 base `b0241fb144bba057a34a3b2dc25987493848f7d2`.

- `:tools:mt-reg-validator:test`: `BUILD SUCCESSFUL`, 4 actionable tasks; 18 tests, 0 failures/errors/skips. Artifact ID `16434094256`; ZIP SHA-256 `c540b4e80d9e810ca467b323be6c62faefdb5fc000e09c45272840764d65dcaa`; the XML hash matches the embedded manifest.
- `:language-core:test`: `BUILD SUCCESSFUL`, 6 actionable tasks; 20 tests, 0 failures/errors/skips. Artifact ID `16435819455`; ZIP SHA-256 `04fbed2c2e0341f9d7813a40ddd79bd8eb54fb6d1cd1ca69f8e2b968c2d5e9e9`; all three XML hashes match the embedded manifest.

Both ZIP digests match GitHub artifact metadata and independently downloaded bytes. This is exact-head validation of the latest PR #53 branch revision; no local build/test is claimed.

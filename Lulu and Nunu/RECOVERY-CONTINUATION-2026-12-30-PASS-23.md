# Leviathan Branch Recovery — Pass 23: Quarantine Binding and Historical Registry Replay

Date: 2026-12-30
Disposition: READ-ONLY SOURCE RECOVERY / HOLD / UNSEALED
Authority effect: NONE · Source edits: NONE · Build/test execution: NONE

## 1. Current main quarantine implementation

Current main CognitiveBrainRuntime.kt blob: 0c6b0b419ebfb05c5fa1439bebe68b14efcbbc97.

The current main QuarantineRegistry is richer than the older reconciliation branch:
- stores QuarantineEntry values;
- records entry ID, payload digest, registry ID, authority effect, posture, receipt ID, nonce value and nonce epoch;
- has a strict bindReceiptProposal(proposal, receipt) path;
- checks proposal/receipt digest equality;
- requires nonblank proposal digest and receipt ID;
- requires active epoch nonce;
- refuses consumed nonce;
- requires an exact lowercase 64-hex SHA-256 receipt digest;
- records receipt and nonce lineage in the quarantine entry.

However, the public legacy quarantine(payloadDigest) method still creates a QuarantineEntry with LEGACY-NON-BINDING receipt and nonce values. isQuarantined accepts the entry based on payload digest, registry ID, authority effect and posture, not on receipt/nonce validity. Therefore the public legacy method can create a quarantine state without receipt-bound evidence. Quarantine is a refusal/hold mechanism, not permission, but the mutation entrypoint still needs an explicit caller/ownership boundary.

The legacy evaluateAdmission overload accepts a caller-supplied isQuarantined Boolean. When true it calls bindReceiptProposal(proposal, receipt), which enforces digest/nonce checks; it does not permit false to clear an existing authoritative quarantine. The overload also updates authoritative thermal state only for non-finite/freeze telemetry, not for a caller-supplied safe downgrade.

## 2. Assessment-to-quarantine gap

Current main DefaultMetaInstructPolicyGate.evaluateIngestionPipeline:
- obtains an EvidenceGrade from the corroborator;
- returns UNRESOLVED_QUARANTINE when the grade is CONTRADICTED;
- does not call QuarantineRegistry.quarantine or bindReceiptProposal in that path.

The branch fix/quarantine-assessment-subject-binding-001-2026-12-28 adds:
QuarantineRegistry.quarantine(assessment.targetPayloadDigest.value)
when CONTRADICTED.

But it does not require assessment.targetPayloadDigest == payload.payloadDigest. Its test deliberately supplies different digests and asserts that the assessment target is quarantined while the RawVisualPayload digest is not. It therefore routes the quarantine to the assessment's claimed target without proving that the assessment is bound to the input payload.

The branch also uses an older set-based quarantine registry, not the current rich QuarantineEntry record.

Disposition:
- Current main has receipt-bound quarantine registration available through a separate admission overload.
- Current main's contradicted ingestion verdict does not itself create a receipt-bound quarantine record.
- The branch's direct quarantine addition is not a valid subject-binding correction because it does not validate the target against the input payload or a verified receipt.
- Do not adopt the branch as a fix. Preserve the missing connection as an open contract gap.

Required future contract, not implemented here:
1. Bind the assessment's target digest to the exact immutable RawVisualPayload digest.
2. Reject assessment/payload mismatch before using the assessment result.
3. Require the relevant verification receipt and active nonce/epoch when recording a receipt-bound quarantine.
4. Preserve the complete QuarantineEntry provenance and authorityEffect NONE.
5. Ensure the admission path consults the same authoritative registry.
6. Ensure only an explicitly authorized internal boundary can create or release quarantine state.

## 3. Historical AVINYA registry replay document

Branch: docs/reconcile-avinya-source-discrepancies-2026-12-18
Document: docs/language/AVINYA_REGISTRY_REPLAY_2026-12-10.md
Blob: 275d1e102f23f4c9b1eac020aee6e8d3cb3bf0e9

This is a historical replay of three narrow validator/schema changes:
- DEC-001 guard collection shape reporting;
- root-only schema closure;
- unresolved-token collection shape reporting.

It explicitly preserves missing, null and wrong-type distinctions, retains unresolved source symbols and exact code points, and leaves nested extension points permissive in that specific schema slice.

The replay document records earlier exact source heads and CI runs:
- PR #39: run 47730438844; 13 tests; 0 failures/errors/skips.
- PR #43: run 47994202857; 14 tests; 0 failures/errors/skips.
- Combined replay code-bearing head 86da7853add22371ea86043c8ded33da43d19f4a: run 48607202145; validator 15 tests and language-core 20 tests, all 0 failures/errors/skips.
- Artifact ZIP SHA-256 values and embedded JUnit XML manifest hashes are recorded in the document.

These are historical exact-head CI claims recorded by the source document. They do not establish current main tests or current branch test status. The replay document says its combined branch was a draft integration and that exact-head CI evidence applied to a specific tested code head; subsequent documentation-only updates did not change the tested source.

## 4. Historical validator specification

Branch document: docs/language/MT-REG-VALIDATOR-001.md
Branch blob: 3ccac4863a4a3446171f47b6cb7d72f2f81e91cd.
Current main document at the same path: blob 18e6482a276c4c2a5146052403a8b9437112839b.

The branch document is longer and records:
- five validation passes: structural, Unicode, registry, semantic and constitutional;
- deterministic provenance-aware findings;
- source SHA-256 over exact UTF-8 YAML;
- 18 claimed counterpart mappings versus 15 supplied;
- slots 19–22 unresolved;
- separate 132 and 127 historical count arithmetic;
- unresolved Ò, ö and ó;
- exact-head validator and language-core CI evidence;
- root-only schema closure with nested known-field type shapes;
- no source mutation, normalization or invented mappings.

Current main's validator source is more advanced than the branch source, but the current main documentation contains only partial validator-suite evidence. Preserve the branch document as historical conformance evidence and compare its exact claims with current main source/test/CI records before updating the main specification.

## 5. Older source code in the reconciliation branch

Branch docs/reconcile-avinya-source-discrepancies-2026-12-18 contains:
- CognitiveBrainRuntime.kt blob 2cb29fda2c2f29bb13b2536734fac7ddc9097acb;
- RuneCompositionGraph.kt blob 0f4e7856c2cba90e70b5b846c8e1096026c4b8de;
- RegistryValidator.kt blob 663ccb40232976785e0dd1cad443bbb2d5538fe5.

These are older than current main:
- current main CognitiveBrainRuntime has receipt-bound QuarantineEntry and stronger current admission code;
- current main RuneCompositionGraph has UnicodeSequenceSnapshot and exact RuneSymbolIdentity binding;
- current main RegistryValidator has SchemaRegistry, exact BigDecimal handling, safe escape-sequence traversal and structured sourceRef/codepointHex finding fields.

No source transfer is needed from this older code snapshot. Keep the replay and validator documents as historical evidence, not as replacement implementation.

## 6. Branch classification

The docs/reconcile-avinya-source-discrepancies branch is a historical integration/replay branch. Its unique value is:
- exact CI evidence and artifact hashes for the validator replay;
- documentation of schema-shape reconciliation and unresolved registry findings;
- a historical source snapshot tying validator, language and kernel changes together.

Its older validator, rune graph and kernel code should not replace current main. The direct quarantine branch should not be accepted as a subject-binding fix.

## 7. Next actions

1. Audit every call to QuarantineRegistry.quarantine and bindReceiptProposal, including public/internal visibility and host exposure.
2. Connect contradicted assessments to receipt-bound quarantine only after exact payload/assessment digest equality.
3. Keep legacy non-binding quarantine distinct from receipt-bound quarantine, and decide whether the legacy entrypoint remains available.
4. Preserve the historical validator replay's exact-head CI evidence separately from current main conformance.
5. Compare current main validator docs with exact source/test/workflow evidence before claiming full conformance.
6. Continue remaining kernel/host, language and security branch review.

## 8. Evidence limits

All findings are static source/document/test/branch inspection. Historical CI counts and artifact hashes are quoted as recorded in the branch document, not rerun or independently re-downloaded in this pass. No builds, tests, scripts, runtime/device operations, source edits, merges, cherry-picks, rebases, deletions or renames were performed.

HOLD / UNSEALED; authority effect NONE.

# Homunculus Boundary Contracts

This module is a pure JVM contract boundary for capability admission and external data-egress review. It has no Android dependencies and does not execute capabilities or make network calls.

## Responsibilities
- Describe capability identity, locality, maturity, risk, and classification ceiling.
- Evaluate request admission against a bounded authorization grant.
- Require Tier 3 confirmation through a verifier bound to request ID and grant audit reference.
- Deny Tier 4 and ineligible capability maturity.
- Review minimized context for external egress; raw sensitive screen data is denied.
- Produce typed decisions, not execution authority.

## Important limitations
- `MinimizedContext` is a declaration by the local preprocessing stage; this module does not perform redaction or prove the payload is minimized.
- ConfirmationVerifier must be backed by a trusted confirmation source. The default verifier denies confirmation.
- Audit references are correlation identifiers, not cryptographic receipts.
- This initial contract layer does not implement capability dispatch, fallback execution, Android perception, or persistence.

Tests are deterministic JVM unit tests. CI/build execution has not yet been recorded for this branch.

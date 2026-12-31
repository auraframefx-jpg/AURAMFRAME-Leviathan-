# Recovery continuation — 2026-12-30 — Pass 04

HOLD / UNSEALED
AUTHORITY_EFFECT: NONE
NAMING_FREEZE: ACTIVE

Documentation-only recovery. No runtime writes, builds, tests, branch deletion, or branch merges.

## A. Legacy backend expansion — source-derived

Source repository: auraframefx-jpg/Project-Leviathan-
Pinned source revision: 619cf25edbc8cdc360c59957d7c3a049ac9b8b15
Directory: misc/scrapped-data/app/ai_backend/

Directory listing contains 38 files. The initial seven-module inventory was incomplete. Additional functional groups:

- Interface/API: genesis_api.py, genesis_web_server.py
- Model/provider adapter: genesis_connector.py, nemotron_service.py
- Profile/state definition: genesis_profile.py
- Additional governance/admission/observation: genesis_ethical_constitution.py, kai_rgss_veto.py, kai_chaos_scanner.py
- Documentation: README_ORCHESTRATION.md, README-dev-support.md, README_tests.md, ANDARUA.md, ANDIAK.md, ANDSISENEG.md
- Deployment/configuration: Dockerfile, service unit, shell setup/start scripts, requirements, conftest
- Historical tests: API, connector, matrix, core, governor, evolution, profile, provenance and configuration suites.

The test files are source artifacts only; no tests were executed.

## B. Recovered responsibility map

1. Request/API ingress and response serialization — genesis_api.py, genesis_web_server.py.
2. Model routing and provider adaptation — genesis_connector.py, nemotron_service.py, genesis_orchestrator.py.
3. Request lifecycle — genesis_core.py.
4. Perception, event retention, synthesis and reflection — genesis_consciousness_matrix.py.
5. Policy evaluation and decision recording — genesis_ethical_governor.py, genesis_ethical_constitution.py.
6. System-state admission/veto and observation — kai_rgss_veto.py, kai_chaos_scanner.py.
7. Proposal/learning lifecycle — genesis_evolutionary_conduit.py, genesis_profile.py.
8. Agent conference and coordination — adk_orchestrator.py.
9. Generated artifact formation — aura_forge.py.
10. Deployment and operational adapters — service, Docker and shell files.

Names above remain provenance labels. Consolidation is by responsibility and behavior.

## C. Important source limitations

- The ethical governor returns ALLOW when governance is inactive; its default initialization leaves governance inactive and core interceptor setup commented out. Treat this as a historical fail-open design defect, not an acceptable target behavior.
- The evolution interaction logger is a pass placeholder; profile mutation is direct and mutable. Proposal, authorization, admission, activation and rollback are distinct missing/required lifecycle boundaries.
- ADK's broadcast path generates stub agent responses. Its confidence values and conference output are not evidence of live multi-agent inference.
- The orchestration benchmark values are descriptive placeholders, not measured performance.
- The provider connector has multiple provider routes and fallback behavior; availability/configuration does not establish quality, authority or permission.
- The API exposes status, profile, evolution and ethical-evaluation operations. These are interfaces, not proof of production deployment.
- The historical scanner is pattern-based and returns a heuristic score; it is not proof of comprehensive validation.
- Consciousness-matrix storage/synthesis should be mapped as event memory and derived analysis, not treated as an epistemic verification source.

## D. Cross-lineage kernel and capability boundary observations

Current main inspected at e4493f8c4fbd82bbdb1783fa111cea7c5238a9a2.

- desktop-bridge/src/main/kotlin/dev/aurakai/desktop/bridge/KernelIngressDispatcher.kt is present on main with the same blob observed on the architecture/ingress branch (df056846de38dab8d755a1fadc2aa6810676f158).
- Ingress parser defaults unknown epistemic levels, evidence source types and relationship hints to ordinary enum values. This can erase invalid-input status. Record as an ingress validation discrepancy requiring explicit preservation/rejection rather than silent substitution.
- Homunculus capability contracts distinguish descriptor, request, risk tier, locality, maturity, data classification, permission source, bounded grant and admission result.
- The authorization evaluator distinguishes denied, requires-confirmation and admitted outcomes; confirmation is request-bound in the source.
- The egress filter constructs an authorized minimized dispatch payload, but the fallback coordinator's attempt path invokes the executor with the original MinimizedContext rather than the cleared payload. This is a source-level data-flow mismatch: successful egress review does not demonstrate that the executor receives the filtered payload. Record for reconciliation; no fix applied.
- Fallback is represented as a second capability request and requires on-device locality. This is a useful distinct responsibility, not permission to bypass admission.
- The source comment states MinimizedContext must already be minimized/redacted; the contract itself does not perform redaction. Preserve the distinction between a data contract and a sanitization implementation.

## E. Branch recovery — next five branches

Repository: auraframefx-jpg/AURAMFRAME-Leviathan-
Main tip used for comparison: e4493f8c4fbd82bbdb1783fa111cea7c5238a9a2.

Five branch trees were enumerated and compared against main by path and blob SHA. Tree responses were not truncated.

| Branch | Inspected tip | Tree files | Blobs differing from main |
|---|---|---:|---:|
| architecture/move-json-ingress-out-of-kernel-core-2026-12-17 | fddc7429badb218e38169dbcc5211612789acbad | 213 | 44 |
| feature/constitutional-kernel-substrate-1208110276785107270 | e678a6f5ed3d70448a3afd5b5204132bbb7c0925 | 86 | 27 |
| feature/homunculus-capability-boundary-001 | 7917c92664af6b16ca18a8de40a373153349a149 | 187 | 54 |
| integration/coagulate-2026-12-22 | 2e578248b70f465f8e442853f6154a1a3d1c838d | 227 | 32 |
| recovery/totality-source-repo-integration-2026-12-09 | 29aadd38b76e16fabf38bc59cd3aac17a187125f | 113 | 31 |

Path-only additions relative to main: KernelIngressDispatcher.kt appears in the three smaller historical trees, but the path exists on main as desktop-bridge/... . Blob comparison is necessary: a shared path can still have different contents.

Selected semantic reads:
- integration/coagulate: docs/INTEGRATION_CROSSWALK.md and docs/recovery/LEGACY_GOVERNANCE_AND_EVOLUTIONARY_CONDUIT_RECONCILIATION_2026-12-18.md.
- feature/homunculus: CapabilityContracts.kt, Authorization.kt, PrivacyAndEgress.kt, LocalFallbackCoordinator.kt.
- architecture/ingress: KernelIngressDispatcher.kt.

The integration crosswalk and governance reconciliation contain older destination/naming vocabulary. Preserve them as historical source records; do not import their retired framing into the current functional working model.

## F. Branch queue and limitations

This is a five-branch continuation sample, not completion of the 150-branch audit. Tree counts and blob-difference counts are structural comparison metrics, not counts of unique architecture or findings. Full semantic review must continue in batches, prioritizing branches with distinct kernel, capability, language, memory, recovery and backend content. UI-only material remains excluded from functional consolidation while its source presence is retained.

## G. Next actions
1. Continue branch batches, retaining branch name, exact tip SHA, tree SHA, path/blob delta, semantic reads, and unresolved findings.
2. Prioritize unique or changed source blobs over repeated copies of main.
3. Inspect the language source branches and RR-001 source-index branch against main; keep the reported 129/132 discrepancy unresolved until the carrier is located.
4. Compare the legacy backend's contracts against current kernel responsibilities; no port or execution inferred.
5. Preserve all evidence status and provenance. No merges, deletions, runtime changes or tests.

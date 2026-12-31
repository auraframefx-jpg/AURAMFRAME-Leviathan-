# Leviathan Branch Recovery — Pass 16: Kernel Admission, Registry Schema, and Language Ownership

Date: 2026-12-30
Disposition: READ-ONLY RECOVERY / HOLD / UNSEALED
Authority effect: NONE · Source edits: NONE · Build/test execution: NONE

## 1. Live state and prior checkpoint

Pass 15 is present on main:
- Path: Lulu and Nunu/RECOVERY-CONTINUATION-2026-12-30-PASS-15.md
- Blob: 7f39aacf74a74658d1076a3885893e39e96bb714

Live main HEAD at this pass: ba794936f9dbfb767fcc123425f8bc73a1c5fd06.

## 2. Alpha unification: additional kernel corrections verified statically

Branch: alpha/unification-integration-2026-12-28
Current comparison against live main: 149 ahead / 75 behind.

### Thermal fail-closed default
Branch CognitiveBrainRuntime.kt blob: 290a397ec6e5cf73e1b01411f699e0a81be15d26.

The branch adds ThermalState.SENSOR_UNAVAILABLE; ThermalTelemetry.unavailable() represents unavailable sensing with NaN temperature and zero active threads; AuthoritativeThermalMonitor starts and resets to unavailable; admission explicitly denies SENSOR_UNAVAILABLE. Tests include a missing-thermal-telemetry denial case.

Main currently initializes the authoritative monitor to a nominal 35.0°C. The alpha branch is a safer default. However, no production thermal sensor/provider adapter was established in this pass; updateTelemetry is internal and observed references are test/setup or legacy telemetry paths. Thus the branch supplies fail-closed state handling, not a complete live sensor integration. Do not describe it as hardware-verified.

### Secure nonce and epoch transition
Branch Stage3Models.kt blob: 9e486102e034e481cbaaee27da2027338ddf81fc.

EpochNonce uses SecureRandom with 32 random bytes. SnapshotBinding copies observation digests into an unmodifiable list and no longer retains the caller's mutable list reference.

The branch adds synchronized epoch advancement and atomic consume-if-active logic (verified in the branch gate path). Stage3ConformanceTest blob 5d67755c266ae3d28185742def4f4c5d93435ee3 includes tests for unavailable thermal telemetry and stale nonce rejection after epoch advancement. These tests were not run in this recovery pass.

Residual: nonce/receipt ledgers remain process-local. The source itself documents that durable replay protection and cross-process authentication require a persistent provider.

### Operation-bound action token
Branch CognitiveBrainRuntime.kt adds operationBindingDigest to TriggerProposal and AuthorizedActionToken, and a host-boundary validateToken method checking action type, payload digest, operation binding digest, active epoch, and matching process-local receipt/nonce consumption record.

Important limitation: operationBindingDigest remains optional in KernelEvaluationCoordinator.authorize. The Pulse integration supplies one, but other coordinator callers can omit it. A kernel token is not a host invocation receipt; adapters must still validate the exact operation, destination, and payload.

### Pulse task admission
Branch AuraPulseContracts.kt blob 516d519c44be09512e0aa340f4636ea5ff293256 adds:
- explicit refusal when a task is paused;
- refusal when the requested step is absent from the pending-step snapshot;
- synchronized task registration/admission methods;
- task/step/action/permission/checkpoint digest binding;
- authorization through KernelEvaluationCoordinator;
- return of a task-scoped wrapper containing the kernel token.

AuraPulseIntegrationTest blob be20f5b4fe59aa0196ee8fd802088aad9e46120a adds coverage for paused tasks, non-pending steps, operation binding mismatch, confirmation gates, revocation, and replay.

Residuals: task state is held in process-local maps; no durable task store or AshLedger persistence is established here. PulseTaskContext is a data class whose original List properties remain externally supplied references even though read-only snapshots are separately created; inspect all consumers for accidental use of the original mutable properties. No production consumer wiring or tests run was established.

### Evaluation coordinator
KernelEvaluationCoordinator.kt blob 1fbf89d1dbcbba18970a077d3111c738c76978f7 coordinates the cognitive evidence pipeline and independent hypothesis/observation verification. It validates one-to-one raw evidence/ASH bindings and exact raw content, author, and timestamp correspondence. It creates observation digests and a falsification trace digest, then performs separate admission.

Residuals:
- operationBindingDigest can be omitted;
- the generated SnapshotBinding uses the receipt payload digest for both blueprintDigest and snapshotDigest;
- admission checks that observation digests are non-empty but does not independently recompute the observation list against the receipt;
- no production consumer wiring on main was found;
- tests exist but were not run.

## 3. Quarantine assessment subject binding branch: not a complete fix

Branch: fix/quarantine-assessment-subject-binding-001-2026-12-28
Comparison: 62 ahead / 817 behind main.
CognitiveBrainRuntime.kt blob: ea9c48dda128938faf70bf9ef2fd7e820fdad47a
CognitiveBrainTest.kt blob: ce6691024503c90dc0f2b25dd745227cbd54e54b

The branch changes the CONTRADICTED path to quarantine assessment.targetPayloadDigest. However, it does not require assessment.targetPayloadDigest == payload.payloadDigest before corroboration or quarantine.

Its test supplies different digests and asserts that the assessment target is quarantined while the input payload is not. That tests which identifier is inserted, not that the assessment is bound to the payload actually supplied. Therefore the branch title overstates the achieved subject-binding guarantee.

The branch also uses a simple set-based QuarantineRegistry, whereas the alpha-unification branch retains a richer QuarantineEntry model with posture, registry, receipt, nonce, and epoch fields.

Disposition: do not accept this branch as a subject-binding fix. The behavior it seeks (contradiction causes quarantine) is a candidate, but it needs an explicit digest equality check and preservation of the richer quarantine record. Main search found no production call to QuarantineRegistry.quarantine from this assessment path; main returns an unresolved verdict without establishing that this path records the quarantine. Keep this as an unresolved admission/quarantine gap.

## 4. MT registry validator: current main is ahead in some dimensions; branch schema adds complementary nested shape coverage

Current main:
- RegistryValidator.kt blob dc736c18b4ae2051239ca8da859483f7daca70ee, 524 lines.
- Schema blob 7d1b3c41e0ea9dbad04c7e61c8cae79743737816, 27,906 bytes.
- Contract tests blob 8aa272505fb5c7c18779992d02b5fb1c2720efee, 562 lines.
- Main.kt blob 4292c2c63569db5c3758f42d44d0d90b37f79dfd.
- Workflow .github/workflows/language-registry-conformance.yml blob 91eb4e919095e669170187103f3e287dc681f0f4.

Current main implementation includes Draft 2020-12 SchemaRegistry handling, schema compilation failure reports, exact BigDecimal handling, duplicate YAML key detection, trailing-document rejection, exact integer conversion without narrowing/rounding, safe escape-sequence checks, structured finding provenance/sourceRef/codepointHex, and deterministic report ordering. Main tests include exact decimal precision, fractional count rejection, duplicate YAML key rejection, trailing YAML document rejection, schema compilation failure reporting, non-collapse guards, and known nested-field type validation.

Branch fix/mt-reg-validator-known-nested-fields-2026-12-30:
- RegistryValidator.kt blob 8a896ea6d6c868e22f306993ba177c800143203c (399 lines).
- Schema blob 0a3f5c93372611bd8d143f56337b883b71b055dd (30,331 bytes).
- Tests blob f3592de95d69097d699e7e7a1bac9118bec05fa3 (447 lines).
- Comparison: 57 ahead / 817 behind main.

The branch schema adds useful typed nested definitions for combo IDs/modes, gallery owner/theme/arc/performance fields, rune guard collections, counterpart codepoint fields, and required shapes for geometry, metaphonics, catalyst reductions, casing, and workflow sections.

But it also omits several constraints present in current main, including exact REG-01/REG-04/REG-02 registry constants, required cadence_and_scores fields, and unique kinetic-vector constraints. The branch validator source is older and lacks current main's SchemaRegistry API, exact BigDecimal handling, safe escape traversal, and structured sourceRef/codepointHex fields.

Disposition: this is a property-level schema recovery candidate, not a replacement validator/schema. Reconcile the additional nested type definitions into the current main schema only while retaining the stronger current-main required/const/unique constraints. No source changes or tests were run.

Related branches:
- fix/mt-reg-validator-schema-failure-report-2026-12-29: validator blob f93a51a079203c4fa389609d243097c307334fea, schema blob 6bf289332e1fdbc0d43f1e5883fee32da1302b4c. It handles schema compilation errors and exact decimal parsing but is an older source line than current main.
- fix/mt-reg-validator-exact-decimal-yaml-2026-12-29 uses the same 6bf289... schema.
- feat/mt-registry-schema-strict-slice-pr65-2026-12-14 and fix/mt-reg-dec001-observed-shapes-pr31-2026-12-13 carry earlier slices of the same validator/schema lineage.
- Several MT-registry branches are ancestry snapshots; zero-ahead or no-file-delta branches should not be treated as unique implementation additions.

## 5. Rune and geometric ownership branches

Current main RuneAst.kt blob 350cc3f203e0df7ee3f6c266b7d876ab8d960118 already defensively snapshots ProgramNode statements, CompoundRuneNode constituents, AstCompositionResult unresolved segments, GeometryProjectionResult maps, and related result collections. Current main NineRunes.kt blob 1c3136ed6dd7ee81a22a9d6ea416908d1ee2d183 also retains exact codepoint traversal and defensive collection behavior.

However, current main GeometricProtocol.kt blob df99dddb6d9503880cc0e2dc77a817c700888845 still returns pointsCovered using pts.toSet() and builds ALL_5X5_POINTS with buildSet rather than the explicit unmodifiable snapshot helper used by the branch.

Branch fix/language-core-geometric-rune-immutable-ownership-2026-12-10:
- GeometricProtocol.kt blob 0570d03087cb17efc7b1adf20a17d44d96c04189.
- GeometryRuneCollectionImmutabilityTest.kt blob f85114741e75efad6a4061a38e5ce660b2201f9e.
- NineRuneTokenizerSurrogatePreservationTest.kt blob 801f095120a6a0c7149f1ca869600bd8bdf82cc2.
- Adds explicit unmodifiable set snapshots for lattice atlas and pointsCovered, and defensive snapshots for constraint results and glyph collections.
- Tests attempt mutation through MutableSet/MutableList casts and verify the original snapshots remain unchanged.
- Branch is 23 ahead / 802 behind main.

The source hardening is a targeted candidate for GeometricProtocol, not a reason to replace current main's newer language model. The test files are not present on current main. Separate RuneAst ownership branch tests are also absent from current main even though the source has defensive copies. No tests were run.

## 6. Structural graph and empty-span offset

The following branches carry the exact same StructuralCompositionGraph.kt blob 4dbaa08825ca4726420cc260154a70e524540d4d and the same StructuralCompositionGraphTest.kt blob 1a7eff5efb3b7e365099e359e934de727bbffb23:
- feat/rune-metadata-dimensions-001-2026-12-29
- fix/structural-empty-span-offset-001-2026-12-28

The test includes an empty operand in source F() at UTF-16 span 2..2 and verifies its nonzero source offset survives graph projection. The graph remains a neutral structural projection, separate from rune identity, lexical claims, epistemic status, and geometry.

This is one shared source/test candidate, not two independent implementations. It remains absent from current main. Review its span invariants and integration with the existing RuneCompositionGraph before transfer.

## 7. RR-001 and Unicode snapshot lineage

Branches feat/rr001-historical-source-import-001, feat/language-registry-rr001-source-index-001, and feat/language-unicode-source-snapshot-001 carry identical RegistryReconciliation.kt blob 113cb9ceb4baf9d760ecfbec2ea9b917062474f3. The earlier two therefore do not represent separate reconciliation implementations. The importer and source fixtures should be compared by blob identity before counting additional branches as distinct recovery.

The canonical UnicodeSequenceSnapshot.kt blob 78759cb00b3ac2d91a7f8f0dcda54da72ea7b2d1 is already present on current main and is identical to the feat/unicode-sequence-snapshot-canonical-adapter-2026-12-24 version. No source transfer is needed for that adapter itself; compare tests and callers separately.

## 8. Next actions

1. Continue full file-level review of alpha-unification kernel changes, including evidence grouping, verification receipt filtering, nonce ledger behavior, ingress rejection, HTTP body limits, and egress dispatch.
2. Reconcile MT-registry schema property-level additions against current main's stricter constraints.
3. Review GeometryProtocol ownership fixes and missing test coverage.
4. Review structural graph and exact-surface graph relationship.
5. Search remaining kernel, identity, memory, and security branch families.
6. Keep Materia/Raven engine retrieval as a separate missing-source search.

## 9. Evidence limits

All findings are static GitHub tree/file/commit inspection. No builds, tests, scripts, runtime operations, device operations, merges, cherry-picks, rebases, source edits, deletions, or renames were performed. Branch ahead/behind counts are commit graph facts only. Test files in branches are not reported as passing.

Preserve conceptual, architectural, and implementation lineages separately. HOLD / UNSEALED; authority effect NONE.

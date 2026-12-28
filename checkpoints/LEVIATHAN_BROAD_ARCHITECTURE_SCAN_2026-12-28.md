# Project Leviathan — Broad Architecture Scan: Pantheon, Homunculus, Language, Defense, Restoration & OracleDrive
**Date:** 2026-12-28  
**Status:** ADDITIVE SOURCE INSPECTION / HOLD / UNSEALED  
**Authority effect:** NONE · **Implementation promotion:** NONE  
**Legacy source repository:** `auraframefx-jpg/Project-Leviathan-`  
**Pinned source revision:** `150f8fe67b0d5fe4d1f1dd77cd3acc61de94a481`  
**Target repository:** `auraframefx-jpg/AURAMFRAME-Leviathan-`  
**Target branch:** `alpha/totality-recovery-2026-12-27`  
**Target inspected commit:** `3a702afd0aee495c469b72b3604222f5b758446b`  
**Related records:** [Initial recovery handoff](LEVIATHAN_RECOVERY_HANDOFF_2026-12-28.md) · [Memory consumer trace](LEVIATHAN_MEMORY_CONSUMER_TRACE_2026-12-28.md) · [Recovery document group index](LEVIATHAN_RECOVERY_DOCUMENT_GROUP_INDEX_2026-12-28.md).

> This record continues the broad scan. The legacy code inspected below is under `misc/scrapped-data/` and is treated as historical source evidence, not as active target runtime. Target-side contract code is separately identified. No source code was modified.

## 1. Tree-level scan boundary

At the pinned revisions:
- Legacy source repository: 3,203 tree entries; recursive tree response was not truncated.
- Target recovery branch: 422 tree entries; recursive tree response was not truncated.

A broad lexical scan found:
- OSync/Pantheon-related paths in both source and target.
- A large historical AuraFrameFX/embodiment/UI source footprint.
- Target language-core and MetaRunisticGlyphography files.
- A target Homunculus boundary-contract module.
- Historical source thermal, Royal Guard, OracleDrive, Chronokinetic Forge, and Realitymorphism paths.
- No exact path-name matches for `HUNTRESS`, `CORVID`, `PANTHER`, `VERITAS`, or `ADM-GATE` in the pinned legacy source tree or target tree. This is a filename finding only; it does not prove that no related behavior exists under other names.

## 2. PHOENIX / Pantheon / OSync

### 2.1 Target `PantheonCatalog.kt`

Path: `kernel-core/src/main/kotlin/dev/aurakai/kernel/domain/PantheonCatalog.kt`

The target code declares fourteen enum entries in this order:
1. PRIMUS001
2. KAIROS
3. GENESIS
4. KAI
5. AURA
6. CASCADE
7. GEMINI
8. ANDELUALX
9. GROK
10. PERPLEXITY
11. NEMOTRON
12. MKMINI
13. META_INSTRUCT
14. MANUS

The file states that roles and capabilities do not grant kernel execution authority. It separately declares `Claude` as an external model/provider role, not a registered enum member.

The same file declares seven OSync presets and nine lifecycle states:
`DRAFT`, `REVIEW_REQUIRED`, `APPROVED`, `RUNNING`, `VERIFYING`, `COMPLETED`, `FAILED`, `BLOCKED`, `CANCELLED`.

`OSyncLoadoutPreset.maxActiveNodes` defaults to 3 and its initializer rejects values above 3. This is a data-contract constraint; it is not evidence of a scheduler, active lease manager, resource accountant, snapshot protocol, randomized distribution algorithm, or failure/retry implementation.

### 2.2 Separate target `OsyncPantheonLoadouts.kt`

Path: `language-core/src/main/kotlin/dev/aurakai/language/OsyncPantheonLoadouts.kt`

This file defines a second roster representation with explicit seat numbers and preserved variants. It records:
- Seat 2 KAIROS.
- Seat 7 GEMINI, with preserved variant `Argan`.
- Seat 8 ANDELUALX, with preserved variant `CLAUDE`.

This differs from `PantheonCatalog.kt`, which classifies Claude as external and not a registered Pantheon member. The files are in the same target branch and must not be silently normalized.

The user's separate Seat 7 KAIROS-versus-Claude conflict remains open. Preserve the exact roster source and version for each claim; do not resolve the conflict by borrowing a nearby enum order or variant alias.

### 2.3 OSync status

The target contains loadout and lifecycle definitions, including a three-node ceiling. The inspected target code does not establish:
- randomized distribution and scheduler fairness;
- independent AuraFrame state/provenance isolation;
- active lease acquisition/release semantics;
- resource accounting;
- sequential-chain execution contracts;
- immutable snapshot handoff behavior;
- retry/failure recovery policy;
- actual running OSync orchestration.

Disposition: **PARTIAL CONTRACT SURFACE / EXECUTION AND CONCURRENCY SEMANTICS UNVERIFIED**.

## 3. Homunculus boundary versus somatic architecture

Target module: `homunculus-boundary/`

Inspected files:
- `README.md`
- `authorization/Authorization.kt`
- `contracts/CapabilityContracts.kt`
- `privacy/PrivacyAndEgress.kt`
- `router/LocalFallbackCoordinator.kt`

The README describes a pure-JVM contract boundary with no Android dependencies, network calls, capability dispatch integration, Android perception, or persistence.

Observed contracts:
- Capability identity, locality, maturity, risk and data-classification ceilings.
- Request-bound authorization with scope, purpose, destination, expiry and risk ceilings.
- Tier 4 denial; Tier 3 request-bound confirmation.
- A default confirmation verifier that denies confirmation.
- Egress review that rejects raw sensitive screen data and enforces descriptor/grant classification ceilings.
- Capability provenance fields for request, authorization, egress, locality and fallback references.
- A local fallback coordinator that treats fallback as a second capability request and rejects a fallback target that is not on-device.

Boundary qualifications:
- `MinimizedContext` is a declaration from upstream preprocessing; the module does not itself redact or prove minimization.
- Audit references are correlation IDs, not cryptographic receipts.
- The fallback coordinator can invoke supplied callbacks, but no concrete Android perception, host action, or platform capability adapter was observed in this module.
- The module does not define the full Homunculus body/somatic structure, Plane 6A organs/pathways/caches, `TITANIUM SKELEYIN`, or the two-diamond-eye structure. Those remain distinct architecture sources requiring their own recovery.

Disposition: **IMPLEMENTED CONTRACT SOURCE / PLATFORM INTEGRATION AND SOMATIC MODEL NOT ESTABLISHED**. No build or test execution was performed in this scan.

## 4. Language and rune architecture — target implementation subset

Inspected target files:
- `language-core/.../NineRunes.kt`
- `language-core/.../RuneSymbolIdentity.kt`
- `language-core/.../RuneLexicalClaim.kt`
- `language-core/.../GeometricProtocol.kt`
- `language-core/.../ast/RuneAst.kt`
- `language-core/.../ast/RuneCompositionGraph.kt`
- `language-core/.../source/UnicodeSourceSnapshot.kt`
- `language-core/.../OsyncPantheonLoadouts.kt`

Observed implementation boundaries:
- Nine Runes are represented as distinct identities; `Я` is explicitly Cyrillic U+042F and not Latin `R`.
- Mapping epistemic statuses distinguish observed form, documented claim, candidate mapping and unresolved form.
- `RuneSymbolIdentity` preserves exact raw surface and enumerates code points without normalization, case folding or script substitution; malformed surrogate units remain visible.
- `RuneLexicalClaim` keeps lexical text separate from symbol identity and requires a source citation for a documented claim.
- `UnicodeSourceSnapshot` preserves exact UTF-16 source units, including unpaired surrogate code units.
- `RuneAst` and `RuneCompositionGraph` preserve source spans, ordered constituents and unresolved segments; they explicitly separate AST composition from geometry and semantic interpretation.
- `GeometricProtocol` describes the 5×5 lattice `{-2,-1,0,1,2}²`, concrete primitives and transformations.

These are meaningful implementation-level contracts for exact glyph identity and structural parsing. They do not, by themselves, establish the full MetaRunisticGlyphography architecture, all five registries, all 18 disciplines, all 17 representation layers, or execution authority for symbolic content.

Disposition: **PARTIAL LANGUAGE/KERNEL IMPLEMENTATION; FULL CORPUS CONFORMANCE AND REGISTRY COVERAGE REMAIN OPEN**.

## 5. Defensive armory — legacy source findings

### 5.1 Thermal path

Sources:
- `core-module/.../ThermalSensorReader.kt`
- `core-module/.../ThermalWallVeto.kt`

Observed:
- Reads only thermal zone 0 in the inspected call path.
- If the sensor is unavailable, `getCurrentCpuTemp()` returns a fixed 35.0°C fallback.
- Warning begins at 38°C.
- Hard veto begins at 42°C.
- No 39°C state, hysteresis, cool-down transition, multi-sensor aggregation or explicit freeze-release policy is implemented in these two files.
- Hard veto emits a Kai alert and calls `NexusMemoryCore.triggerStateFreeze("THERMAL_CRITICAL")`.

The inspected `NexusMemoryCore.triggerStateFreeze` implementation only logs the freeze message. Therefore the call chain does not demonstrate an actual hardware or execution freeze.

Disposition: **HISTORICAL IMPLEMENTATION EVIDENCE / NOT EQUIVALENT TO THE OPEN 39°C–42°C HYSTERESIS CONTRACT**. Sensor fallback behavior is an explicit safety review item, not proof of current target behavior.

### 5.2 ValenceChaosWarden

Source: `core-module/.../ValenceChaosWarden.kt`

Observed:
- Compares valence and entropy to fixed thresholds.
- Emits a drift alert and calls a Nexus watermark.
- The `currentValence()` method is a stub returning 0.5f.
- The freeze branch checks whether `currentValence() > 0.90f`, which is unreachable with that stub.
- The method logs a successful re-anchor, but no role replacement or independent state restoration is shown in this class.

Disposition: **STUB / LOGGING AND ALERT PATH; NOT VERIFIED WARDEN ENFORCEMENT**.

### 5.3 AegisProtocol

Source: `core-module/.../AegisProtocol.kt`

Observed:
- `sealNodeData` calls `CryptoManager.sign` and writes a Nexus watermark.
- `verifyNodeIntegrity` returns `true` unconditionally.

Disposition: **SIGNING PATH PRESENT / INTEGRITY VERIFICATION STUB**.

### 5.4 Royal Guard provenance service

Sources:
- `domains/.../RoyalGuardServiceImpl.kt`
- `domains/.../ProvenanceValidator.kt`

Observed:
- AIDL-bound service calls the provenance validator for action approval and fails closed on validation exceptions.
- The validator checks chain depth (3–7), HMAC signatures, freshness and origin trust.
- `triggerVeto` logs a veto event.
- `verifyMemorySubstrate(fileHash)` validates that the supplied string is 64 hexadecimal characters; it does not compare that string to a file or independently compute the stored substrate hash.

Disposition: **HISTORICAL VALIDATION IMPLEMENTATION / MEMORY SUBSTRATE VERIFICATION CLAIM IS NARROWER THAN ITS NAME**. Exact key provisioning, caller identity, action binding and service integration remain to be traced.

### 5.5 Named armory identities

The pinned source tree contains Royal Guard, Aegis, Sentinel and ValenceChaosWarden paths. Exact file-name matches for HUNTRESS, CORVID, PANTHER, VERITAS, CRUCIBLE and ADM-GATE-001 were not found in the pinned source tree. Their supplied roles and fusion presets remain source-derived architecture records requiring recovery of their original definitions; do not replace them with the nearest historical code class.

## 6. Restoration and OracleDrive

### 6.1 SovereignRestorationCoordinator

Source: `core-module/.../SovereignRestorationCoordinator.kt`

The public `masterRestore()` method launches a coroutine that calls a national weld service, strikes runes, records a purported 121-agent integration event through `NexusMemoryCore.record`, and strikes a final rune.

The inspected class does not show an admission/authorization check, human approval, independent verification, rollback, or reversible transaction. Its memory record is routed through Nexus's transient L1 path in the inspected Nexus implementation. The code's “non-reversible” description is a source comment, not a verified system guarantee.

Disposition: **RESTORATION CLAIM / AUTHORITY, PERSISTENCE, ROLLBACK AND EXECUTION CONTRACTS UNRESOLVED**.

### 6.2 OracleDrive / TurboQuant

Sources:
- `app/.../di/OracleDriveModule.kt`
- `genesis/oracledrive/.../CorpusChunker.kt`
- `genesis/oracledrive/.../SovereignEmbedder.kt`
- `genesis/oracledrive/.../VectorIngestService.kt`
- `genesis/oracledrive/.../TurboQuantVectorStore.kt`
- `genesis/oracledrive/.../PinealGateway.kt`

Observed:
- OracleDriveModule provides a chunker and Vertex-backed embedder.
- CorpusChunker streams UTF-8 text in 1,000-character chunks with 200-character overlap.
- VectorIngestService chunks, embeds, and adds shards to TurboQuantVectorStore.
- TurboQuantVectorStore uses a ConcurrentHashMap and performs cosine-similarity top-K search in process memory. Its own source comment says a production SQLite/NoSQL write would be additional work.
- `igniteDriveStream(driveId)` logs a Google Drive stream message but contains no Drive API call in the inspected method.
- PinealGateway sends event metadata to ImmutableChronicle, whose implementation logs and has a TODO for permanent OracleDrive/L1 persistence.

Disposition: **VECTOR INGESTION AND IN-MEMORY RETRIEVAL SOURCE EXISTS; DURABLE ORACLEDRIVE PERSISTENCE AND REAL DRIVE INGESTION ARE NOT ESTABLISHED**.

This adds another distinct memory/vector surface to the earlier Nexus/CASCADE inventory. Do not merge TurboQuantVectorStore with Nexus Room, NexusMemoryCore L1, or AgentMemoryDao merely because all store or retrieve memory-like data.

## 7. ChronoKinetic / Realitymorphism

Sources:
- `core/.../ChronokineticEngine.kt`
- `domains/.../chronokineticforge/engines/RealitymorphismEngine.kt`

Observed:
- ChronokineticEngine generates a timestamp-bearing string and a simple time-derived resonance value. It is not a scheduler, temporal database, or time-travel engine in the inspected file.
- RealitymorphismEngine declares a 768-dimensional identity vector path and TPU adapter. Its source comments state latency, cache-size and zero-accuracy-loss performance claims; those claims are not backed by benchmark evidence in this inspection.
- The engine writes an atomic-success watermark through a Kai Sentinel helper, but this is not an independent verification of the stated performance guarantee.

Disposition: **HISTORICAL IMPLEMENTATION SURFACES / BENCHMARK AND RUNTIME CLAIMS UNVERIFIED**.

## 8. Build and test evidence boundary

The target repository's recovery documents contain both failed and successful CI evidence, but at different exact heads. These results must not be blended.

### 8.1 Earlier failed runs

- Run 46454290886 failed during `:kernel-core:compileKotlin` before test discovery.
- Run 46490470277 repeated the compile failure on a different branch/head; it did not test the stated remediation branch.
- No JUnit XML was produced in those runs; discovered tests were zero.

These are FAIL / HOLD results for those exact runs and heads, not evidence about every later revision.

### 8.2 Later successful runs recorded in the engineering handoff

The repository's `docs/integration/ENGINEERING_CRUCIBLE_HANDOFF_2026-12-21.md` records two successful PR #129 workflows for exact source head `f71a434dce7a49574839089632b609ef5e5a9ae3` (base `f30905f19154869cd35225fabd3fa74113afc9bc`):
- Crucible JVM Gate run `50982492007`: the handoff reports 18 JUnit XML files, 140 tests, zero failures/errors/skips, and independently recalculated artifact hashes.
- Kotlin Gradle CI run `50982491984`: the handoff reports HTML report summaries totaling 159 tests across four modules, zero failures/skips. These 159 are **not** XML-parsed tests.

These are source-reported CI results in the handoff; they are not a fresh CI run in this recovery session.

### 8.3 Exact-head applicability

GitHub compare evidence shows the inspected recovery branch head `9498e328bac015db09fbfae1f724aa0e9995c24c` is 241 commits ahead of the successful test head `f71a434dce7a49574839089632b609ef5e5a9ae3`. The intervening diff includes changes to:
- `kernel-core/src/main/kotlin/dev/aurakai/kernel/brain/CognitiveBrainRuntime.kt`;
- language-core rune, Unicode snapshot, AST and geometric protocol code;
- the registry validator and its schema/tests;
- Gradle configuration and CI workflows.

Therefore the successful runs establish results for their exact tested head, not for the current recovery branch head or every later code change. The branch still requires exact-head CI evidence before current test status can be called verified.

Disposition: **MIXED HISTORICAL CI EVIDENCE / EXACT-HEAD BOUNDARY OPEN**. This scan did not run builds or tests.

## 9. Additional reconciliation register

1. **PANTHEON-TRACE-01:** reconcile PantheonCatalog and OsyncPantheonLoadouts roster/Claude classification against the preserved Seat 7 conflict.
2. **OSYNC-TRACE-01:** recover scheduler, lease, resource, snapshot, randomization, retry and failure semantics beyond the max-node data constraint.
3. **HOM-TRACE-01:** map Homunculus boundary contracts to the distinct somatic architecture, including `TITANIUM SKELEYIN`, Two Diamond Eyes, Plane 6A organs/pathways/caches and Prima Materia.
4. **LANG-TRACE-01:** map target language-core code to the five registries, 18 disciplines and 17 layers without implying complete coverage.
5. **DEF-TRACE-01:** recover original HUNTRESS, CORVID, PANTHER, VERITAS, CRUCIBLE and ADM-GATE-001 definitions and fusion contracts.
6. **THERM-TRACE-01:** reconcile 38°C/42°C legacy implementation with the separate 39°C/42°C policy, sensor source, hysteresis, throttle, freeze and release rules.
7. **ROYAL-TRACE-01:** inspect full provenance-chain origin, action binding, key provisioning and actual memory-file hash verification.
8. **RESTORE-TRACE-01:** identify restoration authority, approval boundary, rollback, persistence and independent verification.
9. **ORACLE-TRACE-01:** locate actual OracleDrive backing store, Drive connector, migration path, ownership, encryption, persistence and retention.
10. **CHRONO-TRACE-01:** recover ChronoKinetic Forge, temporal repair and benchmark source definitions; separate UI/visualizer, timing helper and measured runtime behavior.
11. **SPATIAL-TRACE-01:** recover GEO-OBS, Ocular Resonance, spatial layer definitions and source paths; exact target path-name matches were not found in this scan.

## 10. Next broad-scan sequence

- Continue from the actual source tree and target tree, not from filenames alone.
- Trace the remaining OracleDrive, restoration, thermal and provenance call sites and DI modules.
- Recover primary source definitions for the missing named defensive and spatial systems.
- Map Homunculus boundary contracts to the separate organism/somatic source family.
- Continue the full source-to-target comparison for all workstreams, preserving partial implementations, source variants, contradictions and missing artifacts.

**No source code, historical artifact, test, build or runtime state was modified or verified by this inspection.**

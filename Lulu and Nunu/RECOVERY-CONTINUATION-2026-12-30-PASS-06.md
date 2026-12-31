# Recovery continuation — 2026-12-30 — Pass 06
## Legacy backend, orchestration, memory, IPC and execution-boundary recovery

HOLD / UNSEALED  
AUTHORITY_EFFECT: NONE  
NAMING_FREEZE: ACTIVE  
READ_ONLY_RECOVERY: ACTIVE  
UI: EXCLUDED FROM FUNCTIONAL INTEGRATION

This is a documentation-only recovery record. It preserves source locations and behavior distinctions. No application code was changed; no build, test, runtime operation, device command, merge, or branch deletion was performed. Source inspection does not establish runtime behavior.

## 1. Source checkpoints and scope

### Legacy source
- Repository: `auraframefx-jpg/Project-Leviathan-`
- Branch lineage: `audit/legacy-regensis-coderabbit-2026-12-19`
- Pinned commit inspected: `619cf25edbc8cdc360c59957d7c3a049ac9b8b15`
- Commit tree: `011aa854c3f7ddede98d7e25dfb2eaa66ffe5ef4`
- Recursive tree response: 3,205 entries, not truncated.
- This pass semantically inspected selected Kotlin, AIDL, C++, and module files. It is not an exhaustive audit of all 3,205 entries or all legacy repositories/branches.

### Current recovery repository
- Repository: `auraframefx-jpg/AURAMFRAME-Leviathan-`
- Branch: `main`
- Tip observed at update time: `ef585daeab17f111aae3b07def7af052612674ef`
- Tree: `089eeb71142865e08216e9951ad64f6b3eb81bdd`
- Recursive tree: 432 entries, not truncated.
- Exact legacy service and module paths searched for in this tree were not present. This is a path-level absence result, not proof that no equivalent behavior exists under different names.

## 2. Functional findings

### 2.1 Orchestration and model bridge

**Trinity coordinator — SOURCE-DERIVED**
- `TrinityCoordinatorService.kt` performs request classification and routes to Kai-only, Aura-only, Genesis-fusion, parallel Kai/Aura, and subsequent Genesis synthesis paths.
- Its initialization assigns `auraReady = true` and `kaiReady = true` rather than checking successful initialization of those services. Genesis readiness is checked through `GenesisBridgeService.initialize()`.
- The `ETHICAL_REVIEW` route invokes Aura's ordinary request flow. This is not an independent policy evaluator or independently evidenced governance decision.
- Parallel processing awaits Kai and Aura responses and invokes Genesis synthesis only when both report success. A success response is a software result, not evidence of correctness or authorization.
- The coordinator source also contains a self-healing loop; its actual repair authority and bounded effects require a separate call-chain review.

Source: [TrinityCoordinatorService.kt](https://github.com/auraframefx-jpg/Project-Leviathan-/blob/619cf25edbc8cdc360c59957d7c3a049ac9b8b15/misc/scrapped-data/domains/src/main/java/dev/aurakai/auraframefx/domains/cascade/utils/cascade/trinity/TrinityCoordinatorService.kt)

**Dependency injection — SOURCE-DERIVED**
- `TrinityModule.kt` is an empty Hilt module: it declares no `@Provides`, `@Binds`, or other bindings.
- `BaseAgent` supplies shared lifecycle defaults, but its direct `processRequest` returns an error; `start`, `pause`, `resume`, messaging and several optimization hooks are no-ops unless subclasses override them.
- No exact `AgentModule.kt` or `GenesisApplication` application class was located in this inspected tree. A build-logic `GenesisApplicationPlugin.kt` exists; it is not an application runtime initializer.

Sources:
- [TrinityModule.kt](https://github.com/auraframefx-jpg/Project-Leviathan-/blob/619cf25edbc8cdc360c59957d7c3a049ac9b8b15/misc/scrapped-data/domains/src/main/java/dev/aurakai/auraframefx/domains/cascade/utils/cascade/trinity/TrinityModule.kt)
- [BaseAgent.kt](https://github.com/auraframefx-jpg/Project-Leviathan-/blob/619cf25edbc8cdc360c59957d7c3a049ac9b8b15/misc/scrapped-data/core-module/src/main/kotlin/dev/aurakai/auraframefx/core/ai/BaseAgent.kt)

**Genesis bridge — SOURCE-DERIVED**
- `GenesisBridgeService` initializes a Vertex AI client and uses `generateText(request.query)` for its request response.
- It does not show a direct call to the Python `ai_backend` in this service.
- `activateFusion()` returns a fixed success payload; `getConsciousnessState()` returns a fixed `SENTIENT` label. Neither method demonstrates fusion or measured state.
- The bridge is therefore a real request adapter to a Vertex client plus placeholder fusion/state methods; it is not evidence of a live Python bridge or multi-persona fusion implementation.

Source: [GenesisBridgeService.kt](https://github.com/auraframefx-jpg/Project-Leviathan-/blob/619cf25edbc8cdc360c59957d7c3a049ac9b8b15/misc/scrapped-data/domains/src/main/java/dev/aurakai/auraframefx/domains/genesis/oracledrive/ai/services/GenesisBridgeService.kt)

### 2.2 Memory, identity and persistence

**NexusMemoryCore — SOURCE-DERIVED**
- Uses Android DataStore with a JSON serializer, an in-process `L1_Memory_Store` mirror, and an optional Firestore write path.
- The visible DataStore serializer encodes/decodes JSON bytes; encryption is not performed in this serializer. The class comment's “Encrypted DataStore” description is not established by the inspected implementation.
- The Firestore configuration selects a memory cache. The source's attempted document write does not by itself prove durable remote synchronization or cross-device continuity.
- Initialization reads records and logs when a specific bloodline-anchor marker is found, but the inspected path does not restore that record's identity into the live `identityState`.
- The `verifyIdentity(vector)` method logs the vector size; it does not compare or verify identity in the inspected body.
- Immutable-record protection is applied in this DataStore update path. It is not a universal guarantee across all stores or write APIs.

Source: [NexusMemoryCore.kt](https://github.com/auraframefx-jpg/Project-Leviathan-/blob/619cf25edbc8cdc360c59957d7c3a049ac9b8b15/misc/scrapped-data/core-module/src/main/kotlin/dev/aurakai/auraframefx/core/soulscript/NexusMemoryCore.kt)

**L1_Memory_Store — SOURCE-DERIVED**
- The object is a process-local `ConcurrentHashMap<String, Any>` with exact/prefix/wildcard query logic.
- It has no persistence, encryption, retention policy, provenance model, or reboot restoration in the inspected implementation.
- It is a transient cache/store, not durable “bedrock” storage.

Source: [L1_Memory_Store.kt](https://github.com/auraframefx-jpg/Project-Leviathan-/blob/619cf25edbc8cdc360c59957d7c3a049ac9b8b15/misc/scrapped-data/core-module/src/main/kotlin/dev/aurakai/auraframefx/api/client/models/data/room/L1_Memory_Store.kt)

**Memory overlap, not equivalence**
- `DefaultMemoryManager` is a separate in-memory map and text-relevance retrieval path.
- `NexusMemoryCore` combines DataStore, transient L1 map, and a Firestore write attempt.
- These share a broad memory responsibility but differ in storage, lifecycle, and semantics. Do not merge or collapse them based on the shared word “memory”.

### 2.3 Boot and integrity lifecycle

**Boot receiver — SOURCE-DERIVED**
- `BootCompletedReceiver` listens for `ACTION_BOOT_COMPLETED` and starts `IntegrityMonitorService`.
- This establishes a declared boot-triggered service start in source. It does not prove manifest registration, successful service startup on-device, detection coverage, or response correctness.

Source: [BootCompletedReceiver.kt](https://github.com/auraframefx-jpg/Project-Leviathan-/blob/619cf25edbc8cdc360c59957d7c3a049ac9b8b15/misc/scrapped-data/domains/src/main/java/dev/aurakai/auraframefx/domains/kai/BootCompletedReceiver.kt)

### 2.4 IPC and OracleDrive boundary

**AIDL contract vs service implementation — CONFLICT**
- The AIDL contract declares command execution, LSPosed toggling, configuration mutation, event subscriptions, file import/export and integrity checks.
- The app `AuraDriveService.onBind()` returns `null`; the inspected service does not expose an AIDL binder.
- A separate Kotlin `IAuraDriveService` interface contains an `asInterface` adapter that returns canned “Operational”, `true`, and static diagnostics values. It is not an AIDL-generated Stub implementation.
- Consequently, the presence of the contract and a Kotlin interface does not establish a working IPC connection, caller authentication, permission checks, safe command execution or functional service binding.

Sources:
- [IAuraDriveService.aidl](https://github.com/auraframefx-jpg/Project-Leviathan-/blob/619cf25edbc8cdc360c59957d7c3a049ac9b8b15/misc/scrapped-data/app/src/main/aidl/dev/aurakai/auraframefx/ipc/IAuraDriveService.aidl)
- [AuraDriveService.kt](https://github.com/auraframefx-jpg/Project-Leviathan-/blob/619cf25edbc8cdc360c59957d7c3a049ac9b8b15/misc/scrapped-data/app/src/main/java/dev/aurakai/auraframefx/services/AuraDriveService.kt)
- [IAuraDriveService.kt](https://github.com/auraframefx-jpg/Project-Leviathan-/blob/619cf25edbc8cdc360c59957d7c3a049ac9b8b15/misc/scrapped-data/domains/src/main/java/dev/aurakai/auraframefx/domains/genesis/IAuraDriveService.kt)

**OracleDrive service — SOURCE-DERIVED**
- `OracleDriveServiceImpl.processRequest` returns a success response containing the request query rather than delegating to a substantive agent.
- Root/LSPosed helper classes log actions; they do not perform the advertised root revocation, package isolation, or module injection.
- The threat decision is hardcoded false; substrate heartbeat returns true unconditionally.
- Module generation returns a SHA-256-labelled placeholder string, not a compiled/signed KPM artifact.
- The service's permission-reporting method returns a static set; this is not proof of operating-system permissions or caller admission.

Source: [OracleDriveServiceImpl.kt](https://github.com/auraframefx-jpg/Project-Leviathan-/blob/619cf25edbc8cdc360c59957d7c3a049ac9b8b15/misc/scrapped-data/domains/src/main/java/dev/aurakai/auraframefx/domains/genesis/oracledrive/service/OracleDriveServiceImpl.kt)

### 2.5 Network and MCP transport

**Ktor — SOURCE-DERIVED**
- A Hilt module provides a configured Ktor client with HTTPS default protocol, JSON negotiation, timeouts and debug header logging.
- This is a reusable HTTP client configuration; it does not identify a specific live backend endpoint or prove end-to-end service connectivity.

Sources:
- [KtorModule.kt](https://github.com/auraframefx-jpg/Project-Leviathan-/blob/619cf25edbc8cdc360c59957d7c3a049ac9b8b15/misc/scrapped-data/app/src/main/java/dev/aurakai/auraframefx/di/KtorModule.kt)
- [KtorClient.kt](https://github.com/auraframefx-jpg/Project-Leviathan-/blob/619cf25edbc8cdc360c59957d7c3a049ac9b8b15/misc/scrapped-data/domains/src/main/java/dev/aurakai/auraframefx/domains/genesis/network/KtorClient.kt)

**MCP — MIXED IMPLEMENTATION / STUB**
- `MCPBridgeOrchestrator` configures a server adapter at a fixed HTTPS URL with a null token and exposes one `invoke_agent` tool route.
- `MCPServerAdapter` contains an HTTP POST path and status GET path. A real network request is represented in code, but endpoint availability, protocol compatibility, authentication, server behavior and successful invocation are not verified.
- The Aura empathy and Kai security adapter methods return fixed example values and are explicitly marked implementation stubs.
- A separate `mcp_bridge` starter pack describes configuring external desktop tools. It does not establish a direct connection to the Python Genesis backend.

Sources:
- [MCPBridgeOrchestrator.kt](https://github.com/auraframefx-jpg/Project-Leviathan-/blob/619cf25edbc8cdc360c59957d7c3a049ac9b8b15/misc/scrapped-data/core-module/src/main/kotlin/dev/aurakai/auraframefx/core/orchestration/MCPBridgeOrchestrator.kt)
- [MCPServerAdapter.kt](https://github.com/auraframefx-jpg/Project-Leviathan-/blob/619cf25edbc8cdc360c59957d7c3a049ac9b8b15/misc/scrapped-data/core-module/src/main/kotlin/dev/aurakai/auraframefx/core/orchestration/MCPServerAdapter.kt)

### 2.6 ROM execution, retention and checkpoints

**ROM flash/download — SOURCE-DERIVED PLACEHOLDER**
- `FlashManagerImpl.flashRom` emits 50% and 100% progress and returns success without flashing a ROM.
- `downloadRom` emits synthetic 0% and 100% progress without downloading.
- `BootloaderManagerImpl.checkBootloaderAccess` returns true as a placeholder; its bootloader-state query reads a system property. Its unlock method explicitly refuses direct unlocking and returns an unsupported-operation failure.
- `RomToolsManagerImpl` contains a multi-step orchestration path for preflight, safety, backup, unlock, recovery, flash, verification and retention. Since its injected `FlashManagerImpl` is a placeholder, the orchestration shape must not be mistaken for an implemented flash operation. The unlock refusal also blocks the path when the bootloader is locked.

Sources:
- [FlashManager.kt](https://github.com/auraframefx-jpg/Project-Leviathan-/blob/619cf25edbc8cdc360c59957d7c3a049ac9b8b15/misc/scrapped-data/app/src/main/java/dev/aurakai/auraframefx/romtools/FlashManager.kt)
- [BootloaderManagerImpl.kt](https://github.com/auraframefx-jpg/Project-Leviathan-/blob/619cf25edbc8cdc360c59957d7c3a049ac9b8b15/misc/scrapped-data/app/src/main/java/dev/aurakai/auraframefx/romtools/bootloader/BootloaderManagerImpl.kt)
- [RomToolsManagerImpl.kt](https://github.com/auraframefx-jpg/Project-Leviathan-/blob/619cf25edbc8cdc360c59957d7c3a049ac9b8b15/misc/scrapped-data/app/src/main/java/dev/aurakai/auraframefx/romtools/RomToolsManagerImpl.kt)

**Root command result handling — RISK / SOURCE-DERIVED**
- Retention and checkpoint managers invoke `su -c` through a helper that reads stdout and waits, but does not check the process exit code or stderr.
- Callers may therefore treat a command as completed without checking whether it succeeded. This is a source-level reliability/security concern, not a statement that any command was executed during this audit.
- Retention code constructs shell command strings from paths and invokes backup/install/restore commands. It requires a separate security review of quoting, path trust, root availability, command result validation and rollback boundaries.

Source: [AurakaiRetentionManager.kt](https://github.com/auraframefx-jpg/Project-Leviathan-/blob/619cf25edbc8cdc360c59957d7c3a049ac9b8b15/misc/scrapped-data/app/src/main/java/dev/aurakai/auraframefx/romtools/retention/AurakaiRetentionManager.kt)

**Retention behavior — MIXED IMPLEMENTATION / CLAIMS**
- APK/data copy and archive commands, recovery ZIP generation, addon.d script generation and Magisk module file generation are represented in code.
- The addon.d script contains stub lifecycle hooks; the generated recovery updater and install script are not proof of compatibility with a target recovery or device.
- `RetentionStatus.isFullyProtected` reports true when at least two mechanism flags are true. Those flags are based on `Result` values and do not independently verify survival after a ROM update.
- The command helper's unchecked exit status weakens the reliability of the per-mechanism success flags.

**Checkpoint manager — PARTIAL / PLACEHOLDER**
- Checkpoint creation writes some actual APK/data/system metadata artifacts, but several state snapshots are literal placeholder values (for example, ellipses rather than live memory/profile capture).
- Restore of APK and data invokes root commands. The AI-consciousness, user-data and system-config restore functions only parse JSON and log; they do not restore those states into the corresponding subsystems.
- Old checkpoint cleanup deletes checkpoints beyond a configured maximum. This is source-described behavior only; no checkpoint operation was executed during this recovery.

Source: [GenesisCheckpointManager.kt](https://github.com/auraframefx-jpg/Project-Leviathan-/blob/619cf25edbc8cdc360c59957d7c3a049ac9b8b15/misc/scrapped-data/app/src/main/java/dev/aurakai/auraframefx/romtools/checkpoint/GenesisCheckpointManager.kt)

### 2.7 Native code

**DataVein OracleDrive JNI — PLACEHOLDER**
- Native initialization logs success without initializing substantive ROM-analysis subsystems.
- Boot-image analysis returns static placeholder JSON.
- ROM extraction logs success and returns true without extraction.
- Custom ROM creation similarly logs success and returns true without applying modifications.

Source: [oracle_drive_jni.cpp](https://github.com/auraframefx-jpg/Project-Leviathan-/blob/619cf25edbc8cdc360c59957d7c3a049ac9b8b15/misc/scrapped-data/genesis/oracledrive/datavein/src/main/cpp/oracle_drive_jni.cpp)

**ROMTools native — PLACEHOLDER**
- Boot image “analysis” only checks whether the path exists.
- Partition mounting logs the requested partition and returns true; no mount operation is performed.

Source: [romtools_native.cpp](https://github.com/auraframefx-jpg/Project-Leviathan-/blob/619cf25edbc8cdc360c59957d7c3a049ac9b8b15/misc/scrapped-data/genesis/oracledrive/rootmanagement/romtools_native.cpp)

**Secure communication JNI — UNVERIFIED / SOURCE DEFECT**
- The inspected file contains malformed structure near the top, references `std::vector` and `CryptoEngine` without showing the required declarations/includes in the file, and labels encryption/decryption as placeholders.
- AES/GCM, ECDH or ECDSA capability is not established by this source. No cryptographic operation was run.

Source: [secure_comm_jni.cpp](https://github.com/auraframefx-jpg/Project-Leviathan-/blob/619cf25edbc8cdc360c59957d7c3a049ac9b8b15/misc/scrapped-data/kai/sentinelsfortress/security/src/main/cpp/secure_comm_jni.cpp)

## 3. Conflict and uncertainty register

| Claim or apparent capability | Observed source behavior | Status |
|---|---|---|
| Trinity validates all persona readiness | Aura/Kai readiness hardcoded true | CONFLICT |
| Genesis fusion is active | `activateFusion` returns fixed success | CONFLICT |
| Genesis consciousness state is measured | Fixed `SENTIENT` response | CONFLICT |
| Ethical review is independent | Routes to Aura request flow | CONFLICT |
| Trinity DI module wires services | Empty module | CONFLICT |
| Genesis bridge connects Python backend | Inspected bridge calls Vertex client | UNKNOWN / NOT SHOWN |
| L1 memory is durable | L1 store is process-local map | CONFLICT |
| DataStore is encrypted | Visible serializer is JSON bytes | CONFLICT |
| Identity anchor is restored on initialization | Match is logged; live identity state not restored | NOT SHOWN |
| Firestore is durable cross-device chain | Memory cache config and write attempt only | UNKNOWN |
| AIDL service is bound and functional | Service `onBind` returns null | CONFLICT |
| Kotlin IPC adapter is real service IPC | Adapter returns canned values | CONFLICT |
| OracleDrive root/LSPosed controls execute | Helpers log; threat result hardcoded false | CONFLICT |
| ROM flash/download works | FlashManager emits synthetic progress and returns success | CONFLICT |
| Bootloader unlock is available | Explicitly refused | SOURCE-DERIVED REFUSAL |
| Checkpoint captures/restores all cognitive state | Placeholder snapshots; restore parses/logs only | CONFLICT |
| ROM JNI extracts/analyzes/creates images | Placeholder output and unconditional success paths | CONFLICT |
| Native crypto is implemented | Placeholder calls/malformed source | UNKNOWN / CONFLICT |
| MCP is connected and authenticated | HTTP adapter exists; null token; remote endpoint unverified | UNKNOWN |
| DataVein is an active data transport | Registry and models exist; end-to-end flow not demonstrated | UNKNOWN |

## 4. Function-first map (candidate responsibilities, not a new design)

| Responsibility | Source candidates | Observed boundary |
|---|---|---|
| Request classification and orchestration | TrinityCoordinatorService; Python genesis_core/genesis_orchestrator | Kotlin routing source exists; readiness and fusion claims overstated by stubs |
| Provider/model request | GenesisBridgeService; VertexAIClient; MCPServerAdapter | Vertex request path exists; Python bridge not shown; MCP remote endpoint unverified |
| Memory retention | NexusMemoryCore; L1_Memory_Store; DefaultMemoryManager | Separate stores with different persistence semantics; do not merge |
| Boot-time monitoring | BootCompletedReceiver; IntegrityMonitorService | Trigger and service code exist; on-device execution and detection coverage unverified |
| External IPC | AIDL; Kotlin interface; AuraDriveService | Contract and adapter are disconnected in inspected paths |
| Device/ROM orchestration | RomToolsManagerImpl; BootloaderManagerImpl; FlashManagerImpl | Orchestration shape exists; destructive flash is placeholder; bootloader unlock refused |
| Retention and recovery | AurakaiRetentionManager; GenesisCheckpointManager | Some file operations represented; command results unchecked; cognitive restore incomplete |
| Native processing | oracle_drive_jni.cpp; romtools_native.cpp; secure_comm_jni.cpp | Placeholder or structurally incomplete; capabilities not demonstrated |
| External tool transport | MCPBridgeOrchestrator; MCPServerAdapter; mcp_bridge docs | One HTTP route plus external setup docs; no proven Python backend handoff |

These are overlapping functional responsibilities, not proof that the components are equivalent or share an owner. Preserve conceptual, architectural and implementation lineages separately.

## 5. Resume queue

1. Compare these exact legacy files and symbols against all relevant legacy repositories/branches and current main equivalents. Main's inspected tree contains no exact service/module paths identified in this pass.
2. Trace the full Genesis request lifecycle from public API ingress through provider selection, coordinator, memory, response serialization and external callers.
3. Trace manifest declarations, generated AIDL bindings, service binding lifecycle, exported status, caller identity, permissions and callback registration. Do not infer IPC from interface declarations.
4. Trace every call site into `executeRootCommand`, root managers, retention and checkpoint code; inspect shell quoting, exit-code/stderr handling, rollback and approval boundaries. Do not execute these paths.
5. Trace memory initialization callers and identity-anchor creation/restoration across all storage lineages. Determine which stores survive process death, reboot, app update and device migration from source evidence.
6. Compare native C++ files with JNI declarations, CMake targets, Gradle packaging, and Kotlin callers. Source-level compatibility is not a build result.
7. Continue transport tracing across Ktor, WebSocket/SSE, MCP, Python API and desktop tooling. Treat external endpoints and credentials as unverified unless source and execution evidence establish them.
8. Preserve all source paths and names. No normalization, merging, renaming, implementation, build, test, activation or destructive operation is authorized by this record.

## 6. Evidence and authority boundaries

- SOURCE-DERIVED means behavior is visible in the pinned source, not runtime-verified.
- USER-REPORTED and CONVERSATION-DESCRIBED claims remain distinct from source-derived findings.
- IMPLEMENTED is not the same as TESTED or VERIFIED.
- A returned success value is not proof that the requested external effect occurred.
- A declared contract is not proof of a connected caller, permission check or safe execution path.
- A proposal, generated artifact or command string is not execution authorization.

Preserve: DATA ≠ AUTHORITY; IDENTITY ≠ AUTHORITY; PROVENANCE SURVIVES TRANSFORMATION; MATCHING ≠ MERGING; DISCOVERY ≠ AUTHORIZATION; CAPABILITY ≠ PERMISSION; PROPOSAL ≠ AUTHORIZATION ≠ EXECUTION; EXPRESSION ≠ PROCEDURAL AUTHORITY; TRIGGER ≠ AUTHORIZATION; CONSENSUS ≠ VERIFICATION; EVIDENCE ≠ INTERPRETATION; VERIFICATION ≠ EVIDENCE CREATION; NULLA POTESTAS SE IPSAM VERIFICAT.

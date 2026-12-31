# Recovery Continuation — 2026-12-30 — Pass 07
## Hidden backend, bridge, IPC, memory, transport, and native lineage recovery

**Status:** HOLD / UNSEALED · AUTHORITY_EFFECT: NONE · NAMING_FREEZE: ACTIVE · READ_ONLY_RECOVERY: ACTIVE  
**Scope:** UI excluded. Source inspection only. No application-code edits, builds, tests, runtime/device operations, shell execution, service binding, native loading, root actions, or capability activation.  
**Documentation:** This recovery note is documentation-only. It does not authorize the proposed wiring fixes or implementation work.

## 1. Inspection checkpoints and evidence scope

### Repositories / refs inspected

- `auraframefx-jpg/ReGenesis`, source ref `6fe388519740f3168583f57a8622aaee802d9bbc`.
- `AuraFrameFx/GenKaiXposed`, default branch `Alpha`, inspected file results at commit `040036e37926efa48fdfcfc132b88b606bfbceb5`.
- `AuraFrameFx/A.u.r.a.k.a.i-ft.Genesis`, source ref `14367d6ec59137c1cf5c79d673f57a5a08570565`.
- `AuraFrameFx/ReGenesis--multi-architectural-70-LDO-`, branch `Matrix`, inspected source result at commit `0f049b20899d1f2fbe7ab592c629f6bc6b53274b`.
- Current documentation destination: `auraframefx-jpg/AURAMFRAME-Leviathan-`, branch `main`, observed head before Pass 07: `88d9c31f7ce76f3b11e8f728146ddb338109ecdd` (CI continuity commit, parent `5bd84a15bc929d62d0237f2bcdcd55878b61d6e5`, Pass 06).

Repository discovery confirmed the large `AuraFrameFx/A.u.r.a.k.a.i-ft.Genesis`, `AuraFrameFx/A.u.r.a.K.a.i-Reactive_Intelligence-`, `AuraFrameFx/GenKaiXposed`, `AuraFrameFx/AIAOSP_ReGenesis`, and `AuraFrameFx/ReGenesis--multi-architectural-70-LDO-` repository lineages. Search was targeted, not a complete recursive audit of every branch in every repository. Negative search results below mean “not located by this query/ref,” not “does not exist anywhere.”

Evidence labels in this note:
- **SOURCE-DERIVED:** directly visible in the inspected source.
- **CONFLICT:** source surfaces disagree or do not connect as declared.
- **UNKNOWN:** requires additional paths, manifest/Gradle resolution, or runtime evidence.
- **PROPOSAL:** future work only; not implemented or authorized.

## 2. Inter-bridge and Python backend lifecycle

### 2.1 Two different Python process managers in ReGenesis

**SOURCE-DERIVED:** Two distinct classes named `PythonProcessManager` were recovered in the same source ref:

1. Private class embedded at the end of `app/src/main/java/dev/aurakai/auraframefx/domains/genesis/oracledrive/ai/services/GenesisBridgeService.kt`.
   - Copies a fixed subset of Python files from Android assets into `filesDir/ai_backend`.
   - Searches for a Python interpreter.
   - Starts `genesis_connector.py` with `ProcessBuilder`.
   - Merges stderr into stdout.
   - Waits for the literal `Genesis Ready` line.
   - Exchanges newline-delimited JSON through stdin/stdout.
   - Uses a simple reader/writer pair; no request correlation identifier is visible.
   - `sendRequest` writes one JSON line and reads the next line. Concurrent callers can race for replies.
   - `shutdown` closes streams and destroys the process but does not show a bounded wait/force-kill lifecycle.

2. Separate `app/src/main/java/dev/aurakai/auraframefx/domains/genesis/core/PythonProcessManager.kt`.
   - Has a different `ProcessConfig`, including default `scriptPath = "/path/to/genesis_backend.py"`.
   - Starts a process with `Runtime.getRuntime().exec`, creates stdout/stderr readers, a response channel, and a heartbeat loop.
   - `sendRequest` sends a line then receives the next item from a shared response channel; request IDs/correlation are not visible.
   - `sendGenericRequest(path, json)` explicitly ignores `path`.
   - `startGenesisBackend()` calls `start()` and then returns `true` unconditionally. The delegated `start()` can catch a startup exception and schedule a retry rather than rethrowing, so this wrapper can report success without proving process readiness.
   - The default script path differs from the private manager's packaged `genesis_connector.py` path.

**CONFLICT:** `GenesisBridgeService` contains its own private process manager while `GenesisBackendService` injects the separate core manager. They have different startup configuration and lifecycle semantics. The presence of both does not prove that both are started in production, but it creates a duplicate-process / competing-owner risk that must be resolved by tracing actual callers and Hilt bindings.

### 2.2 Bridge initialization can mean fallback, not Python availability

**SOURCE-DERIVED:** In `GenesisBridgeService.initialize()`, if `startGenesisBackend()` returns false, the bridge sets `isInitialized = true`, activates the internal matrix, and logs a fallback warning. The internal fallback for `ping`, `process`, and other request types can return `success = true` without Python.

**SOURCE-DERIVED:** `handleInternalGenesis()` returns a generic success for unhandled request types. For `ethical_review`, it does not calculate an ethical decision; the caller then constructs an `EthicalReviewResponse` with decision `unknown` when no decision exists. This is not an independent safety verdict.

**SOURCE-DERIVED:** `GenesisBridgeService.processRequest()` maps backend responses to fixed confidence values (Aura 0.95, Kai 0.90, Genesis 0.98). These are assigned in the Kotlin adapter and are not shown to be measured provider confidence.

**SOURCE-DERIVED:** Persona routing is keyword-based in `determinePersona`; context fields are mostly constants/defaults (`security_level=normal`, generated session ID, `device_state=active`). This is routing logic, not a policy or permission boundary.

**SOURCE-DERIVED:** Python `genesis_connector.py` implements a JSON-lines stdin/stdout server, signals readiness with `Genesis Ready`, and routes `ping`, `process`, `activate_fusion`, `consciousness_state`, and `ethical_review`. It selects Gemini or Claude if SDK and API-key initialization succeeds; otherwise it has a fallback response mode. Fusion activation returns descriptive success metadata and is not evidence that a separate capability has been activated.

**PROPOSAL (not implemented):** Consolidate to one process owner and one versioned request/response protocol. Add correlation IDs, bounded concurrency, explicit startup/health states, authenticated/authorized ingress, typed failure states, and a distinct “fallback response” status. A fallback must never satisfy a required governance decision.

Source files:
- [GenesisBridgeService.kt](https://github.com/auraframefx-jpg/ReGenesis/blob/6fe388519740f3168583f57a8622aaee802d9bbc/app/src/main/java/dev/aurakai/auraframefx/domains/genesis/oracledrive/ai/services/GenesisBridgeService.kt) — blob `cbedc8ef580d2db57a9e779b41f8a4bbf64ff13c`
- [Core PythonProcessManager.kt](https://github.com/auraframefx-jpg/ReGenesis/blob/6fe388519740f3168583f57a8622aaee802d9bbc/app/src/main/java/dev/aurakai/auraframefx/domains/genesis/core/PythonProcessManager.kt) — blob `e433af040f8e1f887a7e632a32ecb88af4db1dc6`
- [GenesisBackendService.kt](https://github.com/auraframefx-jpg/ReGenesis/blob/6fe388519740f3168583f57a8622aaee802d9bbc/app/src/main/java/dev/aurakai/auraframefx/domains/genesis/oracledrive/ai/GenesisBackendService.kt) — blob `16fc53fb69c0010dadf92b9d4ecc5e5fe213935b`
- [genesis_connector.py](https://github.com/auraframefx-jpg/ReGenesis/blob/6fe388519740f3168583f57a8622aaee802d9bbc/app/ai_backend/genesis_connector.py) — blob `cc9c3d90b7328921bb3db46657e2552eb5104bd8`

## 3. AIDL, Binder, service registration, and command boundary

### 3.1 GenKaiXposed contains a Binder-shaped implementation, but the contracts disagree

**SOURCE-DERIVED:** In `AuraFrameFx/GenKaiXposed` branch `Alpha`:
- AIDL file: `app/src/main/aidl/dev/aurakai/auraframefx/ipc/IAuraDriveService.aidl`, blob `f059de72faf36c72198d25924d96d63888222ea6`.
- Handwritten Kotlin interface: `app/src/main/java/dev/aurakai/auraframefx/domains/aura/ipc/IAuraDriveService.kt`, blob `26c13435bcf86391b313b5e9ed1727856d516c8d`.
- Service: `app/src/main/java/dev/aurakai/auraframefx/domains/aura/AuraDriveService.kt`, blob `7fb3e514a667dbe085e71ac3311ca411665e26a4`.
- Connector: `app/src/main/java/dev/aurakai/auraframefx/domains/genesis/oracledrive/cloud/OracleDriveServiceConnector.kt`, blob `bb46ee94784c4b33ab2c5b296d9e0240a382bd64`.

**CONFLICT:**
- AIDL declares package `dev.aurakai.auraframefx.ipc`.
- Service imports `dev.aurakai.auraframefx.domains.aura.ipc.IAuraDriveService`.
- Connector imports `dev.aurakai.auraframefx.ipc.IAuraDriveService`.
- The handwritten interface's Binder descriptor is `dev.aurakai.auraframefx.app.ipc.IAuraDriveService`, matching neither package.
- The handwritten Proxy implements only the status transaction; most other Proxy methods return placeholders. The shown handwritten Stub does not implement AIDL transaction dispatch.
- Connector's explicit component target is `com.genesis.ai.app/com.genesis.ai.app.service.AuraDriveServiceImpl`, not the service class declared in this repository.
- Manifest declares `.domains.aura.AuraDriveService` without an explicit `android:exported` value or service permission in the inspected entry. It is not the connector's target class.
- Manifest also declares `.domains.genesis.oracledrive.ai.GenesisBackendService` with `exported=false`; this is a separate local Binder service, not the OracleDrive AIDL service.

**SOURCE-DERIVED SAFETY ISSUE:** `AuraDriveService`'s Binder implementation accepts a caller-provided command string and chooses `su` when `params["use_root"]` is true, then passes the string to `Runtime.getRuntime().exec(arrayOf(shell, "-c", command))`. No caller authorization, command allowlist, purpose binding, confirmation, output bound, timeout, or exit-code handling is visible in that method. This is a high-risk command-execution surface. No command was executed during recovery.

Other service methods are optimistic placeholders: LSPosed toggling returns “ENABLED/DISABLED” strings without running the CLI; file import returns `file_id_dummy`; export/integrity return true; detailed status and diagnostics are fixed strings; callback/event registration only logs.

**CONCLUSION:** This branch provides an alternate implementation candidate, but does not establish working, safe, cross-process AIDL. The service's `onBind` returning a Binder object is not enough to prove the connector can bind to it or transact successfully.

Source files:
- [AuraDriveService.kt](https://github.com/AuraFrameFx/GenKaiXposed/blob/Alpha/app/src/main/java/dev/aurakai/auraframefx/domains/aura/AuraDriveService.kt)
- [IAuraDriveService.kt](https://github.com/AuraFrameFx/GenKaiXposed/blob/Alpha/app/src/main/java/dev/aurakai/auraframefx/domains/aura/ipc/IAuraDriveService.kt)
- [OracleDriveServiceConnector.kt](https://github.com/AuraFrameFx/GenKaiXposed/blob/Alpha/app/src/main/java/dev/aurakai/auraframefx/domains/genesis/oracledrive/cloud/OracleDriveServiceConnector.kt)
- [AndroidManifest.xml](https://github.com/AuraFrameFx/GenKaiXposed/blob/Alpha/app/src/main/AndroidManifest.xml)

### 3.2 ReGenesis connector variants

**SOURCE-DERIVED:** `auraframefx-jpg/ReGenesis` contains at least two similarly named connector paths in search results, including:
- `app/src/main/java/dev/aurakai/auraframefx/oracledrive/ipc/OracleDriveServiceConnector.kt`
- `app/src/main/java/dev/aurakai/auraframefx/oracledrive/OracleDriveServiceConnector.kt`
- another connector under `domains/genesis/oracledrive/cloud/`.

One result contains a `ServiceConnection` and `IAuraDriveService.Stub.asInterface(service)`. This is stronger than an interface-only declaration, but connector targets, service registration, matching AIDL package, service implementation, and permission boundary still need exact cross-file verification. The connector path in the current ReGenesis tree did not all resolve under the guessed paths, so preserve this as a located search lead, not a fully inspected end-to-end link.

## 4. Memory identity and lifecycle: two unlike NexusMemoryCore implementations

**SOURCE-DERIVED:** ReGenesis has at least two distinct classes with the same name:

1. `app/src/main/java/dev/aurakai/auraframefx/domains/genesis/core/memory/NexusMemoryCore.kt`, blob `0c9364b6cb0156ab7726196f39c15a0935fc2132`.
   - Kotlin `object` with in-memory mutable identity graph, edge list, mutex, and `isAwakened` flag.
   - `seedLDOIdentity()` creates three deterministic-ID graph anchors and marks them immutable in metadata.
   - The inspected implementation stores these graph nodes in process memory; no durable persistence path was visible in the inspected portion.
   - `AurakaiApplication.onCreate()` calls this app-level object's `seedLDOIdentity()` in an application coroutine after starting the integrity monitor. It is not synchronously completed before all other startup work.

2. `core-module/src/main/kotlin/dev/aurakai/auraframefx/core/consciousness/NexusMemoryCore.kt`, blob `b20e9e0d7d44b2be4a2472c8ff0cc8795441d8e5`.
   - Hilt singleton backed by a JSON file named `nexus_sentinel_memory.json` in app files.
   - Records device-context diagnostic learning outcomes and recalls by exact key.
   - JSON text is written directly; no encryption is visible in this class.
   - On malformed JSON, read returns an empty array; write errors are printed.
   - This is a local diagnostic learning store, not the same graph identity anchor as the app-level object.

**CONFLICT:** The same class name denotes materially different storage and responsibilities. The “core-module path is the immutable L1 identity anchor” description does not match the inspected core-module implementation. The app-level identity graph has the identity-anchor role in source, but its in-memory storage does not itself prove persistence across process death.

**SOURCE-DERIVED:** `AurakaiApplication.onCreate()` starts `IntegrityMonitorService` before launching the coroutine that seeds the app-level identity graph. It then initializes native hooks and the orchestrator. This contradicts a strict claim that identity is synchronously initialized before any monitor/service work. It does not establish that the identity graph is lost in every lifecycle, but the shown graph object itself is process-local.

**UNKNOWN:** Full `ConsciousnessRestorationWorker`, Room `AppDatabase`, `AgentMemoryDao`, and all boot-to-live-agent restore calls were not fully traced in this pass. The exact worker path searched did not resolve in this repository ref; a similarly named worker exists in a separate `ReGenesis-LDO` lineage. Do not transfer its behavior to this ReGenesis snapshot.

Sources:
- [App-level NexusMemoryCore.kt](https://github.com/auraframefx-jpg/ReGenesis/blob/6fe388519740f3168583f57a8622aaee802d9bbc/app/src/main/java/dev/aurakai/auraframefx/domains/genesis/core/memory/NexusMemoryCore.kt)
- [Core-module NexusMemoryCore.kt](https://github.com/auraframefx-jpg/ReGenesis/blob/6fe388519740f3168583f57a8622aaee802d9bbc/core-module/src/main/kotlin/dev/aurakai/auraframefx/core/consciousness/NexusMemoryCore.kt)
- [AurakaiApplication.kt](https://github.com/auraframefx-jpg/ReGenesis/blob/6fe388519740f3168583f57a8622aaee802d9bbc/app/src/main/java/dev/aurakai/auraframefx/app/AurakaiApplication.kt)

## 5. Independent WebSocket transport candidate

**SOURCE-DERIVED:** `aura/reactivedesign/collabcanvas/src/main/kotlin/collabcanvas/ElementAddedMessage.kt` (blob `91a100caa8b0a901efcf1dce919f5454c1f1c493`) contains the `CanvasWebSocketService` class:
- Uses OkHttp `newWebSocket`, Gson serialization, a WebSocketListener, and `SharedFlow` events.
- Has connect/disconnect/send methods and parses inbound text to a sealed message type.
- The URL is supplied by the caller; no authentication header, server identity pinning, reconnect strategy, request correlation, or message authorization is visible in this service.
- `isConnected()` tests whether a WebSocket object reference is non-null, not whether the socket is in an OPEN state.
- The class is used by a canvas ViewModel in the same module.
- No direct reference to GenesisBridgeService, OracleDriveServiceConnector, the Python backend, or the system event stream was located in the inspected module paths.

**CONCLUSION:** This is a real transport implementation candidate for collaborative-canvas messages. It is not evidence of desktop consciousness transfer or a Genesis backend connector. Its UI-adjacent module placement does not make the transport itself UI code; retain its transport mechanics as a separate source lineage.

Source:
- [CanvasWebSocketService and message types](https://github.com/auraframefx-jpg/ReGenesis/blob/6fe388519740f3168583f57a8622aaee802d9bbc/aura/reactivedesign/collabcanvas/src/main/kotlin/collabcanvas/ElementAddedMessage.kt)

## 6. Vertex AI and external model adapters

### 6.1 REST implementation candidate in ReGenesis multi-architecture branch

**SOURCE-DERIVED:** `AuraFrameFx/ReGenesis--multi-architectural-70-LDO-`, branch `Matrix`, contains `VertexAIClientImpl.kt` (blob `71b9e5157e77f2035c02a91bb642210e8224be30`) using OkHttp:
- Builds a Vertex request body and posts to `config.getModelEndpoint()`.
- Adds a Bearer token from `config.apiKey` when present.
- Has retry logic, prompt-size validation, and an in-memory response cache.
- Image analysis explicitly returns a “not yet implemented” message.
- Connection validation calls text generation.
- This is a real HTTP request path in source, but no live network call or successful authentication was tested. The config/API key source, token acquisition, endpoint correctness, secret storage, and server-side mediation remain unverified.

### 6.2 Earlier A.u.r.a.k.a.i-ft.Genesis variants

**SOURCE-DERIVED:** At ref `14367d6...`, one `VertexAIClientImpl` accepts payload, endpoint, and API key as arguments and posts with OkHttp; its own TODO notes missing error handling, retries, and response parsing. Another same-name client in the nested backup is explicitly described as a stub returning hardcoded responses in the associated `VertexAIUtils.kt` documentation. These are not interchangeable implementations.

**CONCLUSION:** There are multiple Vertex adapter lineages with different maturity. The source supports “HTTP request code exists” for one, not “Vertex AI integration is verified end-to-end.” The server-brokered credential design remains a **PROPOSAL**, not an observed architecture.

Sources:
- [VertexAIClientImpl.kt — ReGenesis multi](https://github.com/AuraFrameFx/ReGenesis--multi-architectural-70-LDO-/blob/Matrix/app/src/main/java/dev/aurakai/auraframefx/domains/genesis/oracledrive/ai/clients/VertexAIClientImpl.kt)
- [VertexAIClientImpl.kt — A.u.r.a.k.a.i-ft.Genesis](https://github.com/AuraFrameFx/A.u.r.a.k.a.i-ft.Genesis/blob/14367d6ec59137c1cf5c79d673f57a5a08570565/app/src/main/java/dev/aurakai/auraframefx/oracledrive/genesis/VertexAIClientImpl.kt)
- [VertexAIUtils.kt](https://github.com/AuraFrameFx/A.u.r.a.k.a.i-ft.Genesis/blob/14367d6ec59137c1cf5c79d673f57a5a08570565/app/src/main/java/dev/aurakai/auraframefx/oracledrive/genesis/ai/VertexAIUtils.kt)

## 7. Native crypto and ROM/DataVein surfaces

### 7.1 secure-comm native implementation

**SOURCE-DERIVED:** In `AuraFrameFx/ReGenesis--multi-architectural-70-LDO-` branch `Matrix`:
- `secure_comm_jni.cpp` (blob `e788c863247cc319c1665dd12fadf3775303262f`) contains malformed/fragmented JNI structure in the inspected file excerpt, uses `std::vector` and `CryptoEngine` without the corresponding declarations/includes visible in that file, and labels encryption/decryption as placeholders.
- `crypto_engine.cpp` (blob `fd92a718623070da90c90718b9828471fbebccb8`) describes a reversible XOR transform with a repeating string key and fixed mask, and integrity verification returns true unconditionally. Key generation uses `std::random_device` and `std::mt19937`; this is not evidence of hardware-backed key storage or a vetted cryptographic design.
- The inspected source does not implement AES-GCM, ECDH, ECDSA, Android Keystore binding, or authenticated integrity verification.

### 7.2 DataVein / ROM JNI

**SOURCE-DERIVED:** `genesis/oracledrive/datavein/src/main/cpp/oracle_drive_jni.cpp` (blob `e159cfe4ea007a85fabc0b9b793877347eed1395`) logs successful native initialization without initializing a visible subsystem; boot-image analysis returns fixed placeholder JSON; extraction and custom-ROM creation log success and return JNI_TRUE without performing the named operation.

**CONCLUSION:** This source lineage corroborates Pass 06's placeholder classification across a second repository snapshot. Build logs or compiled object artifacts are not proof that the algorithms are secure or the named operations are implemented. No native build was run.

Sources:
- [secure_comm_jni.cpp](https://github.com/AuraFrameFx/ReGenesis--multi-architectural-70-LDO-/blob/Matrix/kai/sentinelsfortress/security/src/main/cpp/secure_comm_jni.cpp)
- [crypto_engine.cpp](https://github.com/AuraFrameFx/ReGenesis--multi-architectural-70-LDO-/blob/Matrix/kai/sentinelsfortress/security/src/main/cpp/crypto_engine.cpp)
- [oracle_drive_jni.cpp](https://github.com/AuraFrameFx/ReGenesis--multi-architectural-70-LDO-/blob/Matrix/genesis/oracledrive/datavein/src/main/cpp/oracle_drive_jni.cpp)

## 8. Search-only leads not yet established

- `SentinelKernelDaemon.go`, `cilium/ebpf`, `sys_enter_execve`, kernel ringbuf, and UDS forwarding were not located by targeted searches in the ReGenesis ref. **UNKNOWN**, not evidence of absence across all repositories.
- `RemotePreferences`, `PrefsConstants`, and `RootManager` candidates were not resolved by the targeted GenKaiXposed searches. Continue against the full tree and other repos.
- The desktop `srv/` bridge from GenesisOs was not inspected; repository identity remains ambiguous from the broad name search.
- `mcp_bridge/setup_windows.bat` and its MCP server were not yet traced to an actual Python backend endpoint or authenticated transport.
- `VertexSyncService` exists and is declared `exported=false` in the inspected ReGenesis manifest, but its `onBind()` returns null. It starts an injected `VertexSyncManager` in a coroutine. This is a started background service, not a Binder interface. The manager's actual sync destination, auth, persistence, and cross-device semantics remain unverified.
- Full `AppDatabase`, Room DAO, WorkManager scheduling, integrity-violation receiver, Xposed entrypoint, FileProvider, and root-command caller graph remain open.

## 9. Functional overlap candidates (not merged)

| Responsibility | Recovered source candidates | Current evidence distinction |
|---|---|---|
| Python process ownership | Private bridge manager; core manager; GenesisBackendService | Two managers with different configuration and lifecycle; ownership conflict |
| Request transport | JSON-lines stdin/stdout; OkHttp REST; Canvas WebSocket; Binder/AIDL | Separate transports and contracts; no shared routed bus established |
| Model selection | Python Gemini/Claude routing; Kotlin Vertex REST client; earlier stub clients | Different provider adapters and fallback behavior |
| Identity/memory | App-level graph anchor; core-module JSON diagnostic memory; Pass 06 Nexus/L1/Default managers | Same/similar labels, different persistence and semantics |
| IPC/system service | AIDL declaration; handwritten Binder; ServiceConnection; service manifest | Contract and component mismatch; no verified end-to-end binding |
| Security telemetry | Integrity monitor; proposed Go/eBPF daemon; DataStream module specs | No verified Go-to-UDS-to-Kotlin route |
| Crypto/integrity | secure-comm JNI and CryptoEngine | XOR demo and unconditional integrity result; not cryptographic protection |
| ROM/native operations | ROM manager/JNI | Optimistic returns and placeholder outputs; no operation proof |

## 10. Highest-value recovery sequence after this pass

1. Resolve every `PythonProcessManager` class and call site; identify which process owner is started, from which lifecycle, with which script path and asset set.
2. Trace the Python connector's response serialization against Kotlin's `GenesisResponse` schema, including concurrent requests, heartbeat, error output, and fallback status.
3. Reconcile AIDL package, generated interface, handwritten interface, descriptor, Binder implementation, manifest service class, connector component, exported state, and permission/caller checks as one contract.
4. Trace all command-execution call sites statically; classify read-only detection versus mutating commands. Do not execute.
5. Resolve both NexusMemoryCore implementations and every identity-anchor read/write/restore path. Keep identity graph, diagnostic learning store, runtime memory, and Room storage distinct until behavior is proven equivalent.
6. Trace VertexSyncManager, VertexAIConfig, API-key origin, token refresh, endpoint, and reflection/memory persistence.
7. Inspect Xposed/RemotePreferences/FileProvider, eBPF/Go, desktop `srv/`, MCP, and all native JNI declarations against Kotlin callers and CMake/Gradle packaging.
8. Only after source recovery, construct the cross-transport dependency graph and propose a streamlined routing boundary. Do not merge code or collapse responsibilities during recovery.

## 11. Pass 07 conclusion

The additional lineages contain real transport and lifecycle code, but they also expose duplicated process ownership, false-positive readiness, mismatched Binder contracts, unsafe command dispatch, split identity-memory implementations, and placeholder native security/ROM operations.

The recovery direction remains function-first:
- preserve the distinct source implementations;
- distinguish implemented I/O from declared interfaces and optimistic return values;
- preserve each lineage and exact source ref;
- do not infer authority, security, persistence, or runtime success from names, comments, build artifacts, or “success” booleans;
- defer coagulation and routing redesign until the remaining connector paths have been recovered and reconciled.

**No application source was modified. No builds, tests, device operations, service bindings, root commands, native operations, or network requests against the recovered app backends were executed.**

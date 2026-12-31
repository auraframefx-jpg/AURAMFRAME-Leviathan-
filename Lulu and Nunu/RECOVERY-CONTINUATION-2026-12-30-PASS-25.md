# Leviathan Branch Recovery — Pass 25: Windows Host and Desktop Runtime Boundary

**Date:** 2026-12-30  
**Repository:** auraframefx-jpg/AURAMFRAME-Leviathan-  
**Current main:** f6ce6994ec0b227c9374c39fd1ba2275ad8e1bf2  
**Disposition:** HOST / BUILD BOUNDARY REVIEW · UI OUT OF SCOPE · HOLD / UNSEALED  
**Authority effect:** NONE · **Source edits:** NONE · **Build/test execution:** NONE

## 1. Current platform graph

Current main root settings (blob 3d6f4d5b18b811588c7a9470e818507b4d8eac3e) includes:
- kernel-core;
- language-core;
- shared-core;
- desktop-bridge;
- tools/mt-reg-validator.

It excludes windows-host and homunculus-boundary. The windows-host source/build directory exists in the tree but is not part of the root Gradle project graph.

Current main recursive tree contains:
- desktop-bridge: one OS descriptor adapter, one HTTP server, one ingress dispatcher, one HTTP bridge test;
- windows-host: one Swing Main.kt and one adapter test;
- shared-core: RuntimeDescriptor.kt and its common test only.

No native Windows runtime implementation is present in these paths.

## 2. WindowsRuntimeAdapter is descriptive metadata, not a runtime adapter

Source:
- desktop-bridge/src/main/kotlin/dev/aurakai/desktop/WindowsRuntimeAdapter.kt
- Blob: 6f2f94d96b25a9733af978a49ae6d3af4d8019f4

The class reads System.getProperty("os.name"), maps the value to WINDOWS / MACOS / LINUX / UNKNOWN, and returns RuntimeDescriptor(productName, version, hostPlatform).

It does not:
- discover host capabilities;
- open IPC channels;
- create a server or client;
- validate admission tokens;
- invoke host actions;
- persist runtime/task state;
- expose a platform capability manifest.

Despite its name, it performs cross-platform OS classification. Treat it as a descriptive adapter, not a completed Windows host runtime.

Shared contract:
- shared-core/src/commonMain/kotlin/dev/aurakai/shared/RuntimeDescriptor.kt
- Blob: b772128f44640883cb0488b4018bf5f09d406b5d

RuntimeDescriptor validates nonblank product name/version and provides displayLabel(). Its source explicitly states that it does not grant permissions, establish evidence or authorize host actions. This is a small, clean platform-neutral metadata contract.

The current shared-core source tree contains only this RuntimeDescriptor model. The continuity/identity branch adds a separate domain layer; it is not present on current main.

## 3. Windows host is a Swing presentation shell

Source:
- windows-host/src/main/kotlin/dev/aurakai/windows/Main.kt
- Blob: 939944aa46f3170db255e4885835950e07cfce6b

Main.kt creates a Swing window, displays the descriptor label, and refreshes the host status by calling WindowsRuntimeAdapter.describeHost(). It does not instantiate DesktopHttpServerBridge, create a KernelIngressChannel, configure a receipt validator/store, or invoke a host execution adapter.

UI remains excluded from current kernel consolidation, but the source is preserved as host/presentation lineage.

Test:
- windows-host/src/test/kotlin/dev/aurakai/windows/WindowsHostAdapterTest.kt
- Blob: bbc91a5af31f92d357d28cfc7056d5ea20495196

The test checks descriptive product/version and that the host platform is one of the enum values. It does not test a Windows-specific capability, IPC transport, admission token, or side effect.

## 4. Windows module build gap

Current main:
- windows-host/build.gradle.kts blob 8d06490540419359deef6d5631014aaa0736575d

It depends on desktop-bridge and Kotlin test only. Its test imports dev.aurakai.shared.HostPlatform directly, but the module does not declare a direct shared-core dependency. Because desktop-bridge declares shared-core as an implementation dependency, it does not establish a public transitive API contract for windows-host's direct test import.

Candidate branch variants:
- build/activate-windows-host, head c03debfcd5cecce6265c4a0c0233c3e0112d30a2, 4 ahead / 75 behind main; adds shared-core to windows-host dependencies and registers windows-host in settings.
- fix/register-existing-windows-host-project-2026-12-18, head d2976855ac36ed3d174042ece209dc90814ef4d3, 11 ahead / 465 behind; adds shared-core and explicit JVM toolchain 21, registers windows-host and hunters-contracts, and includes the HUNTERS workflow.
- feat/windows-kmp-dual-build-foundation, head 7c82b131afeac7c0ae42c64135ace5f2b08e9e1b, 4 ahead / 740 behind; its compare delta is only a kernel-core validation workflow.

The module-registration branches are build candidates, not a complete host runtime. The two Windows branches differ in HUNTERS module/workflow inclusion; see Passes 14 and 15. Do not adopt their settings/workflow files wholesale.

The "dual build foundation" branch adds CI configuration but does not add a Windows native target. Current windows-host is Kotlin/JVM; shared-core targets JVM and iOS. This is not evidence of a native Windows KMP runtime.

## 5. Desktop HTTP server exists but has no production startup wiring

Current main:
- desktop-bridge/src/main/kotlin/dev/aurakai/desktop/bridge/DesktopHttpServerBridge.kt
- Blob: 80a3a6b87c080ceadd0b446945178d9650db2947
- desktop-bridge/src/main/kotlin/dev/aurakai/desktop/bridge/KernelIngressDispatcher.kt
- Blob: df056846de38dab8d755a1fadc2aa6810676f158

The server binds loopback 127.0.0.1:8990 and exposes POST /kernel/evaluate. It delegates to KernelIngressChannel. It does not expose the documented PROPOSE_ACTION / ADMISSION_DECISION protocol or a host side-effect route.

GitHub code search for DesktopHttpServerBridge( found the class declaration and its test construction only. No production caller/startup wiring was found in the bounded search. Windows Main.kt does not start the server.

The Python desktop client remains a serializer/parser only and does not send HTTP or stdio; see Pass 20. The server and client are therefore not a working IPC pair.

## 6. Receipt validation and persistence are not production-wired

The active desktop-bridge build:
- desktop-bridge/build.gradle.kts blob 814c872c48374aa30a5f89be9eb4fde89f18b0a8
- depends on kernel-core and shared-core;
- is a Kotlin/JVM adapter and includes serialization JSON;
- targets JVM 21 bytecode.

The only DesktopHttpServerBridge test:
- desktop-bridge/src/test/kotlin/dev/aurakai/desktop/bridge/DesktopHttpServerBridgeTest.kt
- Blob: ccc79f008630280169919e9a899e8c8d65c24e2f

constructs a TestReceiptValidator that returns true for L4/L5 and a TestL4Store whose save is a no-op and get always returns null. It proves that the HTTP route can accept a payload and serialize a response in a test harness. It does not prove production receipt verification or durable storage.

Bounded source search found ReceiptValidator and L4Store interfaces and test fakes, but no production implementation class. This is consistent with prior Pass 11 findings.

## 7. Conflicting documentation claims reconciled

Two current-main documents make different claims:
- docs/CONTINUED_WORK_AND_CHECKPOINTS.md describes the desktop HTTP bridge as complete and verified, with a successful test.
- docs/DESKTOP_FOUNDATION_RECOMMENDATION.md contains older statements that H-006 and H-007 never reach the admission gate.

Current main HostileHarnessTest.kt blob 70f7c87dcf547036bce6abf71e59f6be1e0e7167 shows H-006 and H-007 now do call ExecutionAdmissionGate.evaluateAdmission after verification. Therefore the old recommendation's statement that these vectors only perform local assertions is stale for the current test blob.

However, the bridge's only HTTP test still uses fake receipt validation and a no-op store, and no production server startup caller was found. Thus:
- H-006/H-007 hostile harness coverage is present in current main source/tests;
- production HTTP host integration and receipt persistence are not established;
- the historical “complete and verified” statement must be scoped to the test route/harness, not expanded to a production runtime claim.

## 8. Current host boundary map

| Layer | Current artifact | Evidence status |
|---|---|---|
| Platform-neutral host descriptor | RuntimeDescriptor | IMPLEMENTED in shared-core |
| OS detection adapter | WindowsRuntimeAdapter | IMPLEMENTED as descriptive adapter |
| Desktop HTTP ingress | DesktopHttpServerBridge | IMPLEMENTED transport class; no production startup wiring |
| Ingress evaluation | KernelIngressDispatcher / CognitiveKernel | IMPLEMENTED code path; current parser lenient/defaulting |
| Python desktop protocol | desktop_kernel_client.py | Serializer/parser only; no transport |
| Windows presentation | windows-host Main.kt | Swing UI shell; excluded from kernel scope |
| Production receipt validator | No implementation found | UNKNOWN / MISSING |
| Durable L4 store | No implementation found | UNKNOWN / MISSING |
| Host side-effect executor | No production consumer found | UNKNOWN / MISSING |
| Windows native KMP runtime | No source target found | NOT ESTABLISHED |

## 9. Next work

1. Keep WindowsRuntimeAdapter as descriptive host metadata; do not treat it as execution infrastructure.
2. Reconcile windows-host dependency on shared-core and toolchain before enabling the module.
3. Preserve UI exclusion; trace host capabilities through a separate adapter contract.
4. Define a real desktop IPC protocol that matches server routes, client schemas and kernel admission tokens.
5. Do not claim production server readiness until startup lifecycle, production receipt validator, durable store, authentication, token validation/consumption and host outcome receipts are wired.
6. Keep HUNTERS, Homunculus, Windows host and UI module inclusion as separate build decisions.

## 10. Evidence limits

Static GitHub tree, source, test and code-search inspection only. No build/test, network connection, server startup, UI launch, device operation or host side effect was performed. No source or branch was modified. Documentation-only checkpoint. HOLD / UNSEALED; authority effect NONE.

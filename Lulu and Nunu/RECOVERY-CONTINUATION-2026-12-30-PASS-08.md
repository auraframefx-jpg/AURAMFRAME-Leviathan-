# Recovery Continuation — Pass 08
## Legacy DI, network, capability-policy, memory, and secure-storage trace

**Date:** 2026-12-30  
**Destination repository:** `auraframefx-jpg/AURAMFRAME-Leviathan-`  
**Destination branch:** `main`  
**Destination base observed before this checkpoint:** `f621b2108f658f03816bf21e0888f99b4900c737`  
**Legacy source repository:** `AuraFrameFxDev/A.u.r.a.K.a.i_ReGensis`  
**Legacy branch inspected:** `LDO-A.U.R.A.K.A.I.-001`  
**Legacy branch tip previously observed:** `793c6bd967318454d4ec27372397427cf6d0c85a`

**Status:** SOURCE-DERIVED observations; static inspection only. No source code was changed. No build, test, or runtime execution was performed. This checkpoint is a recovery record, not an integration decision.

---

## 1. Scope and evidence rules

This pass follows the expanded retrieval instruction: collect architecture, language, regenerative, kernel, and technical system material across organism variations and branches, without filtering by original names, maturity, buildability, or historical folder. This checkpoint records the Copilot handoff as user-supplied evidence where applicable and separates it from files independently fetched and inspected during this pass.

The legacy repository's reported 2,090-file / 419.6 MB index and first-pass categories remain **Copilot-reported**. The recursive tree count was independently corroborated in an earlier pass; the full per-file exports have not yet been uploaded for independent review.

Rules retained:
- Preserve exact source paths, branch/ref, blob SHA, and implementation state.
- Similarity is not equivalence; a declaration is not proof of runtime use.
- A policy object is not proof that all call paths enforce it.
- Platform adapters remain evidence and are not automatically kernel candidates.
- Do not infer successful compilation, runtime behavior, or test coverage from source presence.
- No automatic merge or rename.

## 2. Network and transport composition

### 2.1 Retrofit / OkHttp graph

**Source:** `app/src/main/java/dev/aurakai/auraframefx/di/NetworkModule.kt`  
**Blob:** `2a11a8e0e437b9aee014f7d4e512ca56a9d9397b`

The module installs into `SingletonComponent` and provides:
- `@BaseUrl String`: fixed API base URL.
- Unqualified `HttpLoggingInterceptor`: BODY in debug, NONE otherwise.
- Unqualified `OkHttpClient`: logging interceptor, connect/read timeouts.
- `@Named("BasicOkHttpClient") OkHttpClient`: logging plus connect/read/write timeouts.
- `@AuraNetwork OkHttpClient`: auth interceptor plus logging and timeouts.
- Unqualified `Retrofit`: uses `@AuraNetwork` client, Moshi and Gson converters plus Scalars.
- `@Named("AuthRetrofit") Retrofit`: uses Basic client and same converter family.
- API clients created from Retrofit: AuthApi, UserApi, AIAgentApi, ThemeApi.
- `AuraApiService`: manually constructed with Android Context, AuthInterceptor, dispatchers, and base URL.
- `WebSearchClient`: provider delegates to `DefaultWebSearchClient`.
- `@CollabCanvasUrl String`: fixed `ws://localhost:8080`; receives `ClaudeEnvConfig` but does not use it.

**Assessment:** SOURCE-DERIVED transport composition. The module contains distinct authenticated/basic client paths and at least one manually constructed service. The Retrofit converter chain is layered (Scalars, Moshi, Gson); actual converter selection depends on request/response types and was not tested. The fixed WebSocket URL is cleartext and environment-specific; no runtime endpoint reachability is established.

### 2.2 Ktor graph

**Source:** `app/src/main/java/dev/aurakai/auraframefx/di/KtorModule.kt`  
**Blob:** `456063bbd0f51b7865e79f715a7a9cd256f3f2eb`

Provides singleton `KtorClient` and exposes its `HttpClient`. This is a separate transport stack from the Retrofit/OkHttp graph. Its callers and configuration need a dedicated trace before deciding whether these stacks are complementary, redundant, or independently required.

### 2.3 Support network graph

**Source:** `app/src/main/java/dev/aurakai/auraframefx/di/SupportModule.kt`  
**Blob:** `469a03f5be46d9a39536b27af163e36fc3f489f2`

Provides:
- Unqualified Gson via GsonBuilder.
- `@SupportNetwork OkHttpClient`, dynamically probing manifest metadata, resources, BuildConfig, environment, and system properties for a Vertex key; adds Authorization and Accept headers.
- `@SupportRetrofit Retrofit`, endpoint from environment with emulator fallback.
- SupportApi, SupportDatabase (Room), DataStoreManager, DownloadManager, SupportRepository.

**Assessment:** Separate support-specific data/network path. It is not equivalent to the primary Retrofit graph merely because both use Retrofit and OkHttp. Key discovery precedence, missing-key behavior, endpoint configuration, and repository consumers need tracing. No secrets or credential values are reproduced in this report.

### 2.4 CollabCanvas DI collision candidate

**Sources:**
- `aura/reactivedesign/collabcanvas/src/main/kotlin/collabcanvas/di/CollabCanvasModule.kt` — blob `52169beb654ae3921c4b6406c2012e5822737999`
- `aura/reactivedesign/collabcanvas/build.gradle.kts` — blob `e57efe3e270636835c6a12dd4209599889751420`
- `aura/build.gradle.kts` — blob `1a90c210db1bc4b3dc3c8d38f19246d4b5b9b1b2`
- `settings.gradle.kts` — blob `68809faed5e1e32a8c6ad86d6f1f21bfc4b1147c`
- `app/build.gradle.kts` — blob `028a8411fb78141f0369038c9d17334d281b2cbd`

CollabCanvasModule provides:
- `@Named("BasicOkHttpClient") OkHttpClient`
- unqualified `Gson`
- `@CollabCanvasUrl String` with emulator endpoint `ws://10.0.2.2:8080/canvas`

Potential duplicate bindings if both modules enter the same Hilt component:
- `BasicOkHttpClient`: NetworkModule vs CollabCanvasModule.
- Unqualified `Gson`: SupportModule vs CollabCanvasModule.
- `@CollabCanvasUrl String`: NetworkModule vs CollabCanvasModule.

**Important qualification:** settings.gradle includes the CollabCanvas project conditionally, but the inspected `aura/build.gradle.kts` depends on `:core-module` and Compose/utilities, not `:aura:reactivedesign:collabcanvas`; the inspected app dependency list includes `:aura` but not the CollabCanvas project. Therefore the duplicate binding is a **conditional collision candidate**, not a confirmed collision in the app's assembled Hilt graph. Confirm actual project inclusion and compile classpaths before treating it as a build defect.

## 3. Model-provider architecture

### 3.1 Qualified Ollama models

**Source:** `app/src/main/java/dev/aurakai/auraframefx/di/ConsciousnessModule.kt`  
**Blob:** `c100c2d770e4a507f585de57bc594d0c9086a672`

The file declares qualifiers `@AuraModel`, `@KaiModel`, `@GenesisModel`, and `@AnchorModel`. Four singleton `OllamaChatModel` providers all call the same builder with model name `llama3.2:3b`, but use different temperatures:
- Aura: 0.85
- Kai: 0.2
- Genesis: 0.2
- Anchor: 0.1

A separate abstract module binds `SpiritualChainImpl` to `SpiritualChain`.

**Assessment:** Four qualified model instances/configurations, not four distinct model families. The qualifiers encode different intended roles/configurations, while the model identifier is shared. The module comments describe additional automatically injected classes; those claims require constructor and consumer tracing.

### 3.2 OpenRouter model providers

**Source:** `core-module/src/main/kotlin/dev/aurakai/auraframefx/core/intelligence/OpenRouterModule.kt`  
**Blob:** `d9c263d30c5406a8351a2c8cc857df63b837676b`

Provides four qualified `ChatModel` instances through `OpenAiChatModel`, each using the OpenRouter base URL and a configured model identifier:
- `@OpenRouterModel`
- `@FusionModel`
- `@DiffusionModel`
- `@AdvisorModel`

The API key comes from the core-module BuildConfig. This is a distinct provider family from the Ollama providers. Model availability, credential validity, provider consumers, and runtime success are UNKNOWN pending tests and configuration review.

## 4. Memory implementation and binding

### 4.1 In-process MemoryManager

**Source:** `core-module/src/main/kotlin/dev/aurakai/auraframefx/core/ai/DefaultMemoryManager.kt`  
**Blob:** `a55cebd4bf111915c0425548029e2b3d2975090b`

`DefaultMemoryManager` is `@Singleton` and constructor-injected. It stores `MemoryEntry` values in a process-local `ConcurrentHashMap`, exposes statistics through `StateFlow`, creates interaction/insight keys from wall-clock milliseconds, and searches by simple lowercase word matching / substring scoring, returning up to ten entries.

**Assessment:** SOURCE-DERIVED, in-memory transient store. No disk persistence, embedding index, cross-process continuity, encryption, durable provenance, or conflict resolution appears in this implementation. Timestamp-based keys may collide when same-category writes occur within the same millisecond. Search is lexical heuristic retrieval, not vector retrieval.

### 4.2 Interface binding

**Source:** `domains/src/main/java/dev/aurakai/auraframefx/domains/cascade/MemoryModule.kt`  
**Blob:** `6e3f85404e3d6433ee066a3ca1ec158c5bd14b50`

Binds `DefaultMemoryManager` to `MemoryManager` in `SingletonComponent`. This is the concrete DI link for the above transient implementation. Consumers still need a complete call-site trace.

**Transfer assessment:** Preserve the contract and behavior as a distinct transient-memory mechanism for comparison. Do not treat it as equivalent to NexusMemory, Room-backed storage, encrypted files, or the destination's persistence systems.

## 5. Capability policy and enforcement

### 5.1 Policy data model

**Source:** `domains/src/main/java/dev/aurakai/auraframefx/domains/kai/security/CapabilityPolicy.kt`  
**Blob:** `9626b8485880818f61a9074a04d7e576f7b1ddec`

The data class models:
- HTTP host allowlist.
- Firebase scope set.
- Maximum document size.
- Allowed collection paths.
- Allowed storage paths.

It defines role-specific presets (Aura, Kai, Genesis, Cascade, Claude), scope constants, and methods to require a scope and validate collection/storage paths.

**Assessment:** Reusable policy representation, but its presets and enforcement semantics must be preserved as data, not mistaken for independently authenticated identity or permission grants. The Genesis preset uses wildcard collection/storage permissions. The HTTP allowlist is present in the model; this inspected AgentFirebase class does not visibly enforce it.

### 5.2 Firebase enforcement surface

**Source:** `domains/src/main/java/dev/aurakai/auraframefx/domains/genesis/core/AgentFirebase.kt`  
**Blob:** `18b7a74c44b4ba1528c88b81e6e7a6dd0ae87b86`

The class is `@Singleton` and constructor-injects `CapabilityPolicy` and `FirebaseApp`. It wraps Firestore, Firebase Storage, Remote Config, and Firebase Auth. Generic document/collection/document-reference and storage methods visibly call scope and path validators. However, several higher-level methods visibly check a scope and then access hard-coded collections without calling the corresponding collection-path validator:
- `syncAgentState`
- `anchorSpiritualChain`
- `getSharedContext`
- `recordCloudEvent`

Document-size validation is applied in the generic get/save document methods, not visibly in all higher-level writes. The `path` local values in some methods are logged/declared while the actual Firestore collection path differs.

**Assessment:** The policy mechanism exists and is used on some paths, but enforcement coverage is incomplete in the inspected class. Do not claim the policy globally gates every Firebase operation. This is a high-priority audit and test lead.

### 5.3 CapabilityPolicy DI gap candidate

The inspected `CapabilityPolicy` is a data class without an `@Inject` constructor. `AgentFirebase` injects an unqualified `CapabilityPolicy`. Repository code search for `provideCapabilityPolicy` returned no matches, and search for `CapabilityPolicy(` surfaced only the class and its companion presets.

**Status:** UNRESOLVED DI GAP CANDIDATE, not a proven compile failure. Search index coverage is not exhaustive; inspect all branches and all provider modules before concluding no binding exists. If no provider is found, the unqualified dependency has no evident construction rule and its intended role preset is ambiguous.

## 6. Secure file storage

### 6.1 Contract

**Source:** `domains/src/main/java/dev/aurakai/auraframefx/domains/genesis/oracledrive/service/SecureFileService.kt`  
**Blob:** `94a5956f9f011e2f596b87f9229afb889950e60a`

Defines suspend save/read/delete/list operations with Flow results for save/read. This is a platform-neutral interface shape, although the current implementation is Android-bound.

### 6.2 Implementation

**Source:** `app/src/main/java/dev/aurakai/auraframefx/oracle/drive/service/GenesisSecureFileService.kt`  
**Blob:** `34f561504d676ae07774d904c5c7eb0a7512a5b5`

Concrete `@Singleton @Inject` class implements the contract using Android app filesDir, `EncryptionManager`, and `SecureStorage`. It encrypts bytes before writing `.gen` files, stores metadata separately, decrypts on read, removes metadata after delete, and filters listed files by extension.

Observed review concerns:
- Directory and filename components are concatenated into filesystem paths without visible canonical-path containment checks. Review traversal/escape behavior before treating this as secure storage.
- Metadata IDs use `String.hashCode()`, which is collision-prone.
- `listFiles` converts exceptions into an empty list, making storage errors indistinguishable from an empty directory.
- Metadata persistence is separate from encrypted file bytes; crash consistency and orphan cleanup are unresolved.
- The interface is declared in `domains`, while the implementation is in `app`; no interface-to-implementation `@Binds` was found in this focused search. Concrete injection may work, but interface injection requires an explicit binding or other construction path.
- The test file exists and constructs the concrete implementation directly; test-file presence is not a test result.

**Transfer assessment:** Preserve the interface contract as a candidate. The current implementation is an Android adapter and requires security review and adaptation before any transfer.

## 7. Encrypted preferences

**Source:** `domains/src/main/java/dev/aurakai/auraframefx/domains/kai/security/SecurePreferences.kt`  
**Blob:** `254b67d5f18d1e84c16e2a4c4d645b2f1bb90446`

A constructor-injected Android service uses AndroidX EncryptedSharedPreferences and a MasterKey with AES-256-GCM value encryption and AES-256-SIV key encryption. It stores OAuth/API tokens and several feature/state toggles, plus a serialized SpiritualChain delta and hardware path.

**Assessment:** Platform-specific encrypted preference adapter. Preserve its data responsibilities and exact key names as evidence. Do not transplant Android Context, MasterKey, or SharedPreferences into a platform-independent kernel. Key lifecycle, migration, backup, deletion, and failure behavior need further review.

## 8. Gradle/module boundary evidence

- `settings.gradle.kts` conditionally includes nested modules when their directories exist; it includes CollabCanvas as a project.
- `app/build.gradle.kts` depends on `:aura`, `:core-module`, `:domains`, several agents, Kai security modules, and Genesis OracleDrive. It does not list `:aura:reactivedesign:collabcanvas` in the inspected dependency block.
- `aura/build.gradle.kts` depends on `:core-module`, Compose, and utilities; it does not list CollabCanvas.
- `aura:reactivedesign:collabcanvas` has its own Hilt-enabled Android library build, but its inclusion in the app's compile/Hilt aggregation graph is not established by settings inclusion alone.

**Assessment:** Project inclusion and runtime/compile dependency are separate facts. The DI collision candidate must be resolved from actual dependency graph membership, not module directory existence.

## 9. Recovery classifications

| Mechanism | Evidence status | Relationship / next action |
|---|---|---|
| Retrofit/OkHttp provider graph | SOURCE-DERIVED | Multiple distinct qualified transport paths; trace consumers and compare destination adapters |
| Ktor client graph | SOURCE-DERIVED | Separate transport stack; trace callers and lifecycle |
| Support API/Room/DataStore graph | SOURCE-DERIVED | Specialized support persistence/network stack; preserve separately pending call graph |
| Ollama qualified models | SOURCE-DERIVED | Four role configurations share one model ID; not four distinct models |
| OpenRouter model providers | SOURCE-DERIVED | Separate provider family; validate model/credential/config usage |
| DefaultMemoryManager | SOURCE-DERIVED | Transient in-process lexical store; not durable memory equivalent |
| CapabilityPolicy | SOURCE-DERIVED | Reusable policy model; enforcement coverage incomplete in AgentFirebase |
| CapabilityPolicy DI construction | UNKNOWN / unresolved | No provider surfaced in focused search; exhaustive branch scan required |
| SecureFileService contract | SOURCE-DERIVED | Candidate portable contract; implementation is Android-specific |
| GenesisSecureFileService | SOURCE-DERIVED | Android encrypted-file adapter; path containment and metadata concerns |
| SecurePreferences | SOURCE-DERIVED | Android encrypted preference adapter |
| CollabCanvas duplicate bindings | CONDITIONAL / unresolved | Collision only if its module enters same Hilt component graph |

## 10. Destination reconciliation

No destination code was changed by this pass. These findings should be compared against the existing destination boundaries:
- kernel contracts and admission/authority boundaries;
- transport/host adapters outside the portable kernel;
- evidence and policy enforcement paths;
- memory contracts versus durable storage adapters;
- lifecycle, process, and request correlation.

Potentially reusable behavior:
1. Qualified transport configuration patterns, after collapsing accidental duplicate provider definitions only when call graphs prove equivalence.
2. Explicit capability-policy data shape and per-operation scope/path/size checks, with enforcement coverage made testable.
3. Separation of transient in-memory memory from durable persistence.
4. Secure-file interface contract separated from Android implementation.
5. Distinct model-provider adapters with explicit configuration identity.

Do **not** transfer:
- Android Context, Hilt, Room, DataStore, EncryptedSharedPreferences, Firebase SDK, Retrofit, Ktor, or Android file APIs into a platform-neutral kernel.
- Hard-coded endpoints, API credentials, or model availability assumptions as authority-bearing configuration.
- Unverified claims from comments/docstrings as proof of behavior.

## 11. Next investigation queue

1. Enumerate every Hilt module, qualifier, scope, provider, constructor injection, entry point, and consumer across all ReGenesis branches, not only the inspected default branch.
2. Trace all `CapabilityPolicy` presets to construction and consumers; inspect all `AgentFirebase` operations and add no code, only record every enforcement path and bypass candidate.
3. Trace `SecureFileService`, `GenesisSecureFileService`, `SecureStorage`, and `EncryptionManager` implementations, callers, and tests.
4. Resolve the conditional CollabCanvas DI collision by tracing actual project dependencies and Hilt aggregation.
5. Trace all Retrofit/Ktor/WebSocket/OkHttp clients to callers, auth, TLS, timeouts, retries, cancellation, correlation, and failure propagation.
6. Compare these mechanisms against destination code and recovery branches, retaining separate conceptual, architectural, and implementation lineages.
7. Continue full technical recovery across all branches and all organism variations, including archived/scrapped source, language systems, specialized state mechanics, native integrations, tests, and build tooling.

---

**Checkpoint boundary:** documentation-only recovery update. No source implementation changed, no branch merge performed, no tests/builds run, and no runtime behavior claimed.

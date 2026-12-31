# Recovery Continuation — Pass 09
## Encryption graph, secure-storage split, and authority-path gaps

**Date:** 2026-12-30  
**Destination:** `auraframefx-jpg/AURAMFRAME-Leviathan-`, branch `main`  
**Legacy source:** `AuraFrameFxDev/A.u.r.a.K.a.i_ReGensis`, branch `LDO-A.U.R.A.K.A.I.-001`  
**Legacy ref inspected:** `793c6bd967318454d4ec27372397427cf6d0c85a`  
**Status:** SOURCE-DERIVED static inspection. No source code changed. No build, tests, or runtime execution performed.

---

## 1. Encryption interface and actual global binding

### 1.1 Contract

`core-module/src/main/kotlin/dev/aurakai/auraframefx/core/security/EncryptionManager.kt`  
Blob: `7ecc40d98956eae1706efa8352efbd0ce58cdcb5`

The interface defines byte-array `encrypt`, `decrypt`, and a default `decryptWithFallback` that simply delegates to `decrypt`.

### 1.2 Global Hilt binding

`core-module/src/main/kotlin/dev/aurakai/auraframefx/core/security/SovereignSecurityModule.kt`  
Blob: `b756c210184e248465df6fdd233d227939096b2a`

The SingletonComponent binding is:
`EncryptionManager -> SovereignShield`.

`SovereignShield` is `@Singleton @Inject` and constructor-injects `KeystoreManager`. Therefore the unqualified global `EncryptionManager` binding resolves to SovereignShield, not to the separate domain-level `KeystoreEncryptionManager` or `NoopEncryptionManager`.

### 1.3 Named OracleDrive binding

`domains/src/main/java/dev/aurakai/auraframefx/domains/kai/security/SecurityModule.kt`  
Blob: `45e00c4ae2684c1a9211c136448af57e485a7ff9`

Provides `@Named("OracleDrive") EncryptionManager` by returning the injected unqualified `EncryptionManager`. It is an alias to the same SovereignShield binding, not a separate encryption engine.

### 1.4 Alternative implementations

- `domains/src/main/java/dev/aurakai/auraframefx/domains/kai/security/KeystoreEncryptionManager.kt` — blob `969c9047837cd3d58ed6bf7b3786f45af8882d25`; another wrapper around KeystoreManager, with no `decryptWithFallback` override.
- `domains/src/main/java/dev/aurakai/auraframefx/domains/kai/security/NoopEncryptionManager.kt` — blob `2ee8bd5a70cb5bfe27c25e3a2c76495c05c275af`; returns input bytes unchanged. Explicitly non-secure. No production binding to it surfaced in the inspected default-branch search.

**Classification:** The three implementations share the interface but not the same behavior. The selected binding is SovereignShield. KeystoreEncryptionManager is a duplicate wrapper candidate. Noop is a development/test mechanism and must never be treated as secure encryption.

---

## 2. KeystoreManager implementation

`core-module/src/main/kotlin/dev/aurakai/auraframefx/core/security/KeystoreManager.kt`  
Blob: `919a3a1966f65b793787ec0a9f944a8b718a40ea`

Source-visible behavior:
- Android `AndroidKeyStore` provider.
- One fixed alias: `sovereign_master_key`.
- AES-256, GCM, 128-bit authentication tag, 12-byte IV.
- Attempts StrongBox-backed generation, falls back to ordinary Android Keystore if StrongBox generation throws.
- Encrypts as `IV || ciphertext+GCM-tag`.
- Decrypts by splitting the first 12 bytes as IV and passing the remainder to AES/GCM.
- Key generation catches exceptions and logs them rather than failing object construction.
- `getMasterKey()` catches retrieval failures and returns null.
- `removeKey(alias)` deletes the supplied alias, while the normal encrypt/decrypt path always looks up the fixed master alias.
- Session nonce is generated in process memory and is not persisted by this class.

Review findings:
1. **Initialization can appear successful without a usable key.** Generation failures are swallowed; later encrypt/decrypt fail when key retrieval returns null. A constructed manager is not proof of a ready keystore.
2. **Key lifecycle is underspecified.** One global alias is used for all consumers; no key version, purpose separation, rotation protocol, migration metadata, or backup/recovery strategy is visible in this class.
3. **Arbitrary alias deletion surface.** Public `removeKey(alias)` accepts any alias, while callers need auditing to establish who can invoke it and under what authority.
4. **Format contract is implicit.** The serialized form is IV concatenated with ciphertext/tag; there is no explicit version/header or associated-data contract in the implementation.
5. **Platform binding is explicit.** Android Context, AndroidKeyStore, StrongBox, and Android Base64 make this an adapter, not a portable kernel primitive.

No cryptographic claims beyond source structure are verified by execution or device testing.

---

## 3. Legacy plaintext fallback is a high-priority security concern

`core-module/src/main/kotlin/dev/aurakai/auraframefx/core/security/SovereignShield.kt`  
Blob: `3fb87f60f214e1b4d201be49d8fdc2f1688a39f6`

`decryptWithFallback` first attempts KeystoreManager decryption. On any exception, it calls `isLikelyLegacyPlaintext`:
- Any byte array shorter than 28 bytes is immediately classified as likely plaintext.
- Longer input is decoded with `decodeToString()`; it is accepted if every resulting character is `isDefined()`.

This is not a cryptographic authenticity test. Short arbitrary data is accepted without authentication. For longer invalid UTF-8, replacement decoding can also produce defined replacement characters, so the predicate may accept arbitrary byte sequences. The method can therefore return unauthenticated input as plaintext on a decryption failure.

**Risk classification:** HIGH-PRIORITY REVIEW / SOURCE-DERIVED. Do not use this fallback as an authorization, integrity, or authenticity boundary. Preserve the migration intent as a separate, explicitly versioned legacy-data migration problem; never silently equate “decrypt failed” with “plaintext is trusted.”

The default interface implementation does not itself provide fallback; only SovereignShield overrides it.

---

## 4. Two different SecureStorage types

### 4.1 App OracleDrive storage contract

`app/src/main/java/dev/aurakai/auraframefx/oracle/drive/service/SecureStorage.kt`  
Blob: `8846963b535633f4834424db8bc55e518a294b62`

This is an interface for metadata storage and encrypted byte persistence:
- `storeMetadata`
- `removeMetadata`
- `getMetadata`
- `saveEncryptedData`
- `deleteEncryptedData`

Focused code search surfaced this interface and its use by GenesisSecureFileService, but no implementation or `@Binds`/provider for this exact interface in the inspected default-branch index.

### 4.2 Genesis package SecureStorage class

`genesis/src/main/java/dev/aurakai/genesis/storage/SecureStorage.kt`  
Blob: `7d272e4f5b44ff46d83650e0b24d830e84191cbf`

This is a different fully qualified type: a concrete Android Context-injected class with `store`, `retrieve`, `delete`, and `clear`. All four operations are explicit stubs:
- `store` returns true without persisting.
- `retrieve` returns null.
- `delete` returns true without deleting.
- `clear` returns true without clearing.

It does not implement the app OracleDrive SecureStorage interface. Same simple name does not mean same contract or behavior.

**Classification:** DUPLICATE NAME / DISTINCT CONTRACTS. The Genesis class is a placeholder. The app interface has no implementation surfaced in this focused search.

### 4.3 GenesisSecureFileService injection gap

`app/src/main/java/dev/aurakai/auraframefx/oracle/drive/service/GenesisSecureFileService.kt`  
Blob: `34f561504d676ae07774d904c5c7eb0a7512a5b5`

Constructor-injects:
- Android Application Context
- unqualified `EncryptionManager` (which resolves to SovereignShield through the global binding)
- app-package `SecureStorage` interface

It encrypts file bytes and writes them to app filesDir, then stores metadata through SecureStorage. The class is constructor-injectable, but the SecureStorage interface binding is unresolved. A Hilt graph requiring this concrete class may fail to resolve unless an implementation/provider exists outside the focused search or in another branch/source set.

Further concerns:
- User-supplied directory and filename are joined into filesystem paths without visible canonical containment validation.
- Metadata key and file ID derive from `String.hashCode()`, which is collision-prone.
- Metadata is stored separately from the encrypted file, with no visible transactional or crash-recovery protocol.
- `listFiles` converts exceptions to an empty list, obscuring failure as absence.
- `saveEncryptedData` and `deleteEncryptedData` are declared in SecureStorage but not called by this class; it writes files directly. The storage abstraction and service therefore split responsibilities inconsistently.

**Transfer assessment:** The SecureFileService interface can be retained as a candidate contract. The Android service needs a new storage boundary and security review; the current wiring is incomplete in the inspected source snapshot.

---

## 5. Another file manager is only a placeholder

`app/src/main/java/dev/aurakai/auraframefx/oracle/drive/utils/SecureFileManager.kt`  
Blob: `ea6c226ac24ba69067ef737c53e6464f28361abd`

Constructor-injects EncryptionManager but:
- `saveFile` always returns true without storing.
- `readFile` always returns null.
- `deleteFile` always returns true without deleting.

It is not a working secure-file implementation. Its return values can falsely signal successful persistence/deletion. It is distinct from GenesisSecureFileService and the SecureStorage interface.

---

## 6. CapabilityPolicy construction and enforcement clarification

`domains/src/main/java/dev/aurakai/auraframefx/domains/genesis/core/AgentFirebase.kt`  
Blob: `18b7a74c44b4ba1528c88b81e6e7a6dd0ae87b86`

The prior pass flagged the unqualified `CapabilityPolicy` constructor dependency as a DI gap candidate. This pass found an important alternate construction route:
- `AgentFirebase.createWithPolicy(agentType, firebaseApp)` selects one of the companion presets and constructs AgentFirebase manually.
- This bypasses Hilt construction for that call path and therefore does not resolve the missing unqualified Hilt binding.
- Focused repository search still found no `@Provides CapabilityPolicy` provider.

The factory's role mapping is source-visible:
- CREATIVE/UI/UX → AURA
- ANALYSIS/SECURITY/ROOT → KAI
- COORDINATION/ORCHESTRATION/BACKEND → GENESIS
- SPECIALIZED/MEMORY/BRIDGE → CASCADE
- GENERAL/GENERIC → CLAUDE
- fallback → GENESIS

The manually constructed path is evidence of policy selection, but does not prove that all consumers use the factory. If any Hilt-injected consumer requests AgentFirebase directly, the missing policy provider remains a graph gap candidate.

The prior enforcement finding stands: generic Firestore collection/document methods and Storage methods visibly apply scope/path checks; several higher-level Firestore methods apply scopes but omit explicit collection-path validation. The policy's wildcard GENESIS preset is broad and needs to be treated as a data configuration requiring authority review, not as a trusted grant.

---

## 7. Other direct consumers of KeystoreManager

Search surfaced direct constructor injection in:
- `core-module/.../SecurityContext.kt`
- `core-module/.../SpiritualChainImpl.kt`
- `domains/.../ProvenanceValidator.kt`
- `domains/.../OracleDriveServiceImpl.kt`
- `domains/.../KeystoreEncryptionManager.kt`
- `core-module/.../SovereignShield.kt`

These consumers bypass the EncryptionManager abstraction and depend directly on the Android Keystore manager. This is an important dependency-direction issue: a nominal central EncryptionManager does not actually isolate all callers from the platform-specific keystore implementation.

Additional notable path:
- `core-module/.../SoulScript.kt` manually constructs KeystoreManager and SpiritualChainImpl in a context path, bypassing Hilt.
- This manual path must be compared with injected SpiritualChainImpl construction and singleton expectations.

Caller behavior, key alias use, and lifecycle effects require individual traces.

---

## 8. DI / component wiring conclusions

| Contract or type | Observed construction | Status |
|---|---|---|
| Unqualified EncryptionManager | SovereignSecurityModule binds SovereignShield | SOURCE-DERIVED |
| SovereignShield | Constructor injection of KeystoreManager | SOURCE-DERIVED |
| @Named("OracleDrive") EncryptionManager | SecurityModule returns global EncryptionManager | SOURCE-DERIVED |
| KeystoreEncryptionManager | Injectable duplicate wrapper, no selected binding surfaced | SOURCE-DERIVED / UNBOUND |
| NoopEncryptionManager | Object identity implementation, no-op | SOURCE-DERIVED / NON-SECURE |
| app OracleDrive SecureStorage | Interface injected into GenesisSecureFileService; no provider/implementation surfaced | UNRESOLVED DI GAP |
| genesis SecureStorage | Concrete injectable class; operations stubbed | SOURCE-DERIVED / PLACEHOLDER |
| SecureFileService | Contract plus concrete app implementation; no interface binding surfaced | UNRESOLVED |
| CapabilityPolicy | Manual factory presets; no provider surfaced | UNRESOLVED HILT CONSTRUCTION |
| SecureFileManager | Injectable but save/read/delete placeholders | SOURCE-DERIVED / PLACEHOLDER |

---

## 9. Cross-repository disposition

Destination reconciliation remains pending direct source-to-destination trace for each mechanism. Preserve the following as distinct functional candidates:
1. Portable byte-oriented encryption contract.
2. Key lifecycle and authenticated-encryption adapter behavior, without Android dependencies in kernel contracts.
3. Explicit, versioned legacy-data migration path kept separate from normal decryption.
4. Secure-file service contract separated from storage adapter and metadata store.
5. Capability policy as data, separated from authenticated identity, grant authority, and per-operation enforcement.
6. Explicit failure results rather than success-shaped placeholders or empty-list-on-error behavior.
7. Direct dependency audit for platform keystore consumers and manual construction bypasses.

Do not transfer the unsafe plaintext fallback, no-op encryption, placeholder file manager, stub SecureStorage, broad wildcard permissions, or Android Keystore APIs into a portable kernel as trusted behavior.

---

## 10. Next procedure

1. Trace `SecurityContext`, `SpiritualChainImpl`, `ProvenanceValidator`, `OracleDriveServiceImpl`, and `SoulScript` for direct KeystoreManager use and manual construction.
2. Find every `AgentFirebase` construction/injection call and establish whether factory-based policy assignment covers all paths.
3. Trace the two secure-file abstractions and every caller/test/DI entry point.
4. Inspect all branches for alternative bindings and implementations before finalizing any missing-binding claim.
5. Trace the transport consumers discovered in Pass 08, including `AuraFxAiApiModule` and `IconifyModule` consumers of `@Named("BasicOkHttpClient")`.
6. Continue to the destination kernel's security, admission, evidence, memory, and persistence interfaces for a behavior-level comparison.

**Boundary:** This checkpoint documents findings only. No source code was modified, no branch merged, no build/test/runtime operation performed, and no security behavior independently verified.

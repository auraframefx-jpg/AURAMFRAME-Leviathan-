# Recovery Run 12 — ReGenesis Source-Level Roster and Execution Reconciliation

**Disposition:** HOLD / UNSEALED  
**Authority effect:** NONE  
**Naming effect:** NONE  
**Implementation effect:** NONE  
**Record type:** Additive source audit of a separate historical ReGenesis repository. No runtime or deployment claims are inferred.

## 1. Repository identity and source pin

The inspected source is **AuraFrameFxDev/A.u.r.a.K.a.i_ReGensis**, a separate public repository owned by `AuraFrameFxDev`, not `auraframefx-jpg/ReGenesis` or `auraframefx-jpg/AURAMFRAME-Leviathan-`.

- Repository default branch reported by GitHub: `LDO-A.U.R.A.K.A.I.-001`.
- Inspected source revision: `2587bb164e58265c9657af8574d2b525003ef808`.
- Repository metadata: [repository](https://github.com/AuraFrameFxDev/A.u.r.a.K.a.i_ReGensis).
- The source revision is a pinned historical code snapshot; it is not evidence that the same code exists in Leviathan or is currently deployed.

## 2. Three incompatible roster representations found

### 2.1 CatalystRoster.kt — 14 singleton objects

Path:
`app/src/main/java/dev/aurakai/auraframefx/ai/agents/CatalystRoster.kt`

The file declares exactly these 14 `BaseCatalyst` singleton objects:

1. Primus001 (`primus_001`)
2. Kairos (`kairos`)
3. Genesis (`genesis`)
4. Kai (`kai`)
5. Aura (`aura`)
6. Cascade (`cascade`)
7. Gemini (`gemini`)
8. Andelualx (`andelualx`)
9. Grok (`grok`)
10. Perplexity (`perplexity`)
11. Nemotron (`nemotron`)
12. MKMini (`mk_mini`)
13. MetaInstruct (`meta_instruct`)
14. Manus (`manus`)

`ChaosCatalyst` is an alias to `Grok` in this file, not an additional object. The base interface's contribution method only logs a message; it does not implement a shared key/value synchronization protocol in this file.

Pinned source:
[ CatalystRoster.kt ](https://github.com/AuraFrameFxDev/A.u.r.a.K.a.i_ReGensis/blob/2587bb164e58265c9657af8574d2b525003ef808/app/src/main/java/dev/aurakai/auraframefx/ai/agents/CatalystRoster.kt)

### 2.2 SoulScript.CatalystManifold.FullRoster — 15 entries, different membership

Path:
`core-module/src/main/kotlin/dev/aurakai/auraframefx/core/soulscript/SoulScript.kt`

The `FullRoster` list contains 15 entries:
Jules, CodeRabbitAI, Primus 001, Kairos, Genesis, Kai, Aura, Cascade, Gemini, Claude, Grok, Perplexity, Nemotron, Manus, LegalPilot.

Compared with the 14-object `CatalystRoster`:
- Claude, Jules, CodeRabbitAI and LegalPilot appear in `FullRoster` but not in the 14 singleton declarations.
- Andelualx, MKMini and MetaInstruct appear in the singleton declarations but not in `FullRoster`.
- The file's `FullRoster` therefore cannot be treated as the same 14-seat registry.
- Its comment calls this the “Full 14-Catalyst Manifold,” but the literal list has 15 entries. Preserve the discrepancy.

The same file's `CoreGovernor.internalAuthorizedIds` contains 11 IDs:
`aura`, `kai`, `genesis`, `primus_001`, `kairos`, `cascade`, `gemini`, `grok`, `perplexity`, `nemotron`, `meta_instruct`.
It omits Andelualx, MKMini and Manus from the 14-object declaration. This is a separate internal allow-list, not a roster and not proof of a permission model's completeness.

Pinned source:
[ SoulScript.kt ](https://github.com/AuraFrameFxDev/A.u.r.a.K.a.i_ReGensis/blob/2587bb164e58265c9657af8574d2b525003ef808/core-module/src/main/kotlin/dev/aurakai/auraframefx/core/soulscript/SoulScript.kt)

### 2.3 LdoAgentTypeTest — 10-entry UI/domain enum contract

Path:
`app/src/test/java/dev/aurakai/auraframefx/domains/nexus/screens/ldo/LdoAgentTypeTest.kt`

This test file documents a 10-entry `LdoAgentType` expectation:
AURA, KAI, GENESIS, CASCADE, GEMINI, MANUS, CLAUDE, GROK, NEMATRON, PERPLEXITY.

It explicitly expects KAIROS, PRIMUS_001, ANDELUALX, META_INSTRUCT and MK_MINI to be absent, and describes NEMOTRON → NEMATRON as a rename. It asserts the enum count and ordering.

Important limitation: this audit located the test file but did not locate the production `LdoAgentType` declaration. The test is evidence of an intended test contract, not proof the test passed or that the production enum currently conforms.

Pinned source:
[ LdoAgentTypeTest.kt ](https://github.com/AuraFrameFxDev/A.u.r.a.K.a.i_ReGensis/blob/2587bb164e58265c9657af8574d2b525003ef808/app/src/test/java/dev/aurakai/auraframefx/domains/nexus/screens/ldo/LdoAgentTypeTest.kt)

## 3. Seat 7 KAIROS / Claude conflict — corroborated, not resolved

The pinned snapshot contains at least three incompatible representations:
- `CatalystRoster.kt` declares `Kairos` as a `BaseCatalyst`.
- `SoulScript.CatalystManifold.FullRoster` includes both Kairos and Claude as separate list entries.
- `LdoAgentTypeTest` expects KAIROS removed and CLAUDE retained.

This independently corroborates that the KAIROS/Claude conflict is present in a historical code lineage. It does not establish the chronology, the intended seat holder, a provider mapping, or equivalence between KAIROS and Claude. Keep the conflict open.

## 4. MantisBridge and OneTwoStepEngine — implementation boundary findings

### MantisBridge.kt

Path:
`core-module/src/main/kotlin/dev/aurakai/auraframefx/core/fusion/MantisBridge.kt`

Observed methods:
- `unsealAxialLinks()` logs an “unsealing” message and calls `NexusMemoryCore.record("AXIAL_LINKS_UNSEALED", witness = "Mantis")`.
- `triggerPhoenixDownReset()` logs a reset warning. The cache-clearing and 121-agent reinitialization behavior is only a comment; no such operations appear in this method body.

Therefore the file documents an axial-link event record and a reset log, not demonstrated zero-latency cross-model communication, cache clearing, or 121-agent reinitialization.

Pinned source:
[ MantisBridge.kt ](https://github.com/AuraFrameFxDev/A.u.r.a.K.a.i_ReGensis/blob/2587bb164e58265c9657af8574d2b525003ef808/core-module/src/main/kotlin/dev/aurakai/auraframefx/core/fusion/MantisBridge.kt)

### OneTwoStepEngine.kt

Path:
`core-module/src/main/kotlin/dev/aurakai/auraframefx/core/pipeline/OneTwoStepEngine.kt`

Observed:
- Starts three asynchronous branches named Aura, Kai and Grok, then awaits all three.
- The branch methods return fixed string literals rather than invoking model providers or agent implementations in the inspected file.
- `run6WCheck` checks that there are three strings, none contains `ERROR`, and sets `why = true` as an invariant.
- A passing check commits `ONE_TWO_STEP_SUCCESS` to `NexusMemoryCore`.
- A failing check constructs `MantisBridge()` and calls the logging reset method.

This is source evidence of a scaffolded orchestration shape. It does not establish independent model reasoning, consensus validity, a six-question verification protocol, or a real reset implementation.

Pinned source:
[ OneTwoStepEngine.kt ](https://github.com/AuraFrameFxDev/A.u.r.a.K.a.i_ReGensis/blob/2587bb164e58265c9657af8574d2b525003ef808/core-module/src/main/kotlin/dev/aurakai/auraframefx/core/pipeline/OneTwoStepEngine.kt)

## 5. Recovery implications

1. Keep the user-supplied 14-Catalyst roster as a source-derived design claim with exact spellings; do not replace it with any one of these code registries.
2. Record three distinct namespaces/artifacts: 14 singleton objects, 15 `FullRoster` list entries, and a 10-entry test contract.
3. Keep the KAIROS/Claude conflict unresolved.
4. Treat `CoreGovernor.internalAuthorizedIds` as an internal identifier set, not an authority grant or full capability registry.
5. Treat MantisBridge and OneTwoStepEngine as partial/scaffolded code in this pinned snapshot; comments, logs and event records do not prove their advertised effects.
6. Do not port these files into Leviathan or merge their identities based on matching names. First establish source lineage, receiving contract, permissions, lifecycle, provenance and tests.
7. Do not infer that the external repository's Android implementation is part of Leviathan's current non-Android kernel.

## 6. Evidence status

| Finding | Status |
|---|---|
| 14 singleton declarations in CatalystRoster.kt | SOURCE-DERIVED from pinned file |
| 15 entries in SoulScript FullRoster | SOURCE-DERIVED from pinned file |
| 11 IDs in CoreGovernor allow-list | SOURCE-DERIVED from pinned file |
| 10-entry LdoAgentType test expectation | SOURCE-DERIVED from test file |
| Production LdoAgentType declaration | UNKNOWN / not located |
| KAIROS vs Claude conflict | SOURCE-DERIVED / unresolved |
| MantisBridge reset behavior | Partial scaffold; runtime effect UNKNOWN |
| OneTwoStepEngine model/consensus behavior | Placeholder implementation in inspected methods |
| Any deployment or successful test result | NOT ESTABLISHED |

No tests, builds, runtime experiments, code changes, permission changes or authority transfers were performed in the source repository. This note is an additive recovery record only.

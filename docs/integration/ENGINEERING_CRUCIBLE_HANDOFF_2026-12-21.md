

## Subsequent exact-head CI and artifact reconciliation — 2026-12-22

The PR #129 source head `f71a434dce7a49574839089632b609ef5e5a9ae3` has two completed successful pull-request workflows (base remains `f30905f19154869cd35225fabd3fa74113afc9bc`):

- [Crucible JVM Gate run 50982492007](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/actions/runs/50982492007), job `Source-aligned JVM Crucible`, succeeded. Artifact ID `17515103842`, 17,222 bytes; downloaded ZIP SHA-256 independently verified against GitHub metadata: `8f2279600ded04e3aa68baa0716d5dd5f520dd9a346ea4dfa6e9f6f41b0a0469`. The archive contains 18 JUnit XML files totaling 140 tests, 0 failures, 0 errors, 0 skipped. All 19 file hashes in `build/crucible-evidence.sha256` were independently recalculated and matched.
- [Kotlin Gradle CI run 50982491984](https://github.com/auraframefx-jpg/AURAMFRAME-Leviathan-/actions/runs/50982491984), job `Tests (JDK 21 / Gradle)`, succeeded. Artifact ID `17516060018`, 53,441 bytes; downloaded ZIP SHA-256 independently verified against GitHub metadata: `a74a5c545986e06359c3206e2b8f53edc17e0cb2148435691bb9aa42053179db`. The archive has 25 HTML reports and no JUnit XML. Its four module index summaries reconcile to kernel-core 87 + language-core 52 + desktop-bridge 1 + tools/mt-reg-validator 19 = 159, all with zero failures/skips. Do not describe these 159 as XML-parsed tests.

### Validator limitation confirmed by source inspection

At PR #133 exact head `563fe4d686efa93bc24839a41211c155d8bb4a1a`, `validateSemantic` iterates only the explicit `unresolved_and_proposed_tokens` array and emits `SEM-UNRESOLVED-*` warnings only for records whose status already starts with `UNRESOLVED`. Elsewhere, unmatched combo `skill_id` references receive `REG-COMBO-*` warnings. The current validator therefore preserves and reports explicitly declared unresolved records and warns on one reference mismatch class; it does not yet perform registry-wide reference resolution or automatically classify all unmatched symbols as unresolved. This gap remains open; do not infer mappings or silently rewrite statuses.

PR #33 remains at `a850f90b174285e8964b6190234a6ad83a359ded` with 9/9 inline review threads unresolved. The quarantine digest contract remains held. Main settings blob `3d6f4d5b18b811588c7a9470e818507b4d8eac3e` registers five projects and no `:app`, so `:app:testDebugUnitTest` is unavailable rather than failed.

No Kotlin/runtime source changes or local test/build execution are claimed in this addendum. Draft / HOLD / UNSEALED remains unchanged.

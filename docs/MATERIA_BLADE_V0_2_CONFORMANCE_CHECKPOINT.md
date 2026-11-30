# Materia Blade v0.2 — Conformance Checkpoint

**Disposition:** ADDITIVE DESIGN ACCEPTED · IMPLEMENTATION UNVERIFIED · TESTS NOT RUN · PROMOTION HOLD  
**Relationship:** Additive extension to `SKILL-CORE-001`; frozen Skill-Core contract is not modified.

## Architectural boundary

A loadout may configure capabilities, dependencies, compatibility, composition, and resource constraints. It cannot create authority, execution permission, evidence, or exposure approval.

The Armory is a configuration layer alongside the skill registry/core. It does not alter the core's authority semantics.

## Contract mapping

| Component | Boundary | Disposition |
|---|---|---|
| `MateriaItem` | Declarative configuration | Acceptable design |
| `BladeSocketSpec` | Slot constraints | Acceptable design |
| `SocketLink` | Configuration relationships | Acceptable design |
| `SynergyRecord` | Declared composition metadata | Must not imply verified effects |
| `EnhancementTier` E0–E6 | Configuration maturity | Separate from mastery/evidence |
| `LoadoutSnapshot` | Configuration persistence | Requires deep immutability |
| `MateriaBladeEngine` | Slotting, linking, validation, history | Decision/configuration only |
| `releaseAll()` | Clear active configuration | Must preserve history |
| `restoreLoadout()` | Reconstitute configuration | Must revalidate; never restore authority |
| `MANIFESTATION_READY` | Readiness declaration | Must not imply authorized execution |
| `RELEASED` | Configuration lifecycle | Not a permission-revocation substitute |

## Required test corrections

### 1. Resource-budget contradiction

The scenario sets:

```kotlin
BladeResourceBudget(
    maxTotalSlottedItems = 4,
    maxActiveLinks = 2
)
```

It fills four slots (Core, Cognitive, Method, Tool), then expects two additional LINK Materia to slot successfully. Under a global slot-item budget, those additional items must be rejected.

**Correction:** Raise the budget for the link-compatibility scenario (e.g. `maxTotalSlottedItems = 6`). Retain the independent `tightEngine` scenario to verify capacity rejection.

### 2. Third-link rejection must isolate the active-link limit

The test's third link must be valid under compatibility rules, so the active-link budget is the reason for rejection—not a pairing incompatibility.

**Correction:** Use a compatibility-valid third link and assert a typed rejection reason for `maxActiveLinks`, if the engine exposes rejection reasons. Otherwise assert a precise observable rejection contract that isolates the budget condition.

### 3. Explicit authority-isolation assertions

A comment is not a test. Configuration operations must assert they cannot:

- Change `SkillPermissionMode`.
- Create a permission grant.
- Create an admission approval.
- Create execution authorization.
- Create `L4_EXPOSED`.
- Convert `READ_ONLY` to mutation authority.
- Promote an unverified synergy into verified evidence.

## Snapshot, restore, and release coverage

- Prove snapshot deep immutability (nested collections and records cannot mutate the captured state).
- Restore must re-run current compatibility, policy, and resource checks.
- Restore must not recreate approvals, grants, credentials, execution authority, or exposure.
- `releaseAll()` clears active configuration and links while preserving append-only lifecycle history.
- Release is not revocation; permission/authorization revocation remains a separate control plane.

## Build order

1. Freeze the `SKILL-CORE-001` boundary.
2. Reconcile actual Kotlin declarations and Gradle module structure.
3. Correct the Materia test budget and link rejection scenarios.
4. Implement/reconcile `MateriaBladeEngine`.
5. Add explicit authority-isolation tests.
6. Add adversarial snapshot restore and immutability tests.
7. Add `MateriaBladeConformanceTest` to the seven-suite gate (making the gate eight suites).
8. Compile and execute in the actual repository.
9. Reconcile Gradle console output against JUnit XML.
10. Generate the evidence receipt only after real execution.

## Evidence and gate status

- Test design reviewed: **YES**
- Source alignment: **PENDING**
- Implementation verified: **NO**
- Tests executed: **NO**
- Gradle/JUnit reconciliation: **PENDING**
- Evidence receipt generated: **NO**
- Promotion: **HOLD**

## Canonical boundary

**A socket is not a permission. A fusion is not verification. A loadout is not authorization. A release is not a substitute for revocation.**

A Materia Blade loadout configures and validates composition only. Execution, admission, exposure, and authority remain independently governed.
# Skill-Core + Armory + OSync Crucible JVM Gate

**Status: gate script committed; execution pending.** This document does not claim any tests have run or passed.

## Scope

The gate selects these eight test classes:

1. `dev.aurakai.homunculus.skills.SkillCoreConformanceTest`
2. `dev.aurakai.homunculus.skills.SkillManifestYamlCodecTest`
3. `dev.aurakai.homunculus.skills.SpineGovernanceAndRecoveryConformanceTest`
4. `dev.aurakai.homunculus.skills.SixSkillSpineEligibilityTest`
5. `dev.aurakai.homunculus.skills.RegistrationLineageAndGraphIntegrityTest`
6. `dev.aurakai.homunculus.skills.DiscoverySnapshotAndManifestIsolationTest`
7. `dev.aurakai.homunculus.skills.armory.MateriaBladeConformanceTest`
8. `dev.aurakai.homunculus.orchestration.OrchestrationAndOsyncConformanceTest`

Both scripts use Gradle test filtering and `--rerun-tasks`, preserve console output in `build/crucible-gate.log`, and record `GRADLE_EXIT_CODE`.

## Invocation

### Bash

```bash
./scripts/run-crucible-gate.sh :<jvm-module>
# Example, only after confirming that module exists:
./scripts/run-crucible-gate.sh :core-skills
```

### Windows PowerShell

```powershell
.\scripts\run-crucible-gate.ps1 -ModulePath :<jvm-module>
# Example, only after confirming that module exists:
.\scripts\run-crucible-gate.ps1 -ModulePath :core-skills
```

The module is a required argument; the scripts intentionally do not bake in a guessed module name.

## Repository compatibility note

At the time this gate was added, the repository's `settings.gradle.kts` includes only:

- `:kernel-core`
- `:language-core`
- `:desktop-bridge`

The eight requested test class names are not confirmed to exist in these modules. The Skill-Core suite's module and source location must be reconciled before running this gate. Passing a nonexistent module or filters with no matching tests should fail the run rather than be treated as a pass.

## Evidence collection

After a run, retain:

- Raw console output and `build/crucible-gate.log`
- Gradle task outcome and recorded `GRADLE_EXIT_CODE`
- Every relevant JUnit XML file under the selected module's `build/test-results/test/`
- Per-`<testsuite>` counts: `tests`, `failures`, `errors`, `skipped`

Reconcile XML totals with Gradle console output. A valid gate receipt requires all eight selected classes to be actually discovered/executed, exit code zero, and zero failures, errors, and skips. `--rerun-tasks` requests task execution; it does not by itself prove that the expected test classes were discovered.

## Disposition boundary

A successful run may support a **PRACTICED** evidence proposal only after logs and XML are reconciled. It does not automatically promote Skill-Core to a canonical or release state.

MateriaBladeEngine configuration remains distinct from execution authority and from `L4_EXPOSED` permissions. This gate does not grant exposure, permission, trust, or authority.

The existing **SKILL-CORE-001 HOLD** checkpoint remains unchanged until the evidence is reviewed and promotion is separately authorized.

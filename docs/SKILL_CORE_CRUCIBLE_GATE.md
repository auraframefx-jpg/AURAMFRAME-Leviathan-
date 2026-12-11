# JVM Crucible Gate

**Status: scripts updated to target the actual configured modules; execution is not yet verified.**

## Scope

The repository's Gradle settings currently include:

- `:kernel-core`
- `:language-core`
- `:desktop-bridge`

The gate runs all test tasks for these modules, rather than filtering against test classes that have not been confirmed in this repository.

```bash
./scripts/run-crucible-gate.sh
```

Windows PowerShell:

```powershell
.\scripts\run-crucible-gate.ps1
```

## Fail-closed behavior

Both scripts first run the standard-library regression tests for the XML verifier (`python3 -m unittest discover -s scripts/tests`), and stop if those fail.

Both scripts:
1. Re-run the three module test tasks with plain console output.
2. Preserve Gradle output in `build/crucible-gate.log`.
3. Capture Gradle exit code independently from the log pipeline.
4. Invoke `scripts/verify-crucible-results.py` to reconcile JUnit XML per module.
5. Require reports to exist, parse, contain suites, and report nonzero tests for each module.
6. Require zero failures, errors, and skipped tests.
7. Return HOLD/nonzero if Gradle fails, reports are absent/unparseable, tests were not discovered, or failures/errors/skips appear.

The verifier prints per-module suite/report/test counts and aggregate totals. XML reconciliation alone is not a pass: Gradle must also exit zero.

## Limitations

- This covers the configured JVM modules only, not Android/device, model, deployment, or full integration behavior.
- Test names are discovered from JUnit XML, not hard-coded.
- A clean gate may support a PRACTICED evidence proposal after logs/reports are preserved and independently reviewed.
- It does not promote canon, grant permission, authorize execution, or create `L4_EXPOSED`.

**Disposition: SOURCE-ALIGNED GATE DESIGN · TEST EXECUTION PENDING.**

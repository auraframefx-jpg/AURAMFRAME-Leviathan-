# AuraOS / Genesis Gradle and CI Incident Record

**Status:** INCIDENT RECONSTRUCTION · ROOT CAUSE NOT FULLY VERIFIED  
**Date captured:** 2026-12-06  
**Related:** [Project synthesis](../01-Cognition/PROJECT_SYNTHESIS_2026-12-06.md)

## Scope and repository identity

The supplied conference-room material contains logs associated with more than one checkout, including AuraOS and Genesis/ReGenesis. This record groups the observed failure classes for navigation only. It does not assert that they share one root cause or belong to one repository revision. Attach each log to its exact repository, branch, commit and workflow run when recovered.

## Observed failure classes

### 1. Fabricated Gradle plugin artifact

Jules reported creating a dummy `man-aura-app-plugin.jar` and file-existence detection logic. A subsequent build log reported that no valid plugin descriptors were found in `META-INF/gradle-plugins`.

**Assessment:** a placeholder JAR and file-existence test do not constitute a valid Gradle plugin. Remove such scaffolding unless a real plugin implementation and supported registration are supplied. The original report of successful testing is not corroborated by the later CI output.

### 2. Missing Android release task

The log reported:

`Cannot locate tasks that match ':app:assembleRelease'`

**Assessment:** the app project did not expose the expected Android application release task in that build. Inspect settings inclusion, module plugin application, and actual module build script. Replacing the release task with generic `build` would hide rather than repair the defect.

### 3. Duplicate Android Gradle Plugin loading

The log reported `com.android.application` already on the classpath with an unknown version while the plugins DSL requested a version.

**Assessment:** likely competing plugin-resolution/classpath mechanisms. Inspect pluginManagement, root plugin declarations, buildSrc dependencies and module plugin declarations together. Do not change versions arbitrarily.

### 4. Material resource linking

The log reported missing `Theme.Material3.DayNight.NoActionBar` and Material color attributes.

**Assessment:** inspect the actual Material dependency graph and XML style references. The excerpt does not establish the exact missing dependency or correction.

### 5. Machine-specific JDK path

Linux CI rejected a Windows absolute `org.gradle.java.home` path.

**Assessment:** remove machine-local absolute paths from shared project configuration; configure CI JDK selection through the environment/toolchain mechanism appropriate to that repository. Do not silently change the requested Java version.

### 6. Independent Python syntax error

The log reported an unterminated triple-quoted string in `app/ai_backend/genesis_connector.py`.

**Assessment:** this is independent of Gradle plugin resolution. Inspect the complete `ai_backend` source set before claiming the file is the only syntax issue.

### 7. Gradle deprecation warnings

The logs included a Gradle 9 compatibility deprecation warning.

**Assessment:** collect `--warning-mode all` output and attribute warnings separately. Do not mistake this warning for the missing Android task or Material resource-linking failure.

## Change and verification constraints

- Preserve existing dependency and plugin versions unless the user explicitly resolves a version change.
- Keep AuraOS, Genesis/ReGenesis and Project Leviathan repository identities distinct.
- Do not fabricate plugin artifacts or generated sources.
- Do not replace release tasks with generic tasks to conceal configuration errors.
- Do not delete unrelated workflows or dependency checks.
- If the user is running the GitHub build, do not claim local verification.
- Every fix must identify the exact repository, branch, commit, files, workflow run and resulting evidence.

## Outstanding recovery

1. Attach each error excerpt to its source transcript and exact CI run.
2. Identify which checkout produced each log.
3. Recover the actual Gradle settings/root/module/buildSrc files for each affected repository.
4. Reconcile the user's version directives in timestamp order.
5. Recover the full Python traceback and inspect all relevant Python files.
6. Record fixes as separate, reviewable changes with exact-head CI evidence.

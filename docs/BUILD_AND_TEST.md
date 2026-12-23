# Build & Test

## Environment

The repository uses Gradle Kotlin DSL and Kotlin/JVM. The primary Gradle daemon and module toolchain is Temurin 27. Temurin 25 LTS remains the fallback verification gate. Use the repository wrapper; module bytecode targets remain separately declared.

## Commands

From the repository root:

```bash
# Full multi-module verification
./gradlew test

# Kernel-only
./gradlew :kernel-core:test

# Language engine
./gradlew :language-core:test

# Desktop bridge
./gradlew :desktop-bridge:test

# Compile all configured modules
./gradlew build
```

Windows PowerShell/CMD:

```bat
gradlew.bat test
gradlew.bat build
```

Use `--no-daemon` in CI or a constrained runner when desired. Do not infer successful execution from command presence or previous checkpoint logs.

## Evidence to record

For every verification report, capture:
- branch and commit SHA
- JDK and Gradle versions
- exact command
- exit code
- tests discovered / passed / failed / skipped
- relevant test report paths
- environment limitations

Do not write “PASS” unless the command actually completed successfully and the report supports the claim.

## Review checklist

- [ ] Tests are deterministic and do not depend on wall-clock time without an injected clock.
- [ ] Receipt, nonce, epoch and snapshot bindings are checked at the enforcement boundary.
- [ ] Duplicate receipt handling is idempotent.
- [ ] No host, network, Android, cloud or UI dependencies leak into kernel-core.
- [ ] Unknowns and contradictions are preserved.
- [ ] Proposal generation is separate from admission and execution.

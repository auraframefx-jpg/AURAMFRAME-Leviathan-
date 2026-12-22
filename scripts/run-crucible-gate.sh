#!/usr/bin/env bash
# Repository-wide JVM Crucible gate for the currently configured pure-JVM modules.
set -uo pipefail

if [[ ! -x ./gradlew ]]; then
  echo "ERROR: ./gradlew missing/not executable. Run from repository root." >&2
  exit 2
fi
if ! command -v python3 >/dev/null 2>&1; then
  echo "ERROR: Python 3 is required for JUnit XML reconciliation." >&2
  exit 2
fi
if [[ ! -f ./scripts/verify-crucible-results.py || ! -d ./scripts/tests ]]; then
  echo "ERROR: Crucible verifier or its regression tests are missing." >&2
  exit 2
fi

python3 -m unittest discover -s scripts/tests -p 'test_*.py'
if [[ $? -ne 0 ]]; then
  echo "CRUCIBLE_RESULT=HOLD (verifier regression tests failed)" >&2
  exit 1
fi

MODULES=(kernel-core language-core desktop-bridge)
TASKS=( :kernel-core:test :language-core:test :desktop-bridge:test )
LOG_FILE="${CRUCIBLE_LOG_FILE:-build/crucible-gate.log}"
GRADLE_TOOLCHAIN_ARGS=()
if [[ -n "${JAVA_TOOLCHAIN_FALLBACK:-}" ]]; then
  GRADLE_TOOLCHAIN_ARGS+=("-PjavaToolchainFallback=${JAVA_TOOLCHAIN_FALLBACK}")
fi
if [[ -n "${GRADLE_JAVA_INSTALLATIONS_FROM_ENV:-}" ]]; then
  GRADLE_TOOLCHAIN_ARGS+=("-Dorg.gradle.java.installations.fromEnv=${GRADLE_JAVA_INSTALLATIONS_FROM_ENV}")
fi
mkdir -p build

{
  echo "CRUCIBLE_GATE_MODULES=${MODULES[*]}"
  echo "CRUCIBLE_GATE_STARTED_UTC=$(date -u +%Y-%m-%dT%H:%M:%SZ)"
  echo "COMMAND=./gradlew ${TASKS[*]} ${GRADLE_TOOLCHAIN_ARGS[*]} --rerun-tasks --console=plain"
} | tee "$LOG_FILE"

set +e
./gradlew "${TASKS[@]}" "${GRADLE_TOOLCHAIN_ARGS[@]}" --rerun-tasks --console=plain 2>&1 | tee -a "$LOG_FILE"
GRADLE_EXIT_CODE=${PIPESTATUS[0]}
set -e

{
  echo "GRADLE_EXIT_CODE=$GRADLE_EXIT_CODE"
  echo "CRUCIBLE_GATE_FINISHED_UTC=$(date -u +%Y-%m-%dT%H:%M:%SZ)"
} | tee -a "$LOG_FILE"

set +e
python3 ./scripts/verify-crucible-results.py "${MODULES[@]}" 2>&1 | tee -a "$LOG_FILE"
XML_EXIT_CODE=${PIPESTATUS[0]}
set -e

echo "XML_RECONCILIATION_EXIT_CODE=$XML_EXIT_CODE" | tee -a "$LOG_FILE"
if [[ "$GRADLE_EXIT_CODE" -ne 0 ]]; then
  echo "CRUCIBLE_RESULT=HOLD (Gradle failure)" | tee -a "$LOG_FILE"
  exit "$GRADLE_EXIT_CODE"
fi
if [[ "$XML_EXIT_CODE" -ne 0 ]]; then
  echo "CRUCIBLE_RESULT=HOLD (JUnit reconciliation failed)" | tee -a "$LOG_FILE"
  exit "$XML_EXIT_CODE"
fi
echo "CRUCIBLE_RESULT=PASS" | tee -a "$LOG_FILE"

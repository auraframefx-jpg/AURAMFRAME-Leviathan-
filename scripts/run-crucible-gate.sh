#!/usr/bin/env bash
# Skill-Core + Materia Armory + OSync Crucible JVM gate.
# Usage: ./scripts/run-crucible-gate.sh :<jvm-module>
set -uo pipefail

MODULE_PATH="${1:-}"
if [[ -z "${MODULE_PATH}" || "${MODULE_PATH}" != :* || "${MODULE_PATH}" =~ [[:space:]] ]]; then
  echo "Usage: $0 :<jvm-module> (example: $0 :core-skills)" >&2
  exit 2
fi

if [[ ! -x ./gradlew ]]; then
  echo "ERROR: ./gradlew is missing or not executable; run from repository root." >&2
  exit 2
fi

mkdir -p build
LOG_FILE="build/crucible-gate.log"

TEST_FILTERS=(
  "dev.aurakai.homunculus.skills.SkillCoreConformanceTest"
  "dev.aurakai.homunculus.skills.SkillManifestYamlCodecTest"
  "dev.aurakai.homunculus.skills.SpineGovernanceAndRecoveryConformanceTest"
  "dev.aurakai.homunculus.skills.SixSkillSpineEligibilityTest"
  "dev.aurakai.homunculus.skills.RegistrationLineageAndGraphIntegrityTest"
  "dev.aurakai.homunculus.skills.DiscoverySnapshotAndManifestIsolationTest"
  "dev.aurakai.homunculus.skills.armory.MateriaBladeConformanceTest"
  "dev.aurakai.homunculus.orchestration.OrchestrationAndOsyncConformanceTest"
)

GRADLE_ARGS=( "${MODULE_PATH}:test" --rerun-tasks --console=plain )
for filter in "${TEST_FILTERS[@]}"; do
  GRADLE_ARGS+=( --tests "$filter" )
done

{
  echo "CRUCIBLE_GATE_MODULE=${MODULE_PATH}"
  echo "CRUCIBLE_GATE_FILTER_COUNT=${#TEST_FILTERS[@]}"
  printf 'CRUCIBLE_GATE_FILTER=%s\n' "${TEST_FILTERS[@]}"
  echo "CRUCIBLE_GATE_STARTED_UTC=$(date -u +%Y-%m-%dT%H:%M:%SZ)"
  echo "COMMAND=./gradlew ${GRADLE_ARGS[*]}"
} | tee "$LOG_FILE"

./gradlew "${GRADLE_ARGS[@]}" 2>&1 | tee -a "$LOG_FILE"
GRADLE_EXIT_CODE=${PIPESTATUS[0]}

{
  echo "GRADLE_EXIT_CODE=${GRADLE_EXIT_CODE}"
  echo "CRUCIBLE_GATE_FINISHED_UTC=$(date -u +%Y-%m-%dT%H:%M:%SZ)"
  MODULE_DIR="${MODULE_PATH#:}"
  MODULE_DIR="${MODULE_DIR//:/\/}"
  echo "JUnit XML (module-dependent): ${MODULE_DIR}/build/test-results/test/*.xml"
} | tee -a "$LOG_FILE"

exit "${GRADLE_EXIT_CODE}"

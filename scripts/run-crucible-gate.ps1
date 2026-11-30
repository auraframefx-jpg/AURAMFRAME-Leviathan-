# Skill-Core + Materia Armory + OSync Crucible JVM gate.
# Usage: .\scripts\run-crucible-gate.ps1 -ModulePath :<jvm-module>
param(
  [Parameter(Mandatory = $true)]
  [ValidatePattern('^:[^\s]+$')]
  [string]$ModulePath
)

$ErrorActionPreference = "Stop"
if (-not (Test-Path -Path ".\gradlew" -PathType Leaf)) {
  throw "gradlew is missing. Run this script from the repository root."
}

New-Item -ItemType Directory -Force -Path "build" | Out-Null
$logFile = "build/crucible-gate.log"

$filters = @(
  "dev.aurakai.homunculus.skills.SkillCoreConformanceTest",
  "dev.aurakai.homunculus.skills.SkillManifestYamlCodecTest",
  "dev.aurakai.homunculus.skills.SpineGovernanceAndRecoveryConformanceTest",
  "dev.aurakai.homunculus.skills.SixSkillSpineEligibilityTest",
  "dev.aurakai.homunculus.skills.RegistrationLineageAndGraphIntegrityTest",
  "dev.aurakai.homunculus.skills.DiscoverySnapshotAndManifestIsolationTest",
  "dev.aurakai.homunculus.skills.armory.MateriaBladeConformanceTest",
  "dev.aurakai.homunculus.orchestration.OrchestrationAndOsyncConformanceTest"
)

$argsList = @("${ModulePath}:test", "--rerun-tasks", "--console=plain")
foreach ($filter in $filters) {
  $argsList += @("--tests", $filter)
}

@(
  "CRUCIBLE_GATE_MODULE=$ModulePath"
  "CRUCIBLE_GATE_FILTER_COUNT=$($filters.Count)"
  ($filters | ForEach-Object { "CRUCIBLE_GATE_FILTER=$_"})
  "CRUCIBLE_GATE_STARTED_LOCAL=$(Get-Date -Format o)"
  "COMMAND=./gradlew $($argsList -join ' ')"
) | Tee-Object -FilePath $logFile

& .\gradlew @argsList *>&1 | Tee-Object -FilePath $logFile -Append
$gradleExitCode = $LASTEXITCODE

@(
  "GRADLE_EXIT_CODE=$gradleExitCode"
  "CRUCIBLE_GATE_FINISHED_LOCAL=$(Get-Date -Format o)"
  "JUnit XML (module-dependent): build/test-results/$($ModulePath.Trim(':').Replace(':','/'))/test/*.xml"
) | Tee-Object -FilePath $logFile -Append

exit $gradleExitCode

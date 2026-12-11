# Repository-wide JVM Crucible gate for the currently configured pure-JVM modules.
$ErrorActionPreference = "Stop"
if (-not (Test-Path -Path ".\gradlew" -PathType Leaf)) { throw "gradlew is missing. Run this script from the repository root." }
if (-not (Get-Command python3 -ErrorAction SilentlyContinue)) { throw "Python 3 is required for JUnit XML reconciliation." }
if (-not (Test-Path ".\scripts\verify-crucible-results.py" -PathType Leaf) -or -not (Test-Path ".\scripts\tests" -PathType Container)) { throw "Crucible verifier or regression tests are missing." }
& python3 -m unittest discover -s .\scripts\tests -p "test_*.py"
if ($LASTEXITCODE -ne 0) { throw "Crucible verifier regression tests failed; HOLD." }

$modules = @("kernel-core", "language-core", "desktop-bridge")
$tasks = @(":kernel-core:test", ":language-core:test", ":desktop-bridge:test", "--rerun-tasks", "--console=plain")
New-Item -ItemType Directory -Force -Path "build" | Out-Null
$logFile = "build/crucible-gate.log"
@("CRUCIBLE_GATE_MODULES=$($modules -join ' ')","CRUCIBLE_GATE_STARTED_LOCAL=$(Get-Date -Format o)","COMMAND=./gradlew $($tasks -join ' ')") | Tee-Object -FilePath $logFile

& .\gradlew @tasks *>&1 | Tee-Object -FilePath $logFile -Append
$gradleExitCode = $LASTEXITCODE
@("GRADLE_EXIT_CODE=$gradleExitCode","CRUCIBLE_GATE_FINISHED_LOCAL=$(Get-Date -Format o)") | Tee-Object -FilePath $logFile -Append

& python3 .\scripts\verify-crucible-results.py @modules *>&1 | Tee-Object -FilePath $logFile -Append
$xmlExitCode = $LASTEXITCODE
"XML_RECONCILIATION_EXIT_CODE=$xmlExitCode" | Tee-Object -FilePath $logFile -Append
if ($gradleExitCode -ne 0) { "CRUCIBLE_RESULT=HOLD (Gradle failure)" | Tee-Object -FilePath $logFile -Append; exit $gradleExitCode }
if ($xmlExitCode -ne 0) { "CRUCIBLE_RESULT=HOLD (JUnit reconciliation failed)" | Tee-Object -FilePath $logFile -Append; exit $xmlExitCode }
"CRUCIBLE_RESULT=PASS" | Tee-Object -FilePath $logFile -Append
exit 0

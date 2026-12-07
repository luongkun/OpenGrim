[CmdletBinding()]
param(
    [switch]$DryRun,
    [string]$MinecraftDir = "",
    [string]$JavaHome = "",
    [string]$RunDir = "",
    [string]$Jar = "",
    [string]$Heap = "3G",
    [switch]$Trace
)

$ErrorActionPreference = "Stop"
$script = Join-Path $PSScriptRoot "run_client.py"
if (-not (Test-Path -LiteralPath $script -PathType Leaf)) {
    Write-Error "run_client.py not found next to launch.ps1: $script"
    exit 1
}

$python = Get-Command python -ErrorAction SilentlyContinue
$pythonPrefix = @()
if (-not $python) {
    $python = Get-Command py -ErrorAction SilentlyContinue
    if ($python) {
        $pythonPrefix = @("-3")
    }
}
if (-not $python) {
    Write-Error "Python 3 is required. Install Python or run: python .\run_client.py"
    exit 1
}

$cliArgs = @($script)
if ($DryRun) { $cliArgs += "--dry-run" }
if ($MinecraftDir) { $cliArgs += @("--minecraft-dir", $MinecraftDir) }
if ($JavaHome) { $cliArgs += @("--java-home", $JavaHome) }
if ($RunDir) { $cliArgs += @("--run-dir", $RunDir) }
if ($Jar) { $cliArgs += @("--jar", $Jar) }
if ($Heap) { $cliArgs += @("--heap", $Heap) }
if ($Trace) { $cliArgs += "--debug" }

& $python.Source @pythonPrefix @cliArgs
exit $LASTEXITCODE

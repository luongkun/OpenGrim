$ErrorActionPreference = 'Stop'
$root = "C:\Users\lucif\Downloads\68no1m\Grim 5.0"
$jdk  = "C:\Users\lucif\jdks\jdk-25.0.5.1+2"
$run  = Join-Path $root "run"
$agent = Join-Path $root "tools\probe\build\grim-probe-agent.jar"

# Build on the argfile the launcher already generated, inserting the agent flag
# as the FIRST jvm option so it runs before BundledRecovery preLaunch.
$argsFile = Join-Path $run "launch.args"
$lines = Get-Content $argsFile
$first = $lines[0]

$agentArg = '"-javaagent:' + ($agent -replace '\\','/') + '=stage1,stage2"'
$probeOut = '"-Dgrim.probe.out=' + (($run + '\probe-out') -replace '\\','/') + '"'

$newLines = @(
    $agentArg
    $probeOut
    $first
) + ($lines | Select-Object -Skip 1)

$newFile = Join-Path $run "launch.probe.args"
$newLines | Set-Content -Path $newFile -Encoding Ascii

Write-Host "wrote $newFile"
Write-Host "--- first 5 lines ---"
$newLines | Select-Object -First 5

# Keep stage-2 inputs: calls.tsv is produced by the offline extractor and must
# survive the per-run cleanup of probe-out.
$probeDir = Join-Path $run "probe-out"
$carry = @{}
foreach ($n in @('calls.tsv', 'literals.tsv', 'params.tsv', 'pool_targets.txt')) {
    $p = Join-Path $probeDir $n
    if (Test-Path $p) { $carry[$n] = Get-Content $p }
}

Remove-Item $probeDir -Recurse -Force -ErrorAction SilentlyContinue
New-Item -ItemType Directory -Force -Path $probeDir | Out-Null
foreach ($k in $carry.Keys) {
    $carry[$k] | Set-Content (Join-Path $probeDir $k) -Encoding UTF8
    Write-Host "carried over $k ($($carry[$k].Count) lines)"
}

$log = Join-Path $run "probe-client.log"
$proc = Start-Process -FilePath "$jdk\bin\java.exe" `
    -ArgumentList "@`"$newFile`"" `
    -WorkingDirectory $run `
    -RedirectStandardOutput $log `
    -RedirectStandardError (Join-Path $run "probe-client.err.log") `
    -PassThru -WindowStyle Normal

$proc.Id | Set-Content (Join-Path $run "probe-client.pid")
Write-Host "launched probe client PID $($proc.Id)"





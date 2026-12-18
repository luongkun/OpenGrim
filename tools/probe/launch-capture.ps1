$ErrorActionPreference = 'Stop'
$root = "C:\Users\lucif\Downloads\68no1m\Grim 5.0"
$jdk  = "C:\Users\lucif\jdks\jdk-25.0.5.1+2"
$run  = Join-Path $root "run"
$agent = Join-Path $root "tools\probe\build-capture\grim-capture-agent.jar"
$targets = Join-Path $root "tools\decompiler\out\unresolved_classes.tsv"

$argsFile = Join-Path $run "launch.args"
$lines = Get-Content $argsFile
$first = $lines[0]

$agentArg = '"-javaagent:' + ($agent -replace '\\','/') + '"'
$outArg = '"-Dgrim.capture.out=' + (($run + '\capture-out') -replace '\\','/') + '"'
$targetsArg = '"-Dgrim.capture.targets=' + ($targets -replace '\\','/') + '"'

$opensArg = '"--add-opens=java.base/java.lang=ALL-UNNAMED"'
$newLines = @($opensArg, $agentArg, $outArg, $targetsArg, $first) + ($lines | Select-Object -Skip 1)
$newFile = Join-Path $run "launch.capture.args"
$newLines | Set-Content -Path $newFile -Encoding Ascii

$capDir = Join-Path $run "capture-out"
Remove-Item $capDir -Recurse -Force -ErrorAction SilentlyContinue
New-Item -ItemType Directory -Force -Path $capDir | Out-Null

$log = Join-Path $run "capture-client.log"
$proc = Start-Process -FilePath "$jdk\bin\java.exe" `
    -ArgumentList "@`"$newFile`"" `
    -WorkingDirectory $run `
    -RedirectStandardOutput $log `
    -RedirectStandardError (Join-Path $run "capture-client.err.log") `
    -PassThru -WindowStyle Normal

$proc.Id | Set-Content (Join-Path $run "capture-client.pid")
Write-Host "launched capture client PID $($proc.Id)"

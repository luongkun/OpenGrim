$ErrorActionPreference = 'Stop'
$root = "C:\Users\lucif\Downloads\68no1m\Grim 5.0"
$d    = Join-Path $root "tools\probe"
$jdk  = "C:\Users\lucif\jdks\jdk-25.0.5.1+2"

$src  = Join-Path $d "src"
$out  = Join-Path $d "build\classes"
$jar  = Join-Path $d "build\grim-probe-agent.jar"

Remove-Item "$d\build" -Recurse -Force -ErrorAction SilentlyContinue
New-Item -ItemType Directory -Force -Path $out | Out-Null

$files = Get-ChildItem "$src\probe" -Filter *.java | ForEach-Object { $_.FullName }
Write-Host "compiling $($files.Count) files"

& "$jdk\bin\javac.exe" -d $out $files 2>&1 | Out-String
if ($LASTEXITCODE -ne 0) { Write-Host "COMPILE FAILED"; exit 1 }

# Agent manifest
$mf = Join-Path $d "build\MANIFEST.MF"
@(
  "Manifest-Version: 1.0"
  "Premain-Class: probe.GrimProbeAgent"
  "Can-Redefine-Classes: false"
  "Can-Retransform-Classes: false"
) | Set-Content -Path $mf -Encoding ASCII

& "$jdk\bin\jar.exe" --create --file $jar --manifest $mf -C $out . 2>&1 | Out-String
if ($LASTEXITCODE -ne 0) { Write-Host "JAR FAILED"; exit 1 }

Write-Host "built: $jar ($((Get-Item $jar).Length) bytes)"

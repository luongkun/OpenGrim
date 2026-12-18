$ErrorActionPreference = 'Stop'
$root = "C:\Users\lucif\Downloads\68no1m\Grim 5.0"
$d    = Join-Path $root "tools\probe"
$jdk  = "C:\Users\lucif\jdks\jdk-25.0.5.1+2"
$asmBase = Join-Path $env:APPDATA ".minecraft\libraries\org\ow2\asm"
$asmCp = @(
    (Get-ChildItem (Join-Path $asmBase "asm\9.10.1\asm-9.10.1.jar")).FullName,
    (Get-ChildItem (Join-Path $asmBase "asm-tree\9.10.1\asm-tree-9.10.1.jar")).FullName,
    (Get-ChildItem (Join-Path $asmBase "asm-commons\9.10.1\asm-commons-9.10.1.jar")).FullName,
    (Get-ChildItem (Join-Path $asmBase "asm-analysis\9.10.1\asm-analysis-9.10.1.jar")).FullName,
    (Get-ChildItem (Join-Path $asmBase "asm-util\9.10.1\asm-util-9.10.1.jar")).FullName
) -join ';'

$src  = Join-Path $d "src\capture"
$out  = Join-Path $d "build-capture\classes"
$jar  = Join-Path $d "build-capture\grim-capture-agent.jar"

Remove-Item (Join-Path $d "build-capture") -Recurse -Force -ErrorAction SilentlyContinue
New-Item -ItemType Directory -Force -Path $out | Out-Null

$files = Get-ChildItem $src -Filter *.java | ForEach-Object { $_.FullName }
Write-Host "compiling $($files.Count) files"
& "$jdk\bin\javac.exe" -cp $asmCp -d $out $files 2>&1 | Out-String
if ($LASTEXITCODE -ne 0) { Write-Host "COMPILE FAILED"; exit 1 }

$mf = Join-Path $d "build-capture\MANIFEST.MF"
@(
  "Manifest-Version: 1.0"
  "Premain-Class: capture.CaptureAgent"
  "Can-Redefine-Classes: false"
  "Can-Retransform-Classes: false"
) | Set-Content -Path $mf -Encoding ASCII

& "$jdk\bin\jar.exe" --create --file $jar --manifest $mf -C $out . 2>&1 | Out-String
if ($LASTEXITCODE -ne 0) { Write-Host "JAR FAILED"; exit 1 }
Write-Host "built: $jar ($((Get-Item $jar).Length) bytes)"

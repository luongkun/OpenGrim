$ErrorActionPreference = 'Continue'
$root = "C:\Users\lucif\Downloads\68no1m\Grim 5.0"
$jdk  = "C:\Users\lucif\jdks\jdk-25.0.5.1+2"
$vf   = Join-Path $root "tools\decompiler\vineflower.jar"
$jar  = Join-Path $root "payload\grim-client-5.0.jar"
$out  = Join-Path $root "decompiled"
$log  = Join-Path $root "tools\decompiler\full.log"

# ---- resolve Minecraft/Fabric classpath from the launcher argfile ----
# The argfile quotes every token, so the switch is the literal line "-cp"
# (with quotes) followed by the semicolon-joined classpath on the next line.
$cp = $null
$argsFile = Join-Path $root "run\launch.args"
$lines = Get-Content $argsFile
for ($i = 0; $i -lt $lines.Count; $i++) {
    $t = $lines[$i].Trim('"')
    if ($t -eq '-cp' -and ($i + 1) -lt $lines.Count) {
        $cp = $lines[$i + 1].Trim('"')
        break
    }
}
if (-not $cp) { throw "could not resolve -cp from $argsFile" }
Write-Host "classpath entries: $($cp.Split(';').Count)"

Remove-Item $out -Recurse -Force -ErrorAction SilentlyContinue
New-Item -ItemType Directory -Force -Path $out | Out-Null

$vfArgs = @(
    '-jar', $vf,
    '-e', $cp,
    '--decompile-generics',
    '--inline-simple-lambdas',
    '-jrt',
    '--remove-synthetic',
    $jar, $out
)

Write-Host "running vineflower (full jar, with MC classpath)..."
& "$jdk\bin\java.exe" -Xmx8G @vfArgs *> $log
Write-Host "exit=$LASTEXITCODE"

$files = Get-ChildItem $out -Recurse -File -Filter *.java -ErrorAction SilentlyContinue
Write-Host "JAVA FILES : $($files.Count)"
Write-Host "TOTAL SIZE : $([math]::Round(($files | Measure-Object Length -Sum).Sum/1MB,1)) MB"
$lg = Get-Content $log
Write-Host "methods failed   : $(($lg | Select-String -Pattern "couldn't be decompiled").Count)"
Write-Host "classes partial  : $(($lg | Select-String -Pattern "couldn't be fully decompiled").Count)"
Write-Host "errors           : $(($lg | Select-String -Pattern '^ERROR').Count)"

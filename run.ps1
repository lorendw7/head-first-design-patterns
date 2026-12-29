# Usage:  .\run.ps1 01          run Main of chapter 01
#         .\run.ps1 check 01    check your exercise of chapter 01
param([Parameter(Mandatory = $true)][string]$Action, [string]$Chapter)
Set-Location $PSScriptRoot

if ($Action -eq 'check') { $class = 'ExerciseCheck' } else { $class = 'Main'; $Chapter = $Action }
$dir = Get-ChildItem src -Directory -Filter "ch$($Chapter.PadLeft(2,'0'))_*" | Select-Object -First 1
if (-not $Chapter -or -not $dir) { Write-Host "No such chapter: $Chapter"; exit 1 }

javac -encoding UTF-8 -d out -sourcepath src "src/$($dir.Name)/$class.java"
if ($LASTEXITCODE -ne 0) { exit 1 }
java -cp out "$($dir.Name).$class"
exit $LASTEXITCODE

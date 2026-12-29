# Usage:  .\run.ps1 check 01                        check your exercise of chapter 01
#         .\run.ps1 book strategy.MiniDuckSimulator run a class of the book's code
param(
    [Parameter(Mandatory = $true)][ValidateSet('check', 'book')][string]$Action,
    [Parameter(Mandatory = $true)][string]$Target
)
Set-Location $PSScriptRoot

if ($Action -eq 'check') {
    $dir = Get-ChildItem src -Directory -Filter "ch$($Target.PadLeft(2,'0'))_*" | Select-Object -First 1
    if (-not $dir) { Write-Host "No such chapter: $Target"; exit 1 }
    $source = 'src'; $out = 'out'
    $main = "$($dir.Name).ExerciseCheck"
} else {
    $source = 'book/src'; $out = 'out/book'
    $main = "headfirst.designpatterns.$Target"
    if (-not (Test-Path $source)) { Write-Host 'Book code missing, see README.md'; exit 1 }
}

javac -encoding UTF-8 -d $out -sourcepath $source "$source/$($main.Replace('.', '/')).java"
if ($LASTEXITCODE -ne 0) { exit 1 }
java -cp $out $main
exit $LASTEXITCODE

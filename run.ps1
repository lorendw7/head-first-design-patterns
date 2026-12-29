# Usage:  .\run.ps1 01          run the example of chapter 01
#         .\run.ps1 check 01    check your exercise of chapter 01
#         .\run.ps1 all         run all examples
param([Parameter(Mandatory = $true)][string]$Action, [string]$Chapter)
Set-Location $PSScriptRoot

function Invoke-Chapter([string]$Dir, [string]$Main) {
    javac -encoding UTF-8 -d out -sourcepath src "src/$Dir/$Main.java"
    if ($LASTEXITCODE -ne 0) { exit 1 }
    Write-Host "== $Dir $Main"
    java -cp out "$Dir.$Main"
    if ($LASTEXITCODE -ne 0) { exit 1 }
}

function Find-Chapter([string]$Number) {
    $dir = Get-ChildItem src -Directory -Filter "ch$($Number.PadLeft(2,'0'))_*" | Select-Object -First 1
    if (-not $dir) { Write-Host "No such chapter: $Number"; exit 1 }
    $dir.Name
}

if ($Action -eq 'all') {
    Get-ChildItem src -Directory -Filter 'ch*' | ForEach-Object { Invoke-Chapter $_.Name 'Example' }
} elseif ($Action -eq 'check') {
    Invoke-Chapter (Find-Chapter $Chapter) 'ExerciseCheck'
} else {
    Invoke-Chapter (Find-Chapter $Action) 'Example'
}

#!/usr/bin/env bash
# Usage: ./run.sh 01 | ./run.sh check 01
set -euo pipefail
cd "$(dirname "$0")"
usage="usage: ./run.sh 01 | check 01"

class=Main; chapter="${1:?$usage}"
if [ "$1" = check ]; then class=ExerciseCheck; chapter="${2:?$usage}"; fi
dir="$(basename src/ch"$(printf '%02d' "$((10#$chapter))")"_*)"

javac -encoding UTF-8 -d out -sourcepath src "src/$dir/$class.java"
java -cp out "$dir.$class"

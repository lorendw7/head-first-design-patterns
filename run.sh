#!/usr/bin/env bash
# Usage: ./run.sh 01 | ./run.sh check 01 | ./run.sh all
set -euo pipefail
cd "$(dirname "$0")"

run() {
    javac -encoding UTF-8 -d out -sourcepath src "src/$1/$2.java"
    echo "== $1 $2"
    java -cp out "$1.$2"
}
find_chapter() { basename src/ch"$(printf '%02d' "$((10#$1))")"_*; }

case "${1:?usage: ./run.sh 01 | check 01 | all}" in
    all)   for d in src/ch*; do run "$(basename "$d")" Example; done ;;
    check) run "$(find_chapter "$2")" ExerciseCheck ;;
    *)     run "$(find_chapter "$1")" Example ;;
esac

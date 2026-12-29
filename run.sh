#!/usr/bin/env bash
# Usage: ./run.sh check 01 | ./run.sh book strategy.MiniDuckSimulator
set -euo pipefail
cd "$(dirname "$0")"
usage="usage: ./run.sh check 01 | book strategy.MiniDuckSimulator"
target="${2:?$usage}"

case "${1:?$usage}" in
    check) source=src; out=out
           main="$(basename src/ch"$(printf '%02d' "$((10#$target))")"_*).ExerciseCheck" ;;
    book)  source=book/src; out=out/book
           main="headfirst.designpatterns.$target" ;;
    *)     echo "$usage" >&2; exit 1 ;;
esac

javac -encoding UTF-8 -d "$out" -sourcepath "$source" "$source/${main//.//}.java"
java -cp "$out" "$main"

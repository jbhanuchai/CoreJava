#!/bin/bash
set -e
cd "$(dirname "$0")"
mkdir -p out
javac -d out Q*.java
for file in Q*.java; do
    class=${file%.java}
    echo "========== $class =========="
    if [[ "$class" == Q08_* ]]; then
        printf 'Hello Java\n' | java -cp out "$class"
    else
        java -cp out "$class"
    fi
    echo
done

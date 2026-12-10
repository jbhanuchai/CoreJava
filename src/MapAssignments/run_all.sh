#!/bin/bash
set -e
cd "$(dirname "$0")"
BUILD_DIR=$(mktemp -d)
trap 'rm -rf "$BUILD_DIR"' EXIT
javac -d "$BUILD_DIR" */*.java
for folder in HashMapExercises TreeMapExercises; do
    for file in "$folder"/Q*.java; do
        class=$(basename "$file" .java)
        echo "========== $folder.$class =========="
        java -cp "$BUILD_DIR" "MapAssignments.$folder.$class"
        echo
    done
done

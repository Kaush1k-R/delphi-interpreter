#!/bin/bash
# Build script for Delphi Interpreter

set -e
SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
PROJECT_DIR="$(dirname "$SCRIPT_DIR")"
ANTLR_JAR="$PROJECT_DIR/lib/antlr-4.11.1-complete.jar"

echo "=== Step 1: Generate ANTLR4 Parser and Lexer ==="
java -jar "$ANTLR_JAR" -package interpreter \
    -o "$PROJECT_DIR/src/main/java/interpreter/generated" \
    "$PROJECT_DIR/src/main/antlr4/Delphi.g4"

echo "=== Step 2: Compile Java Sources ==="
mkdir -p "$PROJECT_DIR/out"
javac -encoding UTF-8 -cp "$ANTLR_JAR" \
    "$PROJECT_DIR/src/main/java/interpreter/generated/"*.java \
    "$PROJECT_DIR/src/main/java/interpreter/"*.java \
    -d "$PROJECT_DIR/out"

echo "=== Build Complete ==="
echo "Run tests with: bash scripts/run_tests.sh"

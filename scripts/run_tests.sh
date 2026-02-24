#!/bin/bash
# Run all test cases for the Delphi Interpreter

SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
PROJECT_DIR="$(dirname "$SCRIPT_DIR")"
CP="$PROJECT_DIR/out:$PROJECT_DIR/lib/antlr-4.11.1-complete.jar"
RUN="java -cp $CP interpreter.Main"
TESTS="$PROJECT_DIR/src/test/delphi"
PASS=0; FAIL=0

run_test() {
    local name="$1"
    local file="$2"
    local input="${3:-}"
    echo "--- $name ---"
    if [ -n "$input" ]; then
        echo "$input" | $RUN "$file"
    else
        $RUN "$file"
    fi
    if [ $? -eq 0 ]; then
        echo "[PASS] $name"; ((PASS++))
    else
        echo "[FAIL] $name"; ((FAIL++))
    fi
    echo ""
}

run_test "Test 1: Basic Class"              "$TESTS/test1_basic_class.pas"
run_test "Test 2: Encapsulation"            "$TESTS/test2_encapsulation.pas"
run_test "Test 3: Methods and Functions"    "$TESTS/test3_methods_and_functions.pas"
run_test "Test 4: Constructor/Destructor"   "$TESTS/test4_constructor_destructor.pas" "25"

echo "=================================="
echo "Results: $PASS passed, $FAIL failed"

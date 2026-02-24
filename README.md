# Delphi Interpreter

A Pascal/Delphi interpreter built with ANTLR4 and Java.

## Features

- **ANTLR4 Grammar** (`src/main/antlr4/Delphi.g4`) - extends Pascal with:
  - Class declarations with interface/implementation separation
  - Constructors (`Constructor ClassName.Create(...)`) and Destructors (`Destructor ClassName.Destroy`)
  - Encapsulation: `private`, `protected`, `public` visibility sections
  - Methods (procedures and functions) with `Self` reference
  - `Result` keyword for function return values

- **Java Interpreter** walks the AST via ANTLR4's Listener pattern:
  - `DelphiInterpreter.java` — main AST walker
  - `DelphiObject.java` — runtime class instance representation
  - `ClassDefinition.java` — class metadata (fields, methods, vis)
  - `Environment.java` — lexical scoping / symbol table
  - `EchoVisitor.java` — AST echo/dump for debugging

- **I/O**: `WriteLn`, `Write`, `ReadLn` for integer and string terminal I/O

## Requirements

- Java 17+
- ANTLR 4.11.1 (included in `lib/`)

## Build

```bash
bash scripts/build.sh
```

## Run

```bash
java -cp "out:lib/antlr-4.11.1-complete.jar" interpreter.Main <file.pas>
java -cp "out:lib/antlr-4.11.1-complete.jar" interpreter.Main <file.pas> --echo
```

## Test

```bash
bash scripts/run_tests.sh
```

## Test Cases

| File | Tests |
|------|-------|
| `test1_basic_class.pas` | Class declaration, constructor, public fields, `WriteLn` |
| `test2_encapsulation.pas` | Private fields, public getters/setters, `Destructor` |
| `test3_methods_and_functions.pas` | `Procedure` / `Function`, `Result`, loops, recursion |
| `test4_constructor_destructor.pas` | Constructor/Destructor lifecycle, `ReadLn` I/O |

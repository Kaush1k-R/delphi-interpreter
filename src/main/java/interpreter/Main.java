package interpreter;

import interpreter.*;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;

import java.io.*;
import java.nio.file.*;

/**
 * Entry point for the Delphi Interpreter.
 *
 * Usage:
 *   java -cp <classpath> interpreter.Main <source.pas>  [--echo]
 *
 * Flags:
 *   --echo   Print AST echo before executing
 */
public class Main {

    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("Usage: java interpreter.Main <source.pas> [--echo]");
            System.exit(1);
        }

        String filename = args[0];
        boolean echoMode = args.length > 1 && args[1].equalsIgnoreCase("--echo");

        String source;
        try {
            source = new String(Files.readAllBytes(Paths.get(filename)));
        } catch (IOException e) {
            System.err.println("Error reading file: " + filename);
            System.exit(1);
            return;
        }

        // ---- Lex ----
        CharStream charStream = CharStreams.fromString(source);
        DelphiLexer lexer = new DelphiLexer(charStream);
        lexer.removeErrorListeners();
        lexer.addErrorListener(new ErrorListener(filename));

        // ---- Parse ----
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        DelphiParser parser = new DelphiParser(tokens);
        parser.removeErrorListeners();
        parser.addErrorListener(new ErrorListener(filename));

        DelphiParser.ProgramContext tree = parser.program();

        // ---- Echo (optional) ----
        if (echoMode) {
            System.out.println("=== AST Echo for: " + filename + " ===");
            ParseTreeWalker walker = new ParseTreeWalker();
            EchoVisitor echo = new EchoVisitor();
            walker.walk(echo, tree);
            System.out.println("==========================================");
            System.out.println();
        }

        // ---- Interpret ----
        DelphiInterpreter interpreter = new DelphiInterpreter();
        interpreter.interpret(tree);
    }

    // ---- Custom error listener ----
    static class ErrorListener extends BaseErrorListener {
        private final String filename;

        ErrorListener(String filename) {
            this.filename = filename;
        }

        @Override
        public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol,
                                int line, int charPositionInLine, String msg,
                                RecognitionException e) {
            System.err.println("[Syntax Error] " + filename + ":" + line + ":" + charPositionInLine + " - " + msg);
            System.exit(1);
        }
    }
}

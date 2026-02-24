package interpreter;

import interpreter.*;

/**
 * Walks the AST and echoes the program structure in human-readable form.
 */
public class EchoVisitor extends DelphiBaseListener {

    private int indent = 0;

    private void print(String msg) {
        System.out.println("  ".repeat(indent) + msg);
    }

    @Override public void enterProgram(DelphiParser.ProgramContext ctx) {
        print("PROGRAM: " + ctx.programHeading().identifier().getText());
    }

    @Override public void enterClassDeclarationPart(DelphiParser.ClassDeclarationPartContext ctx) {
        print("CLASS: " + ctx.identifier(0).getText());
        indent++;
    }

    @Override public void exitClassDeclarationPart(DelphiParser.ClassDeclarationPartContext ctx) {
        indent--;
        print("END CLASS: " + ctx.identifier(0).getText());
    }

    @Override public void enterVisibilityModifier(DelphiParser.VisibilityModifierContext ctx) {
        print("[" + ctx.getText().toUpperCase() + "]");
    }

    @Override public void enterFieldDeclaration(DelphiParser.FieldDeclarationContext ctx) {
        print("FIELD: " + ctx.identifierList().getText() + " : " + ctx.typeDenoter().getText());
    }

    @Override public void enterConstructorSignature(DelphiParser.ConstructorSignatureContext ctx) {
        print("CONSTRUCTOR DECL: " + ctx.methodName().getText());
    }

    @Override public void enterDestructorSignature(DelphiParser.DestructorSignatureContext ctx) {
        print("DESTRUCTOR DECL: " + ctx.methodName().getText());
    }

    @Override public void enterConstructorImpl(DelphiParser.ConstructorImplContext ctx) {
        print("CONSTRUCTOR IMPL: " + ctx.qualifiedIdentifier().getText());
        indent++;
    }

    @Override public void exitConstructorImpl(DelphiParser.ConstructorImplContext ctx) {
        indent--;
    }

    @Override public void enterDestructorImpl(DelphiParser.DestructorImplContext ctx) {
        print("DESTRUCTOR IMPL: " + ctx.qualifiedIdentifier().getText());
        indent++;
    }

    @Override public void exitDestructorImpl(DelphiParser.DestructorImplContext ctx) {
        indent--;
    }

    @Override public void enterProcedureImpl(DelphiParser.ProcedureImplContext ctx) {
        print("PROCEDURE: " + ctx.qualifiedIdentifier().getText());
        indent++;
    }

    @Override public void exitProcedureImpl(DelphiParser.ProcedureImplContext ctx) {
        indent--;
    }

    @Override public void enterFunctionImpl(DelphiParser.FunctionImplContext ctx) {
        print("FUNCTION: " + ctx.qualifiedIdentifier().getText() + " : " + ctx.typeDenoter().getText());
        indent++;
    }

    @Override public void exitFunctionImpl(DelphiParser.FunctionImplContext ctx) {
        indent--;
    }

    @Override public void enterVarDeclaration(DelphiParser.VarDeclarationContext ctx) {
        print("VAR: " + ctx.identifierList().getText() + " : " + ctx.typeDenoter().getText());
    }

    @Override public void enterAssignmentStatement(DelphiParser.AssignmentStatementContext ctx) {
        print("ASSIGN: " + ctx.variable().getText() + " := " + ctx.expression().getText());
    }

    @Override public void enterWritelnStatement(DelphiParser.WritelnStatementContext ctx) {
        print("WRITELN(" + (ctx.expressionList() != null ? ctx.expressionList().getText() : "") + ")");
    }

    @Override public void enterWriteStatement(DelphiParser.WriteStatementContext ctx) {
        print("WRITE(" + (ctx.expressionList() != null ? ctx.expressionList().getText() : "") + ")");
    }

    @Override public void enterReadlnStatement(DelphiParser.ReadlnStatementContext ctx) {
        print("READLN(" + (ctx.variableList() != null ? ctx.variableList().getText() : "") + ")");
    }

    @Override public void enterIfStatement(DelphiParser.IfStatementContext ctx) {
        print("IF: " + ctx.expression().getText());
        indent++;
    }

    @Override public void exitIfStatement(DelphiParser.IfStatementContext ctx) {
        indent--;
    }

    @Override public void enterWhileStatement(DelphiParser.WhileStatementContext ctx) {
        print("WHILE: " + ctx.expression().getText());
        indent++;
    }

    @Override public void exitWhileStatement(DelphiParser.WhileStatementContext ctx) {
        indent--;
    }

    @Override public void enterForStatement(DelphiParser.ForStatementContext ctx) {
        print("FOR: " + ctx.identifier().getText() + " := " +
              ctx.expression(0).getText() + " TO " + ctx.expression(1).getText());
        indent++;
    }

    @Override public void exitForStatement(DelphiParser.ForStatementContext ctx) {
        indent--;
    }

    @Override public void enterCreateObjectStatement(DelphiParser.CreateObjectStatementContext ctx) {
        print("CREATE: " + ctx.variable().getText() + " := " + ctx.identifier().getText() + ".Create");
    }

    @Override public void enterFreeStatement(DelphiParser.FreeStatementContext ctx) {
        print("FREE: " + ctx.variable().getText());
    }

    @Override public void enterMethodCall(DelphiParser.MethodCallContext ctx) {
        print("METHOD CALL: " + ctx.variable().getText() + "." + ctx.identifier().getText());
    }
}

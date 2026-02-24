package interpreter;

import interpreter.*;
import java.util.*;

/**
 * Main interpreter: walks the ANTLR parse tree and executes the Delphi program.
 *
 * Supports:
 *   - Classes with public/protected/private fields and methods
 *   - Constructors (Create) and Destructors (Free)
 *   - Encapsulation: private/protected field access enforcement
 *   - Inheritance: subclass inherits fields and methods from parent;
 *                  subclass methods override parent methods
 *   - Interfaces: declared with Interface keyword; classes implement them;
 *                 validated at object creation time
 *   - Integer I/O via WriteLn, Write, ReadLn
 *   - Control flow: if/then/else, while, for
 */
public class DelphiInterpreter {

    private final Map<String, ClassDefinition>     classRegistry     = new HashMap<>();
    private final Map<String, InterfaceDefinition> interfaceRegistry = new HashMap<>();
    private final Environment globalEnv = new Environment();
    private final Scanner scanner = new Scanner(System.in);

    // ================================================================
    // Entry Point
    // ================================================================

    public void interpret(DelphiParser.ProgramContext ctx) {
        processBlock(ctx.block());
    }

    // ================================================================
    // Block: 3-pass setup then execute
    // ================================================================

    private void processBlock(DelphiParser.BlockContext ctx) {
        // Pass 1: register interfaces
        for (DelphiParser.DeclarationPartContext dp : ctx.declarationPart()) {
            if (dp.interfaceDeclarationPart() != null)
                registerInterface(dp.interfaceDeclarationPart());
        }
        // Pass 2: register class declarations (fields + parent/interface refs)
        for (DelphiParser.DeclarationPartContext dp : ctx.declarationPart()) {
            if (dp.classDeclarationPart() != null)
                registerClass(dp.classDeclarationPart());
        }
        // Pass 3: register method implementations (bodies)
        for (DelphiParser.DeclarationPartContext dp : ctx.declarationPart()) {
            if (dp.implementationPart() != null)
                registerImplementations(dp.implementationPart());
        }
        // Validate all classes implement their declared interfaces
        validateInterfaces();
        // Declare global variables
        for (DelphiParser.DeclarationPartContext dp : ctx.declarationPart()) {
            if (dp.varDeclarationPart() != null)
                declareVars(dp.varDeclarationPart(), globalEnv);
        }
        // Execute main body
        executeCompoundStatement(ctx.compoundStatement(), globalEnv);
    }

    // ================================================================
    // Interface Registration
    // ================================================================

    private void registerInterface(DelphiParser.InterfaceDeclarationPartContext ctx) {
        String name = ctx.identifier().getText();
        InterfaceDefinition idef = new InterfaceDefinition(name);
        for (DelphiParser.InterfaceMethodSignatureContext sig : ctx.interfaceBody().interfaceMethodSignature()) {
            if (sig instanceof DelphiParser.InterfaceProcedureSignatureContext) {
                idef.addMethod(((DelphiParser.InterfaceProcedureSignatureContext) sig).identifier().getText(),
                               false, null);
            } else if (sig instanceof DelphiParser.InterfaceFunctionSignatureContext) {
                DelphiParser.InterfaceFunctionSignatureContext fs =
                    (DelphiParser.InterfaceFunctionSignatureContext) sig;
                idef.addMethod(fs.identifier().getText(), true, fs.typeDenoter().getText());
            }
        }
        interfaceRegistry.put(name.toLowerCase(), idef);
    }

    // ================================================================
    // Class Registration
    // ================================================================

    private void registerClass(DelphiParser.ClassDeclarationPartContext ctx) {
        String className = ctx.identifier(0).getText();
        ClassDefinition cd = new ClassDefinition(className);

        // Parent class (inheritance)
        // Grammar: TYPE Foo = CLASS (ParentName) ...
        // The first identifier() is the class name, second (if inside parens) is parent
        if (ctx.identifier().size() > 1) {
            cd.setParentClassName(ctx.identifier(1).getText());
        }

        // Implemented interfaces
        if (ctx.IMPLEMENTS() != null && ctx.identifierList() != null) {
            for (DelphiParser.IdentifierContext id : ctx.identifierList().identifier()) {
                cd.addImplementedInterface(id.getText());
            }
        }

        // Fields and member signatures
        ClassDefinition.Visibility currentVis = ClassDefinition.Visibility.PUBLIC;
        for (DelphiParser.VisibilitySectionContext section : ctx.classBody().visibilitySection()) {
            if (section.visibilityModifier() != null) {
                String mod = section.visibilityModifier().getText().toLowerCase();
                switch (mod) {
                    case "private":   currentVis = ClassDefinition.Visibility.PRIVATE;   break;
                    case "protected": currentVis = ClassDefinition.Visibility.PROTECTED; break;
                    default:          currentVis = ClassDefinition.Visibility.PUBLIC;    break;
                }
            }
            for (DelphiParser.MemberDeclarationContext member : section.memberDeclaration()) {
                if (member.fieldDeclaration() != null) {
                    String type = member.fieldDeclaration().typeDenoter().getText();
                    for (DelphiParser.IdentifierContext id : member.fieldDeclaration().identifierList().identifier()) {
                        cd.addField(id.getText(), type, currentVis);
                    }
                }
                // Method signatures are forward declarations; bodies come in implementationPart
            }
        }
        classRegistry.put(className.toLowerCase(), cd);
    }

    // ================================================================
    // Method Implementation Registration
    // ================================================================

    private void registerImplementations(DelphiParser.ImplementationPartContext ctx) {
        for (DelphiParser.MethodImplementationContext impl : ctx.methodImplementation()) {
            DelphiParser.QualifiedIdentifierContext qi;
            String className, methodName;

            if (impl instanceof DelphiParser.ProcedureImplContext) {
                qi = ((DelphiParser.ProcedureImplContext) impl).qualifiedIdentifier();
                className  = qi.identifier().getText();
                methodName = qi.methodName().getText();
                requireClass(className).addMethod(methodName, impl,
                    ClassDefinition.Visibility.PUBLIC, false, null);

            } else if (impl instanceof DelphiParser.FunctionImplContext) {
                qi = ((DelphiParser.FunctionImplContext) impl).qualifiedIdentifier();
                className  = qi.identifier().getText();
                methodName = qi.methodName().getText();
                String ret = ((DelphiParser.FunctionImplContext) impl).typeDenoter().getText();
                requireClass(className).addMethod(methodName, impl,
                    ClassDefinition.Visibility.PUBLIC, true, ret);

            } else if (impl instanceof DelphiParser.ConstructorImplContext) {
                DelphiParser.ConstructorImplContext c = (DelphiParser.ConstructorImplContext) impl;
                qi = c.qualifiedIdentifier();
                requireClass(qi.identifier().getText())
                    .setConstructorWithParams(c.methodBody(), c.formalParameterList());

            } else if (impl instanceof DelphiParser.DestructorImplContext) {
                DelphiParser.DestructorImplContext d = (DelphiParser.DestructorImplContext) impl;
                qi = d.qualifiedIdentifier();
                requireClass(qi.identifier().getText())
                    .setDestructor(qi.methodName().getText(), d.methodBody());
            }
        }
    }

    // ================================================================
    // Interface Validation
    // ================================================================

    private void validateInterfaces() {
        for (ClassDefinition cd : classRegistry.values()) {
            for (String ifaceName : cd.getImplementedInterfaces()) {
                InterfaceDefinition idef = interfaceRegistry.get(ifaceName.toLowerCase());
                if (idef == null)
                    throw new RuntimeException("Interface '" + ifaceName + "' not found");
                idef.validate(cd, classRegistry);
            }
        }
    }

    // ================================================================
    // Helpers
    // ================================================================

    private ClassDefinition requireClass(String name) {
        ClassDefinition cd = classRegistry.get(name.toLowerCase());
        if (cd == null) throw new RuntimeException("Unknown class: " + name);
        return cd;
    }

    private void declareVars(DelphiParser.VarDeclarationPartContext ctx, Environment env) {
        for (DelphiParser.VarDeclarationContext vd : ctx.varDeclaration()) {
            String type = vd.typeDenoter().getText();
            for (DelphiParser.IdentifierContext id : vd.identifierList().identifier()) {
                env.define(id.getText(), defaultValueForType(type));
            }
        }
    }

    // ================================================================
    // Inheritance: method and field lookup walk up parent chain
    // ================================================================

    /**
     * Looks up a method by walking up the class hierarchy.
     * Child methods override parent methods (most-derived first).
     */
    private ClassDefinition.MethodInfo resolveMethod(ClassDefinition cd, String methodName) {
        ClassDefinition current = cd;
        while (current != null) {
            ClassDefinition.MethodInfo mi = current.getOwnMethod(methodName);
            if (mi != null) return mi;
            String parentName = current.getParentClassName();
            current = parentName != null ? classRegistry.get(parentName.toLowerCase()) : null;
        }
        return null;
    }

    /**
     * Looks up a field by walking up the class hierarchy.
     */
    private ClassDefinition resolveFieldOwner(ClassDefinition cd, String fieldName) {
        ClassDefinition current = cd;
        while (current != null) {
            if (current.hasField(fieldName)) return current;
            String parentName = current.getParentClassName();
            current = parentName != null ? classRegistry.get(parentName.toLowerCase()) : null;
        }
        return null;
    }

    // ================================================================
    // Statement Execution
    // ================================================================

    private void executeCompoundStatement(DelphiParser.CompoundStatementContext ctx, Environment env) {
        for (DelphiParser.StatementContext stmt : ctx.statementList().statement())
            executeStatement(stmt, env);
    }

    private void executeStatement(DelphiParser.StatementContext stmt, Environment env) {
        if      (stmt.assignmentStatement()   != null) executeAssignment(stmt.assignmentStatement(), env);
        else if (stmt.procedureStatement()    != null) executeProcedureStatement(stmt.procedureStatement(), env);
        else if (stmt.compoundStatement()     != null) executeCompoundStatement(stmt.compoundStatement(), env);
        else if (stmt.ifStatement()           != null) executeIf(stmt.ifStatement(), env);
        else if (stmt.whileStatement()        != null) executeWhile(stmt.whileStatement(), env);
        else if (stmt.forStatement()          != null) executeFor(stmt.forStatement(), env);
        else if (stmt.createObjectStatement() != null) executeCreateObject(stmt.createObjectStatement(), env);
        else if (stmt.freeStatement()         != null) executeFree(stmt.freeStatement(), env);
        // emptyStatement: no-op
    }

    private void executeAssignment(DelphiParser.AssignmentStatementContext ctx, Environment env) {
        setVariable(ctx.variable(), evaluateExpression(ctx.expression(), env), env);
    }

    private void setVariable(DelphiParser.VariableContext varCtx, Object value, Environment env) {
        if (!(varCtx instanceof DelphiParser.FieldAccessContext))
            throw new RuntimeException("Unsupported variable kind for assignment");
        List<DelphiParser.IdentifierContext> ids = ((DelphiParser.FieldAccessContext) varCtx).identifier();
        if (ids.size() == 1) {
            String name = ids.get(0).getText();
            if (name.equalsIgnoreCase("Result") && env.isDefined("__result__"))
                env.set("__result__", value);
            else
                env.set(name, value);
        } else {
            // obj.field := value
            DelphiObject dobj = resolveObjectChain(ids, 0, ids.size() - 2, env);
            String fieldName = ids.get(ids.size() - 1).getText();
            checkFieldAccess(dobj, fieldName, env);
            dobj.setField(fieldName, value);
        }
    }

    // ================================================================
    // Procedure / Method Statements
    // ================================================================

    private void executeProcedureStatement(DelphiParser.ProcedureStatementContext ctx, Environment env) {
        if      (ctx instanceof DelphiParser.WritelnStatementContext)      executeWriteln((DelphiParser.WritelnStatementContext) ctx, env);
        else if (ctx instanceof DelphiParser.WriteStatementContext)        executeWrite((DelphiParser.WriteStatementContext) ctx, env);
        else if (ctx instanceof DelphiParser.ReadlnStatementContext)       executeReadln((DelphiParser.ReadlnStatementContext) ctx, env);
        else if (ctx instanceof DelphiParser.MethodCallContext)            executeMethodCallStmt((DelphiParser.MethodCallContext) ctx, env);
        else if (ctx instanceof DelphiParser.SimpleProcedureCallContext)
            System.err.println("[Warning] Unknown procedure: " +
                ((DelphiParser.SimpleProcedureCallContext) ctx).identifier().getText());
    }

    private void executeWriteln(DelphiParser.WritelnStatementContext ctx, Environment env) {
        StringBuilder sb = new StringBuilder();
        if (ctx.expressionList() != null)
            for (DelphiParser.ExpressionContext e : ctx.expressionList().expression())
                sb.append(valueToString(evaluateExpression(e, env)));
        System.out.println(sb);
    }

    private void executeWrite(DelphiParser.WriteStatementContext ctx, Environment env) {
        if (ctx.expressionList() != null)
            for (DelphiParser.ExpressionContext e : ctx.expressionList().expression())
                System.out.print(valueToString(evaluateExpression(e, env)));
    }

    private void executeReadln(DelphiParser.ReadlnStatementContext ctx, Environment env) {
        if (ctx.variableList() != null) {
            for (DelphiParser.VariableContext var : ctx.variableList().variable()) {
                String line = scanner.hasNextLine() ? scanner.nextLine().trim() : "0";
                Object val;
                try   { val = Integer.parseInt(line); }
                catch (NumberFormatException e) { val = line; }
                setVariable(var, val, env);
            }
        } else {
            if (scanner.hasNextLine()) scanner.nextLine();
        }
    }

    private void executeMethodCallStmt(DelphiParser.MethodCallContext ctx, Environment env) {
        Object obj = resolveVariable(ctx.variable(), env);
        if (!(obj instanceof DelphiObject))
            throw new RuntimeException("Cannot call method on non-object: " + ctx.variable().getText());
        callMethod((DelphiObject) obj, ctx.identifier().getText(),
                   evaluateActualParams(ctx.actualParameterList(), env), env);
    }

    // ================================================================
    // Control Flow
    // ================================================================

    private void executeIf(DelphiParser.IfStatementContext ctx, Environment env) {
        if (isTruthy(evaluateExpression(ctx.expression(), env)))
            executeStatement(ctx.statement(0), env);
        else if (ctx.statement().size() > 1)
            executeStatement(ctx.statement(1), env);
    }

    private void executeWhile(DelphiParser.WhileStatementContext ctx, Environment env) {
        while (isTruthy(evaluateExpression(ctx.expression(), env)))
            executeStatement(ctx.statement(), env);
    }

    private void executeFor(DelphiParser.ForStatementContext ctx, Environment env) {
        String varName = ctx.identifier().getText();
        int start = toInt(evaluateExpression(ctx.expression(0), env));
        int end   = toInt(evaluateExpression(ctx.expression(1), env));
        if (!env.isDefined(varName)) env.define(varName, start);
        if (ctx.DOWNTO() == null) {
            for (int i = start; i <= end; i++) { env.set(varName, i); executeStatement(ctx.statement(), env); }
        } else {
            for (int i = start; i >= end; i--) { env.set(varName, i); executeStatement(ctx.statement(), env); }
        }
    }

    // ================================================================
    // Object Creation / Destruction
    // ================================================================

    private void executeCreateObject(DelphiParser.CreateObjectStatementContext ctx, Environment env) {
        String className = ctx.identifier().getText();
        ClassDefinition cd = requireClass(className);

        // Build object — allocate fields from entire ancestor chain
        DelphiObject obj = new DelphiObject(cd, classRegistry);

        // Call constructor chain: parent first, then child
        List<Object> args = evaluateActualParams(ctx.actualParameterList(), env);
        callConstructorChain(obj, cd, args, env);

        // Validate interface contracts
        for (String ifaceName : cd.getImplementedInterfaces()) {
            InterfaceDefinition idef = interfaceRegistry.get(ifaceName.toLowerCase());
            if (idef != null) idef.validate(cd, classRegistry);
        }

        setVariable(ctx.variable(), obj, env);
    }

    private void executeFree(DelphiParser.FreeStatementContext ctx, Environment env) {
        Object obj = resolveVariable(ctx.variable(), env);
        if (obj instanceof DelphiObject) {
            DelphiObject dobj = (DelphiObject) obj;
            // Call destructor chain: child first, then parent
            callDestructorChain(dobj, dobj.getClassDef(), env);
        }
        setVariable(ctx.variable(), null, env);
    }

    // ================================================================
    // Constructor / Destructor Chain (inheritance)
    // ================================================================

    private void callConstructorChain(DelphiObject obj, ClassDefinition cd,
                                       List<Object> args, Environment callerEnv) {
        // Walk up to root, collect chain
        List<ClassDefinition> chain = new ArrayList<>();
        ClassDefinition cur = cd;
        while (cur != null) {
            chain.add(cur);
            cur = cur.hasParent() ? classRegistry.get(cur.getParentClassName().toLowerCase()) : null;
        }
        // Call parent constructors first (no args), then child constructor with args
        for (int i = chain.size() - 1; i >= 0; i--) {
            ClassDefinition c = chain.get(i);
            if (c.getConstructorBody() != null) {
                Environment env = new Environment(globalEnv);
                env.define("Self", obj);
                List<Object> ctorArgs = (i == 0) ? args : new ArrayList<>();
                bindFormalParams(c.getConstructorParams(null), ctorArgs, env);
                executeMethodBodyCtx(c.getConstructorBody(), env);
            }
        }
    }

    private void callDestructorChain(DelphiObject obj, ClassDefinition cd, Environment callerEnv) {
        // Child destructor first, then parent
        ClassDefinition cur = cd;
        while (cur != null) {
            if (cur.getDestructorBody() != null) {
                Environment env = new Environment(globalEnv);
                env.define("Self", obj);
                executeMethodBodyCtx(cur.getDestructorBody(), env);
            }
            cur = cur.hasParent() ? classRegistry.get(cur.getParentClassName().toLowerCase()) : null;
        }
    }

    // ================================================================
    // Method Invocation (with inheritance override resolution)
    // ================================================================

    private Object callMethod(DelphiObject obj, String methodName, List<Object> args, Environment callerEnv) {
        ClassDefinition.MethodInfo mi = resolveMethod(obj.getClassDef(), methodName);
        if (mi == null)
            throw new RuntimeException("Method '" + methodName + "' not found on '" +
                obj.getClassDef().getName() + "' or any ancestor");

        Environment methodEnv = new Environment(globalEnv);
        methodEnv.define("Self", obj);
        bindMethodParams(mi.ctx, args, methodEnv);
        if (mi.isFunction)
            methodEnv.define("__result__", defaultValueForType(mi.returnType));

        try {
            executeMethodBodyCtx(getMethodBody(mi.ctx), methodEnv);
        } catch (ReturnException re) {
            return re.getValue();
        }
        return mi.isFunction ? methodEnv.get("__result__") : null;
    }

    private void bindMethodParams(DelphiParser.MethodImplementationContext ctx, List<Object> args, Environment env) {
        DelphiParser.FormalParameterListContext params = null;
        if (ctx instanceof DelphiParser.ProcedureImplContext)
            params = ((DelphiParser.ProcedureImplContext) ctx).formalParameterList();
        else if (ctx instanceof DelphiParser.FunctionImplContext)
            params = ((DelphiParser.FunctionImplContext) ctx).formalParameterList();
        bindFormalParams(params, args, env);
    }

    private void bindFormalParams(DelphiParser.FormalParameterListContext params,
                                   List<Object> args, Environment env) {
        if (params == null) return;
        int idx = 0;
        for (DelphiParser.FormalParameterSectionContext sec : params.formalParameterSection()) {
            String type = sec.typeDenoter().getText();
            for (DelphiParser.IdentifierContext id : sec.identifierList().identifier())
                env.define(id.getText(), idx < args.size() ? args.get(idx++) : defaultValueForType(type));
        }
    }

    private DelphiParser.MethodBodyContext getMethodBody(DelphiParser.MethodImplementationContext ctx) {
        if (ctx instanceof DelphiParser.ProcedureImplContext) return ((DelphiParser.ProcedureImplContext) ctx).methodBody();
        if (ctx instanceof DelphiParser.FunctionImplContext)  return ((DelphiParser.FunctionImplContext)  ctx).methodBody();
        throw new RuntimeException("Cannot get body from: " + ctx.getClass().getSimpleName());
    }

    private void executeMethodBodyCtx(DelphiParser.MethodBodyContext ctx, Environment env) {
        if (ctx.varDeclarationPart() != null) declareVars(ctx.varDeclarationPart(), env);
        executeCompoundStatement(ctx.compoundStatement(), env);
    }

    // ================================================================
    // Encapsulation Check
    // ================================================================

    private void checkFieldAccess(DelphiObject obj, String fieldName, Environment env) {
        // Find which class in the hierarchy owns this field
        ClassDefinition owner = resolveFieldOwner(obj.getClassDef(), fieldName);
        if (owner == null) return; // will throw later when field not found

        ClassDefinition.Visibility vis = owner.getFieldVisibility(fieldName);
        if (vis == null) return;

        // Internal access from within a method of the same class hierarchy is always OK
        Object selfObj = env.isDefined("Self") ? env.get("Self") : null;
        if (selfObj instanceof DelphiObject) {
            ClassDefinition selfClass = ((DelphiObject) selfObj).getClassDef();
            // Allow if selfClass is same as owner or a subclass of owner
            if (isSubclassOrSame(selfClass, owner)) return;
        }

        if (vis == ClassDefinition.Visibility.PRIVATE || vis == ClassDefinition.Visibility.PROTECTED) {
            throw new RuntimeException("Access violation: field '" + fieldName + "' is " +
                vis.name().toLowerCase() + " in class '" + owner.getName() + "'");
        }
    }

    private boolean isSubclassOrSame(ClassDefinition child, ClassDefinition ancestor) {
        ClassDefinition cur = child;
        while (cur != null) {
            if (cur.getName().equalsIgnoreCase(ancestor.getName())) return true;
            cur = cur.hasParent() ? classRegistry.get(cur.getParentClassName().toLowerCase()) : null;
        }
        return false;
    }

    // ================================================================
    // Expression Evaluation
    // ================================================================

    private Object evaluateExpression(DelphiParser.ExpressionContext ctx, Environment env) {
        Object left = evaluateSimpleExpr(ctx.simpleExpression(0), env);
        if (ctx.relationalOperator() != null) {
            Object right = evaluateSimpleExpr(ctx.simpleExpression(1), env);
            return evalRelational(left, ctx.relationalOperator().getText(), right);
        }
        return left;
    }

    private Object evaluateSimpleExpr(DelphiParser.SimpleExpressionContext ctx, Environment env) {
        Object result = evalTerm(ctx.term(0), env);
        for (int i = 0; i < ctx.addingOperator().size(); i++) {
            Object right = evalTerm(ctx.term(i + 1), env);
            result = applyAddOp(result, ctx.addingOperator(i).getText().toLowerCase(), right);
        }
        return result;
    }

    private Object evalTerm(DelphiParser.TermContext ctx, Environment env) {
        Object result = evalSignedFactor(ctx.signedFactor(0), env);
        for (int i = 0; i < ctx.multiplyingOperator().size(); i++) {
            Object right = evalSignedFactor(ctx.signedFactor(i + 1), env);
            result = applyMulOp(result, ctx.multiplyingOperator(i).getText().toLowerCase(), right);
        }
        return result;
    }

    private Object evalSignedFactor(DelphiParser.SignedFactorContext ctx, Environment env) {
        Object val = evalFactor(ctx.factor(), env);
        return ctx.MINUS() != null ? -toInt(val) : val;
    }

    private Object evalFactor(DelphiParser.FactorContext ctx, Environment env) {
        if (ctx instanceof DelphiParser.ObjMethodCallFactorContext) {
            DelphiParser.ObjMethodCallFactorContext mc = (DelphiParser.ObjMethodCallFactorContext) ctx;
            Object obj = resolveVariable(mc.variable(), env);
            if (!(obj instanceof DelphiObject))
                throw new RuntimeException("Cannot call method on non-object: " + mc.variable().getText());
            return callMethod((DelphiObject) obj, mc.identifier().getText(),
                              evaluateActualParams(mc.actualParameterList(), env), env);
        } else if (ctx instanceof DelphiParser.VarFactorContext) {
            return resolveVariable(((DelphiParser.VarFactorContext) ctx).variable(), env);
        } else if (ctx instanceof DelphiParser.ParenFactorContext) {
            return evaluateExpression(((DelphiParser.ParenFactorContext) ctx).expression(), env);
        } else if (ctx instanceof DelphiParser.FuncFactorContext) {
            throw new RuntimeException("Standalone function calls not supported: " +
                ((DelphiParser.FuncFactorContext) ctx).functionDesignator().identifier().getText());
        } else if (ctx instanceof DelphiParser.ConstFactorContext) {
            return evalConstant(((DelphiParser.ConstFactorContext) ctx).unsignedConstant());
        } else if (ctx instanceof DelphiParser.NotFactorContext) {
            return !isTruthy(evalFactor(((DelphiParser.NotFactorContext) ctx).factor(), env));
        }
        throw new RuntimeException("Unknown factor: " + ctx.getClass().getSimpleName());
    }

    private Object resolveVariable(DelphiParser.VariableContext ctx, Environment env) {
        if (ctx instanceof DelphiParser.FieldAccessContext) {
            List<DelphiParser.IdentifierContext> ids = ((DelphiParser.FieldAccessContext) ctx).identifier();
            String first = ids.get(0).getText();
            if (first.equalsIgnoreCase("Result") && env.isDefined("__result__"))
                return env.get("__result__");

            Object obj = env.get(first);
            for (int i = 1; i < ids.size(); i++) {
                String memberName = ids.get(i).getText();
                if (obj instanceof DelphiObject) {
                    DelphiObject dobj = (DelphiObject) obj;
                    // Check if it's a no-arg method call (used as property)
                    if (!dobj.hasField(memberName) && resolveMethod(dobj.getClassDef(), memberName) != null) {
                        obj = callMethod(dobj, memberName, new ArrayList<>(), env);
                    } else {
                        checkFieldAccess(dobj, memberName, env);
                        obj = dobj.getField(memberName);
                    }
                } else {
                    throw new RuntimeException("Cannot access member '" + memberName + "' on: " + obj);
                }
            }
            return obj;
        }
        throw new RuntimeException("Array access not implemented");
    }

    // ================================================================
    // Object chain resolution helper
    // ================================================================

    private DelphiObject resolveObjectChain(List<DelphiParser.IdentifierContext> ids,
                                             int from, int to, Environment env) {
        Object obj = env.get(ids.get(from).getText());
        for (int i = from + 1; i <= to; i++) {
            if (!(obj instanceof DelphiObject))
                throw new RuntimeException("Expected object at: " + ids.get(i).getText());
            obj = ((DelphiObject) obj).getField(ids.get(i).getText());
        }
        if (!(obj instanceof DelphiObject))
            throw new RuntimeException("Expected object");
        return (DelphiObject) obj;
    }

    // ================================================================
    // Operator helpers
    // ================================================================

    private Object evalConstant(DelphiParser.UnsignedConstantContext ctx) {
        if (ctx.unsignedNumber() != null) return Integer.parseInt(ctx.unsignedNumber().INTEGER_LITERAL().getText());
        if (ctx.string() != null) { String r = ctx.string().STRING_LITERAL().getText(); return r.substring(1, r.length()-1).replace("''","'"); }
        if (ctx.TRUE()  != null) return true;
        if (ctx.FALSE() != null) return false;
        if (ctx.NIL()   != null) return null;
        throw new RuntimeException("Unknown constant: " + ctx.getText());
    }

    private Object evalRelational(Object l, String op, Object r) {
        if (l instanceof Integer && r instanceof Integer) {
            int li = (Integer)l, ri = (Integer)r;
            switch(op) { case "=": return li==ri; case "<>": return li!=ri;
                case "<": return li<ri; case ">": return li>ri;
                case "<=": return li<=ri; case ">=": return li>=ri; }
        }
        switch(op) { case "=": return Objects.equals(l,r); case "<>": return !Objects.equals(l,r); }
        throw new RuntimeException("Unsupported relational op: " + op);
    }

    private Object applyAddOp(Object l, String op, Object r) {
        switch(op) { case "+": return toInt(l)+toInt(r); case "-": return toInt(l)-toInt(r); case "or": return isTruthy(l)||isTruthy(r); }
        throw new RuntimeException("Unknown adding op: " + op);
    }

    private Object applyMulOp(Object l, String op, Object r) {
        switch(op) { case "*": return toInt(l)*toInt(r); case "/": return toInt(l)/toInt(r);
            case "div": return toInt(l)/toInt(r); case "mod": return toInt(l)%toInt(r); case "and": return isTruthy(l)&&isTruthy(r); }
        throw new RuntimeException("Unknown multiplying op: " + op);
    }

    private List<Object> evaluateActualParams(DelphiParser.ActualParameterListContext ctx, Environment env) {
        List<Object> args = new ArrayList<>();
        if (ctx != null && ctx.expressionList() != null)
            for (DelphiParser.ExpressionContext e : ctx.expressionList().expression())
                args.add(evaluateExpression(e, env));
        return args;
    }

    private Object defaultValueForType(String type) {
        if (type == null) return null;
        switch (type.toLowerCase()) {
            case "integer": return 0; case "boolean": return false; case "string": return ""; default: return null;
        }
    }

    private int toInt(Object v) {
        if (v instanceof Integer) return (Integer)v;
        if (v instanceof Boolean) return (Boolean)v ? 1 : 0;
        if (v instanceof String)  try { return Integer.parseInt((String)v); } catch(Exception e2) {}
        throw new RuntimeException("Cannot convert to integer: " + v);
    }

    private boolean isTruthy(Object v) {
        if (v == null) return false;
        if (v instanceof Boolean) return (Boolean)v;
        if (v instanceof Integer) return (Integer)v != 0;
        return true;
    }

    private String valueToString(Object v) {
        if (v == null) return "nil";
        if (v instanceof Boolean) return (Boolean)v ? "True" : "False";
        return v.toString();
    }
}

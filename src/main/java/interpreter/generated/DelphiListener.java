// Generated from java-escape by ANTLR 4.11.1
package interpreter;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link DelphiParser}.
 */
public interface DelphiListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link DelphiParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(DelphiParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(DelphiParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#programHeading}.
	 * @param ctx the parse tree
	 */
	void enterProgramHeading(DelphiParser.ProgramHeadingContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#programHeading}.
	 * @param ctx the parse tree
	 */
	void exitProgramHeading(DelphiParser.ProgramHeadingContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(DelphiParser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(DelphiParser.BlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#declarationPart}.
	 * @param ctx the parse tree
	 */
	void enterDeclarationPart(DelphiParser.DeclarationPartContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#declarationPart}.
	 * @param ctx the parse tree
	 */
	void exitDeclarationPart(DelphiParser.DeclarationPartContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#typeDefinitionPart}.
	 * @param ctx the parse tree
	 */
	void enterTypeDefinitionPart(DelphiParser.TypeDefinitionPartContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#typeDefinitionPart}.
	 * @param ctx the parse tree
	 */
	void exitTypeDefinitionPart(DelphiParser.TypeDefinitionPartContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#typeDefinition}.
	 * @param ctx the parse tree
	 */
	void enterTypeDefinition(DelphiParser.TypeDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#typeDefinition}.
	 * @param ctx the parse tree
	 */
	void exitTypeDefinition(DelphiParser.TypeDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#typeDenoter}.
	 * @param ctx the parse tree
	 */
	void enterTypeDenoter(DelphiParser.TypeDenoterContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#typeDenoter}.
	 * @param ctx the parse tree
	 */
	void exitTypeDenoter(DelphiParser.TypeDenoterContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#ordinalType}.
	 * @param ctx the parse tree
	 */
	void enterOrdinalType(DelphiParser.OrdinalTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#ordinalType}.
	 * @param ctx the parse tree
	 */
	void exitOrdinalType(DelphiParser.OrdinalTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#arrayType}.
	 * @param ctx the parse tree
	 */
	void enterArrayType(DelphiParser.ArrayTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#arrayType}.
	 * @param ctx the parse tree
	 */
	void exitArrayType(DelphiParser.ArrayTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#varDeclarationPart}.
	 * @param ctx the parse tree
	 */
	void enterVarDeclarationPart(DelphiParser.VarDeclarationPartContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#varDeclarationPart}.
	 * @param ctx the parse tree
	 */
	void exitVarDeclarationPart(DelphiParser.VarDeclarationPartContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#varDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterVarDeclaration(DelphiParser.VarDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#varDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitVarDeclaration(DelphiParser.VarDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#identifierList}.
	 * @param ctx the parse tree
	 */
	void enterIdentifierList(DelphiParser.IdentifierListContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#identifierList}.
	 * @param ctx the parse tree
	 */
	void exitIdentifierList(DelphiParser.IdentifierListContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#interfaceDeclarationPart}.
	 * @param ctx the parse tree
	 */
	void enterInterfaceDeclarationPart(DelphiParser.InterfaceDeclarationPartContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#interfaceDeclarationPart}.
	 * @param ctx the parse tree
	 */
	void exitInterfaceDeclarationPart(DelphiParser.InterfaceDeclarationPartContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#interfaceBody}.
	 * @param ctx the parse tree
	 */
	void enterInterfaceBody(DelphiParser.InterfaceBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#interfaceBody}.
	 * @param ctx the parse tree
	 */
	void exitInterfaceBody(DelphiParser.InterfaceBodyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code interfaceProcedureSignature}
	 * labeled alternative in {@link DelphiParser#interfaceMethodSignature}.
	 * @param ctx the parse tree
	 */
	void enterInterfaceProcedureSignature(DelphiParser.InterfaceProcedureSignatureContext ctx);
	/**
	 * Exit a parse tree produced by the {@code interfaceProcedureSignature}
	 * labeled alternative in {@link DelphiParser#interfaceMethodSignature}.
	 * @param ctx the parse tree
	 */
	void exitInterfaceProcedureSignature(DelphiParser.InterfaceProcedureSignatureContext ctx);
	/**
	 * Enter a parse tree produced by the {@code interfaceFunctionSignature}
	 * labeled alternative in {@link DelphiParser#interfaceMethodSignature}.
	 * @param ctx the parse tree
	 */
	void enterInterfaceFunctionSignature(DelphiParser.InterfaceFunctionSignatureContext ctx);
	/**
	 * Exit a parse tree produced by the {@code interfaceFunctionSignature}
	 * labeled alternative in {@link DelphiParser#interfaceMethodSignature}.
	 * @param ctx the parse tree
	 */
	void exitInterfaceFunctionSignature(DelphiParser.InterfaceFunctionSignatureContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#classDeclarationPart}.
	 * @param ctx the parse tree
	 */
	void enterClassDeclarationPart(DelphiParser.ClassDeclarationPartContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#classDeclarationPart}.
	 * @param ctx the parse tree
	 */
	void exitClassDeclarationPart(DelphiParser.ClassDeclarationPartContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#classBody}.
	 * @param ctx the parse tree
	 */
	void enterClassBody(DelphiParser.ClassBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#classBody}.
	 * @param ctx the parse tree
	 */
	void exitClassBody(DelphiParser.ClassBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#visibilitySection}.
	 * @param ctx the parse tree
	 */
	void enterVisibilitySection(DelphiParser.VisibilitySectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#visibilitySection}.
	 * @param ctx the parse tree
	 */
	void exitVisibilitySection(DelphiParser.VisibilitySectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#visibilityModifier}.
	 * @param ctx the parse tree
	 */
	void enterVisibilityModifier(DelphiParser.VisibilityModifierContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#visibilityModifier}.
	 * @param ctx the parse tree
	 */
	void exitVisibilityModifier(DelphiParser.VisibilityModifierContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#memberDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterMemberDeclaration(DelphiParser.MemberDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#memberDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitMemberDeclaration(DelphiParser.MemberDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#fieldDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterFieldDeclaration(DelphiParser.FieldDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#fieldDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitFieldDeclaration(DelphiParser.FieldDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code procedureSignature}
	 * labeled alternative in {@link DelphiParser#methodSignature}.
	 * @param ctx the parse tree
	 */
	void enterProcedureSignature(DelphiParser.ProcedureSignatureContext ctx);
	/**
	 * Exit a parse tree produced by the {@code procedureSignature}
	 * labeled alternative in {@link DelphiParser#methodSignature}.
	 * @param ctx the parse tree
	 */
	void exitProcedureSignature(DelphiParser.ProcedureSignatureContext ctx);
	/**
	 * Enter a parse tree produced by the {@code functionSignature}
	 * labeled alternative in {@link DelphiParser#methodSignature}.
	 * @param ctx the parse tree
	 */
	void enterFunctionSignature(DelphiParser.FunctionSignatureContext ctx);
	/**
	 * Exit a parse tree produced by the {@code functionSignature}
	 * labeled alternative in {@link DelphiParser#methodSignature}.
	 * @param ctx the parse tree
	 */
	void exitFunctionSignature(DelphiParser.FunctionSignatureContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#constructorSignature}.
	 * @param ctx the parse tree
	 */
	void enterConstructorSignature(DelphiParser.ConstructorSignatureContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#constructorSignature}.
	 * @param ctx the parse tree
	 */
	void exitConstructorSignature(DelphiParser.ConstructorSignatureContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#destructorSignature}.
	 * @param ctx the parse tree
	 */
	void enterDestructorSignature(DelphiParser.DestructorSignatureContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#destructorSignature}.
	 * @param ctx the parse tree
	 */
	void exitDestructorSignature(DelphiParser.DestructorSignatureContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#implementationPart}.
	 * @param ctx the parse tree
	 */
	void enterImplementationPart(DelphiParser.ImplementationPartContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#implementationPart}.
	 * @param ctx the parse tree
	 */
	void exitImplementationPart(DelphiParser.ImplementationPartContext ctx);
	/**
	 * Enter a parse tree produced by the {@code procedureImpl}
	 * labeled alternative in {@link DelphiParser#methodImplementation}.
	 * @param ctx the parse tree
	 */
	void enterProcedureImpl(DelphiParser.ProcedureImplContext ctx);
	/**
	 * Exit a parse tree produced by the {@code procedureImpl}
	 * labeled alternative in {@link DelphiParser#methodImplementation}.
	 * @param ctx the parse tree
	 */
	void exitProcedureImpl(DelphiParser.ProcedureImplContext ctx);
	/**
	 * Enter a parse tree produced by the {@code functionImpl}
	 * labeled alternative in {@link DelphiParser#methodImplementation}.
	 * @param ctx the parse tree
	 */
	void enterFunctionImpl(DelphiParser.FunctionImplContext ctx);
	/**
	 * Exit a parse tree produced by the {@code functionImpl}
	 * labeled alternative in {@link DelphiParser#methodImplementation}.
	 * @param ctx the parse tree
	 */
	void exitFunctionImpl(DelphiParser.FunctionImplContext ctx);
	/**
	 * Enter a parse tree produced by the {@code constructorImpl}
	 * labeled alternative in {@link DelphiParser#methodImplementation}.
	 * @param ctx the parse tree
	 */
	void enterConstructorImpl(DelphiParser.ConstructorImplContext ctx);
	/**
	 * Exit a parse tree produced by the {@code constructorImpl}
	 * labeled alternative in {@link DelphiParser#methodImplementation}.
	 * @param ctx the parse tree
	 */
	void exitConstructorImpl(DelphiParser.ConstructorImplContext ctx);
	/**
	 * Enter a parse tree produced by the {@code destructorImpl}
	 * labeled alternative in {@link DelphiParser#methodImplementation}.
	 * @param ctx the parse tree
	 */
	void enterDestructorImpl(DelphiParser.DestructorImplContext ctx);
	/**
	 * Exit a parse tree produced by the {@code destructorImpl}
	 * labeled alternative in {@link DelphiParser#methodImplementation}.
	 * @param ctx the parse tree
	 */
	void exitDestructorImpl(DelphiParser.DestructorImplContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#qualifiedIdentifier}.
	 * @param ctx the parse tree
	 */
	void enterQualifiedIdentifier(DelphiParser.QualifiedIdentifierContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#qualifiedIdentifier}.
	 * @param ctx the parse tree
	 */
	void exitQualifiedIdentifier(DelphiParser.QualifiedIdentifierContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#methodBody}.
	 * @param ctx the parse tree
	 */
	void enterMethodBody(DelphiParser.MethodBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#methodBody}.
	 * @param ctx the parse tree
	 */
	void exitMethodBody(DelphiParser.MethodBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#formalParameterList}.
	 * @param ctx the parse tree
	 */
	void enterFormalParameterList(DelphiParser.FormalParameterListContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#formalParameterList}.
	 * @param ctx the parse tree
	 */
	void exitFormalParameterList(DelphiParser.FormalParameterListContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#formalParameterSection}.
	 * @param ctx the parse tree
	 */
	void enterFormalParameterSection(DelphiParser.FormalParameterSectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#formalParameterSection}.
	 * @param ctx the parse tree
	 */
	void exitFormalParameterSection(DelphiParser.FormalParameterSectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#compoundStatement}.
	 * @param ctx the parse tree
	 */
	void enterCompoundStatement(DelphiParser.CompoundStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#compoundStatement}.
	 * @param ctx the parse tree
	 */
	void exitCompoundStatement(DelphiParser.CompoundStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#statementList}.
	 * @param ctx the parse tree
	 */
	void enterStatementList(DelphiParser.StatementListContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#statementList}.
	 * @param ctx the parse tree
	 */
	void exitStatementList(DelphiParser.StatementListContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(DelphiParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(DelphiParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#emptyStatement}.
	 * @param ctx the parse tree
	 */
	void enterEmptyStatement(DelphiParser.EmptyStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#emptyStatement}.
	 * @param ctx the parse tree
	 */
	void exitEmptyStatement(DelphiParser.EmptyStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#assignmentStatement}.
	 * @param ctx the parse tree
	 */
	void enterAssignmentStatement(DelphiParser.AssignmentStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#assignmentStatement}.
	 * @param ctx the parse tree
	 */
	void exitAssignmentStatement(DelphiParser.AssignmentStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code writelnStatement}
	 * labeled alternative in {@link DelphiParser#procedureStatement}.
	 * @param ctx the parse tree
	 */
	void enterWritelnStatement(DelphiParser.WritelnStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code writelnStatement}
	 * labeled alternative in {@link DelphiParser#procedureStatement}.
	 * @param ctx the parse tree
	 */
	void exitWritelnStatement(DelphiParser.WritelnStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code writeStatement}
	 * labeled alternative in {@link DelphiParser#procedureStatement}.
	 * @param ctx the parse tree
	 */
	void enterWriteStatement(DelphiParser.WriteStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code writeStatement}
	 * labeled alternative in {@link DelphiParser#procedureStatement}.
	 * @param ctx the parse tree
	 */
	void exitWriteStatement(DelphiParser.WriteStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code readlnStatement}
	 * labeled alternative in {@link DelphiParser#procedureStatement}.
	 * @param ctx the parse tree
	 */
	void enterReadlnStatement(DelphiParser.ReadlnStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code readlnStatement}
	 * labeled alternative in {@link DelphiParser#procedureStatement}.
	 * @param ctx the parse tree
	 */
	void exitReadlnStatement(DelphiParser.ReadlnStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code methodCall}
	 * labeled alternative in {@link DelphiParser#procedureStatement}.
	 * @param ctx the parse tree
	 */
	void enterMethodCall(DelphiParser.MethodCallContext ctx);
	/**
	 * Exit a parse tree produced by the {@code methodCall}
	 * labeled alternative in {@link DelphiParser#procedureStatement}.
	 * @param ctx the parse tree
	 */
	void exitMethodCall(DelphiParser.MethodCallContext ctx);
	/**
	 * Enter a parse tree produced by the {@code simpleProcedureCall}
	 * labeled alternative in {@link DelphiParser#procedureStatement}.
	 * @param ctx the parse tree
	 */
	void enterSimpleProcedureCall(DelphiParser.SimpleProcedureCallContext ctx);
	/**
	 * Exit a parse tree produced by the {@code simpleProcedureCall}
	 * labeled alternative in {@link DelphiParser#procedureStatement}.
	 * @param ctx the parse tree
	 */
	void exitSimpleProcedureCall(DelphiParser.SimpleProcedureCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#createObjectStatement}.
	 * @param ctx the parse tree
	 */
	void enterCreateObjectStatement(DelphiParser.CreateObjectStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#createObjectStatement}.
	 * @param ctx the parse tree
	 */
	void exitCreateObjectStatement(DelphiParser.CreateObjectStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#freeStatement}.
	 * @param ctx the parse tree
	 */
	void enterFreeStatement(DelphiParser.FreeStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#freeStatement}.
	 * @param ctx the parse tree
	 */
	void exitFreeStatement(DelphiParser.FreeStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void enterIfStatement(DelphiParser.IfStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void exitIfStatement(DelphiParser.IfStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#whileStatement}.
	 * @param ctx the parse tree
	 */
	void enterWhileStatement(DelphiParser.WhileStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#whileStatement}.
	 * @param ctx the parse tree
	 */
	void exitWhileStatement(DelphiParser.WhileStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#forStatement}.
	 * @param ctx the parse tree
	 */
	void enterForStatement(DelphiParser.ForStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#forStatement}.
	 * @param ctx the parse tree
	 */
	void exitForStatement(DelphiParser.ForStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#actualParameterList}.
	 * @param ctx the parse tree
	 */
	void enterActualParameterList(DelphiParser.ActualParameterListContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#actualParameterList}.
	 * @param ctx the parse tree
	 */
	void exitActualParameterList(DelphiParser.ActualParameterListContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#variableList}.
	 * @param ctx the parse tree
	 */
	void enterVariableList(DelphiParser.VariableListContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#variableList}.
	 * @param ctx the parse tree
	 */
	void exitVariableList(DelphiParser.VariableListContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#expressionList}.
	 * @param ctx the parse tree
	 */
	void enterExpressionList(DelphiParser.ExpressionListContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#expressionList}.
	 * @param ctx the parse tree
	 */
	void exitExpressionList(DelphiParser.ExpressionListContext ctx);
	/**
	 * Enter a parse tree produced by the {@code fieldAccess}
	 * labeled alternative in {@link DelphiParser#variable}.
	 * @param ctx the parse tree
	 */
	void enterFieldAccess(DelphiParser.FieldAccessContext ctx);
	/**
	 * Exit a parse tree produced by the {@code fieldAccess}
	 * labeled alternative in {@link DelphiParser#variable}.
	 * @param ctx the parse tree
	 */
	void exitFieldAccess(DelphiParser.FieldAccessContext ctx);
	/**
	 * Enter a parse tree produced by the {@code arrayAccess}
	 * labeled alternative in {@link DelphiParser#variable}.
	 * @param ctx the parse tree
	 */
	void enterArrayAccess(DelphiParser.ArrayAccessContext ctx);
	/**
	 * Exit a parse tree produced by the {@code arrayAccess}
	 * labeled alternative in {@link DelphiParser#variable}.
	 * @param ctx the parse tree
	 */
	void exitArrayAccess(DelphiParser.ArrayAccessContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(DelphiParser.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(DelphiParser.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#simpleExpression}.
	 * @param ctx the parse tree
	 */
	void enterSimpleExpression(DelphiParser.SimpleExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#simpleExpression}.
	 * @param ctx the parse tree
	 */
	void exitSimpleExpression(DelphiParser.SimpleExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#term}.
	 * @param ctx the parse tree
	 */
	void enterTerm(DelphiParser.TermContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#term}.
	 * @param ctx the parse tree
	 */
	void exitTerm(DelphiParser.TermContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#signedFactor}.
	 * @param ctx the parse tree
	 */
	void enterSignedFactor(DelphiParser.SignedFactorContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#signedFactor}.
	 * @param ctx the parse tree
	 */
	void exitSignedFactor(DelphiParser.SignedFactorContext ctx);
	/**
	 * Enter a parse tree produced by the {@code objMethodCallFactor}
	 * labeled alternative in {@link DelphiParser#factor}.
	 * @param ctx the parse tree
	 */
	void enterObjMethodCallFactor(DelphiParser.ObjMethodCallFactorContext ctx);
	/**
	 * Exit a parse tree produced by the {@code objMethodCallFactor}
	 * labeled alternative in {@link DelphiParser#factor}.
	 * @param ctx the parse tree
	 */
	void exitObjMethodCallFactor(DelphiParser.ObjMethodCallFactorContext ctx);
	/**
	 * Enter a parse tree produced by the {@code varFactor}
	 * labeled alternative in {@link DelphiParser#factor}.
	 * @param ctx the parse tree
	 */
	void enterVarFactor(DelphiParser.VarFactorContext ctx);
	/**
	 * Exit a parse tree produced by the {@code varFactor}
	 * labeled alternative in {@link DelphiParser#factor}.
	 * @param ctx the parse tree
	 */
	void exitVarFactor(DelphiParser.VarFactorContext ctx);
	/**
	 * Enter a parse tree produced by the {@code parenFactor}
	 * labeled alternative in {@link DelphiParser#factor}.
	 * @param ctx the parse tree
	 */
	void enterParenFactor(DelphiParser.ParenFactorContext ctx);
	/**
	 * Exit a parse tree produced by the {@code parenFactor}
	 * labeled alternative in {@link DelphiParser#factor}.
	 * @param ctx the parse tree
	 */
	void exitParenFactor(DelphiParser.ParenFactorContext ctx);
	/**
	 * Enter a parse tree produced by the {@code funcFactor}
	 * labeled alternative in {@link DelphiParser#factor}.
	 * @param ctx the parse tree
	 */
	void enterFuncFactor(DelphiParser.FuncFactorContext ctx);
	/**
	 * Exit a parse tree produced by the {@code funcFactor}
	 * labeled alternative in {@link DelphiParser#factor}.
	 * @param ctx the parse tree
	 */
	void exitFuncFactor(DelphiParser.FuncFactorContext ctx);
	/**
	 * Enter a parse tree produced by the {@code constFactor}
	 * labeled alternative in {@link DelphiParser#factor}.
	 * @param ctx the parse tree
	 */
	void enterConstFactor(DelphiParser.ConstFactorContext ctx);
	/**
	 * Exit a parse tree produced by the {@code constFactor}
	 * labeled alternative in {@link DelphiParser#factor}.
	 * @param ctx the parse tree
	 */
	void exitConstFactor(DelphiParser.ConstFactorContext ctx);
	/**
	 * Enter a parse tree produced by the {@code notFactor}
	 * labeled alternative in {@link DelphiParser#factor}.
	 * @param ctx the parse tree
	 */
	void enterNotFactor(DelphiParser.NotFactorContext ctx);
	/**
	 * Exit a parse tree produced by the {@code notFactor}
	 * labeled alternative in {@link DelphiParser#factor}.
	 * @param ctx the parse tree
	 */
	void exitNotFactor(DelphiParser.NotFactorContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#functionDesignator}.
	 * @param ctx the parse tree
	 */
	void enterFunctionDesignator(DelphiParser.FunctionDesignatorContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#functionDesignator}.
	 * @param ctx the parse tree
	 */
	void exitFunctionDesignator(DelphiParser.FunctionDesignatorContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#unsignedConstant}.
	 * @param ctx the parse tree
	 */
	void enterUnsignedConstant(DelphiParser.UnsignedConstantContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#unsignedConstant}.
	 * @param ctx the parse tree
	 */
	void exitUnsignedConstant(DelphiParser.UnsignedConstantContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#unsignedNumber}.
	 * @param ctx the parse tree
	 */
	void enterUnsignedNumber(DelphiParser.UnsignedNumberContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#unsignedNumber}.
	 * @param ctx the parse tree
	 */
	void exitUnsignedNumber(DelphiParser.UnsignedNumberContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#string}.
	 * @param ctx the parse tree
	 */
	void enterString(DelphiParser.StringContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#string}.
	 * @param ctx the parse tree
	 */
	void exitString(DelphiParser.StringContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#relationalOperator}.
	 * @param ctx the parse tree
	 */
	void enterRelationalOperator(DelphiParser.RelationalOperatorContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#relationalOperator}.
	 * @param ctx the parse tree
	 */
	void exitRelationalOperator(DelphiParser.RelationalOperatorContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#addingOperator}.
	 * @param ctx the parse tree
	 */
	void enterAddingOperator(DelphiParser.AddingOperatorContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#addingOperator}.
	 * @param ctx the parse tree
	 */
	void exitAddingOperator(DelphiParser.AddingOperatorContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#multiplyingOperator}.
	 * @param ctx the parse tree
	 */
	void enterMultiplyingOperator(DelphiParser.MultiplyingOperatorContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#multiplyingOperator}.
	 * @param ctx the parse tree
	 */
	void exitMultiplyingOperator(DelphiParser.MultiplyingOperatorContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#identifier}.
	 * @param ctx the parse tree
	 */
	void enterIdentifier(DelphiParser.IdentifierContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#identifier}.
	 * @param ctx the parse tree
	 */
	void exitIdentifier(DelphiParser.IdentifierContext ctx);
	/**
	 * Enter a parse tree produced by {@link DelphiParser#methodName}.
	 * @param ctx the parse tree
	 */
	void enterMethodName(DelphiParser.MethodNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link DelphiParser#methodName}.
	 * @param ctx the parse tree
	 */
	void exitMethodName(DelphiParser.MethodNameContext ctx);
}
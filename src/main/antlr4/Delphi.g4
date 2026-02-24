grammar Delphi;

// ============================================================
// PARSER RULES
// ============================================================

program
    : programHeading block DOT EOF
    ;

programHeading
    : PROGRAM identifier SEMI
    ;

block
    : declarationPart* compoundStatement
    ;

declarationPart
    : varDeclarationPart
    | typeDefinitionPart
    | classDeclarationPart
    | interfaceDeclarationPart
    | implementationPart
    ;

typeDefinitionPart
    : TYPE typeDefinition+
    ;

typeDefinition
    : identifier EQ typeDenoter SEMI
    ;

typeDenoter
    : identifier
    | ordinalType
    | arrayType
    ;

ordinalType
    : INTEGER_TYPE
    | BOOLEAN_TYPE
    | STRING_TYPE
    ;

arrayType
    : ARRAY LBRACKET expression DOTDOT expression RBRACKET OF typeDenoter
    ;

varDeclarationPart
    : VAR varDeclaration+
    ;

varDeclaration
    : identifierList COLON typeDenoter SEMI
    ;

identifierList
    : identifier (COMMA identifier)*
    ;

// ----- Interface Declaration -----

interfaceDeclarationPart
    : TYPE identifier EQ INTERFACE interfaceBody END SEMI
    ;

interfaceBody
    : interfaceMethodSignature*
    ;

interfaceMethodSignature
    : PROCEDURE identifier formalParameterList? SEMI    # interfaceProcedureSignature
    | FUNCTION  identifier formalParameterList? COLON typeDenoter SEMI  # interfaceFunctionSignature
    ;

// ----- Class Declaration (with optional inheritance and interface implementation) -----

classDeclarationPart
    : TYPE identifier EQ CLASS
        (LPAREN identifier RPAREN)?          // optional parent: TFoo = Class(TParent)
        (IMPLEMENTS identifierList)?         // optional interfaces: implements IFoo, IBar
        classBody
      END SEMI
    ;

classBody
    : visibilitySection*
    ;

visibilitySection
    : visibilityModifier memberDeclaration*
    | memberDeclaration+
    ;

visibilityModifier
    : PRIVATE
    | PROTECTED
    | PUBLIC
    ;

memberDeclaration
    : fieldDeclaration
    | methodSignature
    | constructorSignature
    | destructorSignature
    ;

fieldDeclaration
    : identifierList COLON typeDenoter SEMI
    ;

methodSignature
    : PROCEDURE identifier formalParameterList? SEMI    # procedureSignature
    | FUNCTION  identifier formalParameterList? COLON typeDenoter SEMI  # functionSignature
    ;

constructorSignature
    : CONSTRUCTOR methodName formalParameterList? SEMI
    ;

destructorSignature
    : DESTRUCTOR methodName formalParameterList? SEMI
    ;

// ----- Implementation Section -----

implementationPart
    : methodImplementation+
    ;

methodImplementation
    : PROCEDURE qualifiedIdentifier formalParameterList? SEMI methodBody SEMI   # procedureImpl
    | FUNCTION  qualifiedIdentifier formalParameterList? COLON typeDenoter SEMI methodBody SEMI # functionImpl
    | CONSTRUCTOR qualifiedIdentifier formalParameterList? SEMI methodBody SEMI # constructorImpl
    | DESTRUCTOR  qualifiedIdentifier formalParameterList? SEMI methodBody SEMI # destructorImpl
    ;

qualifiedIdentifier
    : identifier DOT methodName
    ;

methodBody
    : varDeclarationPart? compoundStatement
    ;

formalParameterList
    : LPAREN formalParameterSection (SEMI formalParameterSection)* RPAREN
    ;

formalParameterSection
    : VAR? identifierList COLON typeDenoter
    ;

// ----- Statements -----

compoundStatement
    : BEGIN statementList END
    ;

statementList
    : statement (SEMI statement)*
    ;

statement
    : assignmentStatement
    | procedureStatement
    | compoundStatement
    | ifStatement
    | whileStatement
    | forStatement
    | createObjectStatement
    | freeStatement
    | emptyStatement
    ;

emptyStatement
    : /* empty */
    ;

assignmentStatement
    : variable ASSIGN expression
    ;

procedureStatement
    : WRITELN LPAREN expressionList? RPAREN                             # writelnStatement
    | WRITE   LPAREN expressionList? RPAREN                             # writeStatement
    | READLN  LPAREN variableList? RPAREN                               # readlnStatement
    | variable DOT identifier actualParameterList?                      # methodCall
    | identifier actualParameterList                                    # simpleProcedureCall
    ;

createObjectStatement
    : variable ASSIGN identifier DOT CREATE actualParameterList?
    ;

freeStatement
    : variable DOT FREE
    ;

ifStatement
    : IF expression THEN statement (ELSE statement)?
    ;

whileStatement
    : WHILE expression DO statement
    ;

forStatement
    : FOR identifier ASSIGN expression (TO | DOWNTO) expression DO statement
    ;

actualParameterList
    : LPAREN expressionList? RPAREN
    ;

variableList
    : variable (COMMA variable)*
    ;

expressionList
    : expression (COMMA expression)*
    ;

variable
    : identifier (DOT identifier)*                                      # fieldAccess
    | identifier LBRACKET expression RBRACKET                          # arrayAccess
    ;

// ----- Expressions -----

expression
    : simpleExpression (relationalOperator simpleExpression)?
    ;

simpleExpression
    : term (addingOperator term)*
    ;

term
    : signedFactor (multiplyingOperator signedFactor)*
    ;

signedFactor
    : (PLUS | MINUS)? factor
    ;

factor
    : variable DOT identifier actualParameterList                        # objMethodCallFactor
    | variable                                                           # varFactor
    | LPAREN expression RPAREN                                           # parenFactor
    | functionDesignator                                                 # funcFactor
    | unsignedConstant                                                   # constFactor
    | NOT factor                                                         # notFactor
    ;

functionDesignator
    : identifier actualParameterList
    ;

unsignedConstant
    : unsignedNumber
    | string
    | TRUE
    | FALSE
    | NIL
    ;

unsignedNumber
    : INTEGER_LITERAL
    ;

string
    : STRING_LITERAL
    ;

relationalOperator
    : EQ | NEQ | LT | GT | LTE | GTE
    ;

addingOperator
    : PLUS | MINUS | OR
    ;

multiplyingOperator
    : STAR | SLASH | DIV | MOD | AND
    ;

identifier
    : IDENTIFIER
    | RESULT
    ;

methodName
    : IDENTIFIER
    | RESULT
    | CREATE
    | FREE
    | DESTROY
    ;

// ============================================================
// LEXER RULES
// ============================================================

PROGRAM     : [Pp][Rr][Oo][Gg][Rr][Aa][Mm] ;
BEGIN       : [Bb][Ee][Gg][Ii][Nn] ;
END         : [Ee][Nn][Dd] ;
VAR         : [Vv][Aa][Rr] ;
TYPE        : [Tt][Yy][Pp][Ee] ;
CLASS       : [Cc][Ll][Aa][Ss][Ss] ;
INTERFACE   : [Ii][Nn][Tt][Ee][Rr][Ff][Aa][Cc][Ee] ;
IMPLEMENTS  : [Ii][Mm][Pp][Ll][Ee][Mm][Ee][Nn][Tt][Ss] ;
PRIVATE     : [Pp][Rr][Ii][Vv][Aa][Tt][Ee] ;
PROTECTED   : [Pp][Rr][Oo][Tt][Ee][Cc][Tt][Ee][Dd] ;
PUBLIC      : [Pp][Uu][Bb][Ll][Ii][Cc] ;
CONSTRUCTOR : [Cc][Oo][Nn][Ss][Tt][Rr][Uu][Cc][Tt][Oo][Rr] ;
DESTRUCTOR  : [Dd][Ee][Ss][Tt][Rr][Uu][Cc][Tt][Oo][Rr] ;
PROCEDURE   : [Pp][Rr][Oo][Cc][Ee][Dd][Uu][Rr][Ee] ;
FUNCTION    : [Ff][Uu][Nn][Cc][Tt][Ii][Oo][Nn] ;
IF          : [Ii][Ff] ;
THEN        : [Tt][Hh][Ee][Nn] ;
ELSE        : [Ee][Ll][Ss][Ee] ;
WHILE       : [Ww][Hh][Ii][Ll][Ee] ;
DO          : [Dd][Oo] ;
FOR         : [Ff][Oo][Rr] ;
TO          : [Tt][Oo] ;
DOWNTO      : [Dd][Oo][Ww][Nn][Tt][Oo] ;
NOT         : [Nn][Oo][Tt] ;
AND         : [Aa][Nn][Dd] ;
OR          : [Oo][Rr] ;
DIV         : [Dd][Ii][Vv] ;
MOD         : [Mm][Oo][Dd] ;
ARRAY       : [Aa][Rr][Rr][Aa][Yy] ;
OF          : [Oo][Ff] ;
TRUE        : [Tt][Rr][Uu][Ee] ;
FALSE       : [Ff][Aa][Ll][Ss][Ee] ;
NIL         : [Nn][Ii][Ll] ;
WRITELN     : [Ww][Rr][Ii][Tt][Ee][Ll][Nn] ;
WRITE       : [Ww][Rr][Ii][Tt][Ee] ;
READLN      : [Rr][Ee][Aa][Dd][Ll][Nn] ;
CREATE      : [Cc][Rr][Ee][Aa][Tt][Ee] ;
FREE        : [Ff][Rr][Ee][Ee] ;
RESULT      : [Rr][Ee][Ss][Uu][Ll][Tt] ;
DESTROY     : [Dd][Ee][Ss][Tt][Rr][Oo][Yy] ;
INHERITED   : [Ii][Nn][Hh][Ee][Rr][Ii][Tt][Ee][Dd] ;

INTEGER_TYPE : [Ii][Nn][Tt][Ee][Gg][Ee][Rr] ;
BOOLEAN_TYPE : [Bb][Oo][Oo][Ll][Ee][Aa][Nn] ;
STRING_TYPE  : [Ss][Tt][Rr][Ii][Nn][Gg] ;

ASSIGN  : ':=' ;
EQ      : '=' ;
NEQ     : '<>' ;
LTE     : '<=' ;
GTE     : '>=' ;
LT      : '<' ;
GT      : '>' ;
PLUS    : '+' ;
MINUS   : '-' ;
STAR    : '*' ;
SLASH   : '/' ;
DOT     : '.' ;
DOTDOT  : '..' ;
COMMA   : ',' ;
SEMI    : ';' ;
COLON   : ':' ;
LPAREN  : '(' ;
RPAREN  : ')' ;
LBRACKET: '[' ;
RBRACKET: ']' ;

INTEGER_LITERAL
    : [0-9]+
    ;

STRING_LITERAL
    : '\'' ( ~'\'' | '\'\'' )* '\''
    ;

IDENTIFIER
    : [a-zA-Z_][a-zA-Z0-9_]*
    ;

WS
    : [ \t\r\n]+ -> skip
    ;

BLOCK_COMMENT
    : '{' .*? '}' -> skip
    ;

LINE_COMMENT
    : '//' ~[\r\n]* -> skip
    ;

PAREN_COMMENT
    : '(*' .*? '*)' -> skip
    ;

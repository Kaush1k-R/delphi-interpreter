{ Test 3: Methods with Parameters, Functions, Return Values
  Demonstrates: procedure methods, function methods with Result,
  passing integer arguments, control flow within methods,
  for loops, while loops, if/else }

Program Test3_MethodsAndFunctions;

Type TCalculator = Class
  Public
    FAccumulator : Integer;
    Constructor Create;
    Procedure   Add(N : Integer);
    Procedure   Reset;
    Function    GetValue  : Integer;
    Function    Factorial(N : Integer) : Integer;
    Function    Sum1ToN(N : Integer) : Integer;
    Procedure   PrintFactorial(N : Integer);
End;

Constructor TCalculator.Create;
Begin
  Self.FAccumulator := 0
End;

Procedure TCalculator.Add(N : Integer);
Begin
  Self.FAccumulator := Self.FAccumulator + N
End;

Procedure TCalculator.Reset;
Begin
  Self.FAccumulator := 0
End;

Function TCalculator.GetValue : Integer;
Begin
  Result := Self.FAccumulator
End;

Function TCalculator.Factorial(N : Integer) : Integer;
Var
  I   : Integer;
  Acc : Integer;
Begin
  Acc := 1;
  I   := 1;
  While I <= N Do
  Begin
    Acc := Acc * I;
    I   := I + 1
  End;
  Result := Acc
End;

Function TCalculator.Sum1ToN(N : Integer) : Integer;
Var
  I : Integer;
  S : Integer;
Begin
  S := 0;
  For I := 1 To N Do
    S := S + I;
  Result := S
End;

Procedure TCalculator.PrintFactorial(N : Integer);
Var
  F : Integer;
Begin
  F := Self.Factorial(N);
  WriteLn(N, '! = ', F)
End;

Var
  calc : TCalculator;
  I    : Integer;
  S    : Integer;

Begin
  WriteLn('=== Test 3: Methods and Functions ===');

  calc := TCalculator.Create;

  { Test accumulator }
  For I := 1 To 5 Do
    calc.Add(I);
  S := calc.GetValue;
  WriteLn('Sum 1..5 = ', S);   { 15 }

  calc.Reset;
  S := calc.GetValue;
  WriteLn('After reset: ', S); { 0 }

  { Test Sum1ToN function }
  S := calc.Sum1ToN(10);
  WriteLn('Sum 1..10 = ', S);  { 55 }

  { Test Factorial }
  calc.PrintFactorial(0);   { 0! = 1  }
  calc.PrintFactorial(1);   { 1! = 1  }
  calc.PrintFactorial(5);   { 5! = 120 }
  calc.PrintFactorial(7);   { 7! = 5040 }

  calc.Free;
  WriteLn('Test 3 PASSED')
End.

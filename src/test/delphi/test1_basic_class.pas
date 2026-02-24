{ Test 1: Basic Class Creation, Constructor, Fields, WriteLn
  Demonstrates: class declaration, constructor with parameters,
  reading/writing public fields, creating and freeing objects }

Program Test1_BasicClass;

Type TCounter = Class
  Public
    FValue : Integer;
    Constructor Create(InitVal : Integer);
    Procedure Print;
    Procedure Increment;
End;

Constructor TCounter.Create(InitVal : Integer);
Begin
  Self.FValue := InitVal
End;

Procedure TCounter.Print;
Begin
  WriteLn(Self.FValue)
End;

Procedure TCounter.Increment;
Begin
  Self.FValue := Self.FValue + 1
End;

Var
  c : TCounter;

Begin
  WriteLn('=== Test 1: Basic Class ===');

  c := TCounter.Create(10);
  c.Print;          { Expect: 10 }

  c.Increment;
  c.Increment;
  c.Increment;
  c.Print;          { Expect: 13 }

  c.Free;
  WriteLn('Test 1 PASSED')
End.

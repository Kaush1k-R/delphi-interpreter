{ Test 4: Constructor and Destructor Lifecycle + Integer I/O
  Demonstrates: constructors initializing fields, destructors
  running on Free, multiple objects, integer ReadLn/WriteLn }

Program Test4_ConstructorDestructor;

Type TTemperature = Class
  Private
    FCelsius : Integer;
    FID      : Integer;
  Public
    Constructor Create(ID : Integer; TempC : Integer);
    Function    GetCelsius    : Integer;
    Function    GetFahrenheit : Integer;
    Function    GetKelvin     : Integer;
    Function    GetID         : Integer;
    Procedure   PrintAll;
    Destructor  Destroy;
End;

Constructor TTemperature.Create(ID : Integer; TempC : Integer);
Begin
  Self.FID      := ID;
  Self.FCelsius := TempC;
  WriteLn('[Constructor] TTemperature ID=', Self.FID, ' created with ', Self.FCelsius, 'C')
End;

Function TTemperature.GetCelsius : Integer;
Begin
  Result := Self.FCelsius
End;

Function TTemperature.GetFahrenheit : Integer;
Begin
  Result := Self.FCelsius * 9 Div 5 + 32
End;

Function TTemperature.GetKelvin : Integer;
Begin
  Result := Self.FCelsius + 273
End;

Function TTemperature.GetID : Integer;
Begin
  Result := Self.FID
End;

Procedure TTemperature.PrintAll;
Var
  F : Integer;
  K : Integer;
Begin
  F := Self.GetFahrenheit;
  K := Self.GetKelvin;
  Write('Temp ID=', Self.FID, ': ');
  Write(Self.FCelsius, 'C = ');
  Write(F, 'F = ');
  WriteLn(K, 'K')
End;

Destructor TTemperature.Destroy;
Begin
  WriteLn('[Destructor] TTemperature ID=', Self.FID, ' freed')
End;

Var
  t1     : TTemperature;
  t2     : TTemperature;
  t3     : TTemperature;
  F      : Integer;
  K      : Integer;
  Input  : Integer;

Begin
  WriteLn('=== Test 4: Constructor and Destructor ===');

  t1 := TTemperature.Create(1, 0);     { Freezing }
  t2 := TTemperature.Create(2, 100);   { Boiling  }
  t3 := TTemperature.Create(3, 37);    { Body temperature }

  WriteLn('');
  t1.PrintAll;   { 0C = 32F = 273K }
  t2.PrintAll;   { 100C = 212F = 373K }
  t3.PrintAll;   { 37C = 98F = 310K }

  WriteLn('');
  WriteLn('Enter a temperature in Celsius (integer):');
  ReadLn(Input);
  WriteLn('You entered: ', Input, 'C');

  WriteLn('');
  WriteLn('Verifying formulas:');
  F := t2.GetFahrenheit;
  WriteLn('Boiling in F: ', F);      { 212 }
  K := t1.GetKelvin;
  WriteLn('Freezing in K: ', K);     { 273 }

  WriteLn('');
  WriteLn('Freeing all objects:');
  t1.Free;
  t2.Free;
  t3.Free;

  WriteLn('Test 4 PASSED')
End.

{ Test 6: Interfaces
  Demonstrates:
  - Interface declaration (IPayable, IPrintable)
  - Classes implementing interfaces (TSalariedEmployee, THourlyEmployee)
  - Interface method contracts enforced at object creation
  - Both classes implement GetPay and PrintInfo
  - ReadLn for integer input, WriteLn for output
}
Program Test6_Interfaces;

{ Interface: any "payable" object must implement GetPay }
Type IPayable = Interface
  Function GetPay : Integer;
End;

{ Interface: any "printable" object must implement PrintInfo }
Type IPrintable = Interface
  Procedure PrintInfo;
End;

{ Salaried Employee: fixed monthly salary }
Type TSalariedEmployee = Class Implements IPayable, IPrintable
  Public
    FName   : String;
    FSalary : Integer;
    Constructor Create(AName : String; ASalary : Integer);
    Function    GetPay : Integer;
    Procedure   PrintInfo;
End;

{ Hourly Employee: hourly rate * hours worked }
Type THourlyEmployee = Class Implements IPayable, IPrintable
  Public
    FName     : String;
    FRate     : Integer;
    FHours    : Integer;
    Constructor Create(AName : String; ARate : Integer; AHours : Integer);
    Function    GetPay : Integer;
    Procedure   PrintInfo;
End;

{ TSalariedEmployee implementation }
Constructor TSalariedEmployee.Create(AName : String; ASalary : Integer);
Begin
  Self.FName   := AName;
  Self.FSalary := ASalary
End;

Function TSalariedEmployee.GetPay : Integer;
Begin
  Result := Self.FSalary
End;

Procedure TSalariedEmployee.PrintInfo;
Begin
  WriteLn('Salaried: ', Self.FName, ' | Monthly Pay: ', Self.FSalary)
End;

{ THourlyEmployee implementation }
Constructor THourlyEmployee.Create(AName : String; ARate : Integer; AHours : Integer);
Begin
  Self.FName  := AName;
  Self.FRate  := ARate;
  Self.FHours := AHours
End;

Function THourlyEmployee.GetPay : Integer;
Begin
  Result := Self.FRate * Self.FHours
End;

Procedure THourlyEmployee.PrintInfo;
Begin
  WriteLn('Hourly: ', Self.FName, ' | Rate: ', Self.FRate, ' x ', Self.FHours, 'h = ', Self.GetPay)
End;

{ Main Program }
Var
  E1     : TSalariedEmployee;
  E2     : THourlyEmployee;
  Salary : Integer;
  Rate   : Integer;
  Hours  : Integer;

Begin
  WriteLn('=== Interface Test ===');
  WriteLn('Enter salaried employee monthly salary: ');
  ReadLn(Salary);
  WriteLn('Enter hourly employee rate: ');
  ReadLn(Rate);
  WriteLn('Enter hours worked: ');
  ReadLn(Hours);

  E1 := TSalariedEmployee.Create('Alice', Salary);
  E2 := THourlyEmployee.Create('Bob', Rate, Hours);

  WriteLn('--- Employee Info (via IPrintable.PrintInfo) ---');
  E1.PrintInfo;
  E2.PrintInfo;

  WriteLn('--- Pay Summary (via IPayable.GetPay) ---');
  WriteLn('Alice total pay: ', E1.GetPay);
  WriteLn('Bob total pay:   ', E2.GetPay);

  WriteLn('--- Bonus Check (pay > 3000?) ---');
  If E1.GetPay > 3000 Then
    WriteLn('Alice qualifies for bonus')
  Else
    WriteLn('Alice does not qualify for bonus');

  If E2.GetPay > 3000 Then
    WriteLn('Bob qualifies for bonus')
  Else
    WriteLn('Bob does not qualify for bonus');

  E1.Free;
  E2.Free;

  WriteLn('Test 6 PASSED')
End.

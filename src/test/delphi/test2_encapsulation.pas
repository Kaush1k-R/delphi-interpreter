{ Test 2: Encapsulation - Private Fields with Public Getters/Setters
  Demonstrates: private field declaration, access only through
  public methods (getters/setters), enforced at runtime }

Program Test2_Encapsulation;

Type TBankAccount = Class
  Private
    FBalance : Integer;
    FOwner   : Integer;  { owner ID }
  Public
    Constructor Create(OwnerID : Integer; InitBalance : Integer);
    Procedure Deposit(Amount : Integer);
    Procedure Withdraw(Amount : Integer);
    Function  GetBalance : Integer;
    Function  GetOwner   : Integer;
    Procedure PrintStatement;
    Destructor Destroy;
End;

Constructor TBankAccount.Create(OwnerID : Integer; InitBalance : Integer);
Begin
  Self.FOwner   := OwnerID;
  Self.FBalance := InitBalance
End;

Procedure TBankAccount.Deposit(Amount : Integer);
Begin
  If Amount > 0 Then
    Self.FBalance := Self.FBalance + Amount
End;

Procedure TBankAccount.Withdraw(Amount : Integer);
Begin
  If Amount > 0 Then
    If Amount <= Self.FBalance Then
      Self.FBalance := Self.FBalance - Amount
End;

Function TBankAccount.GetBalance : Integer;
Begin
  Result := Self.FBalance
End;

Function TBankAccount.GetOwner : Integer;
Begin
  Result := Self.FOwner
End;

Procedure TBankAccount.PrintStatement;
Begin
  WriteLn('Owner: ', Self.FOwner);
  WriteLn('Balance: ', Self.FBalance)
End;

Destructor TBankAccount.Destroy;
Begin
  WriteLn('Account ', Self.FOwner, ' closed. Final balance: ', Self.FBalance)
End;

Var
  acct : TBankAccount;
  bal  : Integer;

Begin
  WriteLn('=== Test 2: Encapsulation ===');

  acct := TBankAccount.Create(1001, 500);
  acct.PrintStatement;       { Owner: 1001, Balance: 500 }

  acct.Deposit(200);
  acct.Withdraw(75);
  acct.PrintStatement;       { Owner: 1001, Balance: 625 }

  bal := acct.GetBalance;
  WriteLn('Balance via getter: ', bal);  { 625 }

  acct.Withdraw(9999);       { Should be rejected (insufficient funds) }
  WriteLn('After bad withdrawal: ', acct.GetBalance);  { Still 625 }

  acct.Free;
  WriteLn('Test 2 PASSED')
End.

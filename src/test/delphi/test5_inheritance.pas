{ Test 5: Inheritance
  Demonstrates:
  - Base class (TShape) with fields and methods
  - Subclass (TRectangle) inheriting from TShape
  - Subclass (TCircle) inheriting from TShape
  - Method overriding: each subclass provides its own Describe method
  - Inherited fields accessible in subclass constructor
  - ReadLn for integer input, WriteLn for output
}
Program Test5_Inheritance;

{ Base class }
Type TShape = Class
  Public
    FName   : String;
    FColor  : String;
    Constructor Create(AName : String; AColor : String);
    Destructor  Destroy;
    Procedure   Describe;
End;

{ Subclass: TRectangle extends TShape }
Type TRectangle = Class(TShape)
  Public
    FWidth  : Integer;
    FHeight : Integer;
    Constructor Create(AWidth : Integer; AHeight : Integer);
    Destructor  Destroy;
    Procedure   Describe;
    Function    Area : Integer;
End;

{ Subclass: TCircle extends TShape }
Type TCircle = Class(TShape)
  Public
    FRadius : Integer;
    Constructor Create(ARadius : Integer);
    Destructor  Destroy;
    Procedure   Describe;
    Function    Area : Integer;
End;

{ TShape implementation }
Constructor TShape.Create(AName : String; AColor : String);
Begin
  Self.FName  := AName;
  Self.FColor := AColor;
  WriteLn('[TShape] Created: ', Self.FName)
End;

Destructor TShape.Destroy;
Begin
  WriteLn('[TShape] Destroyed: ', Self.FName)
End;

Procedure TShape.Describe;
Begin
  WriteLn('Shape: ', Self.FName, ', Color: ', Self.FColor)
End;

{ TRectangle implementation }
Constructor TRectangle.Create(AWidth : Integer; AHeight : Integer);
Begin
  Self.FName   := 'Rectangle';
  Self.FColor  := 'Blue';
  Self.FWidth  := AWidth;
  Self.FHeight := AHeight;
  WriteLn('[TRectangle] Created ', AWidth, 'x', AHeight)
End;

Destructor TRectangle.Destroy;
Begin
  WriteLn('[TRectangle] Destroyed')
End;

Procedure TRectangle.Describe;
Begin
  WriteLn('Rectangle ', Self.FWidth, 'x', Self.FHeight, ', Color: ', Self.FColor)
End;

Function TRectangle.Area : Integer;
Begin
  Result := Self.FWidth * Self.FHeight
End;

{ TCircle implementation }
Constructor TCircle.Create(ARadius : Integer);
Begin
  Self.FName   := 'Circle';
  Self.FColor  := 'Red';
  Self.FRadius := ARadius;
  WriteLn('[TCircle] Created radius=', ARadius)
End;

Destructor TCircle.Destroy;
Begin
  WriteLn('[TCircle] Destroyed')
End;

Procedure TCircle.Describe;
Begin
  WriteLn('Circle radius=', Self.FRadius, ', Color: ', Self.FColor)
End;

Function TCircle.Area : Integer;
Var Approx : Integer;
Begin
  { Approximate: pi * r^2, using pi ~ 3 for integer math }
  Approx := 3 * Self.FRadius * Self.FRadius;
  Result := Approx
End;

{ Main Program }
Var
  R  : TRectangle;
  C  : TCircle;
  W  : Integer;
  H  : Integer;
  Ra : Integer;

Begin
  WriteLn('=== Inheritance Test ===');
  WriteLn('Enter rectangle width: ');
  ReadLn(W);
  WriteLn('Enter rectangle height: ');
  ReadLn(H);
  WriteLn('Enter circle radius: ');
  ReadLn(Ra);

  R := TRectangle.Create(W, H);
  C := TCircle.Create(Ra);

  WriteLn('--- Describe (overridden method) ---');
  R.Describe;
  C.Describe;

  WriteLn('--- Areas ---');
  WriteLn('Rectangle area: ', R.Area);
  WriteLn('Circle area (approx): ', C.Area);

  R.Free;
  C.Free;

  WriteLn('Test 5 PASSED')
End.

package code;
import static code.Tokens.*;
%%
%class Lexer
%type Tokens
L=[A-Z]
l=[a-z]
D=[0-9]
G=[_]
P=[.]
S=[/]
DP=[:]
GM=[-]
A=[@]
espacio=[ ,\t,\r,\n]+
%{
 public String lexeme;
%}
%%

(https?{DP}{S}{S}www{P}{l}+{P}{l}{l}+({P}{l}{l}+)?) {lexeme=yytext(); return Web;}
(AE{L}{GM}{D}{D}{D}{GM}{L}) {lexeme=yytext(); return Private;}
(01{GM}A{L}{L}{GM}{D}{D}) {lexeme=yytext(); return Bus;}
(A{GM}{D}{D}{D}{GM}{L}{L}{L}) {lexeme=yytext(); return Taxi;}
(((0{D}{D}{D}{D}{D}{D})|({l}+{P}{l}+)){A}up{P}edu{P}mx) {lexeme=yytext(); return Email;}
 . {return ERROR;}
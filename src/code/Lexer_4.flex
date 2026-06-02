package code;
import static code.Tokens.*;
%%
%class Lexer
%type Tokens
L=[a-zA-Z]+
D=[0-9]+
G=[_]
P=[.]
espacio=[ ,\t,\r,\n]+
%{
 public String lexeme;
%}
%%

int |
if |
else |
while {lexeme=yytext(); return Reservadas;}
{espacio} {/*Ignore*/}
"//".* {/*Ignore*/}
"=" {return Igual;}
"+" {return Suma;}
"-" {return Resta;}
"*" {return Multiplicacion;}
"/" {return Division;}
{L}+(({G}?{L}*{D}*)|{D}*{G}?{D}*) {lexeme=yytext(); return Identificador;}

(-?{D}+({P}{D}+)?) {lexeme=yytext(); return Numero;}
 . {return ERROR;}
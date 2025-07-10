package com.interpreter;

// If "this" is used to refer to the member of the instance of a class, then
// using "static" should remove the need to use "this", because "static" means
// that you don't need to instantiate an object to access its static member

enum TokenType {
    PLUS, MINUS, MULT, DIV, LPAREN, RPAREN, ILLEGAL
}

public class Token {
    TokenType type;
    String data;
}

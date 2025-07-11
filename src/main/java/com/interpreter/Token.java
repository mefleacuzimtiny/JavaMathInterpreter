package com.interpreter;

// If "this" is used to refer to the member of the instance of a class, then
// using "static" should remove the need to use "this", because "static" means
// that you don't need to instantiate an object to access its static member

enum TokenType {
    PLUS, MINUS, MULT, DIV, LPAREN, RPAREN, NUMBER, ILLEGAL
}

public class Token {
    TokenType type;
    private int pos;
    int length = 0;

    public Token(TokenType kind, int start) {
        this.type = kind;
        this.pos = start;
    }

    public int getStart() {
        return pos;
    }
    public int getEnd() {
        return pos + length;
    }
}

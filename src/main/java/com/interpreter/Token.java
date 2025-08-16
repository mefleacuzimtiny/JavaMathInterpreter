package com.interpreter;

// If "this" is used to refer to the member of the instance of a class, then
// using "static" should remove the need to use "this", because "static" means
// that you don't need to instantiate an object to access its static member

import java.util.HashMap;

enum TokenType {
    UNARY,
    PLUS,
    MINUS,
    MULT,
    DIV,
    POW,
    PERC,
    LPAREN,
    RPAREN,
    NUMBER,
    ILLEGAL,
    EOL,
}

public class Token {

    TokenType type;
    private int pos;
    int length = 0;

    static HashMap<TokenType, String> TokToChr = new HashMap<>();
    static {
        TokToChr.put(TokenType.PLUS, "+");
        TokToChr.put(TokenType.MINUS, "-");
        TokToChr.put(TokenType.MULT, "*");
        TokToChr.put(TokenType.DIV, "/");
        TokToChr.put(TokenType.POW, "^");
        TokToChr.put(TokenType.PERC, "%");
        TokToChr.put(TokenType.LPAREN, "(");
        TokToChr.put(TokenType.RPAREN, ")");
    }

    public Token(TokenType kind) {      // to create implied/invisible operators
        this.type = kind;
        this.pos = 0;
        this.length = 0;
    }
    public Token(TokenType kind, int start) {
        this.type = kind;
        this.pos = start;
        this.length = 1;
    }
    public Token(TokenType kind, int start, int len) {
        this.type = kind;
        this.pos = start;
        this.length = len;
    }

    public String getOpChr() {
        return TokToChr.get(type);
    }

    public int getStart() {
        return this.pos;
    }
    public int getEnd() {
        return this.pos + this.length;
    }
    public void setStart(int start) {
        this.pos = start;
    }
    public void setEnd(int end) {
        this.length = end - this.pos;
    }
    public void setType(TokenType tokentype) {
        this.type = tokentype;
    }
    public void setData(TokenType tokentype, int len) {
        this.type = tokentype;
        this.length = len;
    }
    public String getData(String src) {
        return src.substring(this.pos, this.length);
    }
}

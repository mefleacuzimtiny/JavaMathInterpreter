package com.interpreter;

import com.interpreter.Token;

/*
Remember that for any lexer... don't try to create the stream of tokens in one go...
You have to lex one token at a time.
 */

import java.util.ArrayList;
import java.util.HashMap;

public class Lexer {
    static HashMap<Character, TokenType > TokenMap = new HashMap<>();
    String input;
    int seek = 0;
    ArrayList<Token> tokens = new ArrayList<>();

    static {
        TokenMap.put('+', TokenType.PLUS);
        TokenMap.put('-', TokenType.MINUS);
        TokenMap.put('*', TokenType.MULT);
        TokenMap.put('/', TokenType.DIV);
        TokenMap.put('(', TokenType.LPAREN);
        TokenMap.put(')', TokenType.RPAREN);
    }

    public Lexer(String str){
        this.input = str;
        tokenize();
    }

    Character prevChr(){
        return input.charAt(seek-1);
    }
    Character nextChr() {
        return input.charAt(seek+1);
    }
    Character getChr() {
        if (seek == input.length()) {
            return '\n';
        }
        return input.charAt(seek++);
    }
    void tokenize() {
        while (seek < input.length()) {
             tokens.add(lexToken());
        }
    }
    int intLen() {
        int len = 1;
        while (seek < input.length() && Character.isDigit(getChr())) {
            len++;
        }
        return len;
    }
    int numTokenLen(char startchar) {
        /*
        if digit:
            count digits
        if dot:
            if digit:
                count digits
            else:
                illegal token
         */

        int len = 1;
        int dots = startchar == '.'? 1 : 0;
        while (seek < input.length()) {
            Character chr = getChr();
            if (Character.isDigit(chr)) {
                len++;
            } else if (chr == '.') {
                len++;
                dots++;
            } else {
                break;
            }
        }
        if (seek != input.length()) { // if guard is to prevent the last token from repeating if it's a number token
            seek--;
        }
        if (dots > 1 || prevChr() == '.') {
            return -len;
        }
        return len;
    }
    void skipSpaces() {
        while (seek < input.length() && input.charAt(seek) == ' ') {
            seek++;
        }
    }
    Token lexToken() {
        skipSpaces();
        Character chr = getChr();
        Token curToken = new Token(TokenType.ILLEGAL, seek-1);
        if (Character.isDigit(chr) || chr == '.') {
            int len = numTokenLen(chr);
            if (len > 0) {
                curToken.setData(TokenType.NUMBER, len);
            } else {
                curToken.setData(TokenType.ILLEGAL, -len);
            }
            return curToken;
        }
        if (TokenMap.get(chr) != null) {
            curToken.setType(TokenMap.get(chr));
            return curToken;
        }
        return curToken;
    }
    void printTokens() {
        for (Token tok : tokens) {
            System.out.print(tok.type + "(" + input.substring(tok.getStart(), tok.getEnd()) + "), ");
        }
    }
}
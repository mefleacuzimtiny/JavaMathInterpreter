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

    Character getChr() {
        while (seek < input.length() && input.charAt(seek) == ' ') {
            seek++;
        }
        if (seek == input.length()) {
            return ' ';
        }
        return input.charAt(seek++);
    }
    void tokenize() {
        //Todo: Write the tokenizer function here... might need to make Token[] into the Java equivalent of a vector
        /*
        lexNumber():
            // integer part
            if its a digit,
                loop until no more digits.
            // decimal part:
            if its a dot,
                if it's a digit,
                    loop until no more digits.
                else,
                    illegal token
        lexToken():
            if its a digit,
                lexNumber()
            if its available in the Hashmap
                operator token
            else,
                illegal token
        */
        /* Character chr;
        while (seek < input.length()) {
            chr = getChr();
            Token token = new Token(TokenType.ILLEGAL, seek-1);
            if (chr == ' ') {
                chr = getChr();
            }
            if (Character.isDigit(chr)) {
                while (Character.isDigit(chr)) {
                    token.length++;
                    chr = getChr();
                }
                token.type = TokenType.NUMBER;
            }
            if (chr == '.') {
                if (Character.isDigit(chr)) {
                    while (Character.isDigit(chr)) {
                        token.length++;
                        chr = getChr();
                    }
                    token.type = TokenType.NUMBER;
                }
            }
            if (token.type != TokenType.ILLEGAL) {
                tokens.add(token);
                continue;
            }
            TokenType typeInMap = TokenMap.get(chr);
            if (typeInMap != null) {
                token.type = typeInMap;
                token.length++;
            }
            tokens.add(token);
        }
 */
        while (seek < input.length()) {
             tokens.add(lexToken());
        }
    }
    int numTokenLen() {
        int len = 1;
        while (seek < input.length() && Character.isDigit(getChr())) {
            len++;
        }
        if (seek != input.length()) { // if guard is to prevent the last token from repeating if it's a number token
            seek--;
        }
        return len;
    }
    Token lexToken() {
        Character chr = getChr();
        Token curToken = new Token(TokenType.ILLEGAL, seek-1);
        if (Character.isDigit(chr)) {
            curToken.setType(TokenType.NUMBER);
            curToken.length = numTokenLen();
//            curToken.setData(TokenType.NUMBER, numTokenLen());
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
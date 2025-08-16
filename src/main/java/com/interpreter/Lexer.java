package com.interpreter;

import com.interpreter.Token;
import com.interpreter.exceptions.IllegalTokenException;

/*
Remember that for any lexer... don't try to create the stream of tokens in one go...
You have to lex one token at a time.
 */

import java.util.ArrayList;
import java.util.HashMap;

import static com.interpreter.Errors.errAtIllegal;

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
        TokenMap.put('^', TokenType.POW);
        TokenMap.put('(', TokenType.LPAREN);
        TokenMap.put(')', TokenType.RPAREN);
    }

    public Lexer(String str){
        this.input = str;
        tokenize();
    }

    String getTokenString(Token tok) {
        if (tok.type == TokenType.EOL) {
            return "EOL";
        }

        return input.substring(tok.getStart(), tok.getEnd());
    }
    public static String getTokenString(Token tok, String inp) {
        if (tok.type == TokenType.EOL) {
            return "Token(EOL)";
        }
        return inp.substring(tok.getStart(), tok.getEnd());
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
        tokens.add(new Token(TokenType.EOL, -1));
    }

    void skipSpaces() {
        while (seek < input.length() && input.charAt(seek) == ' ') {
            seek++;
        }
    }

    int numTokenLen(char startchar) {
        int len = 1;
        int dots = startchar == '.'? 1 : 0;
        Character chr = startchar;

        while (seek < input.length()) {
            chr = getChr();

            if (Character.isDigit(chr)) {
                len++;
            } else if (chr == '.') {
                len++;
                dots++;
            } else {
                break;
            }
        }

        if (seek != input.length() || chr == ')') { // if guard is to prevent the last token from repeating if it's a number token
            seek--;
        }

        if (dots > 1 || prevChr() == '.') {
            return -len;
        }
        return len;
    }

    Token lexToken(){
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
        }

        if (TokenMap.get(chr) != null) {;
            curToken.setType(TokenMap.get(chr));
            return curToken;
        }

        if (curToken.type == TokenType.ILLEGAL) {
            //TODO: Swap out the generic exception for IllegalTokenException
//            throw new Exception(errAtIllegal(curToken, input));
//            throw new IllegalTokenException(errAtIllegal(curToken, input));
            throw new IllegalTokenException(curToken, input);
        }
        return curToken;
    }

    void printTokens() {
        for (Token tok : tokens) {
            System.out.print(tok.type + "('" + getTokenString(tok) + "'), ");
        }
        System.out.println();
    }
}
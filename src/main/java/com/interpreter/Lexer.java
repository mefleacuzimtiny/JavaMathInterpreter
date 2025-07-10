package com.interpreter;

/*
To write the lexer:
- Declare the token types as enums
- Map the Token types to their corresponding characters
*/

import com.interpreter.Token;
import java.util.HashMap;

public class Lexer {
    static HashMap<String, TokenType > TokenMap = new HashMap<>();
    String input;
    int seek = 0;
    Token[] tokens;

    static {
        TokenMap.put("+", TokenType.PLUS);
        TokenMap.put("-", TokenType.MINUS);
        TokenMap.put("*", TokenType.MULT);
        TokenMap.put("/", TokenType.DIV);
        TokenMap.put("(", TokenType.LPAREN);
        TokenMap.put(")", TokenType.RPAREN);
    }

    public Lexer(String str){
        this.input = str;
    }

    void tokenize() {
        //Todo: Write the tokenizer function here... might need to make Token[] into the Java equivalent of a vector
    }
}
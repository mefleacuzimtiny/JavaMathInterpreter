package com.interpreter;

import com.interpreter.Token;
import com.interpreter.Lexer;
import com.interpreter.Parser;

// Traverses tree

public class Interpreter {
    public static void main(String[] args) {

        // TODO: fix the bug with spaces causing the token locations to bug out
        String test_input = "-12 + (5 - 12) - 2(4-18) + 5(18-4/3)/9";
//        String test_input = "-12+(5-12)-2(4-18)+5(18-4/3)/9";
//        String test_input = "-12 + (5 - 12.345) - 2(4-18) + 5(18-4/3)/9";
//        String test_input = "-1234+5";
        Lexer tokenizer = new Lexer(test_input);
        Parser tree = new Parser(tokenizer);
        tokenizer.tokenize();

        tokenizer.printTokens();
    }
}
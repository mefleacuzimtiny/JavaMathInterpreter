package com.interpreter;

import com.interpreter.Token;
import com.interpreter.Lexer;
import com.interpreter.Parser;

// Traverses tree

public class Interpreter {
    public static void main(String[] args) {
//        String test_input = "-12    + (5 - 12.123) - 2(4 - 18) + 5(18-4/3)/9";
//        String test_input = "-12+(5-12)-2(4-18)+5(18-4/3)/9";
//        String test_input = "-12 + (5 - 12.345) - 2(4-18) + 5(18-4/3)/9";
//        String test_input = "    -  1234       +5 ";
        String test_input = "-12.345 + 5";
//        String test_input = "   .   34";
        Lexer tokenizer = new Lexer(test_input);
        Parser tree = new Parser(tokenizer);
        tokenizer.tokenize();

        // TODO: configure lexer to support floats

        tokenizer.printTokens();
    }
}
package com.interpreter;

import com.interpreter.Token;
import com.interpreter.Lexer;
import com.interpreter.Parser;

public class Interpreter {
    public static void main(String[] args) {

        String test_input = "-12 + (5 - 12) - 2(4-18) + 5(18-4/3)/9";
        Lexer tokenizer = new Lexer(test_input);
        Parser tree;

        System.out.println(tokenizer.TokenMap.get("+"));

    }
}
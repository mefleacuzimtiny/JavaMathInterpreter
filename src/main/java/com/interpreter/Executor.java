package com.interpreter;

/*
Traverses Tree (AST):
    - using DFS
    - in the case of a compiler:
        generates bytecode or assembly
    - in the case of an interpreter:
        accumulates result at root node
 */

public class Executor {

    void printInfix(Node curNode) {

    }
    void printPrefix(Node curNode) {

    }
    void printPostfix(Node curNode) {

    }

    public static void main(String[] args) {
//        String test_input = "-12    + (5 - 12.123) - 2(4 - 18) + 5(18-4/3)/9";
//        String test_input = "-12+(5-12)-2(4-18)+5(18-4/3)/9";
//        String test_input = "-12 + (5 - 12.345) - 2(4-18) + 5(18-4/3)/9";
//        String test_input = "    -  1234       +5 ";
        String test_input = "-12.345 + 5(42-69)";
//        String test_input = "   .   34";

        // TODO: Map corresponding function calls to token types
        Lexer tokenizer = new Lexer(test_input);
        tokenizer.printTokens();
        Parser tree = new Parser(tokenizer);
        Executor executor = new Executor();
        executor.printPrefix(tree.root);
    }
}
package com.interpreter;

/*
Traverses Tree (AST):
    - using DFS
    - in the case of a compiler:
        generates bytecode or assembly
    - in the case of an interpreter:
        accumulates result at root node
 */

import com.interpreter.exceptions.*;


public class Executor {

    String input;
    Lexer tokenizer;
    Parser tree;

    Executor(String inp) {
        input = inp;
        tokenizer = new Lexer(inp);
        tree = new Parser(tokenizer);
    }

    double execute(Node curNode) throws ZeroDivisionException {      // expects zero division error
        if (curNode == null) {
            return 0;
        } else if (curNode.token.type == TokenType.NUMBER) {
            return Double.parseDouble(tokenizer.getTokenString(curNode.token));
        }
        double left = execute(curNode.left);
        double right = execute(curNode.right);
        switch (curNode.token.type) {
            case PLUS:
                return left + right;
            case MINUS:
                return left - right;
            case DIV:
                if (right == 0) {
                    throw new ZeroDivisionException(curNode.right.token, input);
                }
                return left / right;
            case MULT:
                return left * right;
            case POW:
                return Math.pow(left, right);
        }
        //throw unknown operation error
        return 0;
    }

    void printInfix(Node curNode) {
        if (curNode == null) {
            return;
        }
        String brackets = "()";
        if (curNode.token.type == TokenType.NUMBER) {
            brackets = "  ";
        }

        System.out.print(brackets.charAt(0));
        printInfix(curNode.left);

        String toPrint = Lexer.getTokenString(curNode.token, input);
        if (curNode.token.type != TokenType.NUMBER) {
            toPrint = curNode.token.getOpChr();
        }
        System.out.print(toPrint);

        if (curNode.token.type == TokenType.EOL) {
            System.out.print("\n");
        }
        printInfix(curNode.right);
        System.out.print(brackets.charAt(1));
    }

    void printTree(Node curNode, String prefix, boolean isLeft) {
        if (curNode == null) return;

        String branch;
        if (curNode == tree.root) {
            branch = "\n   [";
        } else if (isLeft) {
            branch = "├──[";
        } else {
            branch = "└──[";
        }

        String toPrint = Lexer.getTokenString(curNode.token, input);
        if (curNode.token.type != TokenType.NUMBER) {
            toPrint = curNode.token.getOpChr();
        }
        System.out.println(prefix + branch + toPrint + "]");

        String childPrefix = prefix + (isLeft ? "│   " : "    ");
        printTree(curNode.left, childPrefix, true);
        printTree(curNode.right, childPrefix, false);
    }

    void printPostfix(Node curNode) {
        if (curNode == null) {
            return;
        }
        printPostfix(curNode.left);
        printPostfix(curNode.right);

        String toPrint = Lexer.getTokenString(curNode.token, input);
        if (curNode.token.type != TokenType.NUMBER) {
            toPrint = curNode.token.getOpChr();
        }
        System.out.print(toPrint);
        if (curNode.token.type == TokenType.EOL) {
            System.out.print("\n");
        } else {
            System.out.print(", ");
        }
    }

}
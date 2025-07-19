package com.interpreter;

import java.util.ArrayList;

// Constructs tree

/* General Recursive Descent Structure
For the first parent(), where parent() is root()
generate():
    if no tokens:
        return result;
    result = root();
    if type is not EOL or EOF:
        error("Uninitialized Delimiter");
    return result;

For each level of precedence or type of parent until child() is leaf()...
parent():
    result = Child()
    while not end and (token.type exists in precedence level hashmap):
        advance();
        result = new Node(result, child(), token);

leaf():
    For unary operator nodes:
    advance();
    result = new Node(null, leaf(), type);

    For actual leaf types:
    result = new Node(type);
    advance();

    For nesting operators (such as '('):
    advance();
    result = root();        // call to lowest precedence level
    if no delimiter:
        error("Unterminated Delimiter");
    advance();
 */

class Node {
    Token token;
    Node right;
    Node left;

    Node(Token tok) {
        token = tok;
    }

    public Node(Token tok, Node lChild, Node rChild) {
        token = tok;
        left = lChild;
        right = rChild;
    }
    public Node(Token tok, Node rChild) {
        token = tok;
        right = rChild;
    }
    public Node(TokenType toktype, Node lChild, Node rChild) {
        // to create implied/invisible operators
        token = new Token(toktype);
        right = rChild;
        left = lChild;
    }
}

public class Parser {
    ArrayList <Token> tokens;
    int pos = 0;
    Token curToken;
    Node root;
    String input;

    ArrayList <ArrayList <TokenType>> Precedence;
    public Parser(Lexer lexer) {
        tokens = lexer.tokens;
        input = lexer.input;
//        generate();
    }
    boolean eol() {
        return pos == tokens.size();
    }
    void adv() {
        curToken = tokens.get(pos++);
        Lexer.getTokenString(curToken, input);
    }

    public void generate() {
        if (tokens.isEmpty()) {
            root = new Node(new Token(TokenType.NUMBER, 0 , 0));
            return;
        }
        adv();
        root = expression();

        if (curToken.type != TokenType.EOL) {
            // if parsing ends prematurely (i.e tokens are remaining),
            // raise UNINITIALIZED DELIMITER EXCEPTION for uninitialized ')' delimiter
            System.out.println(errAt(curToken, "Parsing ended prematurely. Uninitialized Delimiter '('"));
            System.out.println((tokens.size() - pos) + " tokens remain.");
        }
    }
    Node expression() {
        Node parent = term();
        while (!eol() && (curToken.type == TokenType.PLUS || curToken.type == TokenType.MINUS)){
            Token op_token = curToken;
            adv();
            parent = new Node(op_token, parent, term());
        }
        return parent;
    }
    Node term() {
        Node child = factor();
        while (!eol() && (curToken.type == TokenType.MULT || curToken.type == TokenType.DIV)){
            Token op_token = curToken;
            adv();
            child = new Node(op_token, child, factor());
        }
        return child;
    }
    Node factor() {
        Node leaf = new Node(curToken);
        switch (curToken.type) {
            case TokenType.LPAREN:
                Token refToken = curToken;
                adv();
                leaf = expression();
                if (curToken.type != TokenType.RPAREN) {
                    // throw UNTERMINATED '(' ERROR
                    System.out.println(errAt(refToken, "Unterminated '('"));
                    break;
                }
                adv();
                break;
            case TokenType.PLUS, TokenType.MINUS:
                Token unary_op = curToken;
                adv();
                leaf = new Node(unary_op, factor());
                break;
            case TokenType.NUMBER:
//                Node coef = new Node(curToken);
                adv();
                if (curToken.type == TokenType.LPAREN) {
                    leaf = new Node(TokenType.MULT, leaf, factor());
                }
                break;
        }
        return leaf;
    }

    String errAt(Token tok, String errTxt) {
        return errTxt + " at col " + tok.getStart() + '\n' + input + '\n' + "~".repeat(tok.getStart()) + "^";
    }
}

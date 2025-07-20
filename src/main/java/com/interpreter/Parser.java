package com.interpreter;

import java.util.ArrayList;
import java.util.Arrays;

import static com.interpreter.Errors.errAt;
import static com.interpreter.Errors.errAtUninitialized;
import static com.interpreter.Errors.errAtUnterminated;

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

class Precedence {
    static ArrayList <ArrayList <TokenType>> PrecLevel = new ArrayList<>();

    static {
        PrecLevel.add(new ArrayList<TokenType>(Arrays.asList(TokenType.PLUS, TokenType.MINUS)));
        PrecLevel.add(new ArrayList<TokenType>(Arrays.asList(TokenType.MULT, TokenType.DIV)));
        PrecLevel.add(new ArrayList<TokenType>(Arrays.asList(TokenType.POW)));
    }

    public static boolean isInLevel(TokenType toktype, int lvl) {
        return PrecLevel.get(lvl).contains(toktype);
    }

    public static int highest() {
        return PrecLevel.size();
    }
    public static boolean highest(int lvl) {
        return PrecLevel.size() == lvl;
    }
}

public class Parser {
    ArrayList <Token> tokens;
    int pos = 0;
    Token curToken;
    Node root;
    String input;

    public Parser(Lexer lexer) {
        tokens = lexer.tokens;
        input = lexer.input;
        generate();
    }

    Node elementLvl(int lvl) {
        if (lvl == Precedence.highest()) {
            return factor();
        }
        Node parent = elementLvl(lvl+1);
        while (!eol() && Precedence.isInLevel(curToken.type, lvl)) {
            Token op_token = curToken;
            adv();
            parent = new Node(op_token, parent, elementLvl(lvl+1));
        }
        return parent;
    }


    boolean eol() {
        return pos == tokens.size();
    }
    void adv() {
        curToken = tokens.get(pos++);
        Lexer.getTokenString(curToken, input);
    }
    void reg() {
        curToken = tokens.get(pos--);
        Lexer.getTokenString(curToken, input);
    }

    public void generate() {
        if (tokens.isEmpty()) {
            root = new Node(new Token(TokenType.NUMBER, 0 , 0));
            return;
        }
        adv();
        root = elementLvl(0);
        //  root = expression();

        if (curToken.type != TokenType.EOL) {
            // TODO: throw Uninitialized Delimiter Exception
            // if parsing ends prematurely (i.e tokens are remaining),
            // raise UNINITIALIZED DELIMITER EXCEPTION for uninitialized ')' delimiter
            System.out.println(errAtUninitialized(curToken, input));
            //  System.out.println(errAt(curToken, "Parsing ended prematurely. Uninitialized Delimiter '('"));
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
                leaf = elementLvl(0);
                if (curToken.type != TokenType.RPAREN) {
                    // TODO: throw Unterminated Scope Exception
                    System.out.println(errAt(refToken, "Unterminated '('", input));
                    System.out.println(errAtUnterminated(curToken, input));
                    break;
                }
                adv();
                break;
            case TokenType.PLUS, TokenType.MINUS:
                adv();
                leaf = new Node(leaf.token, factor());
                break;
            case TokenType.NUMBER:
                adv();
                if (curToken.type == TokenType.LPAREN) {
                    leaf = new Node(TokenType.MULT, leaf, factor());
                }
                break;
        }
        return leaf;
    }
}

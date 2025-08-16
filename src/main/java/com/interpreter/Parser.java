package com.interpreter;

import com.interpreter.exceptions.UninitializedSubexprException;
import com.interpreter.exceptions.UnterminatedSubexprException;

import java.util.ArrayList;
import java.util.List;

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

enum PrecType {
    UNARY, BINARY
}
class Prec {
    PrecType type;
    ArrayList<TokenType> tokenTypes;

    Prec(PrecType precType, TokenType... precTokenTypes) {
        type = precType;
        tokenTypes = new ArrayList<>(List.of(precTokenTypes));
    }

    public boolean isUnary() {
        return type == PrecType.UNARY;
    }
    public boolean lvlContains(TokenType toktype) {
        return tokenTypes.contains(toktype);
    }
}

class Precedences {
    static ArrayList <ArrayList <TokenType>> PrecLevel = new ArrayList<>();

    static ArrayList <Prec> PrecLvl = new ArrayList<>();

    static {
//        PrecLevel.add(new ArrayList<TokenType>(Arrays.asList(TokenType.PLUS, TokenType.MINUS)));
//        PrecLevel.add(new ArrayList<TokenType>(Arrays.asList(TokenType.MULT, TokenType.DIV)));
//        PrecLevel.add(new ArrayList<TokenType>(Arrays.asList(TokenType.UNARY)));
//        PrecLevel.add(new ArrayList<TokenType>(Arrays.asList(TokenType.POW)));

        PrecLvl.add(new Prec(PrecType.BINARY, TokenType.PLUS, TokenType.MINUS));
        PrecLvl.add(new Prec(PrecType.BINARY, TokenType.MULT, TokenType.DIV));
        PrecLvl.add(new Prec(PrecType.UNARY, TokenType.PLUS, TokenType.MINUS));
//        PrecLvl.add(new Prec(PrecType.UNARY, TokenType.UNARY));
        PrecLvl.add(new Prec(PrecType.BINARY, TokenType.POW));
    }

    public static boolean levelContains(TokenType toktype, int lvl) {
        return PrecLvl.get(lvl).tokenTypes.contains(toktype);
    }
    public static int highestLvl() {
        return PrecLvl.size();
    }
    public static boolean isHighest(int lvl) {
        return PrecLvl.size() == lvl;
    }
    public static boolean levelIsUnary(int lvl) {
        return PrecLvl.get(lvl).isUnary();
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

//    Node elementLvl(int lvl) {
//        if (lvl == Precedence.highest()) {
//            return factor();
//        }
//        Node parent = elementLvl(lvl+1);
//        while (!eol() && Precedence.isInLevel(curToken.type, lvl)) {
//            Token op_token = curToken;
//            adv();
//            /*
//            if (Precedence.isUnary):
//                parent = new Node(op_token, null, elementLvl(lvl+1));
//                continue;
//             */
//            parent = new Node(op_token, parent, elementLvl(lvl+1));
//        }
//        return parent;
//    }

    Node elementLvl(int lvl) {
        if (lvl == Precedences.highestLvl()) {
            return primary();
        }

        Node parent = elementLvl(lvl + 1);
        Prec prec = Precedences.PrecLvl.get(lvl);

        while (!eol() && prec.lvlContains(curToken.type)) {
            Token op_token = curToken;
            adv();

            if (prec.isUnary()) {
                parent = new Node(op_token, null, elementLvl(lvl + 1));
            } else {
                parent = new Node(op_token, parent, elementLvl(lvl + 1));
            }
        }

        return parent;
    }


    boolean eol() {
        return pos == tokens.size();
    }
    void adv() {
        curToken = tokens.get(pos++);
    }
    void reg() {
        curToken = tokens.get(pos--);
    }

    public void generate() {
        if (tokens.isEmpty()) {
            root = new Node(new Token(TokenType.NUMBER, 0 , 0));
            return;
        }
        adv();
        root = expression();
        if (curToken.type != TokenType.EOL) {
            // TODO: throw Uninitialized Delimiter Exception
            // raise UNINITIALIZED DELIMITER EXCEPTION for uninitialized ')' delimiter
//            throw new BraceMismatchException("Parsing ended prematurely\n" + errAtUninitialized(curToken, input) + "\n" + (tokens.size() - pos) + " tokens remain.", input);
            throw new UninitializedSubexprException(curToken, input, tokens.size() - pos);
//            System.out.println("Parsing ended prematurely\n" + errAtUninitialized(curToken, input) + "\n" + (tokens.size() - pos) + " tokens remain.");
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
        Node parent = unaryExpr();
        while (!eol() && (curToken.type == TokenType.MULT || curToken.type == TokenType.DIV)){
            Token op_token = curToken;
            adv();
            parent = new Node(op_token, parent, unaryExpr());
        }
        return parent;
    }
    Node unaryExpr() {
        if (!eol() && (curToken.type == TokenType.MINUS || curToken.type == TokenType.PLUS)) {
            Token op = curToken;
            adv();
            return new Node(op, unaryExpr());
        }
        return exponential();
    }
    Node exponential() {
        Node child = primary();
        while (!eol() && (curToken.type == TokenType.POW)){
            Token op_token = curToken;
            adv();
            child = new Node(op_token, child, exponential());
        }
        return child;
    }
    Node primary() {
        Node leaf = new Node(curToken);
        switch (curToken.type) {
            case TokenType.LPAREN:
                Token refToken = curToken;
                adv();
                leaf = expression();
                if (curToken.type != TokenType.RPAREN) {
//                    System.out.println(errAt(refToken, "Unterminated '('", input));
//                    System.out.println(errAtUnterminated(curToken, input));
//                    throw new BraceMisMatch
//                    throw new BraceMismatchException("Unterminated '('" + errAtUnterminated(curToken, input), input);
//                    throw new BraceMismatchException("Unterminated '('", input);
                    throw new UnterminatedSubexprException(curToken, input);
                }
                adv();
                if (curToken.type == TokenType.LPAREN) {
                    leaf = new Node(TokenType.MULT, leaf, primary());
                }
                break;
            case TokenType.NUMBER:
                adv();
                if (curToken.type == TokenType.LPAREN) {
                    leaf = new Node(TokenType.MULT, leaf, primary());
                }
                break;
        }
        return leaf;
    }
}

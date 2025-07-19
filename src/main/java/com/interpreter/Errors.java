package com.interpreter;

import static com.interpreter.Lexer.getTokenString;

public class Errors {

    static String errAtIllegal(Token tok, String src) {
        return errAt(tok, "ILLEGAL TOKEN: \"" + getTokenString(tok, src) + "\"", src);
    }

    static String errAtUnterminated(Token tok, String src) {
        return errAt(tok, "UNTERMINATED \"" + getTokenString(tok, src) + "\"", src);
    }

    static String errAtUninitialized(Token tok, String src) {
        return errAt(tok, "UNINITIALIZED \"" + getTokenString(tok, src) + "\"", src);
    }

    static String errAt(Token tok, String errTxt, String src) {
        return errTxt + " at col " + tok.getStart() + '\n' + src + '\n' + "~".repeat(tok.getStart()) + "^";
    }
}

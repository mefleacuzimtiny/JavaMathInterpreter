package com.interpreter.exceptions;

import com.interpreter.Token;

import static com.interpreter.Errors.errAtUnterminated;

public class UnterminatedSubexprException extends RuntimeException {
    public UnterminatedSubexprException(Token tok, String src) {
        super("Unterminated '('" + errAtUnterminated(tok, src));
    }
}

package com.interpreter.exceptions;

import com.interpreter.Token;

import static com.interpreter.exceptions.Errors.errAtUnterminated;

public class UnterminatedSubexprException extends RuntimeException {
    public UnterminatedSubexprException(Token tok, String src) {
        super(errAtUnterminated(tok, src));
    }
}

package com.interpreter.exceptions;

import com.interpreter.Token;

import static com.interpreter.exceptions.Errors.errAtUninitialized;

public class UninitializedSubexprException extends RuntimeException {
    public UninitializedSubexprException(Token tok, String src, int rem_toks) {

        super("Parsing ended prematurely\n" + errAtUninitialized(tok, src) + "\n" + rem_toks + " tokens remain.");
    }
}

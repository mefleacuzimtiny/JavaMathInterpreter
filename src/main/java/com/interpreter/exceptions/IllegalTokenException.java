package com.interpreter.exceptions;

import com.interpreter.Errors.*;
import com.interpreter.Token;

import static com.interpreter.Errors.errAtIllegal;

public class IllegalTokenException extends RuntimeException{
    public IllegalTokenException(Token tok, String src) {
        super(errAtIllegal(tok, src));
    }
}

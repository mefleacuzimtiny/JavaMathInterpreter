package com.interpreter.exceptions;

import static com.interpreter.exceptions.Errors.*;
import com.interpreter.Token;

//import static com.interpreter.exceptions.Errors.errAt;

//public class ZeroDivisionException extends ArithmeticException{
public class ZeroDivisionException extends ArithmeticException{
    public ZeroDivisionException(Token tok, String src) {
        super(errAt(tok, "Division by zero", src));
    }
}

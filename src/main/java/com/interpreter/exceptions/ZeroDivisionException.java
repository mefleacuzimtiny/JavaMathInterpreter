package com.interpreter.exceptions;

import static com.interpreter.Errors.*;
import com.interpreter.Token;

//import static com.interpreter.Errors.errAt;

//public class ZeroDivisionException extends ArithmeticException{
public class ZeroDivisionException extends RuntimeException{
    public ZeroDivisionException(String errTxt) {
        super(errTxt);
    }
    public ZeroDivisionException(Token tok, String src) {
        super(errAt(tok, "Division by zero", src));
    }
}

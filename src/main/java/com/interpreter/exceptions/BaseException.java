package com.interpreter.exceptions;

import com.interpreter.Token;

public abstract class BaseException extends Exception{
    static String source_string;

    public static void setSourceString(String src) {
        source_string = src;
    }

//    static String errAt(Token tok, String errTxt) {
//        return errTxt + " at col " + tok.getStart() + '\n' + source_string + '\n' + "~".repeat(tok.getStart()) + "^";
//    }
}

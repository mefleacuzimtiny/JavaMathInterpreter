package com.interpreter;

import com.interpreter.exceptions.IllegalTokenException;
import com.interpreter.exceptions.UninitializedSubexprException;
import com.interpreter.exceptions.UnterminatedSubexprException;
import com.interpreter.exceptions.ZeroDivisionException;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        String test_input = "-12    + (5 - 12.123) - 2(4 - 18) + 5(18-4/3)/9";
//        String test_input = "-12+(5-12)-2(4-18)+5(18-4/3)/9";
//        String test_input = "-12^2 + (5 - 12.345) - 2(4-18) + 5(18-4/3)/9";
//        String test_input = "-12^2 + (5 - 12.345) - 2(4-18) + 5(18-4/3)@)/9";
//        String test_input = "    -  1234       +5 ";
//        String test_input = "-----12.345^4 + 5(42-69)";
//        String test_input = "-.345^2 + 5";
//        String test_input = "   .   34";
//        String test_input = "(-+--+-12 - 6)(12+-25)";

//        String input = test_input;

        // TODO: Map corresponding function calls to token types
        while (true) {
            Scanner input_stream = new Scanner(System.in);
            System.out.print("> ");
            String input = input_stream.nextLine();

            try {
                Executor executor = new Executor(input);
                executor.tokenizer.printTokens();
                executor.printInfix(executor.tree.root);
                System.out.println();
                executor.printPostfix(executor.tree.root);
                executor.printTree(executor.tree.root, "", false);
                System.out.println(executor.execute(executor.tree.root));
            } catch (ZeroDivisionException | IllegalTokenException | UnterminatedSubexprException |
                     UninitializedSubexprException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}

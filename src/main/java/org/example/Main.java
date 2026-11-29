
package org.example;

import java.util.List;

public class Main {

    private static double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero");
        }
        return a / b;
    }

    // TODO 1: Handle ArithmeticException
    public static double safeDivision(double a, double b) {
        try {
            return divide(a, b);
        } catch (ArithmeticException e) {
            return 0;
        }
    }

    // TODO 2 and 3: Handle exception and add finally block
    public static String getSecondLetter(String s, List<String> logMessages) {
        try {
            return s.substring(1, 2);
        } catch (StringIndexOutOfBoundsException e) {
            return "";
        } finally {
            logMessages.add("Exiting method");
        }
    }

    // TODO 4 and 5: Throw custom exception
    public static double safeDivideWithCustomException(double a, double b)
            throws CustomDivideByZeroException {

        try {
            return divide(a, b);
        } catch (ArithmeticException e) {
            throw new CustomDivideByZeroException(a, b);
        }
    }
}

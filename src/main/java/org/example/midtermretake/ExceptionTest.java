package org.example.midtermretake;

public class ExceptionTest {

    private static final int STUDENT_ID_LAST5 = 55435;
    private static final int AGE = 20;

    public static void main(String[] args) {
        try {
            int a = STUDENT_ID_LAST5;
            int b = AGE;

            if (b <= 0) {
                throw new IllegalArgumentException("Age must be positive value and non zero");
            }

            int result = a % b;
            System.out.println("Result: " + result);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}


/*

Custom Exception


public class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}


 */


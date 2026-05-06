package org.example.ExceptionHandling;

public class ArithmeticExceptionLearn {
    public void arithmeticExp() {
        System.out.println("Arithmetic Exception");

        Integer a = 20;
        Integer b = 0;

        try {
            int ans = a / b;
            System.out.println("Answer: " + ans);

            /*  Exception in thread "main" java.lang.ArithmeticException: / by zero
                at org.example.ExceptionHandling.ArithmeticExceptionLearn.arithmeticExp(ArithmeticExceptionLearn.java:11)
                at org.example.Main.main(Main.java:21)
            */

        } catch (ArithmeticException e) {
            System.out.println(e); // Thrown Error: java.lang.ArithmeticException: / by zero
            System.out.println(e.getMessage()); //Error Message: / by zero
            System.out.println("Error: Division by 0!"); //Custom Error: Error: Division by 0!
        }



    }
}

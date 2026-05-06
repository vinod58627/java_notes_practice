package org.example.ExceptionHandling;

public class ArrayIndexOutOfBoundsExceptionError {

    public void arrayIndexError(int age) {
        System.out.println("ArrayIndexOutOfBoundsException Test");

        try {
            if (age > 18) {
                System.out.println("You are accepted");
            } else {
                throw new ArithmeticException("You Are not allowed.");
            }
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }

        try {
            int[] arr = {1, 2, 3, 4};
            System.out.println(arr[0]);
            System.out.println(arr[3]);
            System.out.println(arr[4]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
            System.out.println("Something went Wrong ");
        }finally {
            System.out.println("Finally Completed");
        }

    }
}

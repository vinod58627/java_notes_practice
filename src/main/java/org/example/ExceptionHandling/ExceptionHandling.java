package org.example.ExceptionHandling;

public class ExceptionHandling {

    //Exception Hanlding

    public void checkArithmeticError() {
        System.out.println("Arithmetic Handling");

        Integer x = 10;
        Integer y = 0;

        try {
            if (y > 0) {
                int d = x / y;
                System.out.println(d);
            } else {
                throw new ArithmeticException("Y should not be Zero");
            }
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
    public void checkArrayBound() {
        int[] arr = {1, 2, 3, 4, 5, 6};
        try {
            if (arr.length > 0) {
                System.out.println(arr[3]);
                if (arr.length > 6) {
                    System.out.println(arr[5]);
                } else {
                    throw new ArrayIndexOutOfBoundsException("Not Found");
                }
            } else {
                throw new NullPointerException("Should not be Empty");
            }
        }catch (NullPointerException e){
            System.out.println(e.getMessage());
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println(e.getMessage());
        }
    }
}

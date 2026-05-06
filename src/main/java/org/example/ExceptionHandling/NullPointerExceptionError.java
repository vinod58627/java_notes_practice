package org.example.ExceptionHandling;

public class NullPointerExceptionError {

    public void nullPointer(){

        String x = null;
        try {
            if (x != null) {
                System.out.println("Valid");
                if (x.length() == 0) {
                    throw new NullPointerException("Should Not be empty");
                }else{
                    System.out.println("Vinod");
                }
            } else {
                throw new NullPointerException("Name Should not be null");
            }
        }catch (NullPointerException e){
            System.out.println(e.getMessage());
        }

    }
}

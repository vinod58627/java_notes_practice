package org.example.OtherAdvanced;

import java.util.ArrayList;

public class LambdaExpressions {

    public void learnLambdaExp() {

        System.out.println("Learn Lambda Exp");
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(5);
        numbers.add(9);
        numbers.add(8);
        numbers.add(1);
        numbers.replaceAll(num -> num + 22);
        System.out.println(numbers);
        numbers.forEach(num -> System.out.println(num + 22));
        System.out.println(numbers);

    }
}

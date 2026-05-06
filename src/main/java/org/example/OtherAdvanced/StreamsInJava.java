package org.example.OtherAdvanced;

import java.lang.reflect.Array;
import java.util.*;

public class StreamsInJava {
    public void streamsJava() {
        System.out.println("Streams");
        List<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);
        System.out.println(numbers);
        var x = numbers.stream().map(n -> n * 2).toList();
        System.out.println(x);


    }

    public void streamMap() {
        List<String> str = Arrays.asList("Vinod", "Kumar", "Suman", "Hepsi", "Praveen");
        System.out.println(str);//[Vinod, Kumar, Suman, Hepsi, Praveen]

        var x = str.stream().map(item -> item + " -Added").toList();
        System.out.println(x);//[Vinod -Added, Kumar -Added, Suman -Added, Hepsi -Added, Praveen -Added]

        var y = x.stream().map(item -> item.split("-")[0]).toList();
        System.out.println(y);//[Vinod , Kumar , Suman , Hepsi , Praveen ]

        y.stream().forEach(System.out::println);
       /* Vinod
        Kumar
        Suman
        Hepsi
        Praveen  */

        List<Integer> val = Arrays.asList(1, 3, 5, 7, 8, 3, 6);
        var z = val.stream().map(item -> item + 22).toList();
        System.out.println(z);//[23, 25, 27, 29, 30, 25, 28]


    }

    public void streamFilter() {
        List<Integer> num = Arrays.asList(99, 88, 76, 66, 55, 44, 33, 22, 78);
        System.out.println(num);//[99, 88, 76, 66, 55, 44, 33, 22, 78]
        var x = num.stream().filter(item -> item > 50).map(reg -> reg + 10).toList();
        System.out.println(x);//[109, 98, 86, 76, 65, 88]

        List<String> names = Arrays.asList("Vinod", "Kumar", "Suman", "Hepsi", "Praveen", "vikram-kumar", "Amar");
        System.out.println(names.stream().filter(str -> !str.contains("-")).toList());//[Vinod, Kumar, Suman, Hepsi, Praveen, Amar]
        System.out.println(names.stream().filter(str -> str.contains("-")).toList());//[vikram-kumar]

        //Find Even numbers

        var y = num.stream().filter(item -> item % 2 == 0).toList();
        System.out.println(y);//[88, 76, 66, 44, 22, 78]
        var z = num.stream().filter(item -> item % 2 != 0).toList();
        System.out.println(z);//[99, 55, 33]
        z.stream().forEach(System.out::println);
        /*99
        55
        33*/
    }

    public void streamReduce() {
        System.out.println("Reduce");
        List<Integer> num = Arrays.asList(99, 88, 76, 66, 55, 44, 33, 22, 78);
        System.out.println(num);//[99, 88, 76, 66, 55, 44, 33, 22, 78]
        var sum = num.stream().reduce(0, (item1, item2) -> item1 + item2);
        System.out.println(sum);//561

    }

    public void streamCount() {
        System.out.println("Count");
        List<Integer> num = Arrays.asList(99, 88, 76, 66, 55, 44, 33, 22, 78);
        List<String> names = Arrays.asList("Vinod", "Kumar", "Suman", "Hepsi", "Praveen", "vikram-kumar", "Amar");
        System.out.println(num.stream().count());//9
        System.out.println(names.stream().count());//7

        var num1 = num.stream().filter(item -> item > 50).toList().stream().count();
        System.out.println("Count " + num1);//6
        var num2 = num.stream().filter(item -> item > 60).count();
        System.out.println("Count " + num2);//5
        if (num2 > 0) {
            System.out.println("Nor Empty");
        }
    }

    public void streamSorted() {
        System.out.println("Sorted");
        List<Integer> num = Arrays.asList(99, 88, 76, 66, 55, 44, 33, 22, 78);
        List<String> names = Arrays.asList("Vinod", "Kumar", "Suman", "Hepsi", "Praveen", "vikram-kumar", "Amar");

        System.out.println(num.stream().sorted().toList());//[22, 33, 44, 55, 66, 76, 78, 88, 99]
        System.out.println(names.stream().sorted().toList());//[Amar, Hepsi, Kumar, Praveen, Suman, Vinod, vikram-kumar]

        names.stream().sorted().forEach(System.out::println);
        /*
        Amar
        Hepsi
        Kumar
        Praveen
        Suman
        Vinod
        vikram-kumar
        */
    }

    public void streamDistinct() {
        System.out.println("Distinct");

        List<Integer> num = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 8, 4, 34, 2, 2, 5, 6, 7, 2, 4, 76, 3, 23);
        System.out.println(num.stream().distinct().toList());//[1, 2, 3, 4, 5, 6, 7, 8, 34, 76, 23]
        List<String> names = Arrays.asList("Vinod", "Kumar", "Vinod", "Suman", "Hepsi", "Praveen", "vikram-kumar", "Amar", "Praveen");
        System.out.println(names.stream().sorted().distinct().toList());//[Amar, Hepsi, Kumar, Praveen, Suman, Vinod, vikram-kumar]
    }

    public void streamObject() {
        System.out.println("Object with Map");
        Map<Object, Object> obj = new HashMap<>();
        obj.put(1, 22);
        obj.put("name", "Vinod Kumar");
        obj.put("age", 29);
        obj.put("isMajor", true);
        obj.put("x", "N");
        System.out.println(obj);
        System.out.println(obj.get("name"));
        System.out.println(obj.get("x"));

        System.out.println(obj.entrySet().stream().map(item -> "Key is " + item.getKey() + " Value is " + item.getValue()).toList());
        //[Key is 1 Value is 22, Key is name Value is Vinod Kumar, Key is x Value is N, Key is isMajor Value is true, Key is age Value is 29]
    }


}

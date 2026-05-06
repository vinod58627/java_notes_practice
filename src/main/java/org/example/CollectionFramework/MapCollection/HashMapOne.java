package org.example.CollectionFramework.MapCollection;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class HashMapOne {

    public void learnHashMap() {
        System.out.println("Lean Hash Map");

        HashMap<String, String> hm1 = new HashMap<>();
        hm1.put("Name", "Vinod");

        for (Map.Entry<String, String> entry1 : hm1.entrySet()) {
            System.out.println("Key is " + entry1.getKey() + " Value is " + entry1.getValue());
        }

        HashMap<Integer, String> hm2 = new HashMap<>();
        hm2.put(1, "Vinod");
        hm2.put(2, "Kumar");
        hm2.put(3, "Suman");
        hm2.put(4, "Hepsiba");
        hm2.put(5, "Prem");
        for (Map.Entry<Integer, String> entry2 : hm2.entrySet()) {
            System.out.println("Key2 is " + entry2.getKey() + " Value2 is " + entry2.getValue());
        }

        HashMap<String, Object> hm3 = new HashMap<>();
        hm3.put("name", "Vinod");
        hm3.put("age", 29);
        hm3.put("isMinor", true);
        hm3.put("email", "vinod58627@gmail.com");

        for (Map.Entry<String, Object> entry3 : hm3.entrySet()) {
            System.out.println("Key3 is " + entry3.getKey() + " Value4 is " + entry3.getValue());
        }
        HashMap<Object, Object> hm4 = new HashMap<>();
        hm4.put("name", "Vinod");
        hm4.put(1, 29);
        hm4.put("email", "vinod58627@gmail.com");
        hm4.put("val", true);
        hm4.put(1, "Vikram");
        System.out.println(Arrays.asList(hm4));
        for (Map.Entry<Object, Object> entry4 : hm4.entrySet()) {
            System.out.println("Key5 is " + entry4.getKey() + " Value5 is " + entry4.getValue());
        }

        hm4.remove("email");
        System.out.println(Arrays.asList(hm4));
        for (Map.Entry<Object, Object> entry4 : hm4.entrySet()) {
            System.out.println("Key5 is " + entry4.getKey() + " Value5 is " + entry4.getValue());
        }


        System.out.println("My name is " + hm4.get("name"));
        System.out.println("My age is " + hm4.get(1));


        System.out.println("Chck is Empyt -" + hm4.isEmpty());

        System.out.println("Keys -" + hm4.keySet());
        System.out.println("Values Are -" + hm4.values());

        //Keu Contains check

        System.out.println("Check key Existance -" + hm4.containsKey(5));//false
        System.out.println("Check key Existance -" + hm4.containsKey("name"));//true

        System.out.println("Check Val Existance -" + hm4.containsValue(28));//false
        System.out.println("Check Val Existance -" + hm4.containsValue("Vinod"));//true

        hm4.clear();
        System.out.println(Arrays.asList(hm4));
        System.out.println("Chck is Empyt -" + hm4.isEmpty());


    }

}

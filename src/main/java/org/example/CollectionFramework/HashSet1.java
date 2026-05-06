package org.example.CollectionFramework;

import java.util.HashSet;

public class HashSet1 {

    public void getHashMap(int a){
        var hs = new HashSet<String>();
        //add
        hs.add("Vinod");
        hs.add("Kumar");
        hs.add("Vinny");
        hs.add("Prem");
        hs.add("Suman");
        hs.add("Hepsi");
        hs.add("Vinod");// Try to add duplicate values but it wont add at the same time it didn't throw any error simply ignoring it
        System.out.println(hs);//[Suman, Kumar, Vinny, Prem, Vinod, Hepsi]

        //Size
        System.out.println(hs.size());//6

        //Check value is there or not
        System.out.println("Expeced true -" +  hs.contains("Vinod"));//Expeced true -true
        System.out.println("Expeced false -" +  hs.contains("Bhar"));//Expeced false -false
        //We can't get value by index  bcz
        // hs.get(3)
        hs.remove("Vinod");
        System.out.println(hs);

        for(String x : hs){
            System.out.println("Check - " + x);
        }

    }
}

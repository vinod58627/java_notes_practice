package org.example.CollectionFramework.SetCollection;

import java.util.HashSet;

public class SetCollection1 {

    public void stCollection() {
        /*
        Sets represent collections of unique elements, disallowing duplicates.
        They provide implementations with different ordering strategies like hashing,
        insertion order or sorting.
         */
        System.out.println("Start");

        HashSet<String> hst = new HashSet<>();

        hst.add("V");
        hst.add("I");
        hst.add("N");
        hst.add("O");
        hst.add("D");
        hst.add("K");
        hst.add("U");
        hst.add("M");
        hst.add("A");
        hst.add("R");
        hst.add("R");
        hst.add("R");

        System.out.println(hst);//[A, R, D, U, V, I, K, M, N, O]

        System.out.println(hst.remove("R"));//True
        System.out.println(hst.remove("F"));// False
        System.out.println(hst);//[A, D, U, V, I, K, M, N, O]
        if (hst.contains("R")) {
            System.out.println("Yes");
        } else {
            System.out.println("No"); //No
        }
        System.out.println(hst.size());//9

        //Clone
        HashSet cs = new HashSet();
        cs = (HashSet) hst.clone();
        System.out.println("Clone " + cs); //Clone [A, D, U, V, I, K, M, N, O]
        hst.clear();
        System.out.println("Lst " + hst);//Lst []
        System.out.println("Clone " + cs);//Clone [A, D, U, V, I, K, M, N, O]


    }
}

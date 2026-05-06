package org.example.CollectionFramework.SetCollection;


import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSet1 {

    public void learnLinkedHashSet() {
        LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
        lhs.add(1);
        lhs.add(2);
        lhs.add(2);//Duplicates does not considered. its just igored
        lhs.add(3);
        lhs.add(4);
        lhs.add(9);
        lhs.add(5);
        lhs.add(6);
        System.out.println("Added -" + lhs); //[1, 2, 3, 4, 9, 5, 6]
        //Remove
        lhs.remove(4);
        System.out.println("Remove -" + lhs); //[1, 2, 3, 9, 5, 6]

        //Iterate
        for(Integer x : lhs){
            System.out.println("Val " + x);
            /*
                Val 1
                Val 2
                Val 3
                Val 9
                Val 5
                Val 6
            */
        }

        //Add Multiples at a time
        Set<Integer> s2 = new LinkedHashSet<Integer>();

        // Use add() method to add
        // elements into the Set
        s2.add(88);
        s2.add(99);

        // Using addAll() method to Append
        lhs.addAll(s2);
        System.out.println("After Add Multiples  " + lhs);//After Add Multiples  [1, 2, 3, 9, 5, 6, 88, 99]
        System.out.println(lhs.contains(88));//true
        System.out.println(lhs.contains(89));//false

        //Contains all
        System.out.println("Contains all " +lhs.containsAll(s2));//Contains all true

        //Hashcode
        System.out.println("Hashcode of above " + lhs.hashCode());//213


    }
}

package org.example.CollectionFramework.List;

import java.util.Collections;
import java.util.LinkedList;

public class LinkedList1 {

    public void learnLinkedList() {

        System.out.println("Start");

        LinkedList<String> ll = new LinkedList<>();
//        var ll = new LinkedList<>();
        //Add to linked list
        ll.add("V");
        ll.add("I");
        ll.add("N");
        ll.add("O");
        ll.add("D");
        ll.add("");
        ll.add("K");
        ll.add("U");
        ll.add("M");
        ll.add("A");
        ll.add("R");
        System.out.println("Main List " + ll);
        //Add in specific index
        ll.add(11, "BM");
        System.out.println("Add 11 List " + ll);//Add 11 List [V, I, N, O, D, , K, U, M, A, R, BM]
        ll.add(5, "Name");// If we add like its then Name value stored in 5 index and 6 become 7, 7 became 8 etc...
        System.out.println("Add Name in 5 List " + ll);//Add Name in 5 List [V, I, N, O, D, Name, , K, U, M, A, R, BM]
        //Update
        ll.set(6, "Is");
        System.out.println("Add Name in 5 List " + ll);//Add Name in 5 List [V, I, N, O, D, Name, Is, K, U, M, A, R, BM]

        //Addd First

        ll.addFirst("Bm ");
        System.out.println("Add First " + ll);//Add First [Bm , V, I, N, O, D, Name, Is, K, U, M, A, R, BM]
        ll.addLast("Last");
        System.out.println("Add Last " + ll);//Add Last [Bm , V, I, N, O, D, Name, Is, K, U, M, A, R, BM, Last]
        ll.removeLast();
        System.out.println("Remove Last " + ll);//Remove Last [Bm , V, I, N, O, D, Name, Is, K, U, M, A, R, BM]
        ll.removeFirst();
        System.out.println("Remove First " + ll);//Remove First [V, I, N, O, D, Name, Is, K, U, M, A, R, BM]

        //Get First
        System.out.println("Get First " + ll.getFirst());//V
        // Get Last
        System.out.println("Get Last " + ll.getLast());//BM
        // Access
        System.out.println(ll.get(2));// N\
//        Sort
        Collections.sort(ll);
//        Sort and Reverse
        System.out.println("Before  Reverse " + ll);
        ll.sort(Collections.reverseOrder());

        System.out.println("After Reverse " + ll);

    }
}

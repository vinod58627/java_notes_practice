package org.example.CollectionFramework.List;

import java.util.Stack;

public class StackList {

    public void learnStack() {
        //LIFO Last entered First Removed
        Stack<String> stk = new Stack<>();
        stk.push("V");
        stk.push("I");
        stk.push("N");
        stk.push("O");
        stk.push("D");
        stk.push("K");
        stk.push("U");
        stk.push("M");
        stk.push("A");
        stk.push("R");
        System.out.println("push N " + stk);//push N [V, I, N, O, D, K, U, M, A, R]

        stk.pop();
        System.out.println("Pop " + stk);//Pop [V, I, N, O, D, K, U, M, A]  LIFO

        System.out.println("Returned removed Value " + stk.pop());//Returned removed Value A

        System.out.println("Pop " + stk.empty());//Pop false

        //How to access

        System.out.println("Use Peek  " + stk.peek());// Fetching the element at the head of the Stack

        //To search
        System.out.println("Use Peek  " + stk);//Use Peek  [V, I, N, O, D, K, U, M]

        //Search index starts with 1
        System.out.println("To Search  " + stk.search("A"));//-1
        System.out.println("To Search  " + stk.search("R"));//-1
        System.out.println("To Search  " + stk.search("V"));//8
        System.out.println("To Search  " + stk.search("K"));//3
        System.out.println("To Search  " + stk.search("M"));//1
    }
}

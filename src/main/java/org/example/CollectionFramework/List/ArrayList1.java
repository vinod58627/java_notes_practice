package org.example.CollectionFramework.List;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class ArrayList1 {

    public void getArrayList(int ind) {
        ArrayList<String> users = new ArrayList<String>();
        //Add
        users.add("Vinod");
        users.add("Kumar");
        users.add("Vinny");
        users.add("Suman");
        users.add("Praveen");
        System.out.println(users);//[Vinod, Kumar, Vinny, Suman, Praveen]
        System.out.println(users.get(ind)); //Kumar
        //Remove by Id
        users.remove(1);
        System.out.println(users);//[Vinod, Vinny, Suman, Praveen]
        System.out.println(users.get(ind));//Vinny
        //Print Size
        System.out.println("Size:" + users.size()); //Size:4
        //Clearing Array
        users.clear();
        System.out.println(users);//[
        //Add values in particular index
        users.add(0, "Cherry");
        System.out.println(users);//[Cherry]
        users.add(1, "Vinod");
        System.out.println(users);//[Cherry, Vinod]

        System.out.println(users.getFirst());//Cherry
        System.out.println(users.getLast());//Vinod
        //Add More than 1 at a time With array
        users.addAll(Arrays.asList("Charli1", "Charli2", "Charlie3"));
        System.out.println(users);//[Cherry, Vinod, Charli1, Charli2, Charlie3]
        //Add More than 1 at a time With list
        users.addAll(List.of("Sukku", "Mouli", "Puri"));
        System.out.println(users);//[Cherry, Vinod, Charli1, Charli2, Charlie3, Sukku, Mouli, Puri]


        //How to iterate
        Iterator<String> itr = users.iterator();

        while (itr.hasNext()){
            System.out.println("New " + itr.next());
        } /*New Cherry
            New Vinod
            New Charli1
            New Charli2
            New Charlie3
            New Sukku
            New Mouli
            New Puri
            */

 }

}

package org.example.CollectionFramework.List;

import java.util.*;

public class ArrayList2 {


    public void laernList() {

        //int will not work int is a primitive → not allowed in generics
        List<Integer> nums = new ArrayList<Integer>();

        //Addd
        nums.add(1);
        nums.add(2);
        nums.add(3);
        nums.add(4);
        nums.add(5);
        nums.add(6);

        System.out.println(nums);//[1, 2, 3, 4, 5, 6]
        //Access
        System.out.println(nums.get(2));//3
        //Remove
        nums.remove(5);
        System.out.println(nums);//[1, 2, 3, 4, 5]
        //Find Size
        System.out.println(nums.size());//5

        //Clear
        nums.clear();
        System.out.println(nums.size());//0
        System.out.println(nums);//[]

        //add multiple at a time
        //Way 1
        nums.addAll(Arrays.asList(11, 22, 33, 44, 55));
        nums.addAll(List.of(66, 77, 88, 55));
        //Way 2
        System.out.println("All" + nums);//All[11, 22, 33, 44, 55, 66, 77, 88, 55]

        //How to iterate
        //Way 1
        for (Integer x : nums) {
            System.out.println("Check - " + x);
        }
        /*
        Check - 11
        Check - 22
        Check - 33
        Check - 44
        Check - 55
        Check - 66
        Check - 77
        Check - 88
        Check - 55
        */
        //Way 2
        Iterator<Integer> it = nums.iterator();

        while (it.hasNext()) {
            System.out.println("Value -" + it.next());
        }
        /*
            Value -11
            Value -22
            Value -33
            Value -44
            Value -55
            Value -66
            Value -77
            Value -88
            Value -55
        */

        //How to add numbers
        nums.add(98);
        System.out.println("All" + nums);//All[11, 22, 33, 44, 55, 66, 77, 88, 55, 98]

        //How to add number in Perticular index

        nums.add(2, 102);
        System.out.println("All" + nums);//All[11, 22, 102, 33, 44, 55, 66, 77, 88, 55, 98]
        if (nums.contains(112)) {
            System.out.println("Present " + 112);
        } else if (nums.contains(102)) {
            System.out.println("NOt Present 1 " + 102);
        } else {
            System.out.println("Not Present 2" + 122);
        }

        System.out.println("Before" + nums);//Final[11, 22, 102, 33, 44, 55, 66, 77, 88, 55, 98]

        //How to remove values directly without index

        nums.remove(Integer.valueOf(55));
        System.out.println("Final 1" + nums);//Final 1[11, 22, 102, 33, 44, 66, 77, 88, 55, 98]
        nums.remove((Integer) 55);
        System.out.println("Final 2" + nums);//Final 2[11, 22, 102, 33, 44, 66, 77, 88, 98]
        // Updating value at index 0
        nums.set(1, 111);
        System.out.println("After Update " + nums);//After Update [11, 111, 102, 33, 44, 66, 77, 88, 98]

        Collections.sort(nums);
        System.out.println("Sorted " + nums);//Sorted [11, 33, 44, 66, 77, 88, 98, 102, 111]
    }
}

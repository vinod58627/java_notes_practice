package org.example.BasicConcepts;
import java.util.*;

public class ArrayConcept {

    //Creating Array
    int[] ages = {10, 20, 30, 40};
    public void getVals(){
        System.out.println(ages.length);
    }
    public int getintVal(int num){
        return (num >= 0 && num < ages.length) ? ages[num] : 0;
    }
    public void printAll(){
        System.out.print("Primitive Array -> ");
        for (int i = 0; i < ages.length; i++)
            System.out.print(ages[i] + " ");
    }
    String names[] = {"Vinod", "Kumar", "Suman", "", "Praveen", "Hepsi"};
    public String getNaaame(int num){
        return "My name is " + names[num];
    }

    int arr[] = new int[4];
    public void getLen(){
        arr[0] = 90;
        arr[1] = 100;
        arr[2] = 190;
        arr[3] = 900;
        System.out.println(Arrays.toString(arr));
        for (int i=0; i < arr.length; i++){
            System.out.println("NUm " + arr[i]);
        }
        //Convert Array into Object
    }
    String[] stNames = {"Vinod", "Kumar", "Suman", "", "Praveen", "Hepsi"};

    public List<Map<String, Object>> convert(){
        List<Map<String, Object>> list = new ArrayList<>();
        for (int i = 0; i < stNames.length; i++) {
            Map<String, Object> obj = new HashMap<>();
            obj.put("roll_no", i+1);
            obj.put("name", names[i]);
            list.add(obj);
        }
        return list;
    }


}

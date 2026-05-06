package org.example.OopsConcepts.Oop;

public class CarChild extends VehicleParent{
    String modelName = "Mustang";


    public void getParentAndChild() {
        getCallEmpty();
        System.out.println( brand  + " Model Is " + modelName);
    }
}

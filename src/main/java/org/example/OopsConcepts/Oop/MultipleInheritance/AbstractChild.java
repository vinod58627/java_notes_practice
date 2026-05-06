package org.example.OopsConcepts.Oop.MultipleInheritance;

//public class AbstractChild extends Abstract1, Abstract2{
    //Class 'AbstractChild' must either be declared abstract or implement abstract method 'abstractTwo()' in 'Abstract2'
    //Class cannot extend multiple classes
    public class AbstractChild extends Abstract1{
    void abstractOne(){

    }
    @Override
    void abstractImplementedMEthod(){
        System.out.println("OverRide Method From Child Class ");
    }
}

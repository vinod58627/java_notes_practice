package org.example.OopsConcepts.Oop;

public class AbstractionImplementsConcept extends AbstractClass{
    public void getAbstractCall() {
        super.getCheck();
        System.out.println("Public Class");
    }

    @Override
    public void animalSound(){
        System.out.println("Animal Sound");
    }
    @Override
    public boolean turnOn(){
        return true;
    }

    @Override
    public boolean turnOff(){
        return false;
    }

    @Override
    public int sum(){
        return 4*2;
    }
    @Override
    public String fillName(){
        return "Vinod" + " Kumar";

    }
}

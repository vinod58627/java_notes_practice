package org.example.OopsConcepts.Oop;

public class PolymorphismOverloadingConcept {

    public int sum(int a, int b){
        return a+b;
    }
    public double sum(double a, double b){
        return a+b;
    }
    public String sum(String a, String b){
        return a+b;
    }
    public String sum(String a, int b){
        return a+ " - " +b;
    }
}

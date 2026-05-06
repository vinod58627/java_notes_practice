package org.example.OopsConcepts.Oop;

public class PolymorphismOverridingChildConcept extends PolymorphismOverridingParentConcept{

    @Override
    public void methodCall(){
        System.out.println("Child Method Calling");
    }

    public void methodCallingFromParent(){
        super.methodCall();
    }
}

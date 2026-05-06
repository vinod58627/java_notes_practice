package org.example;

import org.example.CollectionFramework.MapCollection.BasicMap;
import org.example.CollectionFramework.MapCollection.HashMapOne;
import org.example.CollectionFramework.SetCollection.LinkedHashSet1;
import org.example.ExceptionHandling.ArithmeticExceptionLearn;
import org.example.ExceptionHandling.ArrayIndexOutOfBoundsExceptionError;
import org.example.ExceptionHandling.ExceptionHandling;
import org.example.ExceptionHandling.NullPointerExceptionError;
import org.example.OtherAdvanced.LambdaExpressions;
import org.example.OtherAdvanced.StreamsInJava;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*Format selected code only
Select the code
Press the same shortcut (Ctrl + Alt + L)
/*
 */
public class Main {
    //    public void printMessage() {
//        System.out.println("Hello, Geeks!");
//    }
    public static void main(String[] args) {

        StreamsInJava sij = new StreamsInJava();
//        sij.streamsJava();
//        sij.streamMap();
//        sij.streamFilter();
//        sij.streamReduce();
//        sij.streamCount();
//        sij.streamSorted();
//        sij.streamDistinct();
        sij.streamObject();


//        LambdaExpressions lmd = new LambdaExpressions();
//        lmd.learnLambdaExp();
//        ExceptionHandling eh = new ExceptionHandling();
//        eh.checkArithmeticError();
//        eh.checkArrayBound();
//        NullPointerExceptionError nullPointerExceptionError = new NullPointerExceptionError();
//        nullPointerExceptionError.nullPointer();
//        ArrayIndexOutOfBoundsExceptionError arib = new ArrayIndexOutOfBoundsExceptionError();
//        arib.arrayIndexError(18);

//        ArithmeticExceptionLearn arithmeticExceptionLearn = new ArithmeticExceptionLearn();
//        arithmeticExceptionLearn.arithmeticExp();

//        ExceptionHandling exceptionHandling = new ExceptionHandling();
//        exceptionHandling.exceptionHandlingFun();
//        HashMapOne hmo = new HashMapOne();
//        hmo.learnHashMap();

//        BasicMap bm = new BasicMap();
//        bm.learnMap();
//        LinkedHashSet1 lhs = new LinkedHashSet1();
//        lhs.learnLinkedHashSet();
//        SetCollection1 st1 = new SetCollection1();
//        st1.stCollection();

//        StackList stackList = new StackList();
//        stackList.learnStack();
//        LinkedList1 lls = new LinkedList1();
//        lls.learnLinkedList();
//        HashSet1 hs1 = new HashSet1();
//        hs1.getHashMap(2);

//        ArrayList2 al = new ArrayList2();
//        al.laernList();

//        ArrayList1 arrayList1 = new ArrayList1();
//        arrayList1.getArrayList(1);
//        InterfaceChild interfaceChild = new InterfaceChild();
//        interfaceChild.cat();
//        interfaceChild.dog();
//        interfaceChild.crow();
//        interfaceChild.parrot();
//        interfaceChild.getDateResults();
//        InterfaceImplements2 implements2 = new InterfaceImplements2();
//        implements2.animalSound();
//        implements2.run();
//        System.out.println(implements2.calculateArea());
//
//        InterfaceImplements interfaceInmplements = new InterfaceImplements();
//        interfaceInmplements.animalSound();
//        interfaceInmplements.run();
//        System.out.println(interfaceInmplements.calculateArea());
//        AbstractionImplementsConcept abstractionConcept = new AbstractionImplementsConcept();
//        abstractionConcept.getAbstractCall();
//        abstractionConcept.getCheck();
//        abstractionConcept.animalSound();
//        System.out.println(abstractionConcept.sum());
//        System.out.println(abstractionConcept.turnOn());
//        System.out.println(abstractionConcept.turnOff());
//        System.out.println(abstractionConcept.fillName());
//        System.out.println(abstractionConcept.sum());
//        PolymorphismOverridingChildConcept polymorphismOverridingChildConcept = new PolymorphismOverridingChildConcept();
//        polymorphismOverridingChildConcept.methodCall();
//        polymorphismOverridingChildConcept.methodCallingFromParent();
//        polymorphismOverridingChildConcept.checkPartentMethod();
//        //Method Overloading
//        PolymorphismOverloadingConcept polys = new PolymorphismOverloadingConcept();
//        System.out.println(polys.sum(5, 6));
//        System.out.println(polys.sum(12.3, 16));
//        System.out.println(polys.sum("Vinod", "Kumar"));
//        System.out.println(polys.sum("Vinod", 16));
//
//        CarChild carChild = new CarChild();
//
//        carChild.getParentAndChild();
//        InheritanceConcept inheritanceConcept = new InheritanceConcept();
//        inheritanceConcept.getDatafronChild();
//        EncapsulationConcept abstractionConcept = new EncapsulationConcept(22, "Vinod", 29, "Kurnool");
//        System.out.println(abstractionConcept.getName());
//        abstractionConcept.setName("Vikram");
//        System.out.println(abstractionConcept.getName());
//        ConstructorConcept constructorConcept1 = new ConstructorConcept(205);
//        ConstructorConcept constructorConcept2 = new ConstructorConcept(211, "Vinod");
//        ConstructorConcept constructorConcept3 = new ConstructorConcept(222, "Vikram", 29);
//
//        System.out.println(constructorConcept1.getUser_id());
//        System.out.println(constructorConcept2.getUser_id() + "-" + constructorConcept2.getName());
//        System.out.println(constructorConcept1.getUser_id() + "-" + constructorConcept2.getName() +"-"+ constructorConcept3.getAge() );
//        constructorConcept3.display();
//
//
//
//
//
//
//
//        AccessModifiers accessModifiers = new AccessModifiers("Vinod", "Kumar", "Bandameed");
//
//
//        accessModifiers.pbName ="Vikram";
//        System.out.println(accessModifiers.getPbName());
//        accessModifiers.prName ="Vijju";
//        System.out.println(accessModifiers.getPrName());
//       accessModifiers.prtName = "Vikky";
//        accessModifiers.setPbName("Vinny");
//        accessModifiers.setPrName("Vijay");
//        accessModifiers.setPrtName("Kumar");
//        System.out.println(accessModifiers.getPbName());
//        System.out.println(accessModifiers.getPrName());
//        System.out.println(accessModifiers.getPrtName());
//        System.out.println(accessModifiers.toString());
//        ProductObject productObject = new ProductObject(1, "Vinod",true, 'M' );
//
//        System.out.println(productObject.getRoll_id());
//        System.out.println(productObject.getName());
//        System.out.println(productObject.getGender());
//        System.out.println(productObject.isAdult());
//
//
//
//
//
//
//
//
//        System.out.println("Hello and welcome!");
//        StringConcept stringConcept = new StringConcept();
//        System.out.println(stringConcept.getString());
//
//        ArrayConcept arrayConcept = new ArrayConcept();
//        arrayConcept.getVals();
//        System.out.println(arrayConcept.getintVal(2));
//        System.out.println(arrayConcept.getintVal(3));
//        System.out.println(arrayConcept.getintVal(4));
//        arrayConcept.printAll();
//
//
//        System.out.println(arrayConcept.getNaaame(1));
//        System.out.println(arrayConcept.getNaaame(2));
//        System.out.println(arrayConcept.getNaaame(3));
//        System.out.println(arrayConcept.getNaaame(4));
//        System.out.println(arrayConcept.getNaaame(5));
//        arrayConcept.getLen();
//
//
//        System.out.println(  arrayConcept.convert().get(1).get("roll_no") +  " - " + arrayConcept.convert().get(1).get("name"));
//        ObjectCreation obj = new ObjectCreation(1, "Vinod", 29);
//        System.out.println(obj.getId() + " My Name is " + obj.getName() + ". I'm " + obj.getAge() + "Years Old");
//        System.out.println(obj.toString());
//        System.out.println(obj.printMessage());
//        ObjectCreation obj2 = new ObjectCreation(2, "Kumar", 30);
//        System.out.println(obj2.getId() + " My Name is " + obj.getName() + ". I'm " + obj.getAge() + "Years Old");
//        System.out.println(obj2.toString());
//        System.out.println(obj2.printMessage());
//        Main main = new Main();
//        main.printMessage();
    }
}
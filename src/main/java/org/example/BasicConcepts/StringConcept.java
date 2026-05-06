package org.example.BasicConcepts;

public class StringConcept {
    String name = "Hello";
    String num = "1234";

    String str = new String(" Geeks For you");

    StringBuffer stringBuffer = new StringBuffer("String Buffer");
    public String getString(){
        System.out.println(name);
        System.out.println(num);
        System.out.println(stringBuffer);
        System.out.println("New " + name.concat(str));
        System.out.println(name + " Dear ".concat(str));
       return "Str" + str;
    }


}

package org.example.OopsConcepts.Oop.MultipleInheritance;
import java.time.LocalTime;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class InterfaceChild implements InterfaceAnimals, InterfaceBirds{

    //Methods should have public access modifier
    public void dog(){System.out.println("Dog");};
    public void cat(){System.out.println("Cat");};
    public void crow(){System.out.println("Crow");};
    public void parrot(){System.out.println("Parrot");};

    public void getDateResults(){
        System.out.println(LocalTime.now());//12:41:57.170549500
        System.out.println(LocalDate.now());//2026-04-30
        System.out.println(LocalDateTime.now());//2026-04-30T12:41:57.170549500
        LocalDateTime myDateObj = LocalDateTime.now();
        System.out.println("Before formatting: " + myDateObj);//Before formatting: 2026-04-30T12:41:57.170549500
        DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        String formattedDate = myDateObj.format(myFormatObj);
        System.out.println(formattedDate);//30-04-2026 12:41:57
        DateTimeFormatter myFormatObj1 = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String formattedDate1 = myDateObj.format(myFormatObj1);
        System.out.println(formattedDate1);//30-04-2026
    }
}

package org.example.OopsConcepts;

public class ConstructorConcept {
    /*A constructor in Java is a special member that is called when an object is created. It initializes the new object’s state. It is used to set default or user-defined values for the object's attributes

    -A constructor has the same name as the class.
    -It does not have a return type, not even void.
    -It can accept parameters to initialize object properties"/
     */

    int user_id;
    String name;
    int age;

    public ConstructorConcept(int user_id) {
        this.user_id = user_id;
    }

    public ConstructorConcept(int user_id, String name) {
        this.user_id = user_id;
        this.name = name;
    }

    public ConstructorConcept(int user_id, String name, int age) {
        this.user_id = user_id;
        this.name = name;
        this.age = age;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void display() {
        System.out.println("Name: " + name +", Id is " + user_id + " Age is " + age);
    }
}

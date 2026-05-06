package org.example.OopsConcepts.Oop;

public class EncapsulationConcept {
    //data members as private
    //setter and getter methods are public

    private int user_id;
    private String name;
    private int age;
    private String location;

    public EncapsulationConcept(int user_id, String name, int age, String location) {
        this.user_id = user_id;
        this.name = name;
        this.age = age;
        this.location = location;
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

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}

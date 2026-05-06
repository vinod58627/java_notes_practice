package org.example.OopsConcepts;

public class ProductObject {
    //Object has variables and methods
    // And Has A Constructor Named With FileName
    int roll_id;
    String name;
    boolean adult;
    char gender;
    public ProductObject(int id, String name, boolean adult, char sex){
        this.roll_id = id;
        this.name = name;
        this.adult = adult;
        this.gender = sex;
    }

    public int getRoll_id() {
        return roll_id;
    }

    public void setRoll_id(int roll_id) {
        this.roll_id = roll_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isAdult() {
        return adult;
    }

    public void setAdult(boolean adult) {
        this.adult = adult;
    }

    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }
}

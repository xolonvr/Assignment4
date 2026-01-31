package org.example.assignment4rest.model;

public class Person {
    protected String name;
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public Person() {

    }

    public String getName(){
        return this.name;
    }
    public int getAge(){
        return this.age;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) {
        this.age = age;
    }

    public void displayInfo() {
        System.out.println(String.format("Name: %s;", this.name));
        System.out.println(String.format("Age: %d;", this.age));
    }
}


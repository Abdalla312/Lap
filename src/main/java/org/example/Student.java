package org.example;

public class Student {
    private String name;
    private int age;

    public Student() {
        System.out.println("Student Bean Created!");
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

}

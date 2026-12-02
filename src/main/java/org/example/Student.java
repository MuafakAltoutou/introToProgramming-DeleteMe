package org.example;

public class Student {
    private String id;
    private String name;

    private static int nextId =1;

    public Student(String name) {
        this.id = String.format("%04d", nextId++);
        this.name = name;
    }
}

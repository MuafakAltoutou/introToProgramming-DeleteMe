package org.example;

import java.util.ArrayList;

public class Student {
    private String id;
    private String name;
    private ArrayList<Course> courses;

    private static int nextId =1;

    public Student(String name) {
        this.id = String.format("%04d", nextId++);
        this.name = name;
        this.courses = new ArrayList<>();
    }
}

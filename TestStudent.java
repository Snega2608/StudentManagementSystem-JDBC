package com.jdbc;

public class TestStudent {

    public static void main(String[] args) {

        Student s = new Student(101, "Snega", "AI&DS", 95);

        System.out.println("ID: " + s.getId());
        System.out.println("Name: " + s.getName());
        System.out.println("Course: " + s.getCourse());
        System.out.println("Marks: " + s.getMarks());

    }
}
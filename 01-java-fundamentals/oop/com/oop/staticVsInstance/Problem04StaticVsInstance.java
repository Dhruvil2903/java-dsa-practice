package com.oop.staticVsInstance;

public class Problem04StaticVsInstance {

    public static void main(String[] args) {

        Student student1 = new Student();
        student1.name = "Dhruvil";

        Student student2 = new Student();
        student2.name = "Patel";

        System.out.println("Student 1: " + student1.name);
        System.out.println("Student 2: " + student2.name);

        System.out.println("==========================");

        System.out.println("College: " + Student.college);

        Student.college = "Saint Mary's University";

        System.out.println("==========================");
        System.out.println("Updated College:");

        System.out.println("Student 1 College: " + student1.college);
        System.out.println("Student 2 College: " + student2.college);
    }
}
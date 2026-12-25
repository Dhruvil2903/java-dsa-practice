package com.oop.staticVsInstance;

public class Problem04CStaticBlock {

    public static void main(String[] args) {

        Student student1 = new Student("Dhruvil");
        Student student2 = new Student("Rahul");
        Student student3 = new Student("Amit");

        System.out.println();

        System.out.println("College: " + Student.college);
        System.out.println("Total Students: " + Student.studentCount);
    }
}

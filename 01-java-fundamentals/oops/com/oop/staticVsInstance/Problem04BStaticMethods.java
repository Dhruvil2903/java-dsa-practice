package com.oop.staticVsInstance;

public class Problem04BStaticMethods {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();

        s1.name = "Dhruvil";
        s2.name = "Patel";

        System.out.println("Student 1 : " + s1.name);
        System.out.println("Student 2 : " + s2.name);

        Student.displayCollege();

        Student.displayStudentName(s1);
        Student.displayStudentName(s2);
    }
}

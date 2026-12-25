
package com.oop.staticVsInstance;

public class Student {

    String name;
    int age;
    String course;
    int attendanceCount;
    static String college;
    static int studentCount;

    // Static initialization block
    static {
        college = "Dalhousie University";
        studentCount = 0;

        System.out.println("Static block executed");
    }

    // Instance initializer block
    {
        System.out.println("Instance initialization block executed");
    }

    // No-argument constructor
    public Student() {
        this("Unknown", 0, "Not Assigned");
    }

    // One-argument constructor
    public Student(String name) {
        this(name, 0, "Not Assigned");
    }

    // Parameterized constructor
    public Student(String name, int age, String course) {
        this.name = name;
        this.age = age;
        this.course = course;

        studentCount++;

        System.out.println("Constructor executed");
    }

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
        System.out.println("College: " + college);
    }

    public static void displayCollege() {
        System.out.println("College: " + college);
    }

    public static void displayStudentName(Student student) {
        System.out.println("Name: " + student.name);
    }

    public void markAttendance() {
        attendanceCount++;
        System.out.println(name + " attendance: " + attendanceCount);
    }
}


package com.oop.staticVsInstance;

public class Problem04EStaticVsInstanceCounter {

    public static void main(String[] args) {

        Student student1 = new Student("Dhruvil");
        Student student2 = new Student("Patel");

        System.out.println("Student 1:");
        student1.markAttendance();
        student1.markAttendance();

        System.out.println();

        System.out.println("Student 2:");
        student2.markAttendance();

        System.out.println();

        System.out.println("Total number of Student objects:");
        System.out.println(Student.studentCount);

        System.out.println();

        System.out.println("Each student's individual attendanceCount:");
        System.out.println("Student 1: " + student1.attendanceCount);
        System.out.println("Student 2: " + student2.attendanceCount);
    }
}

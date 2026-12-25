public class Student {
    String name;
    int age;
    String course;

    // no-arg constructor
    public Student() {
        this("Unknown", 0, "Not Assigned");
    }
    // One-parameter constructor
    public Student(String name){
        this(name, 0, "Not Assigned");
    }
    // parameterized constructor
    public Student(String name, int age, String course) {
        this.name = name;
        this.age = age;
        this.course = course;
    }

    public void updateCourse(String course){
        this.course = course;
    }

    // Display details
    public void displayDetails() {
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
        System.out.println("Course : " + course);
    }
}

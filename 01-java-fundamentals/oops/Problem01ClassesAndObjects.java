public class Problem01ClassesAndObjects {
    public static void main(String[] args) {
        Student student = new Student();

        student.name = "Dhruvil";
        student.age = 25;
        student.course = "Java";
        student.displayDetails();

        System.out.println("==========================");

        Student student1 = new Student();

        student1.name = "Patel";
        student1.age = 25;
        student1.course = "Python";

        student1.displayDetails();
    }
}

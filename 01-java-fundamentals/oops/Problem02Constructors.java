public class Problem02Constructors {
    public static void main(String[] args) {
        Student student1 = new Student();
        Student student2 = new Student("Dhruvil", 25, "Java");
        Student student3 = new Student("Patel", 25, "Python");

        System.out.println("Student 1: ");
        student1.displayDetails();

        System.out.println("=====================");

        System.out.println("Student 2: ");
        student2.displayDetails();

        System.out.println("=====================");

        System.out.println("Student 3: ");
        student3.displayDetails();
    }
}

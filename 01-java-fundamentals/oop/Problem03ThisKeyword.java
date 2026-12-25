public class Problem03ThisKeyword {
    public static void main(String[] args) {
        Student student = new Student("Dhruvil", 26, "Java");

        System.out.println("Before updating : ");
        student.displayDetails();

        System.out.println("=====================");

        System.out.println("After updating : ");
        student.updateCourse("Python");
        student.displayDetails();

    }
}

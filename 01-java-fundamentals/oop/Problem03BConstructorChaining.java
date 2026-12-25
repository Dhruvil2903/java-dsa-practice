public class Problem03BConstructorChaining {
    public static void main(String[] args) {
        Student student1 = new Student();
        Student student2 = new Student("Dhruvil");
        Student student3 = new Student("Patel", 25, "Spring Boot");

        student1.displayDetails();
        System.out.println("=====================");
        student2.displayDetails();
        System.out.println("=====================");
        student3.displayDetails();
    }
}

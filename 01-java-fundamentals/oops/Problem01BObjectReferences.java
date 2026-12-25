public class Problem01BObjectReferences {
    public static void main(String[] args) {
        Student student1 = new Student();
        student1.name = "Dhruvil";

        Student student2 = student1;

        student2.name = "Patel";

        System.out.println("Student 1 name : " + student1.name);
        System.out.println("Student 2 name : " + student2.name);

        System.out.println("Are both references pointing to the same object? " +(student1 == student2));
    }
}

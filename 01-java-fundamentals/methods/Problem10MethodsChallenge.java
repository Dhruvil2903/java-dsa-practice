public class Problem10MethodsChallenge {

    public static int calculateTotal(int[] marks) {

        int total = 0;

        for (int mark : marks) {
            total += mark;
        }

        return total;
    }

    public static double calculateAverage(int total, int subjectCount) {
        return (double) total / subjectCount;
    }

    public static char calculateGrade(double average) {

        if (average >= 90) {
            return 'A';
        } else if (average >= 80) {
            return 'B';
        } else if (average >= 70) {
            return 'C';
        } else if (average >= 60) {
            return 'D';
        } else {
            return 'F';
        }
    }

    public static void displayResult(int total, double average, char grade) {

        System.out.println("Total Marks: " + total);
        System.out.println("Average Marks: " + average);
        System.out.println("Grade: " + grade);
    }

    public static void main(String[] args) {

        int[] marks = {85, 92, 78, 88, 95};

        int total = calculateTotal(marks);
        double average = calculateAverage(total, marks.length);
        char grade = calculateGrade(average);

        displayResult(total, average, grade);
    }
}
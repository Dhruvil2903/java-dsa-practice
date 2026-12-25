public class Problem10ExpressionsChallenge {

    public static void main(String[] args) {

        // Task 1: Operator Precedence
        int a = 10;
        int b = 5;
        int c = 2;

        int result = a + b * c - a / b;

        System.out.println("Task 1 - Result: " + result);

        // Task 2: Prefix and Postfix Evaluation
        int x = 5;

        int expressionResult = x++ + ++x * 2;

        System.out.println("Task 2 - Result: " + expressionResult);
        System.out.println("Task 2 - Final x: " + x);

        // Task 3: Logical Expression
        int age = 25;
        int salary = 60000;
        boolean hasExperience = true;

        boolean eligible = age >= 21
                && salary >= 50000
                && hasExperience;

        System.out.println("Task 3 - Eligible: " + eligible);

        // Task 4: Compound Assignment and Ternary Operator
        salary += 5000;

        String category = (salary >= 65000)
                ? "High Salary"
                : "Standard Salary";

        System.out.println("Task 4 - Updated Salary: " + salary);
        System.out.println("Task 4 - Salary Category: " + category);
    }
}
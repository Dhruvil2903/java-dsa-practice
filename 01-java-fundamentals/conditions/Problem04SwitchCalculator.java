public class Problem04SwitchCalculator {

    public static void main(String[] args) {

        double a = 20;
        double b = 0;
        char operator = '/';

        switch (operator) {

            case '+':
                System.out.println("Addition: " + (a + b));
                break;

            case '-':
                System.out.println("Subtraction: " + (a - b));
                break;

            case '*':
                System.out.println("Multiplication: " + (a * b));
                break;

            case '/':
                if (b == 0) {
                    System.out.println("Can't divide by zero");
                } else {
                    System.out.println("Division: " + (a / b));
                }
                break;

            case '%':
                if (b == 0) {
                    System.out.println("Can't calculate remainder with zero");
                } else {
                    System.out.println("Remainder: " + (a % b));
                }
                break;

            default:
                System.out.println("Invalid operator");
                break;
        }
    }
}
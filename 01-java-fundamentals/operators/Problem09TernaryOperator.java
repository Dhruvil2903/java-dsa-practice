public class Problem09TernaryOperator {
    public static void main(String[] args) {
        int a = 25;
        int b = 40;
        int c = 15;

        // find greater number between a and b
        int greaterNumber = (a > b) ? a : b;
        System.out.println(greaterNumber);

        // check whether a is odd or even
        String oddOrEven = (a % 2 == 0) ? "Even" : "Odd";
        System.out.println(oddOrEven);

        // Find the greatest among all three numbers
        int greatest = (a > b)
                ? (a > c ? a : c)
                : (b > c ? b : c);

        System.out.println("Greatest number: " + greatest);

        // Adult or minor
        int age = 20;

        String eligibility = (age >= 18) ? "Adult" : "Minor";

        System.out.println("Eligibility: " + eligibility);
    }
}

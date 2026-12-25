public class Problem07Varargs {

    public static int calculateSum(int... numbers) {
        int sum = 0;

        for (int number : numbers) {
            sum += number;
        }

        return sum;
    }

    public static void main(String[] args) {

        System.out.println("Sum 1: " + calculateSum(10, 20));

        System.out.println("Sum 2: " + calculateSum(10, 20, 30, 40));

        System.out.println("Sum 3: " + calculateSum(5, 10, 15, 20, 25));
    }
}

public class Problem09ArrayParameter {

    public static int findMaximum(int[] numbers) {

        int maximum = numbers[0];

        for (int number : numbers) {
            if (number > maximum) {
                maximum = number;
            }
        }

        return maximum;
    }

    public static void main(String[] args) {

        int[] numbers = {12, 45, 7, 89, 23, 56};

        int result = findMaximum(numbers);

        System.out.println("Maximum number: " + result);
    }
}
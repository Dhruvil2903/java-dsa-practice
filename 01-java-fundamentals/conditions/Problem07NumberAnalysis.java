public class Problem07NumberAnalysis {

    public static void main(String[] args) {

        int number = 12345;
        int temp = number;

        int digitCount = 0;
        int digitSum = 0;

        while (temp > 0) {

            int digit = temp % 10;

            digitCount++;
            digitSum += digit;

            temp = temp / 10;
        }

        System.out.println("Number of digits: " + digitCount);
        System.out.println("Sum of digits: " + digitSum);
    }
}
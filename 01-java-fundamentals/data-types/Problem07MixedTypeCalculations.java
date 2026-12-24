public class Problem07MixedTypeCalculations {
    public static void main(String[] args) {
        int intNumber = 10;
        long longNumber = 12345678910L;

        long result = intNumber + longNumber;
        System.out.println(result); // Java chooses long over int because a long uses 64 bits of memory and can store vastly larger numbers than a 32-bit int.

        int number = 20;
        float floatNumber = 20.0f;

        float total = number + floatNumber;
        System.out.println(total); // Java converts int to float. So, the result is float.

        long longNumber2 = 12345678910L;
        double doubleNumber = 20.0;

        double result2 = longNumber2 + doubleNumber;
        System.out.println(result2);// Java converts long to double. So, the result is double.

        float fNumber = 10.0f;
        double dNumber = 10.0;

        double total2 = fNumber + dNumber;
        System.out.println(total2); // Java chooses double over float because double uses twice as much memory (64 bits vs. 32 bits), giving it far greater precision and a much wider range of numbers
    }
}

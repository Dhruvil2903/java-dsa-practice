public class Problem04WideningTypeConversion {

    public static void main(String[] args) {

        System.out.println("====== int to long ========");

        int number = 1000000000;
        long convertedIntToLong = number;

        System.out.println("Converted value (long) = " + convertedIntToLong);

        System.out.println("====== Long to float ========");

        long longNumber = 123456789123456789L;
        float convertedNumberToFloat = longNumber;

        System.out.println("Converted value (float) = " + convertedNumberToFloat);

        System.out.println("====== float to double ========");

        float floatNumber = 10.00f;
        double convertedNumberToDouble = floatNumber;

        System.out.println("Converted value (double) = " + convertedNumberToDouble);

        System.out.println("====== char to int ========");

        char c = 'A';
        int convertedCharToInt = c;

        System.out.println("Converted value (int) = " + convertedCharToInt);

    }
}

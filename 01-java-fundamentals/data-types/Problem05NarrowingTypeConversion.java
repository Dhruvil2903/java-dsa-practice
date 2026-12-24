public class Problem05NarrowingTypeConversion {
    public static void main(String[] args) {
        System.out.println("======= double to int ==========");

        double doubleNumber = 100.00;
        int convertedToInt = (int) doubleNumber;

        System.out.println("Converted value (int) = " + convertedToInt);

        System.out.println("======= long to int ==========");

        long longNumber = 123456789123456789L;
        int convertedFromLongToInt = (int) longNumber;

        System.out.println("Converted value (int) = " + convertedFromLongToInt);

        System.out.println("======= int to byte ==========");

        int intNumber = 1000000;
        byte convertedFromIntToByte = (byte) intNumber;

        System.out.println("Converted value (byte) = " + convertedFromIntToByte);

        System.out.println("======= int to char ==========");

        int intNumber2 = 1000000;
        char convertedFromIntToChar = (char) intNumber2;

        System.out.println("Converted value (char) = " + convertedFromIntToChar);
    }
}

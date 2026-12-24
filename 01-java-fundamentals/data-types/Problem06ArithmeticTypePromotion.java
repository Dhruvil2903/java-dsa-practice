public class Problem06ArithmeticTypePromotion {
    public static void main(String[] args) {
        System.out.println("==========byte + byte ==========");
        byte num1 = 126;
        byte num2 = 1;

        // byte byteTotal = num1 + num2; Compiler error because java promotes byte, short, and char operands to int during arithmetic operations.
        int byteTotal = num1 + num2;
        System.out.println("Byte value =  " + byteTotal);

        System.out.println("==========short + short ==========");

        short s1 = 12;
        short s2 = 13;

        int shortTotal = s1 + s2;
        System.out.println("Short value = " + shortTotal);

        System.out.println("==========char + char ==========");

        char char1 = 'A';
        char char2 = 'B';

        int c3 = char1 + char2;
        System.out.println("Char value = " + c3);
    }
}

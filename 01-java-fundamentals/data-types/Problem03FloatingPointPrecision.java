public class Problem03FloatingPointPrecision {

    public static void main(String[] args) {

        double num1 = 0.1;
        double num2 = 0.2;
        double doubleTotal = num1 + num2;

        float num3 = 0.1f;
        float num4 = 0.2f;
        float floatTotal = num3 + num4;

        System.out.println("Double result: " + doubleTotal);
        System.out.println("Float result: " + floatTotal);
    }
}
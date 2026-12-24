public class Problem11PrimitiveVsReference {
    public static void main(String[] args) {

        // Primitive
        int a = 10;
        int b = a;

        b = 20;

        System.out.println("A " + a + " " + "B " + b);

        // Reference
        int[] first = {10, 20, 30};
        int[] second = first;

        second[0] = 100;

        System.out.println(first[0] + " "+ second[0]);

    }
}

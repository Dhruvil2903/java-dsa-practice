public class Problem06AssignmentOperators {
    public static void main(String[] args) {
        int x = 10;

        System.out.println(x += 5);
        System.out.println(x -= 5);
        System.out.println(x *= 2);
        System.out.println(x /= 4);
        System.out.println(x %= 3);

        System.out.println("=========== Byte ============");
        byte a = 10;

        a += 5;
        System.out.println("After a += 5: " + a);

        // Uncomment to test compilation:
        // a = a + 5;

    }
}

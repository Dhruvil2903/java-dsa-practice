public class Problem03UnaryOperators {
    public static void main(String[] args) {
        int x = 10;

        System.out.println(++x); // output is 11 because it pre-incrementing
        System.out.println(x++); // output is 11 because it copy the value the increment it.
        System.out.println(--x); // before pre-decrementing the value of x was 12 and now 11
        System.out.println(x--);
        System.out.println(-x);
        System.out.println(+x);

        boolean isActive = true;
        System.out.println(!isActive);

    }
}

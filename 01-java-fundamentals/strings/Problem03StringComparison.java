public class Problem03StringComparison {
    public static void main(String[] args) {
        String a = "Java";
        String b = "Java";
        String c = new String("Java");

        System.out.println("a == b: " + (a == b));
        System.out.println("a == c: " + (a == c));
        System.out.println("a.equals(c) : " + a.equals(c));
        System.out.println("b.equals(c) : " + b.equals(c));
        System.out.println("a.equalsIgnoreCase(JAVA): " + a.equalsIgnoreCase("JAVA"));
    }
}

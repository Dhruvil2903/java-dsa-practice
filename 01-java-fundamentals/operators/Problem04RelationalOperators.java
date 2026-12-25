public class Problem04RelationalOperators {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        System.out.println("Both numbers are equal ? " + (a == b) );
        System.out.println("Both numbers are not equal ? " + (a != b));
        System.out.println("Is a greater than b ? " + (a > b));
        System.out.println("Is b less than a ? " + (a < b));
        System.out.println("Is a greater than equals to b ? " + (a >= b));
        System.out.println("Is a less then equals to b ? " + (a <= b));

        String str1 = "Java";
        String str2 = "Java";

        System.out.println("Is str1 == str2 ? " + (str1 == str2));
        System.out.println("Is str1 equals to str2 ? " + (str1.equals(str2)));
    }
}

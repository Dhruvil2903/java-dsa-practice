public class Problem09StringPalindrome {

    public static void main(String[] args) {

        String text = "madam";

        String reversed = new StringBuilder(text).reverse().toString();

        System.out.println("Original String: " + text);
        System.out.println("Reversed String: " + reversed);

        if (text.equals(reversed)) {
            System.out.println("Result: Palindrome");
        } else {
            System.out.println("Result: Not a palindrome");
        }
    }
}
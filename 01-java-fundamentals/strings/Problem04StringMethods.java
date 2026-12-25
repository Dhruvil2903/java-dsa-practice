public class Problem04StringMethods {

    public static void main(String[] args) {

        String text = "  Java Backend Developer  ";

        String trimmed = text.trim();

        System.out.println("Original: " + text);
        System.out.println("Trimmed: " + trimmed);
        System.out.println("Uppercase: " + trimmed.toUpperCase());
        System.out.println("Lowercase: " + trimmed.toLowerCase());

        System.out.println("Original Length: " + text.length());
        System.out.println("Trimmed Length: " + trimmed.length());

        System.out.println("Contains Backend: " + trimmed.contains("Backend"));
        System.out.println("Starts With Java: " + trimmed.startsWith("Java"));
        System.out.println("Ends With Developer: " + trimmed.endsWith("Developer"));
    }
}
public class Problem02StringImmutability {
    public static void main(String[] args) {

        String message = "Hello";

        System.out.println("Original: " + message);

        message.concat(" Java");
        System.out.println("After concat without assignment: " + message);

        message = message.concat(" Java");
        System.out.println("After concat with assignment: " + message);
    }
}
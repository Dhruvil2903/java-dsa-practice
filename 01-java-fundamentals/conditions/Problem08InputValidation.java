public class Problem08InputValidation {
    public static void main(String[] args) {
        int number = 75;
        int attempt = 1;
        do {
            attempt++;

            if (attempt == 1) {
                number = 0;
            } else if (attempt == 2) {
                number = 150;
            } else {
                number = 75;
            }
        } while (number < 1 && number > 100);
        System.out.println("Valid number: " + number);
    }
}

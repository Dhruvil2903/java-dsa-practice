public class Problem10StringsChallenge {

    public static void main(String[] args) {

        String sentence = "Java Backend Developer";

        int totalCharacters = 0;
        int totalVowels = 0;
        int totalConsonants = 0;

        // Count characters, vowels and consonants
        for (int i = 0; i < sentence.length(); i++) {

            char ch = Character.toLowerCase(sentence.charAt(i));

            if (ch != ' ') {
                totalCharacters++;
            }

            if (Character.isLetter(ch)) {

                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    totalVowels++;
                } else {
                    totalConsonants++;
                }
            }
        }

        // Count words
        String[] words = sentence.split(" ");
        int totalWords = words.length;

        // Convert to uppercase
        String uppercase = sentence.toUpperCase();

        // Reverse sentence
        String reversed = new StringBuilder(sentence).reverse().toString();

        // Display results
        System.out.println("Sentence: " + sentence);
        System.out.println("Total Characters (excluding spaces): " + totalCharacters);
        System.out.println("Total Words: " + totalWords);
        System.out.println("Total Vowels: " + totalVowels);
        System.out.println("Total Consonants: " + totalConsonants);
        System.out.println("Uppercase: " + uppercase);
        System.out.println("Reversed: " + reversed);
    }
}
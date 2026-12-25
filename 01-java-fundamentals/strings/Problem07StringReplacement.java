public class Problem07StringReplacement {

    public static void main(String[] args) {

        String sentence = "Java is difficult. Java is interesting.";

        String replacedJava = sentence.replace("Java", "Spring");
        String replacedDifficult = sentence.replace("difficult", "powerful");

        System.out.println("After replacing Java: " + replacedJava);
        System.out.println("After replacing difficult: " + replacedDifficult);

        String[] words = sentence.split(" ");

        System.out.println("\nWords:");

        for (String word : words) {
            System.out.println(word);
        }

        System.out.println("\nTotal Words: " + words.length);
    }
}
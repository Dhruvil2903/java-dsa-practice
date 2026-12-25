public class Problem05Substring {

    public static void main(String[] args) {

        String text = "Java Backend Developer";

        String firstWord = text.substring(0, 4);
        String secondWord = text.substring(5, 12);
        String thirdWord = text.substring(13, 22);

        System.out.println("First Word: " + firstWord);
        System.out.println("Second Word: " + secondWord);
        System.out.println("Third Word: " + thirdWord);

        System.out.println("First 4 Characters: " + text.substring(0, 4));
        System.out.println("Last 9 Characters: " + text.substring(text.length() - 9));
    }
}
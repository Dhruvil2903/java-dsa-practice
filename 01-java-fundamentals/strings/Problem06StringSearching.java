public class Problem06StringSearching {

    public static void main(String[] args) {

        String text = "Java is powerful. Java is popular.";

        System.out.println("First Java Index: " + text.indexOf("Java"));

        System.out.println("Last Java Index: " + text.lastIndexOf("Java"));

        System.out.println("Python Index: " + text.indexOf("Python"));

        System.out.println("Contains powerful: " + text.contains("powerful"));

        System.out.println("Contains Spring: " + text.contains("Spring"));
    }
}
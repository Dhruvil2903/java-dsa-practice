public class Problem08StringBuilder {

    public static void main(String[] args) {

        StringBuilder builder = new StringBuilder("Java");

        System.out.println("Initial: " + builder);

        builder.append(" Backend");
        System.out.println("After append: " + builder);

        builder.append(" Developer");
        System.out.println("After append: " + builder);

        builder.insert(0, "Senior ");
        System.out.println("After insert: " + builder);

        builder.replace(0, 6, "Junior");
        System.out.println("After replace: " + builder);

        builder.delete(0, 7);
        System.out.println("After delete: " + builder);

        builder.reverse();
        System.out.println("After reverse: " + builder);
    }
}
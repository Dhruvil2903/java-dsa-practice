public class Problem01PrimitiveDataTypes {

    public static void main(String[] args) {
        byte b = 100;
        short s = 30000;
        int i = 100000;
        long l = 9000000000L;
        float f = 12.5f;
        double d = 123.456;
        char c = 'D';
        boolean bool = true;

        System.out.println("Byte = " + b);
        System.out.println("Short = " + s);
        System.out.println("Int = " + i);
        System.out.println("Long = " + l);
        System.out.println("Float = " + f);
        System.out.println("Double = " + d);
        System.out.println("Char = " + c);
        System.out.println("Boolean = " + bool);
        System.out.println("===========================================");
        System.out.println("Byte Range: "
                + Byte.MIN_VALUE + " to " + Byte.MAX_VALUE);

        System.out.println("Short Range: "
                + Short.MIN_VALUE + " to " + Short.MAX_VALUE);

        System.out.println("Integer Range: "
                + Integer.MIN_VALUE + " to " + Integer.MAX_VALUE);

        System.out.println("Long Range: "
                + Long.MIN_VALUE + " to " + Long.MAX_VALUE);

        System.out.println("Float Range: "
                + Float.MIN_VALUE + " to " + Float.MAX_VALUE);

        System.out.println("Double Range: "
                + Double.MIN_VALUE + " to " + Double.MAX_VALUE);
    }
}

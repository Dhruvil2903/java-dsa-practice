public class Problem13WrapperClasses {
    public static void main(String[] args) {
        // Autoboxing
        int n1= 10;
        Integer wrapperObj = n1;

        System.out.println(wrapperObj);

        // Unboxing
        Integer wrapperNumber = 10;
        int n2 = wrapperNumber;
        System.out.println(n2);

        // Convert string to int

        String number = "123";
        int parseInt = Integer.parseInt(number);

        System.out.println(parseInt);

        // Compare two Integer objects to each other

        Integer o1 = Integer.valueOf(123);
        Integer o2 = Integer.valueOf(123);

        System.out.println(o1 == o2); // false because different reference addresses
        System.out.println(o1.equals(o2)); // true because same values.

        // Unboxing a null Integer

        Integer nullInt = null;
        int unbox = nullInt;

        System.out.println(unbox); // gives NullPointerException


    }
}

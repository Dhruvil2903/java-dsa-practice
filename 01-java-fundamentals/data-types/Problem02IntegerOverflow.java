public class Problem02IntegerOverflow {

    public static void main(String[] args) {
        int maxValue = Integer.MAX_VALUE;

        int minValue = Integer.MIN_VALUE;

        System.out.println(maxValue + 1); //For a signed 32-bit int (range -2,147,483,648 to 2,147,483,647), adding 1 to 2,147,483,647 wraps to -2,147,483,648

        System.out.println(minValue - 1); //// Subtracting 1 from the minimum signed int wraps to the maximum int value.

    }
}


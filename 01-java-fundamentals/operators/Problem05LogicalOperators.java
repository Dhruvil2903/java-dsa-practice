public class Problem05LogicalOperators {
    public static void main(String[] args) {
        // Variable declarations
        int age = 25;
        boolean hasLicense = true;
        boolean isStudent = false;
        int number = 10;

        // 1. && — age eligibility AND license
        boolean canDrive = (age >= 18) && hasLicense;
        System.out.println("1. Age eligibility AND license: " + canDrive);

        // 2. || — student OR license
        boolean getsDiscountOrCanDrive = isStudent || hasLicense;
        System.out.println("2. Student OR license: " + getsDiscountOrCanDrive);

        // 3. ! — NOT student
        boolean isNotStudent = !isStudent;
        System.out.println("3. NOT student: " + isNotStudent);

        // 4. Short-circuit demonstration using &&
        // Because the first condition (number < 5) is false, ++number is skipped
        System.out.println("4. Short-circuit && result: " + (number < 5 && ++number > 10));
        System.out.println("   Value of number after &&: " + number);

        // 5. Short-circuit demonstration using ||
        // Because the first condition (number > 5) is true, ++number is skipped
        System.out.println("5. Short-circuit || result: " + (number > 5 || ++number > 10));
        System.out.println("   Value of number after ||: " + number);


    }
}

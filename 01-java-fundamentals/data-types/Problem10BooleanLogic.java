public class Problem10BooleanLogic {
    public static void main(String[] args) {
        boolean isJavaEasy = false;
        boolean isJavaPowerful = true;

        System.out.println(isJavaEasy && isJavaPowerful);
        System.out.println(isJavaEasy || isJavaPowerful);
        System.out.println(!isJavaEasy);

        int number = 10;

        boolean result = number > 5 || ++number > 10;

        System.out.println(result);
        System.out.println(number);
    }
}

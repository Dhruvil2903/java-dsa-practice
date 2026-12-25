public class Problem02LargestOfThree {
    public static void main(String[] args) {
        int a = 50;
        int b = 40;
        int c = 60;

        if (a > b) {
            if (a > c) {
                System.out.println("Largest number is : " + a);
            } else {
                System.out.println("Largest number is : " + c);
            }
        } else {
            if (b > c) {
                System.out.println("Largest number is : " + b);
            } else {
                System.out.println("Largest number is : " + c);
            }
        }
    }
}

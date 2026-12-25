public class Problem01NumberClassification {
    public static void main(String[] args) {
        int number = -15;

        if(number > 0){
            System.out.println("Number is positive");
        } else if (number < 0) {
            System.out.println("Number is negative");
        }else {
            System.out.println("Zero");
        }

        if(number % 2 == 0){
            System.out.println("Even");
        }else{
            System.out.println("Odd");
        }
    }
}

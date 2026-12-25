public class Problem05PassByValue {

    public static void changeValue(int number) {
        number = 100;

        System.out.println("Inside method : " + number);
    }

    public static void main(String[] args) {

        int original = 50;

        changeValue(original);

        System.out.println("Outside method : " + original);

    }
}

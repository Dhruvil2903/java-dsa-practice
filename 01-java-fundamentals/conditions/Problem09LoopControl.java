public class Problem09LoopControl {
    public static void main(String[] args) {
        int number = 20;
        for (int i = 1; i < number; i++) {

            if (i == 15) {
                break;
            }
            if (i % 3 == 0) {
                continue;
            }
            System.out.println(i);
        }
    }
}

public class Problem10ControlFlowChallenge {
    public static void main(String[] args) {
        int number = 1;

        for(int i = 1; i <= 30; i++){
            if(i == 25){
                break;
            } else if (i % 2 == 0) {
                continue;
            }
            if (i % 5 == 0) {
                System.out.println("Multiple of 5: " + i);
            } else {
                System.out.println("Number: " + i);
            }
        }
    }
}

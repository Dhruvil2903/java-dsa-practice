public class Problem14DefaultVsLocalVariables {
    int number;
    double price;
    boolean active;
    String name;

    public static void main(String[] args) {
       Problem14DefaultVsLocalVariables problem14DefaultVsLocalVariables = new Problem14DefaultVsLocalVariables();

        System.out.println(problem14DefaultVsLocalVariables.number);
        System.out.println(problem14DefaultVsLocalVariables.price);
        System.out.println(problem14DefaultVsLocalVariables.active);
        System.out.println(problem14DefaultVsLocalVariables.name);

        int localNumber = 100;
        System.out.println(localNumber); // Compilation error if not initialized a local variable : Java requires local variables to be definitely assigned before they are read.
    }
}

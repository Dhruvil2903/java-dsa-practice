public class Problem06MethodDecomposition {
    public static double calculateTax(double price, double taxRate) {

        return price * taxRate / 100;
    }

    public static double calculateFinalPrice(double price, double tax) {
        return price + tax;
    }

    public static void displayReceipt(double price, double tax, double finalPrice) {
        System.out.println("Price : " + price);
        System.out.println("Tax : " + tax);
        System.out.println("Final Price : " + finalPrice);
    }

    public static void main(String[] args) {
        double price = 1000.0;
        double taxRate = 15.0;

        double tax = calculateTax(price, taxRate);
        double finalPrice = calculateFinalPrice(price, tax);
        displayReceipt(price, tax, finalPrice);


    }
}

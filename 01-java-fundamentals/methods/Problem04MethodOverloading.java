public class Problem04MethodOverloading {
    // Calculate square area
    public static double calculateArea(int side){
        return (double) side * side;
    }
    // Calculate rectangle area
    public static double calculateArea(int length, int width){
        return length * width;
    }
    // Calculate circle area
    public static double calculateArea(double radius){
        return Math.PI * radius * radius;
    }

    public static void main(String[] args) {
        double squareArea = calculateArea(15);
        double rectangleArea = calculateArea(8, 4);
        double circleArea = calculateArea(3.5);

        System.out.println("Square Area : " + squareArea);
        System.out.println("Rectangle Area : " + rectangleArea);
        System.out.println("Circle Area : " + circleArea);
    }
}

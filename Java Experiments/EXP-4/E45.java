public class E45 {
    public static void main(String[] args) {

        System.out.println("Devansh, 24csu360");

    
        double x1 = 3.0, y1 = 4.0;
        double x2 = 7.0, y2 = 1.0;

        double distance = calculateDistance(x1, y1, x2, y2);
        System.out.println("The distance between the two points is: " + distance);
    }

    // Method to calculate distance
    public static double calculateDistance(double x1, double y1, double x2, double y2) {
        return Math.sqrt(Math.pow((x2 - x1), 2) + Math.pow((y2 - y1), 2));
    }
}

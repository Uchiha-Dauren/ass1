package geometry;

public class PointTest {
    public static void main(String[] args) {
        Point p1 = new Point(); // (0,0)
        Point p2 = new Point(3, 4);

        System.out.println("P1: " + p1);
        System.out.println("P2: " + p2);
        System.out.println("Distance P1 to P2: " + p1.distance(p2)); // Should be 5.0
        System.out.println("Distance P1 to (3,4): " + p1.distance(3, 4));
    }
}
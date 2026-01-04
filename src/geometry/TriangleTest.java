package geometry;

public class TriangleTest {
    public static void main(String[] args) {
        Triangle t1 = new Triangle(new Point(0,0), new Point(5,0), new Point(0,5));
        System.out.println("Area: " + t1.getArea());
        System.out.println("Contains (1,1): " + t1.contains(new Point(1,1)));
    }
}

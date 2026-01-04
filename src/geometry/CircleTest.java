package geometry;

public class CircleTest {
    public static void main(String[] args) {
        Circle c1 = new Circle(0, 0, 5);
        Circle c2 = new Circle(0, 3, 1);
        Circle c3 = new Circle(10, 10, 2);

        System.out.println("C1 Area: " + c1.getArea());
        System.out.println("C1 contains C2: " + c1.contains(c2));
        System.out.println("C1 overlaps C3: " + c1.overlaps(c3));
    }
}

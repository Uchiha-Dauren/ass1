package geometry;

public class RectangleTest {
    public static void main(String[] args) {


        Rectangle r1 = new Rectangle();
        System.out.println("R1 (Default): " + r1.getWidth() + "x" + r1.getHeight());


        Rectangle r2 = new Rectangle(0, 0, 4, 2); // center(0,0), w=4, h=2
        System.out.println("R2 Area: " + r2.getArea()); // 8.0 болу керек
        System.out.println("R2 Perimeter: " + r2.getPerimeter()); // 12.0 болу керек


        System.out.println("R2 contains (1, 0.5): " + r2.contains(1, 0.5)); // true


        Rectangle r3 = new Rectangle(3, 0, 4, 2); // r2-мен қиылысуы керек
        System.out.println("R2 overlaps R3: " + r2.overlaps(r3)); // true
    }
}
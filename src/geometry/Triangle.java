package geometry;

public class Triangle {
    private Point p1, p2, p3;

    public Triangle() {
        this.p1 = new Point(0, 0);
        this.p2 = new Point(1, 1);
        this.p3 = new Point(2, 5);
    }

    public Triangle(Point p1, Point p2, Point p3) {
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
    }

    public Point getP1() { return p1; }
    public Point getP2() { return p2; }
    public Point getP3() { return p3; }

    public double getArea() {

        return 0.5 * Math.abs(p1.getX() * (p2.getY() - p3.getY()) +
                p2.getX() * (p3.getY() - p1.getY()) +
                p3.getX() * (p1.getY() - p2.getY()));
    }

    public double getPerimeter() {
        return p1.distance(p2) + p2.distance(p3) + p3.distance(p1);
    }


    public boolean contains(Point p) {
        double d1 = sign(p, p1, p2);
        double d2 = sign(p, p2, p3);
        double d3 = sign(p, p3, p1);

        boolean hasNeg = (d1 < 0) || (d2 < 0) || (d3 < 0);
        boolean hasPos = (d1 > 0) || (d2 > 0) || (d3 > 0);

        return !(hasNeg && hasPos);
    }


    private double sign(Point p1, Point p2, Point p3) {
        return (p1.getX() - p3.getX()) * (p2.getY() - p3.getY()) - (p2.getX() - p3.getX()) * (p1.getY() - p3.getY());
    }


    public boolean contains(Triangle t) {
        return contains(t.p1) && contains(t.p2) && contains(t.p3);
    }



    public boolean overlaps(Triangle t) {
        return this.contains(t.p1) || this.contains(t.p2) || this.contains(t.p3) ||
                t.contains(this.p1) || t.contains(this.p2) || t.contains(this.p3);
    }
}
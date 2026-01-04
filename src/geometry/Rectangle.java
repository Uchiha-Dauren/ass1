package geometry;

public class Rectangle {
    private double x;
    private double y;
    private double width;
    private double height;

    public Rectangle() {
        this(0, 0, 1, 1);
    }

    public Rectangle(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public double getX() { return x; }
    public void setX(double x) { this.x = x; }
    public double getY() { return y; }
    public void setY(double y) { this.y = y; }
    public double getWidth() { return width; }
    public void setWidth(double width) { this.width = width; }
    public double getHeight() { return height; }
    public void setHeight(double height) { this.height = height; }

    public double getArea() { return width * height; }
    public double getPerimeter() { return 2 * (width + height); }

    public boolean contains(double px, double py) {
        double halfW = width / 2.0;
        double halfH = height / 2.0;
        return (px >= x - halfW && px <= x + halfW) &&
                (py >= y - halfH && py <= y + halfH);
    }

    public boolean contains(Rectangle r) {
        double halfW = width / 2.0;
        double halfH = height / 2.0;
        double rHalfW = r.width / 2.0;
        double rHalfH = r.height / 2.0;


        return (r.x - rHalfW >= x - halfW) && (r.x + rHalfW <= x + halfW) &&
                (r.y - rHalfH >= y - halfH) && (r.y + rHalfH <= y + halfH);
    }

    public boolean overlaps(Rectangle r) {

        double halfW = width / 2.0;
        double halfH = height / 2.0;
        double rHalfW = r.width / 2.0;
        double rHalfH = r.height / 2.0;

        return (x - halfW < r.x + rHalfW && x + halfW > r.x - rHalfW &&
                y - halfH < r.y + rHalfH && y + halfH > r.y - rHalfH);
    }
}

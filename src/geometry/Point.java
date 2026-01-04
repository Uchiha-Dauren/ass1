
    package geometry;

    public class Point {
        private double x;
        private double y;

        // No-arg constructor
        public Point() {
            this(0, 0);
        }

        // Constructor with args
        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }

        // Getters
        public double getX() {
            return x;
        }

        public double getY() {
            return y;
        }


        public void setX(double x) {
            this.x = x;
        }

        public void setY(double y) {
            this.y = y;
        }


        public double distance(Point p) {
            return Math.sqrt(Math.pow(this.x - p.x, 2) + Math.pow(this.y - p.y, 2));
        }


        public double distance(double x, double y) {
            return Math.sqrt(Math.pow(this.x - x, 2) + Math.pow(this.y - y, 2));
        }

        @Override
        public String toString() {
            return "(" + x + ", " + y + ")";
        }
    }




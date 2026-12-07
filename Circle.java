public class Circle extends Shape {
    private double radius = 1.0;
    double pi = 3.14;

    public Circle() {

    }

    public Circle(double radius) {
        this.radius = radius;
    }

    public Circle(double radius, String color, boolean filled) {
        super(color, filled);
        this.radius = radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public double getArea() {
        return pi * radius * radius;
    }

    public double getPerimeter() {
        return 2 * pi * radius;
    }

    @Override
    public String toString() {
        return "A Circle with radius= " + radius
                + " , which is a subclass of " + super.toString();
    }
}

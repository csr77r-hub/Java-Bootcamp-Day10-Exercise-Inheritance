//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    System.out.println("\n-----Shape-----\n");
    Shape shape1 = new Shape();
    System.out.println(shape1);
    Shape shape2 = new Shape("purple", false);
    System.out.println(shape2);
    shape1.setColor("baby blue");
    shape1.setFilled(true);
    System.out.println(shape1.getColor() + "\n" + shape1.isFilled() + "\n" + shape1);


    System.out.println("\n-----Circle-----\n");
    Circle circle1 = new Circle();
    Circle circle2 = new Circle(4);
    Circle circle3 = new Circle(5, "white", true);
    System.out.println(circle1 + "\n" + circle2 + "\n" + circle3);
    circle3.setRadius(3);
    System.out.println("Radius: " + circle3.getRadius()
            + "\nArea: " + circle3.getArea()
            + "\nPerimeter: " + circle3.getPerimeter());


    System.out.println("\n-----Rectangle-----\n");
    Rectangle rectangle1 = new Rectangle();
    Rectangle rectangle2 = new Rectangle(3, 5);
    Rectangle rectangle3 = new Rectangle(4, 6, "blue", false);
    System.out.println(rectangle1 + "\n" + rectangle2 + "\n" + rectangle3);
    rectangle3.setWidth(5);
    rectangle3.setLength(8);
    System.out.println("Width: " + rectangle3.getWidth()
            + "\nLength: " + rectangle3.getLength()
            + "\nArea: " + rectangle3.getArea()
            + "\nPerimeter: " + rectangle3.getPerimeter());


    System.out.println("\n-----Square-----\n");
    Square square1 = new Square();
    Square square2 = new Square(3);
    Square square3 = new Square(5, "black", true);
    System.out.println(square1 + "\n" + square2 + "\n" + square3);
    square3.setSide(6);
    System.out.println("Side: " + square3.getSide()
            + "\nArea: " + square3.getArea()
            + "\nPerimeter: " + square3.getPerimeter());
    System.out.println("\n---------------\n");
}


abstract class Shape {

    abstract void calculateArea();

    void displayMessage() {
        System.out.println("Calculating Area of Shape");
    }
}

class Circle extends Shape {

    double radius = 5;

    void calculateArea() {
        double area = 3.14 * radius * radius;
        System.out.println("Area of Circle: " + area);
    }
}

class Rectangle extends Shape {

    double length = 10;
    double breadth = 5;

    void calculateArea() {
        double area = length * breadth;
        System.out.println("Area of Rectangle: " + area);
    }
}

public class ShapeDemo {
    public static void main(String[] args) {

        Shape circle = new Circle();
        Shape rectangle = new Rectangle();

        System.out.println("----- Circle -----");
        circle.displayMessage();
        circle.calculateArea();

        System.out.println();

        System.out.println("----- Rectangle -----");
        rectangle.displayMessage();
        rectangle.calculateArea();
    }
}

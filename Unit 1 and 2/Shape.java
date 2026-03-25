// Base class
class Shapee {
    void display() {
        System.out.println("This is a shape.");
    }
}

// Derived class 1
class Circle extends Shapee {
    double radius;

    Circle(double r) {
        radius = r;
    }

    void area() {
        double area = Math.PI * radius * radius;
        System.out.println("Area of Circle: " + area);
    }
}

// Derived class 2
class Rectangle extends Shapee {
    double length, breadth;

    Rectangle(double l, double b) {
        length = l;
        breadth = b;
    }

    void area() {
        double area = length * breadth;
        System.out.println("Area of Rectangle: " + area);
    }
}

// Main class
public class Shape{
    public static void main(String[] args) {

        Circle c = new Circle(3);
        c.display();   // inherited method
        c.area();

        System.out.println();

        Rectangle r = new Rectangle(4, 5);
        r.display();   // inherited method
        r.area();
    }
}
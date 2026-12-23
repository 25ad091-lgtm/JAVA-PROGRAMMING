class Shape {
    void calculateArea() {
        System.out.println("Calculating Area");
    }
}

// Circle class
class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    void calculateArea() {
        double pi = 3.14;
        double area = pi * radius * radius;
        System.out.println("Circle area is: " + area);
    }
}

// Rectangle class
class Rectangle extends Shape {
    double length;
    double breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    void calculateArea() {
        double area = length * breadth;
        System.out.println("Rectangle area is: " + area);
    }
}

// Triangle class
class Triangle extends Shape {
    double base;
    double height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    void calculateArea() {
        double area = 0.5 * base * height;
        System.out.println("Triangle area is: " + area);
    }
}

// Main class
public class area {
    public static void main(String[] args) {

        Shape s1 = new Circle(5);
        Shape s2 = new Rectangle(10, 5);
        Shape s3 = new Triangle(6, 4);

        s1.calculateArea();
        s2.calculateArea();
        s3.calculateArea();
    }
}
 
    


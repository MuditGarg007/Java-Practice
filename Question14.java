abstract class Shape {
    abstract double area();
}

class Circle extends Shape {
    double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

class Triangle extends Shape {
    double base;
    double height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    double area() {
        return 0.5 * base * height;
    }
}

public class Question14 {
    public static void main(String[] args) {
        Shape s1 = new Circle(5.0);
        System.out.println("Area of Circle (radius 5): " + s1.area());

        Shape s2 = new Triangle(4.0, 6.0);
        System.out.println("Area of Triangle (base 4, height 6): " + s2.area());
    }
}
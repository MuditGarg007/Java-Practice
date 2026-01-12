class Rectangle {
    double length;
    double width;

    // Default Constructor (no parameters)
    public Rectangle() {
        this.length = 1.0;
        this.width = 1.0;
    }

    // One-parameter Constructor (Square)
    public Rectangle(double side) {
        this.length = side;
        this.width = side;
    }

    // Two-parameter Constructor (Rectangle)
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    // Method to compute area
    public double calculateArea() {
        return length * width;
    }

    public void display() {
        System.out.println("Dimensions: " + length + " x " + width + " | Area: " + calculateArea());
    }
}

public class Question8 {
    public static void main(String[] args) {
        System.out.println("Creating Rectangle with Default Constructor:");
        Rectangle r1 = new Rectangle();
        r1.display();

        System.out.println("\nCreating Rectangle with One Parameter (Square):");
        Rectangle r2 = new Rectangle(5.0);
        r2.display();

        System.out.println("\nCreating Rectangle with Two Parameters:");
        Rectangle r3 = new Rectangle(4.0, 6.0);
        r3.display();
    }
}
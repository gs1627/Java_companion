import java.util.Scanner;

/** Experiment 6: Abstract Shape with area and perimeter calculations. */
abstract class ShapePrg6 {
    abstract double calculateArea();
    abstract double calculatePerimeter();
}

class Circle1 extends ShapePrg6 {
    private double radius;

    public Circle1(double radius) {
        this.radius = radius;
    }

    @Override
    double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override
    double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }
}

class Triangle1 extends ShapePrg6 {
    private double side1;
    private double side2;
    private double side3;

    public Triangle1(double side1, double side2, double side3) {
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    @Override
    double calculateArea() {
        double s = (side1 + side2 + side3) / 2;
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }

    @Override
    double calculatePerimeter() {
        return side1 + side2 + side3;
    }
}

public class Program6 {
    public static void run(Scanner sc) {
        System.out.println("========== AREA AND PERIMETER CALCULATOR ==========");
        System.out.println("First, calculate measurements for a circle.");
        double radius = JavaResourceCompanion.readDouble(sc, "Enter circle radius: ");
        if (radius <= 0) {
            System.out.println("Radius must be greater than zero.");
            return;
        }
        Circle1 circle = new Circle1(radius);
        System.out.printf("Circle area: %.2f%n", circle.calculateArea());
        System.out.printf("Circle perimeter: %.2f%n", circle.calculatePerimeter());

        System.out.println("\nNow enter the three sides of a triangle.");
        double a = JavaResourceCompanion.readDouble(sc, "Enter side 1: ");
        double b = JavaResourceCompanion.readDouble(sc, "Enter side 2: ");
        double c = JavaResourceCompanion.readDouble(sc, "Enter side 3: ");
        if (a <= 0 || b <= 0 || c <= 0 || a + b <= c || a + c <= b || b + c <= a) {
            System.out.println("These values do not form a valid triangle. Please check the side lengths.");
            return;
        }
        Triangle1 triangle = new Triangle1(a, b, c);
        System.out.printf("Triangle area: %.2f%n", triangle.calculateArea());
        System.out.printf("Triangle perimeter: %.2f%n", triangle.calculatePerimeter());
        System.out.println("Geometry calculations completed.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        run(sc);
        sc.close();
    }
}

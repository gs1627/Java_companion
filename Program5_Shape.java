import java.util.Scanner;

/** Experiment 5: Inheritance and runtime polymorphism using shapes. */
class Shape {
    public void draw() {
        System.out.println("Drawing a shape.");
    }

    public void erase() {
        System.out.println("Erasing a shape.");
    }
}

class Circle extends Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a circle.");
    }

    @Override
    public void erase() {
        System.out.println("Erasing a circle.");
    }
}

class Triangle extends Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a triangle.");
    }

    @Override
    public void erase() {
        System.out.println("Erasing a triangle.");
    }
}

class Square extends Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a square.");
    }

    @Override
    public void erase() {
        System.out.println("Erasing a square.");
    }
}

public class Program5_Shape {
    public static void run(Scanner sc) {
        System.out.println("========== SIMPLE SHAPE DRAWING ==========");
        System.out.println("The same Shape reference can call the correct subclass method.");
        Shape[] shapes = { new Circle(), new Triangle(), new Square() };
        String[] names = { "Circle", "Triangle", "Square" };

        for (int i = 0; i < shapes.length; i++) {
            System.out.println("\nSelected shape: " + names[i]);
            shapes[i].draw();
            shapes[i].erase();
        }
        System.out.println("Shape demonstration completed using method overriding.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        run(sc);
        sc.close();
    }
}

import java.util.Scanner;

/** Experiment 4: MyPoint and overloaded distance methods, used for coordinate distance. */
class MyPoint {
    private int x;
    private int y;

    public MyPoint() {
        this(0, 0);
    }

    public MyPoint(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void setXY(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int[] getXY() {
        return new int[] { x, y };
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }

    public double distance(int x, int y) {
        int deltaX = this.x - x;
        int deltaY = this.y - y;
        return Math.sqrt(deltaX * deltaX + deltaY * deltaY);
    }

    public double distance(MyPoint another) {
        return distance(another.x, another.y);
    }

    public double distance() {
        return distance(0, 0);
    }
}

public class Program4 {
    public static void run(Scanner sc) {
        System.out.println("========== LOCATION DISTANCE HELPER ==========");
        System.out.println("Enter two coordinate points. Distance is measured in coordinate units.");
        int x1 = JavaResourceCompanion.readInt(sc, "Location A - X coordinate: ");
        int y1 = JavaResourceCompanion.readInt(sc, "Location A - Y coordinate: ");
        int x2 = JavaResourceCompanion.readInt(sc, "Location B - X coordinate: ");
        int y2 = JavaResourceCompanion.readInt(sc, "Location B - Y coordinate: ");

        MyPoint point1 = new MyPoint(x1, y1);
        MyPoint point2 = new MyPoint(x2, y2);
        System.out.println("\nLocation A: " + point1);
        System.out.println("Location B: " + point2);
        System.out.printf("Distance from A to B: %.2f units%n", point1.distance(point2));
        System.out.printf("Distance from A to origin: %.2f units%n", point1.distance());

        System.out.println("\nYou can also update Location A to demonstrate setXY() and getXY().");
        int newX = JavaResourceCompanion.readInt(sc, "New X coordinate for A: ");
        int newY = JavaResourceCompanion.readInt(sc, "New Y coordinate for A: ");
        point1.setXY(newX, newY);
        int[] updated = point1.getXY();
        System.out.println("Updated Location A: " + point1);
        System.out.println("Coordinates returned by getXY(): (" + updated[0] + ", " + updated[1] + ")");
        System.out.println("Distance calculation completed.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        run(sc);
        sc.close();
    }
}

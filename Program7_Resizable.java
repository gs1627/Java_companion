import java.util.Scanner;

/** Experiment 7: Resizable interface applied to a rectangle layout. */
interface Resizable {
    void resizeWidth(int width);
    void resizeHeight(int height);
}

class Rectangle implements Resizable {
    private int width;
    private int height;

    public Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public void resizeWidth(int rewidth) {
        if (rewidth > 0) {
            width = rewidth;
        } else {
            System.out.println("Width must be greater than 0.");
        }
    }

    @Override
    public void resizeHeight(int reheight) {
        if (reheight > 0) {
            height = reheight;
        } else {
            System.out.println("Height must be greater than 0.");
        }
    }

    public void displayDimensions() {
        System.out.println("Width: " + width + " units");
        System.out.println("Height: " + height + " units");
    }
}

public class Program7_Resizable {
    public static void run(Scanner sc) {
        System.out.println("========== RECTANGLE LAYOUT RESIZER ==========");
        System.out.println("Enter the current dimensions of the rectangle.");
        int width = JavaResourceCompanion.readInt(sc, "Current width: ");
        int height = JavaResourceCompanion.readInt(sc, "Current height: ");
        if (width <= 0 || height <= 0) {
            System.out.println("Width and height must be greater than zero.");
            return;
        }

        Rectangle rectangle = new Rectangle(width, height);
        System.out.println("\nCurrent dimensions:");
        rectangle.displayDimensions();

        System.out.println("\nEnter the new dimensions.");
        int newWidth = JavaResourceCompanion.readInt(sc, "New width: ");
        int newHeight = JavaResourceCompanion.readInt(sc, "New height: ");
        rectangle.resizeWidth(newWidth);
        rectangle.resizeHeight(newHeight);
        System.out.println("\nUpdated dimensions:");
        rectangle.displayDimensions();
        System.out.println("Layout resize task completed.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        run(sc);
        sc.close();
    }
}

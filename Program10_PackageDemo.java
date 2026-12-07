import java.util.Scanner;
import mypack.MyClass;

/** Experiment 10: Import and use a class from the mypack package. */
public class Program10_PackageDemo {
    public static void run(Scanner sc) {
        System.out.println("========== SHARED PACKAGE UTILITY ==========");
        System.out.println("This task demonstrates how an application can reuse a class from a package.");
        MyClass utility = new MyClass();
        utility.displayMessage();
        System.out.println("Package utility demonstration completed.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        run(sc);
        sc.close();
    }
}

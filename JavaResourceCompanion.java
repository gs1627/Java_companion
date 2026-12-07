import java.util.Scanner;

/**
 * Java Resource Companion
 * Main menu for the 12 OOP with Java laboratory experiments.
 * The companion messages are guidance added around the original lab concepts.
 */
public class JavaResourceCompanion {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        System.out.println("====================================================");
        System.out.println("              JAVA RESOURCE COMPANION               ");
        System.out.println("       Your guide to practical Java activities      ");
        System.out.println("====================================================");
        System.out.println("Welcome! Choose a task and I will guide you through it.");

        while (running) {
            printMenu();
            int choice = readInt(sc, "\nEnter your choice: ");
            System.out.println();

            switch (choice) {
                case 1:
                    Program1.run(sc);
                    pause(sc);
                    break;
                case 2:
                    Program2_Stack.run(sc);
                    pause(sc);
                    break;
                case 3:
                    Employee.run(sc);
                    pause(sc);
                    break;
                case 4:
                    Program4.run(sc);
                    pause(sc);
                    break;
                case 5:
                    Program5_Shape.run(sc);
                    pause(sc);
                    break;
                case 6:
                    Program6.run(sc);
                    pause(sc);
                    break;
                case 7:
                    Program7_Resizable.run(sc);
                    pause(sc);
                    break;
                case 8:
                    Program8_InnerClass_Concept.run(sc);
                    pause(sc);
                    break;
                case 9:
                    Program9_UserDefinedException.run(sc);
                    pause(sc);
                    break;
                case 10:
                    Program10_PackageDemo.run(sc);
                    pause(sc);
                    break;
                case 11:
                    Program11_RunnableExample.run(sc);
                    pause(sc);
                    break;
                case 12:
                    Program12_MyThread.run(sc);
                    pause(sc);
                    break;
                case 13:
                    showAbout();
                    pause(sc);
                    break;
                case 0:
                    running = false;
                    System.out.println("Thank you for using Java Resource Companion.");
                    System.out.println("Keep practising and all the best for your lab!");
                    break;
                default:
                    System.out.println("I couldn't match that choice. Please select a menu number.");
            }
        }
        sc.close();
    }

    private static void printMenu() {
        System.out.println("\n-------------------- MAIN MENU --------------------");
        System.out.println("DATA AND RECORD TASKS");
        System.out.println(" 1. Combine warehouse inventory       (Experiment 1 - Matrix Addition)");
        System.out.println(" 2. Manage action history             (Experiment 2 - Stack)");
        System.out.println(" 3. Manage employee salaries          (Experiment 3 - Employee Class)");
        System.out.println("GEOMETRY AND DESIGN TASKS");
        System.out.println(" 4. Calculate distance between points (Experiment 4 - MyPoint)");
        System.out.println(" 5. Draw and erase shapes             (Experiment 5 - Polymorphism)");
        System.out.println(" 6. Calculate area and perimeter      (Experiment 6 - Abstract Class)");
        System.out.println(" 7. Resize a rectangle                (Experiment 7 - Interface)");
        System.out.println("RECORDS AND UTILITIES");
        System.out.println(" 8. View a customer profile           (Experiment 8 - Inner Class)");
        System.out.println(" 9. Use the safe division utility     (Experiment 9 - Exception)");
        System.out.println("10. Use the shared package utility    (Experiment 10 - Package)");
        System.out.println("BACKGROUND TASKS");
        System.out.println("11. Run background service tasks      (Experiment 11 - Runnable)");
        System.out.println("12. View concurrent worker activity   (Experiment 12 - Thread)");
        System.out.println("----------------------------------------------------");
        System.out.println("13. About this companion");
        System.out.println(" 0. Exit");
    }

    public static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number, such as 2 or 10.");
            }
        }
    }

    public static double readDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number, such as 12 or 12.5.");
            }
        }
    }

    public static String readText(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("This field cannot be empty. Please try again.");
        }
    }

    public static void pause(Scanner sc) {
        System.out.println("\nTask finished. Press ENTER to return to the main menu.");
        sc.nextLine();
    }

    private static void showAbout() {
        System.out.println("====================================================");
        System.out.println("                 ABOUT THE PROJECT                 ");
        System.out.println("====================================================");
        System.out.println("Java Resource Companion is a menu-driven practical");
        System.out.println("utility application built around the 12 experiments");
        System.out.println("in the OOP with Java Laboratory (BCS306A) manual.");
        System.out.println();
        System.out.println("It uses basic Java concepts to guide users through");
        System.out.println("small tasks such as inventory combination, employee");
        System.out.println("salary updates, geometry calculations and background");
        System.out.println("thread demonstrations.");
        System.out.println();
        System.out.println("The HTML/CSS pages are an introduction to the project.");
        System.out.println("The working companion runs in this terminal.");
    }
}

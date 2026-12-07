import java.util.Scanner;

/** Experiment 2: A fixed-size integer stack used as a simple action history. */
public class Program2_Stack {
    private static final int MAX_SIZE = 10;
    private int[] array;
    private int top;

    public Program2_Stack() {
        array = new int[MAX_SIZE];
        top = -1;
    }

    public void push(int value) {
        if (top < MAX_SIZE - 1) {
            array[++top] = value;
            System.out.println("Action recorded: " + value);
        } else {
            System.out.println("History is full. Cannot record action " + value + ".");
        }
    }

    public void pop() {
        if (top >= 0) {
            int poppedValue = array[top--];
            System.out.println("Last action removed: " + poppedValue);
        } else {
            System.out.println("History is empty. There is no action to undo.");
        }
    }

    public void display() {
        if (top >= 0) {
            System.out.println("Recent actions (newest first):");
            for (int i = top; i >= 0; i--) {
                System.out.println(array[i]);
            }
        } else {
            System.out.println("No actions have been recorded yet.");
        }
    }

    public static void run(Scanner sc) {
        Program2_Stack stack = new Program2_Stack();
        boolean active = true;
        System.out.println("========== ACTION HISTORY ==========");
        System.out.println("This example stores up to 10 action IDs. The latest action is removed first.");
        while (active) {
            System.out.println("\n1. Record action (PUSH)");
            System.out.println("2. Undo last action (POP)");
            System.out.println("3. View action history (DISPLAY)");
            System.out.println("4. Return to main menu");
            int choice = JavaResourceCompanion.readInt(sc, "Choose an operation: ");
            switch (choice) {
                case 1:
                    int count = JavaResourceCompanion.readInt(sc, "How many action IDs do you want to record? ");
                    if (count < 0) {
                        System.out.println("Please enter zero or a positive number.");
                    } else {
                        for (int i = 0; i < count; i++) {
                            int value = JavaResourceCompanion.readInt(sc, "Enter action ID " + (i + 1) + ": ");
                            stack.push(value);
                        }
                    }
                    break;
                case 2:
                    stack.pop();
                    break;
                case 3:
                    stack.display();
                    break;
                case 4:
                    active = false;
                    break;
                default:
                    System.out.println("Please choose 1, 2, 3 or 4.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        run(sc);
        sc.close();
    }
}

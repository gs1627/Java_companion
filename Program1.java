import java.util.Scanner;

/** Experiment 1: Matrix addition, presented as combining two stock lists. */
public class Program1 {

    public static void run(Scanner sc) {
        System.out.println("========== INVENTORY COMBINATION ==========");
        System.out.println("This task combines quantities from Warehouse A and Warehouse B.");
        int n = readMatrixSize(sc);
        runWithSize(sc, n);
    }

    private static int readMatrixSize(Scanner sc) {
        while (true) {
            int n = JavaResourceCompanion.readInt(sc, "Enter matrix size N (1 to 10): ");
            if (n >= 1 && n <= 10) {
                return n;
            }
            System.out.println("Please choose a size between 1 and 10 for this demonstration.");
        }
    }

    private static void runWithSize(Scanner sc, int n) {
        int[][] warehouseA = new int[n][n];
        int[][] warehouseB = new int[n][n];
        int[][] total = new int[n][n];

        System.out.println("\nEnter stock quantities for Warehouse A:");
        readMatrix(sc, warehouseA);
        System.out.println("\nWarehouse A stock:");
        printMatrix(warehouseA);

        System.out.println("\nEnter stock quantities for Warehouse B:");
        readMatrix(sc, warehouseB);
        System.out.println("\nWarehouse B stock:");
        printMatrix(warehouseB);

        System.out.println("\nCombining the matching stock positions...");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                total[i][j] = warehouseA[i][j] + warehouseB[i][j];
            }
        }

        System.out.println("Combined inventory:");
        printMatrix(total);
        System.out.println("Inventory combination completed.");
        System.out.println("Note: Each cell is the sum of the same position in both matrices.");
    }

    private static void readMatrix(Scanner sc, int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                matrix[i][j] = JavaResourceCompanion.readInt(sc,
                        "Warehouse quantity [" + i + "][" + j + "]: ");
            }
        }
    }

    private static void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
    }

    // Standalone execution: the manual specifies N as a command-line argument.
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        if (args.length > 0) {
            try {
                n = Integer.parseInt(args[0]);
                if (n < 1 || n > 10) {
                    System.out.println("N must be between 1 and 10.");
                    sc.close();
                    return;
                }
            } catch (NumberFormatException e) {
                System.out.println("Please provide N as a whole-number command-line argument.");
                sc.close();
                return;
            }
        } else {
            n = readMatrixSize(sc);
        }
        runWithSize(sc, n);
        sc.close();
    }
}

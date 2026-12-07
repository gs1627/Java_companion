import java.util.Scanner;

/** Experiment 9: Custom DivisionByZero exception using try, catch, throw and finally. */
class DivisionByZeroException extends Exception {
    private static final long serialVersionUID = 1L;

    public DivisionByZeroException(String message) {
        super(message);
    }
}

public class Program9_UserDefinedException {
    public static void run(Scanner sc) {
        System.out.println("========== SAFE DIVISION UTILITY ==========");
        System.out.println("Enter two integers. The companion will check the divisor before dividing.");
        int dividend = JavaResourceCompanion.readInt(sc, "Enter dividend: ");
        int divisor = JavaResourceCompanion.readInt(sc, "Enter divisor: ");

        try {
            if (divisor == 0) {
                throw new DivisionByZeroException("Division by zero is not allowed.");
            }
            int result = dividend / divisor;
            System.out.println("Calculation result: " + result);
        } catch (DivisionByZeroException e) {
            System.out.println("Custom exception: " + e.getMessage());
            System.out.println("Please run the utility again with a non-zero divisor.");
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic error: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed. The calculation attempt is complete.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        run(sc);
        sc.close();
    }
}

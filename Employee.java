import java.util.Scanner;

/** Experiment 3: Employee records and salary increment. */
public class Employee {
    private int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public void raiseSalary(double percent) {
        if (percent > 0) {
            salary += salary * percent / 100.0;
            System.out.println(name + "'s salary has been increased by " + percent + "%.");
        } else {
            System.out.println("Invalid percentage. Salary remains unchanged.");
        }
    }

    public void displayInfo() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.printf("Employee Salary: Rs.%.2f%n", salary);
    }

    public static void run(Scanner sc) {
        System.out.println("========== EMPLOYEE SALARY MANAGER ==========");
        System.out.println("I will help you register employees and calculate a salary increment.");
        int n = JavaResourceCompanion.readInt(sc, "How many employee records do you want to enter? ");
        if (n <= 0 || n > 50) {
            System.out.println("Please enter a number of employees between 1 and 50.");
            return;
        }

        Employee[] employees = new Employee[n];
        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Employee " + (i + 1) + " ---");
            int id = JavaResourceCompanion.readInt(sc, "Enter employee ID: ");
            String name = JavaResourceCompanion.readText(sc, "Enter employee name: ");
            double salary = JavaResourceCompanion.readDouble(sc, "Enter current salary (Rs.): ");
            employees[i] = new Employee(id, name, salary);
            System.out.println("Employee record created successfully.");
        }

        System.out.println("\nCurrent employee records:");
        for (Employee employee : employees) {
            employee.displayInfo();
            System.out.println();
        }

        double percent = JavaResourceCompanion.readDouble(sc, "Enter salary increment percentage: ");
        System.out.println("\nUpdating salary records...");
        for (Employee employee : employees) {
            employee.raiseSalary(percent);
        }

        System.out.println("\nUpdated employee records:");
        for (Employee employee : employees) {
            employee.displayInfo();
            System.out.println();
        }
        System.out.println("Salary update task completed.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        run(sc);
        sc.close();
    }
}

import java.util.Scanner;

/** Experiment 8: Outer and inner classes, presented as a customer profile. */
class Outer {
    private String customerName;

    Outer(String customerName) {
        this.customerName = customerName;
    }

    void display() {
        System.out.println("Customer profile: " + customerName);
    }

    class Inner {
        private String contactNumber;

        Inner(String contactNumber) {
            this.contactNumber = contactNumber;
        }

        void display() {
            System.out.println("Contact details: " + contactNumber);
        }
    }
}

public class Program8_InnerClass_Concept {
    public static void run(Scanner sc) {
        System.out.println("========== CUSTOMER PROFILE VIEWER ==========");
        System.out.println("The outer object stores the customer name. Its inner object stores contact details.");
        String name = JavaResourceCompanion.readText(sc, "Enter customer name: ");
        String phone = JavaResourceCompanion.readText(sc, "Enter contact number: ");

        Outer customer = new Outer(name);
        Outer.Inner contact = customer.new Inner(phone);
        System.out.println("\nCustomer profile loaded:");
        customer.display();
        contact.display();
        System.out.println("Profile display completed.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        run(sc);
        sc.close();
    }
}

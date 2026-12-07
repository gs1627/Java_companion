import java.util.Scanner;

/** Experiment 11: Runnable-based background tasks, each pausing for 500 ms. */
class MyRunnable implements Runnable {
    private String threadName;

    public MyRunnable(String threadName) {
        this.threadName = threadName;
    }

    @Override
    public void run() {
        System.out.println("Background task " + threadName + " is starting.");
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            System.out.println("Background task " + threadName + " was interrupted.");
            Thread.currentThread().interrupt();
        }
        System.out.println("Background task " + threadName + " is exiting.");
    }
}

public class Program11_RunnableExample {
    public static void run(Scanner sc) {
        System.out.println("========== BACKGROUND SERVICE TASKS ==========");
        System.out.println("Three independent tasks will run: notifications, report update and data sync.");
        System.out.println("The order of their messages may vary because the threads run concurrently.\n");

        Thread thread1 = new Thread(new MyRunnable("Notification"));
        Thread thread2 = new Thread(new MyRunnable("Report Update"));
        Thread thread3 = new Thread(new MyRunnable("Data Sync"));

        System.out.println("Main task is starting.");
        thread1.start();
        thread2.start();
        thread3.start();

        try {
            thread1.join();
            thread2.join();
            thread3.join();
        } catch (InterruptedException e) {
            System.out.println("Main task was interrupted while waiting.");
            Thread.currentThread().interrupt();
        }
        System.out.println("All background tasks have completed. Main task is exiting.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        run(sc);
        sc.close();
    }
}

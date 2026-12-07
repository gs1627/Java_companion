import java.util.Scanner;

/** Experiment 12: A child thread started from the MyThread constructor. */
class MyThread extends Thread {
    MyThread() {
        super("Companion Background Worker");
        System.out.println("Child thread created: " + this);
        start();
    }

    @Override
    public void run() {
        for (int i = 5; i >= 1; i--) {
            System.out.println("Child thread count: " + i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Child thread was interrupted.");
                Thread.currentThread().interrupt();
                return;
            }
        }
        System.out.println("Child thread is exiting.");
    }
}

public class Program12_MyThread {
    public static void run(Scanner sc) {
        System.out.println("========== CONCURRENT WORKER DEMO ==========");
        System.out.println("A child worker and the main task will count down at different intervals.");
        System.out.println("Watch their messages: the two threads run concurrently.\n");

        MyThread child = new MyThread();
        for (int i = 5; i >= 1; i--) {
            System.out.println("Main task count: " + i);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println("Main task was interrupted.");
                Thread.currentThread().interrupt();
                break;
            }
        }
        System.out.println("Main task is exiting.");
        try {
            child.join();
        } catch (InterruptedException e) {
            System.out.println("Main task was interrupted while waiting for the child.");
            Thread.currentThread().interrupt();
        }
        System.out.println("Concurrent worker demonstration completed.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        run(sc);
        sc.close();
    }
}

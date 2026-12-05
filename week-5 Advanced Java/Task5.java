/**
 * Week 5 - Task 5: Multithreading Basics — Multiple Tasks (15 Marks)
 *
 * Objective: Create two threads performing independent tasks concurrently:
 * - Thread 1: Prints numbers from 1 to 10.
 * - Thread 2: Prints "Learning Java Multithreading" multiple times.
 *
 * Explanation of Multithreading:
 * 1. Multithreading enables concurrent execution of two or more parts of a program
 *    (threads) to maximize CPU utilization and responsiveness.
 * 2. Threads in Java can be created by extending the 'Thread' class or implementing
 *    the 'Runnable' interface (preferred for better object-oriented flexibility).
 * 3. Calling start() allocates a new call stack and invokes run() concurrently;
 *    calling run() directly would execute sequentially on the main thread.
 * 4. Thread scheduling is managed by the JVM / OS, so outputs from both threads
 *    interleave independently.
 */
public class Task5 {

    // Approach 1: Extending the Thread class
    static class NumberPrinterThread extends Thread {
        @Override
        public void run() {
            for (int i = 1; i <= 10; i++) {
                System.out.println("[Thread-1 | Numbers]  -> " + i);
                try {
                    Thread.sleep(100); // Brief pause to visualize interleaving
                } catch (InterruptedException e) {
                    System.out.println("[Thread-1] Interrupted: " + e.getMessage());
                }
            }
        }
    }

    // Approach 2: Implementing the Runnable interface
    static class MessagePrinterTask implements Runnable {
        @Override
        public void run() {
            for (int i = 1; i <= 5; i++) {
                System.out.println("[Thread-2 | Message]  -> Learning Java Multithreading (" + i + "/5)");
                try {
                    Thread.sleep(150);
                } catch (InterruptedException e) {
                    System.out.println("[Thread-2] Interrupted: " + e.getMessage());
                }
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("     TASK 5: MULTITHREADING BASICS - 2 THREADS    ");
        System.out.println("==================================================");

        // Creating both threads
        NumberPrinterThread t1 = new NumberPrinterThread();
        Thread t2 = new Thread(new MessagePrinterTask());

        System.out.println("Starting Thread 1 and Thread 2 concurrently...\n");

        // Starting both threads independently
        t1.start();
        t2.start();

        // Wait for both threads to complete before printing the closing banner
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println("[Main] Interrupted while waiting for threads: " + e.getMessage());
        }

        System.out.println("\nBoth threads have finished execution!");
        System.out.println("==================================================");
    }
}

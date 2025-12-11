import java.util.concurrent.TimeUnit;

import components.phantomqueue.PhantomQueue;
import components.phantomqueue.PhantomQueue1L;

/**
 * Task Reminder Use Case.
 */
public class UseCase2 {
    public static void main(String[] args) {
        PhantomQueue<String> tasks = new PhantomQueue1L<>();

        try {
            // Scheduling tasks
            System.out.println("------ Task Manager ------");
            TimeUnit.SECONDS.sleep(2);
            System.out.println("[+] Scheduling Tasks...");
            tasks.enqueue("Workout", 2);
            TimeUnit.SECONDS.sleep(1);
            System.out.println("[+] Workout scheduled in 2 hours.");
            tasks.enqueue("Clean Sheets", 3);
            TimeUnit.SECONDS.sleep(1);
            System.out.println("[+] Clean Sheets scheduled in 3 hours.");
            tasks.enqueue("Cook Dinner", 4);
            TimeUnit.SECONDS.sleep(1);
            System.out.println("[+] Cook Dinner scheduled in 4 hours.");
            tasks.enqueue("Dry Sheets", 5);
            TimeUnit.SECONDS.sleep(1);
            System.out.println("[+] Dry Sheets scheduled in 5 hours.");
            tasks.enqueue("Sleep", 8);
            TimeUnit.SECONDS.sleep(1);
            System.out.println("[+] Sleep scheduled in 8 hours.");
            tasks.enqueue("Gamer time", 10);
            TimeUnit.SECONDS.sleep(1);
            System.out.println("[+] Gaming scheduled in 10 hours.");
            tasks.enqueue("Send Grifski an email", 12);
            TimeUnit.SECONDS.sleep(1);
            System.out.println("[+] Email scheduled in 12 hours.\n");
            TimeUnit.SECONDS.sleep(1);

            // Loop through task list
            while (tasks.size() != 0) {
                System.out.println("> Your next task is to " + tasks.front()
                        + " in " + tasks.frontTTL() + " hours.");
                TimeUnit.SECONDS.sleep(1);
                String preTick = tasks.peek();
                tasks.tick();
                String postTick = tasks.peek();
                // Handles all tasks that arent sleep (sleep assumed to be final task)
                if (preTick != postTick && !"Sleep".equals(preTick)) {
                    System.out.println("[!!] It is time to " + preTick + "!");
                    TimeUnit.SECONDS.sleep(1);
                    // Else its time to sleep
                } else if (preTick != postTick) {
                    System.out.println("[!!] It is time to sleep.");
                    // Creating temporary copy to output elements to string
                    PhantomQueue<String> tmp = tasks.newInstance();
                    StringBuilder elements = new StringBuilder();

                    while (tasks.size() > 0) {
                        int ttl = tasks.frontTTL();
                        String element = tasks.dequeue();
                        elements.append(element);
                        if (tasks.size() > 0) {
                            elements.append(", ");
                        }
                        tmp.enqueue(element, ttl);
                    }

                    tasks.transferFrom(tmp);
                    System.out.println("\n[!!] Tasks: " + elements.toString()
                            + " cannot be completed today and will be removed."
                            + "\n[-] Clearing task queue...");
                    /*
                     * Since we rebuilt tasks we could theoretically export it
                     * to a DB or something for historical trends, etc.
                     */
                    tasks.clear();
                    System.out.println("[!] Task Queue Cleared.");
                }
                System.out.println("------------\nTask Queue: "
                        + tasks.getQueue() + "\n------------");
                TimeUnit.SECONDS.sleep(1);
            }

        } catch (Exception e) {
            System.out.println("Exception hit when sleeping: " + e);
        }
    }
}

import java.util.concurrent.TimeUnit;

import components.phantomqueue.PhantomQueue;
import components.phantomqueue.PhantomQueue1L;

/**
 * Session Manager Use Case.
 */
public class UseCase1 {
    public static void main(String[] args) {
        PhantomQueue<String> activeSessions = new PhantomQueue1L<>();

        try {
            System.out.println("------ Session Manager ------");
            TimeUnit.SECONDS.sleep(2);
            System.out.println("> Canyon logs in with session TTL of 1");
            activeSessions.enqueue("Canyon", 1);
            TimeUnit.SECONDS.sleep(1);
            System.out.println("> Trev logs in with session TTL of 3");
            activeSessions.enqueue("Trev", 3);
            TimeUnit.SECONDS.sleep(1);
            System.out.println("> Grifski logs in with session TTL of 6");
            activeSessions.enqueue("Grifski", 6);
            TimeUnit.SECONDS.sleep(1);

            System.out.println(
                    "-----------------------\nSessons: " + activeSessions);

            TimeUnit.SECONDS.sleep(2);

            System.out.println(
                    "-----------------------\nSimulating 6 TTL ticks...\n"
                            + "-----------------------");
            for (int i = 1; i <= 6; i++) {
                TimeUnit.SECONDS.sleep(2);
                activeSessions.tick();
                System.out.println("> " + (i) + " Ticks have passed.");
                switch (i) {
                    case 1:
                        System.out.println("[!] Canyon's session has expired.");
                        break;
                    case 3:
                        System.out.println("[!] Trev's session has expired.");
                        break;
                    case 6:
                        System.out
                                .println("[!] Grifski's session has expired.");
                        break;
                    default:
                        break;
                }
                TimeUnit.SECONDS.sleep(1);
                System.out.println(
                        "\n[Active Sessions]: " + activeSessions + "\n");
            }
        } catch (Exception e) {
            System.out.println("Exception hit when sleeping: " + e);
        }

    }
}

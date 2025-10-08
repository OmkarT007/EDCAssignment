import org.junit.Test;
import static org.junit.Assert.*;

public class Stress_NoPingPong_Test {

    @Test
    public void freightDoesNotPingPongBetween11and7() {
        Interlocking il = new InterlockingImpl();

        // Blocker: a freight occupying section 4 that never moves (we simply never include it in moveTrains()).
        // Destination doesn't matter since we won't move it; pick a reachable one to satisfy addTrain().
        il.addTrain("BLOCKER_4", 4, 7);

        // Subject: freight that wants 11 -> 3; will go 11 -> 7 and then be blocked by BLOCKER_4 at 4.
        il.addTrain("F", 11, 3);

        int last = il.getTrain("F");
        int flips = 0;

        // Run ~20 ticks, only moving the subject train "F".
        for (int i = 0; i < 20; i++) {
            il.moveTrains(new String[] { "F" });

            int cur = il.getTrain("F");
            // Count back-and-forth flips specifically between 11 and 7
            if ((last == 11 && cur == 7) || (last == 7 && cur == 11)) {
                flips++;
            }
            last = cur;
        }

        // With the U-turn cooldown & anti-oscillation, we should NOT see repeated ping-pong.
        // Allow at most one flip (e.g., 11->7 once, then stay or wait).
        assertTrue("Detected ping-pong between 11 and 7: flips=" + flips, flips <= 1);
    }
}

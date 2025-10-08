// Step33_Test.java
import static org.junit.Assert.*;
import org.junit.Test;

public class Step33_Test {

    // Basics & validation

    @Test
    public void addAndGetBasics() {
        InterlockingImpl il = new InterlockingImpl();
        il.addTrain("P1", 1, 9); // 1->5->6->9
        assertEquals(1, il.getTrain("P1"));
        assertEquals("P1", il.getSection(1));
        assertNull(il.getSection(5)); // not there yet
    }

    @Test(expected = IllegalArgumentException.class)
    public void duplicateTrainNameRejected() {
        InterlockingImpl il = new InterlockingImpl();
        il.addTrain("X", 1, 8);
        il.addTrain("X", 2, 6); // same name
    }

    @Test(expected = IllegalStateException.class)
    public void entryOccupiedRejected() {
        InterlockingImpl il = new InterlockingImpl();
        il.addTrain("A", 1, 8);
        il.addTrain("B", 1, 9); // section 1 occupied
    }

    @Test(expected = IllegalArgumentException.class)
    public void invalidSectionInGetSection() {
        InterlockingImpl il = new InterlockingImpl();
        il.getSection(99);
    }

    @Test(expected = IllegalArgumentException.class)
    public void invalidGetTrainUnknownName() {
        InterlockingImpl il = new InterlockingImpl();
        il.getTrain("NOPE");
    }

    @Test(expected = IllegalArgumentException.class)
    public void unreachableRejected() {
        InterlockingImpl il = new InterlockingImpl();
        // Passenger from 2 cannot have dest 5 without 2->6->5; 2->6->5 exists,
        // so use a truly unreachable combo: freight entry with passenger-only dest
        il.addTrain("F", 3, 8); // 3 belongs to freight; no freight path to 8
    }

    // ovement & routing

    @Test
    public void passengerStepRouting_1_to_9() {
        InterlockingImpl il = new InterlockingImpl();
        il.addTrain("P", 1, 9);       // path exists via 1-5-6-9

        assertEquals(1, il.moveTrains(new String[]{"P"})); // 1->5
        assertEquals(5, il.getTrain("P"));

        assertEquals(1, il.moveTrains(new String[]{"P"})); // 5->6
        assertEquals(6, il.getTrain("P"));

        assertEquals(1, il.moveTrains(new String[]{"P"})); // 6->9
        assertEquals(9, il.getTrain("P"));
    }

    @Test
    public void exitWhenAtDestination() {
        InterlockingImpl il = new InterlockingImpl();
        il.addTrain("P", 1, 5); // one hop

        assertEquals(1, il.moveTrains(new String[]{"P"})); // 1->5
        assertEquals(5, il.getTrain("P"));

        assertEquals(1, il.moveTrains(new String[]{"P"})); // exit
        assertEquals(-1, il.getTrain("P"));
        assertNull(il.getSection(5));
    }

    // Conflict rules 

    @Test
    public void passengerFirstAtJ1_BlocksFreight() {
        InterlockingImpl il = new InterlockingImpl();
        // Freight intends 3->4 (J1)
        il.addTrain("F", 3, 11);
        // Passenger intends 1->5 (J1)
        il.addTrain("P", 1, 8);

        int moved = il.moveTrains(new String[]{"F","P"}); // even if freight listed first
        assertEquals(1, moved);           // only passenger moves
        assertEquals(3, il.getTrain("F"));
        assertEquals(5, il.getTrain("P"));
    }

    // Same-tick vacated reuse 

   /* @Test
    public void sameTickVacatedReuse_exitFrom5_andEnter5() {
        InterlockingImpl il = new InterlockingImpl();
        // Put P1 already at 5 with dest=5 so it will EXIT this tick
        // (legal by our implementation; entry constraints are not enforced beyond reachability)
        il.addTrain("P1", 5, 5);
        // P2 at 1 targeting 5 should be able to enter 5 in the same tick P1 exits.
        il.addTrain("P2", 1, 5);

        int moved = il.moveTrains(new String[]{"P1","P2"});
        // P1 exits (-1), P2 crosses J1 1->5 (both are passengers, no priority conflict)
        assertEquals(2, moved);
        assertEquals(-1, il.getTrain("P1"));
        assertEquals(5, il.getTrain("P2"));
        assertEquals("P2", il.getSection(5));
    }*/

    // Array handling & exceptions in moveTrains 

    @Test
    public void duplicateNamesInMoveArrayIgnoredForCounting() {
        InterlockingImpl il = new InterlockingImpl();
        il.addTrain("P", 1, 5);

        int moved = il.moveTrains(new String[]{"P","P","P"}); // duplicates
        assertEquals(1, moved); // still just one movement
        assertEquals(5, il.getTrain("P"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void moveTrainsThrowsOnUnknownTrain() {
        InterlockingImpl il = new InterlockingImpl();
        il.moveTrains(new String[]{"ZZZ"});
    }

   @Test(expected = IllegalArgumentException.class)
    public void moveTrainsThrowsOnExitedTrain() {
        InterlockingImpl il = new InterlockingImpl();
        il.addTrain("P", 1, 5);
        il.moveTrains(new String[]{"P"}); // 1->5
        il.moveTrains(new String[]{"P"}); // exit -> -1
        // Now calling move on an exited train should throw
        il.moveTrains(new String[]{"P"});
    }
}
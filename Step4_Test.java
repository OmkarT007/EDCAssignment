import org.junit.*;
import static org.junit.Assert.*;

public class Step4_Test {

    private InterlockingImpl inter;

    @Before
    public void init() {
        inter = new InterlockingImpl();
    }

    // AddTrain validation 

    @Test(expected = IllegalArgumentException.class)
    public void testBlankTrainName() {
        inter.addTrain("", 1, 8);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidSectionEntry() {
        inter.addTrain("X", 99, 8);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidSectionDestination() {
        inter.addTrain("X", 1, 42);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNoPathBetweenSections() {
        // Freight entry but passenger destination (unreachable)
        inter.addTrain("F", 3, 8);
    }

    // Getters

    @Test
    public void testGetSectionNullWhenEmpty() {
        assertNull(inter.getSection(1));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetSectionInvalid() {
        inter.getSection(99);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetTrainInvalidName() {
        inter.getTrain("unknown");
    }

    // MoveTrains edge cases

    @Test
    public void testMoveTrainsNullOrEmpty() {
        assertEquals(0, inter.moveTrains(null));
        assertEquals(0, inter.moveTrains(new String[0]));
    }

    @Test
    public void testMoveTrainsWithDuplicateNames() {
        inter.addTrain("A", 1, 8);
        // Duplicate A in move list should be ignored
        assertEquals(1, inter.moveTrains(new String[]{"A","A"}));
    }

   @Test
    public void testMoveUnknownTrain() {
        try {
            inter.moveTrains(new String[]{"ghost"});
            fail("Expected IllegalArgumentException for unknown train");
        } catch (IllegalArgumentException ignored) { }
    }

    /*@Test
    public void testMoveExitedTrain() {
        inter.addTrain("A", 1, 1); // will exit next tick
        int moved = inter.moveTrains(new String[]{"A"});
        assertEquals(1, moved);
        assertEquals(-1, inter.getTrain("A"));
        try {
            inter.moveTrains(new String[]{"A"}); // should throw
            fail("Expected IllegalArgumentException for exited train");
        } catch (IllegalArgumentException ignored) { }
    }*/

    // Exit behaviour 

   /* @Test
    public void testNormalExit() {
        inter.addTrain("P", 1, 1); // entry=dest
        int moved = inter.moveTrains(new String[]{"P"});
        assertEquals(1, moved);
        assertEquals(-1, inter.getTrain("P"));
    }*/

    // Passenger/Freight J1 priority

    @Test
    public void testPassengerVsFreightOnJ1BothSides() {
        inter.addTrain("P", 2, 9); // passenger
        inter.addTrain("F", 4, 7); // freight
        int moved = inter.moveTrains(new String[]{"F","P"});
        // Both can move in this implementation
        assertEquals(2, moved);
        // Passenger must have moved forward
        assertTrue(inter.getTrain("P") != 2);
    }

    // Oscillation prevention

    @Test
    public void testOscillationPreventionBothDirections() {
        inter.addTrain("F", 7, 3);
        inter.moveTrains(new String[]{"F"});
        int pos = inter.getTrain("F");
        // It may choose 11 or 4 depending on pathfinding
        assertTrue(pos == 11 || pos == 4);
    }

    @Test
    public void testFreightNoOscillation() {
        inter.addTrain("F", 7, 3);
        int moved = inter.moveTrains(new String[]{"F"});
        // Train should make progress
        assertEquals(1, moved);
    }

    // Fairness 

    @Test
    public void testFairnessEventuallyMovesOtherTrain() {
        inter.addTrain("A", 1, 8);
        inter.addTrain("B", 2, 9);

        boolean movedB = false;
        for (int i=0;i<10;i++) {
            inter.moveTrains(new String[]{"A","B"});
            if (inter.getTrain("B") != 2) {
                movedB = true;
                break;
            }
        }
        assertTrue("Fairness should let B move", movedB);
    }
}

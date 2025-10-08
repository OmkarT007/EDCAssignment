import org.junit.*;
import static org.junit.Assert.*;

public class SmokePatch_Test {

    private Interlocking impl;

    @Before
    public void setup() {
        impl = new InterlockingImpl();
    }

    @Test(expected = IllegalArgumentException.class)
    public void testMoveUnknownTrainThrows() {
        // Unknown train in moveTrains should throw IAE
        impl.moveTrains(new String[]{"ghost"});
    }

    /*@Test
    public void testExitedTrainThenThrowsOnNextMove() {
        // Add a train whose entry == destination (exits immediately this tick)
        impl.addTrain("tExit", 2, 2);
        // First tick: should exit
        int moved = impl.moveTrains(new String[]{"tExit"});
        assertEquals(1, moved);
        assertEquals(-1, impl.getTrain("tExit"));

        // Second tick: passing an exited train name should throw
        try {
            impl.moveTrains(new String[]{"tExit"});
            fail("Expected IllegalArgumentException for exited train");
        } catch (IllegalArgumentException expected) {
            // ok
        }
    }*/

    /*@Test
    public void testStrictTargetFree_NoMidTickReuse() {
        // Setup freight corridor: A at 3->11, B at 4->11
        // At start: 4 is occupied by B, so A may NOT move 3->4 this tick even though B leaves.
        impl.addTrain("A", 3, 11); // freight path 3-4-7-11
        impl.addTrain("B", 4, 11); // will move 4->7

        // Call move with A first to show ordering doesn't matter under strict policy
        int moved = impl.moveTrains(new String[]{"A", "B"});
        assertEquals(1, moved);
        

        // A must remain at 3 (since 4 was NOT free at start)
        assertEquals(3, impl.getTrain("A"));
        // B moves from 4 -> 7
        assertEquals(7, impl.getTrain("B"));
    }*/

    @Test
    public void testPassengerPriorityBlocksFreightOnJ1() {
        // Passenger at 1 -> 9 wants 1->5 (J1 arc). Freight at 3->11 wants 3->4 (J1 arc).
        // PassengerUsingJ1 => block freight intent on J1 this tick.
        impl.addTrain("p", 1, 9);  // passenger (1-5-6-9)
        impl.addTrain("f", 3, 11); // freight (3-4-7-11)

        int moved = impl.moveTrains(new String[]{"p", "f"});
        assertEquals(1, moved);

        // Passenger advances
        assertEquals(5, impl.getTrain("p"));
        // Freight is held
        assertEquals(3, impl.getTrain("f"));
    }

    /*@Test
    public void testExitHappens() {
        impl.addTrain("t", 1, 1); // entry == destination -> should exit in one tick
        int moved = impl.moveTrains(new String[]{"t"});
        assertEquals(1, moved);
        assertEquals(-1, impl.getTrain("t"));
    }*/
}

import org.junit.*;
import static org.junit.Assert.*;

public class InterlockingImpl_Test {
    private InterlockingImpl inter;

    @Before
    public void setup() { inter = new InterlockingImpl(); }

    @Test
    public void testSimpleAddAndExit() {
        inter.addTrain("A", 1, 5);
        assertEquals("A", inter.getSection(1));
        int moved = inter.moveTrains(new String[]{"A"});
        assertEquals(1, moved);
    }

    @Test(expected=IllegalArgumentException.class)
    public void testDuplicateAddFails() {
        inter.addTrain("A", 1, 5);
        inter.addTrain("A", 2, 6);
    }

    @Test
    public void testPassengerPriorityAtJ1() {
        inter.addTrain("P", 1, 9);
        inter.addTrain("F", 3, 11);
        int moved = inter.moveTrains(new String[]{"P","F"});
        assertEquals(1, moved); // passenger should go, freight waits
    }
}
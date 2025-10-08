import org.junit.*;
import static org.junit.Assert.*;

public class Transition_Test {
    @Test
    public void testReachablePassenger() {
        Transition t = new Transition();
        assertTrue(t.reachable(Train.TrainType.PASSENGER, 1, 9));
    }

    @Test
    public void testUnreachable() {
        Transition t = new Transition();
        assertFalse(t.reachable(Train.TrainType.FREIGHT, 3, 9));
    }

    @Test
    public void testConflict() {
        assertTrue(Transition.edgesConflict(1,5, 3,4));
        assertTrue(Transition.edgesConflict(5,1, 1,5)); // head-on
    }
}
import org.junit.*;
import static org.junit.Assert.*;

public class Train_Test {
    @Test
    public void testExitFlag() {
        Train t = new Train("X", Train.TrainType.PASSENGER, 1, 5);
        assertFalse(t.exited());
        t.section = -1;
        assertTrue(t.exited());
    }
}
